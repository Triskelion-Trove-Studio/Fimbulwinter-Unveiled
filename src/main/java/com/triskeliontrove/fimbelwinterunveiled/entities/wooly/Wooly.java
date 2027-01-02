package com.triskeliontrove.fimbelwinterunveiled.entities.wooly;

import com.triskeliontrove.fimbelwinterunveiled.blocks.BlocksFU;
import com.triskeliontrove.fimbelwinterunveiled.entities.EntitiesFU;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.cow.CowSoundVariant;
import net.minecraft.world.entity.animal.cow.CowSoundVariants;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.vehicle.DismountHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.CommonHooks;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public class Wooly extends Animal implements PlayerRideableJumping {
    double maxCowboyDelay = 25;
    double minimumSlidingSpeed = 0.5;

    public final AnimationState idleAnimationState = new AnimationState();
    private int idleAnimationTimeout = 0;

    protected float playerJumpPendingScale;

    protected float multiplier = 1.0f;
    protected float cowboyTime = 0;


    private static final EntityDimensions BABY_DIMENSIONS;
    private boolean shouldSprint;

    public static final EntityDataAccessor<Boolean> SLIDE;


    public Wooly(EntityType<? extends Wooly> type, Level level) {
        super(type, level);
    }

    protected void defineSynchedData(SynchedEntityData.Builder entityData) {
        super.defineSynchedData(entityData);
        entityData.define(SLIDE, false);
    }

    @Override
    public boolean isFood(ItemStack itemStack) {
        return itemStack.is(BlocksFU.SNOWCAPPED_SHRUB.asItem());
    }

    @Override
    public @Nullable Wooly getBreedOffspring(@NonNull ServerLevel level, @NonNull AgeableMob partner) {
        return EntitiesFU.WOOLY.get().create(level, EntitySpawnReason.BREEDING);
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new PanicGoal(this, (double)2.0F));
        this.goalSelector.addGoal(2, new BreedGoal(this, (double)1.0F));
        this.goalSelector.addGoal(4, new FollowParentGoal(this, (double)1.25F));
        this.goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, (double)1.0F));
        this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 6.0F));
        this.goalSelector.addGoal(7, new RandomLookAroundGoal(this));
    }

    protected @Nullable SoundEvent getAmbientSound() {
        return this.getSoundSet().ambientSound().map(Holder::value).orElse(null);
    }

    protected @Nullable SoundEvent getHurtSound(@NonNull DamageSource source) {
        return this.getSoundSet().hurtSound().map(Holder::value).orElse(null);
    }

    protected @Nullable SoundEvent getDeathSound() {
        return this.getSoundSet().deathSound().map(Holder::value).orElse(null);
    }

    protected void playStepSound(@NonNull BlockPos pos, @NonNull BlockState blockState) {
        if(isSliding())
            return;
        if(!blockState.getFluidState().isEmpty())
            return;
        this.playSound(SoundEvents.GOAT_STEP);
    }

    protected float getSoundVolume() {
        return 0.4F;
    }

    protected CowSoundVariant getSoundSet() {
        return SoundEvents.COW_SOUNDS.get(CowSoundVariants.SoundSet.MOODY);
    }


    @Override
    public void tick() {
        super.tick();

        boolean isClient = this.level().isClientSide();

        if (isClient) {
            this.setupAnimationStates();
        }

        if (isSliding()) {
            if (cowboyTime < maxCowboyDelay)
                cowboyTime++;
            if ((cowboyTime >= maxCowboyDelay && isUnderSpeedThreshold())
                    || !checkIfOnSlidingBlock()
                    || !hasRider()) {
                this.setSliding(false);
            }

            Vec3 movementDelta = getDeltaMovement();

            float friction = 2f / 100f; //(losing 2% each tick);
            Vec3 movementModifier = new Vec3(-(movementDelta.x * friction), -(movementDelta.y * friction), -(movementDelta.z * friction));
            addDeltaMovement(movementModifier);
        }

        if(hasRider() && isClient)
            this.shouldSprint = Minecraft.getInstance().options.keySprint.isDown();
        else
            this.shouldSprint = !this.isPanicking();
    }


    protected void tickRidden(@NonNull Player controller, @NonNull Vec3 riddenInput) {
        super.tickRidden(controller, riddenInput);
        Vec2 rotation = this.getRiddenRotation(controller);
        this.setRot(rotation.y, rotation.x);
        this.yRotO = this.yBodyRot = this.yHeadRot = this.getYRot();
        if (this.isLocalInstanceAuthoritative()) {
            if (this.onGround()) {
                if (this.playerJumpPendingScale > 0.0F && !this.isJumping()) {
                    this.executeRidersJump(this.playerJumpPendingScale, riddenInput);
                }
                this.playerJumpPendingScale = 0.0F;
            }
        }
    }

    private boolean isUnderSpeedThreshold() {
        double speedPerTick = this.getKnownSpeed().length();
        return speedPerTick < minimumSlidingSpeed;
    }

    @Override
    public boolean shouldDiscardFriction() {
        if(isSliding())
            return true;
        return super.shouldDiscardFriction();
    }

    private boolean hasRider() {
        return this.getControllingPassenger() != null;
    }

    private boolean checkIfOnSlidingBlock() {
        return getBlockStateOn().is(BlockTags.ICE);
    }

    public boolean isSliding() {
        return this.entityData.get(SLIDE);
    }

    public void setSliding(boolean isSliding) {
        if(isSliding)
            cowboyTime = 0;
        this.entityData.set(SLIDE, isSliding);
    }

    protected void executeRidersJump(float amount, Vec3 input) {
        double impulse = this.getJumpPower(amount);
        double currentBoost = impulse * 5;

        Vec3 movement = this.getDeltaMovement();
        this.setDeltaMovement(movement.x, 0.0f, movement.z);

        float sin = Mth.sin((this.getYRot() * ((float)Math.PI / 180F)));
        float cos = Mth.cos((this.getYRot() * ((float)Math.PI / 180F)));
        this.addDeltaMovement((-0.4F * sin * currentBoost), 0.0F, 0.4F * cos * currentBoost);

        this.setSliding(true);
        this.needsSync = true;
        CommonHooks.onLivingJump(this);
    }


    protected @NonNull Vec3 getRiddenInput(Player controller, @NonNull Vec3 selfInput) {
      float sideways = controller.xxa * 0.5F;
        float forward = controller.zza;
        if (forward <= 0.0F) {
            forward *= 0.25F;
        }

        if(isSliding()){
            forward *= 0.8f;
            sideways *= 0.4f;
        }

        return new Vec3(sideways, 0.0F, forward);
    }

    protected Vec2 getRiddenRotation(LivingEntity controller) {
        return new Vec2(controller.getXRot() * 0.5F, controller.getYRot());
    }

    public @NonNull EntityDimensions getDefaultDimensions(@NonNull Pose pose) {
        return this.isBaby() ? BABY_DIMENSIONS : super.getDefaultDimensions(pose);
    }

    @Override
    public boolean isFreezing() {
        return false;
    }

    @Override
    public boolean canHealNaturally() {
        return true;
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (!this.level().isClientSide() && this.isAlive() && this.tickCount % 50 == 0) {
            this.healNaturally(1.0F);
        }
    }

    public @NonNull InteractionResult mobInteract(@NonNull Player player, @NonNull InteractionHand hand) {
        if (!this.isVehicle() && !this.isBaby() && !isFood(player.getActiveItem())) {
                if(!hasControllingPassenger()){
                    this.doPlayerRide(player);
                    return InteractionResult.SUCCESS;
                }
        }
        return super.mobInteract(player, hand);
    }


    protected void doPlayerRide(Player player) {
        if (!this.level().isClientSide()) {
            player.setYRot(this.getYRot());
            player.setXRot(this.getXRot());
            player.startRiding(this);
        }
    }

    protected void positionRider(@NonNull Entity passenger, Entity.@NonNull MoveFunction moveFunction) {
        super.positionRider(passenger, moveFunction);
        if (passenger instanceof LivingEntity livingEntity) {
            livingEntity.yBodyRot = this.yBodyRot;
        }
    }

    @Override
    public @NonNull Vec3 getPassengerRidingPosition(@NonNull Entity passenger) {
        Vec3 position = super.getPassengerRidingPosition(passenger);
        if(isSliding()){
            position = position.add(0, -0.3, 0);
        }
        return position;
    }

    protected float getRiddenSpeed(@NonNull Player controller) {
        this.multiplier = (this.shouldSprint && !isSliding()) ? 1.5f : 1.0f;
        return (float)this.getAttributeValue(Attributes.MOVEMENT_SPEED) * multiplier;
    }

    public @Nullable LivingEntity getControllingPassenger() {
        LivingEntity controllingPassenger = null;
        Entity firstPassenger = this.getFirstPassenger();
        if (firstPassenger instanceof Player passenger) {
            controllingPassenger = passenger;
            return controllingPassenger;
        }
        controllingPassenger = super.getControllingPassenger();
        return controllingPassenger;
    }

    private @Nullable Vec3 getDismountLocationInDirection(Vec3 direction, LivingEntity passenger) {
        double targetX = this.getX() + direction.x;
        double targetY = this.getBoundingBox().minY;
        double targetZ = this.getZ() + direction.z;
        BlockPos.MutableBlockPos targetBlockPos = new BlockPos.MutableBlockPos();

        for (Pose dismountPose : passenger.getDismountPoses()) {
            targetBlockPos.set(targetX, targetY, targetZ);
            double dismountJumpLimit = this.getBoundingBox().maxY + (double) 0.75F;

            while (true) {
                double blockFloorHeight = this.level().getBlockFloorHeight(targetBlockPos);
                if ((double) targetBlockPos.getY() + blockFloorHeight > dismountJumpLimit) {
                    break;
                }

                if (DismountHelper.isBlockFloorValid(blockFloorHeight)) {
                    AABB poseCollisionBox = passenger.getLocalBoundsForPose(dismountPose);
                    Vec3 location = new Vec3(targetX, (double) targetBlockPos.getY() + blockFloorHeight, targetZ);
                    if (DismountHelper.canDismountTo(this.level(), passenger, poseCollisionBox.move(location))) {
                        passenger.setPose(dismountPose);
                        return location;
                    }
                }

                targetBlockPos.move(Direction.UP);
                if (!((double) targetBlockPos.getY() < dismountJumpLimit)) {
                    break;
                }
            }
        }

        return null;
    }

    public @NonNull Vec3 getDismountLocationForPassenger(LivingEntity passenger) {
        Vec3 mainHandDirection = getCollisionHorizontalEscapeVector((double)this.getBbWidth(), (double)passenger.getBbWidth(), this.getYRot() + (passenger.getMainArm() == HumanoidArm.RIGHT ? 90.0F : -90.0F));
        Vec3 mainHandLocation = this.getDismountLocationInDirection(mainHandDirection, passenger);
        if (mainHandLocation != null) {
            return mainHandLocation;
        } else {
            Vec3 offHandDirection = getCollisionHorizontalEscapeVector((double)this.getBbWidth(), (double)passenger.getBbWidth(), this.getYRot() + (passenger.getMainArm() == HumanoidArm.LEFT ? 90.0F : -90.0F));
            Vec3 offHandLocation = this.getDismountLocationInDirection(offHandDirection, passenger);
            return offHandLocation != null ? offHandLocation : this.position();
        }
    }

    public void onPlayerJump(int jumpAmount) {
        if(canJump())
        {
            if (jumpAmount < 0) {
                jumpAmount = 0;
            }

            this.playerJumpPendingScale = this.getPlayerJumpPendingScale(jumpAmount);
        }
    }

    public boolean canJump() {
        return checkIfOnSlidingBlock() && !isSliding();
    }

    public void handleStartJump(int jumpScale) {
        this.gameEvent(GameEvent.ENTITY_ACTION);
        this.setSliding(true);
        this.playJumpSound();
    }

    public void handleStopJump() {
    }


    protected void playJumpSound() {
        this.playSound(SoundEvents.GOAT_LONG_JUMP, 0.4F, 1.0F);
    }

    private void setupAnimationStates() {
        if (this.idleAnimationTimeout <= 0) {
            this.idleAnimationTimeout = this.random.nextInt(50) + 100;
            this.idleAnimationState.start(this.tickCount);
        } else {
            --this.idleAnimationTimeout;
        }
    }

    static {
        BABY_DIMENSIONS = EntityDimensions.scalable(0.85F, 1.15F).withEyeHeight(0.69F).withAttachments(EntityAttachments.builder().attach(EntityAttachment.PASSENGER, 0.0F, 0.75F, 0.0F));
        SLIDE = SynchedEntityData.defineId(Wooly.class, EntityDataSerializers.BOOLEAN);
    }

    public boolean isRunning() {
        return this.getSpeed() > (float)this.getAttributeValue(Attributes.MOVEMENT_SPEED);
    }

}
