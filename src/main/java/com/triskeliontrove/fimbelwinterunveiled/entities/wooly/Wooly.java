package com.triskeliontrove.fimbelwinterunveiled.entities.wooly;

import com.google.common.collect.UnmodifiableIterator;
import com.triskeliontrove.fimbelwinterunveiled.blocks.BlocksFU;
import com.triskeliontrove.fimbelwinterunveiled.entities.EntitiesFU;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockSoundSetTags;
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
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.vehicle.DismountHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.sounds.BlockSoundSet;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.CommonHooks;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import java.util.Optional;

public class Wooly extends Animal implements PlayerRideableJumping {
    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState slidingAnimationState = new AnimationState();

    protected int hoofSoundCounter;
    protected boolean canGallop = true;

    protected float playerJumpPendingScale;
    protected boolean allowStandSliding;

    protected float multiplier = 1.0f;


    private static final EntityDimensions BABY_DIMENSIONS;
    public boolean isSliding = false;
    private boolean shouldSprint;
    private double currentBoost;

    public Wooly(EntityType<? extends Wooly> type, Level level) {
        super(type, level);
    }

    @Override
    public boolean isFood(ItemStack itemStack) {
        return itemStack.is(BlocksFU.SNOWCAPPED_SHRUB.asItem());
    }

    @Override
    public @Nullable Wooly getBreedOffspring(ServerLevel level, AgeableMob partner) {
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
        return this.getSoundSet().ambientSound().map(Holder::value).orElse((SoundEvent) null);
    }

    protected @Nullable SoundEvent getHurtSound(DamageSource source) {
        return this.getSoundSet().hurtSound().map(Holder::value).orElse((SoundEvent)null);
    }

    protected @Nullable SoundEvent getDeathSound() {
        return this.getSoundSet().deathSound().map(Holder::value).orElse((SoundEvent)null);
    }

    protected void playStepSound(BlockPos pos, BlockState blockState) {
        if (!blockState.liquid()) {
            BlockPos abovePos = pos.above();
            BlockState aboveState = this.level().getBlockState(abovePos);
            BlockState stepSoundBlockState = aboveState.is(Blocks.SNOW) ? aboveState : blockState;
            BlockPos stepSoundPos = aboveState.is(Blocks.SNOW) ? abovePos : pos;
            Optional<Holder<BlockSoundSet>> blockSoundSetHolder = stepSoundBlockState.getSoundsAsHolder(this.level(), stepSoundPos, this);
            BlockSoundSet blockSoundSet = blockSoundSetHolder.map(Holder::value).orElse(BlockSoundSet.EMPTY);
            this.getSoundSet().stepSound().ifPresent((s) -> this.playSound(s, 0.15F, 1.0F));
            if (this.isVehicle() && this.canGallop) {
                ++this.hoofSoundCounter;
                if (this.hoofSoundCounter > 5 && this.hoofSoundCounter % 3 == 0) {
                    this.playHoofSound(blockSoundSet);
                } else if (this.hoofSoundCounter <= 5) {
                    this.playSound(SoundEvents.HORSE_STEP_WOOD, blockSoundSet.volume() * 0.15F, blockSoundSet.pitch());
                }
            } else if (blockSoundSetHolder.isPresent() && (blockSoundSetHolder.get()).is(BlockSoundSetTags.SOUNDS_WOODEN)) {
                this.playSound(SoundEvents.HORSE_STEP_WOOD, blockSoundSet.volume() * 0.15F, blockSoundSet.pitch());
            } else {
                this.playSound(this.isBaby() ? SoundEvents.HORSE_STEP_BABY : SoundEvents.HORSE_STEP, blockSoundSet.volume() * 0.15F, blockSoundSet.pitch());
            }
        }
    }
    protected void playHoofSound(BlockSoundSet blockSoundSet) {
        this.playSound(SoundEvents.HORSE_GALLOP, blockSoundSet.volume() * 0.15F, blockSoundSet.pitch());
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

        if(isSliding && (!checkIfOnSlidingBlock() || !hasRider())){
            isSliding = false;
        }

        if(hasRider())
            this.shouldSprint = Minecraft.getInstance().options.keySprint.isDown();
        else
            this.shouldSprint = !this.isPanicking();

        if(isSliding)
            addSlidingMovement();

        if (this.level().isClientSide()) {
            this.setupAnimationStates();
        }
    }

    private boolean hasRider() {
        return this.getControllingPassenger() != null;
    }

    private boolean checkIfOnSlidingBlock() {
        return getBlockStateOn().is(BlockTags.ICE);
    }

    protected void tickRidden(Player controller, Vec3 riddenInput) {
        super.tickRidden(controller, riddenInput);
        Vec2 rotation = this.getRiddenRotation(controller);
        this.setRot(rotation.y, rotation.x);
        this.yRotO = this.yBodyRot = this.yHeadRot = this.getYRot();
        if (this.isLocalInstanceAuthoritative()) {
            if (riddenInput.z <= (double)0.0F) {
                this.hoofSoundCounter = 0;
            }

            if (this.onGround()) {
                if (this.playerJumpPendingScale > 0.0F && !this.isJumping()) {
                    this.executeRidersJump(this.playerJumpPendingScale, riddenInput);
                }

                this.playerJumpPendingScale = 0.0F;
            }
        } else if (controller instanceof ServerPlayer) {
            ServerPlayer serverPlayer = (ServerPlayer)controller;
            Input input = serverPlayer.getLastClientInput();
            if (!input.forward() || input.backward()) {
                this.hoofSoundCounter = 0;
            }
        }
    }

    protected void executeRidersJump(float amount, Vec3 input) {
        double impulse = this.getJumpPower(amount);
        this.currentBoost = impulse * 1.25;
        this.isSliding = true;
        Vec3 movement = this.getDeltaMovement();
        this.setDeltaMovement(movement.x, 0.0f, movement.z);
        this.needsSync = true;
        CommonHooks.onLivingJump(this);
    }

    protected void addSlidingMovement(){
        float sin = Mth.sin((this.getYRot() * ((float)Math.PI / 180F)));
        float cos = Mth.cos((this.getYRot() * ((float)Math.PI / 180F)));
        this.addDeltaMovement((-0.4F * sin * currentBoost), 0.0F, 0.4F * cos * currentBoost);
    }

    protected @NonNull Vec3 getRiddenInput(Player controller, Vec3 selfInput) {
      float sideways = controller.xxa * 0.5F;
        float forward = controller.zza;
        if (forward <= 0.0F) {
            forward *= 0.25F;
        }

        return new Vec3(sideways, 0.0F, forward);
    }

    protected Vec2 getRiddenRotation(LivingEntity controller) {
        return new Vec2(controller.getXRot() * 0.5F, controller.getYRot());
    }

    private void setupAnimationStates() {
        if(getSpeed() == 0 && !this.idleAnimationState.isStarted())
            this.idleAnimationState.start(0);
        else if(getSpeed() != 0)
                this.idleAnimationState.stop();
    }

    public EntityDimensions getDefaultDimensions(Pose pose) {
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

    public InteractionResult mobInteract(Player player, InteractionHand hand) {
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

    protected void positionRider(Entity passenger, Entity.MoveFunction moveFunction) {
        super.positionRider(passenger, moveFunction);
        if (passenger instanceof LivingEntity livingEntity) {
            livingEntity.yBodyRot = this.yBodyRot;
        }
    }

    @Override
    public Vec3 getPassengerRidingPosition(Entity passenger) {
        Vec3 position = super.getPassengerRidingPosition(passenger);
        if(isSliding){
            position = position.add(0, -0.3, 0);
        }
        return position;
    }

    protected float getRiddenSpeed(Player controller) {
        this.multiplier = (this.shouldSprint && !isSliding) ? 1.5f : 1.0f;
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
        UnmodifiableIterator<Pose> var10 = passenger.getDismountPoses().iterator();

        while(var10.hasNext()) {
            Pose dismountPose = (Pose)var10.next();
            targetBlockPos.set(targetX, targetY, targetZ);
            double dismountJumpLimit = this.getBoundingBox().maxY + (double)0.75F;

            while(true) {
                double blockFloorHeight = this.level().getBlockFloorHeight(targetBlockPos);
                if ((double)targetBlockPos.getY() + blockFloorHeight > dismountJumpLimit) {
                    break;
                }

                if (DismountHelper.isBlockFloorValid(blockFloorHeight)) {
                    AABB poseCollisionBox = passenger.getLocalBoundsForPose(dismountPose);
                    Vec3 location = new Vec3(targetX, (double)targetBlockPos.getY() + blockFloorHeight, targetZ);
                    if (DismountHelper.canDismountTo(this.level(), passenger, poseCollisionBox.move(location))) {
                        passenger.setPose(dismountPose);
                        return location;
                    }
                }

                targetBlockPos.move(Direction.UP);
                if (!((double)targetBlockPos.getY() < dismountJumpLimit)) {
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
            } else {
                this.allowStandSliding = true;
            }

            this.playerJumpPendingScale = this.getPlayerJumpPendingScale(jumpAmount);
        }
    }

    public boolean canJump() {
        return checkIfOnSlidingBlock() && !isSliding;
    }

    public void handleStartJump(int jumpScale) {
        this.allowStandSliding = true;
        this.playJumpSound();
    }

    public void handleStopJump() {
    }


    protected void playJumpSound() {
        this.playSound(SoundEvents.HORSE_JUMP, 0.4F, 1.0F);
    }


    static {
        BABY_DIMENSIONS = EntityDimensions.scalable(0.85F, 1.15F).withEyeHeight(0.69F).withAttachments(EntityAttachments.builder().attach(EntityAttachment.PASSENGER, 0.0F, 0.75F, 0.0F));
    }

    public boolean isRunning() {
        return this.getSpeed() > (float)this.getAttributeValue(Attributes.MOVEMENT_SPEED);
    }


}
