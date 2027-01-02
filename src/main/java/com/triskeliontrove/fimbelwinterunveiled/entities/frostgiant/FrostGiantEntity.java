package com.triskeliontrove.fimbelwinterunveiled.entities.frostgiant;

import com.triskeliontrove.fimbelwinterunveiled.content.FrostGiantVariants;
import com.triskeliontrove.fimbelwinterunveiled.entities.EntityDataSerializersFU;
import com.triskeliontrove.fimbelwinterunveiled.items.ItemsFU;
import com.triskeliontrove.fimbelwinterunveiled.registries.DynamicRegistriesFU;
import com.triskeliontrove.fimbelwinterunveiled.registries.FrostGiantVariant;
import com.triskeliontrove.fimbelwinterunveiled.sounds.SoundsFU;
import com.triskeliontrove.fimbelwinterunveiled.utils.MathUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MeleeAttackGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.variant.SpawnContext;
import net.minecraft.world.entity.variant.VariantUtils;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gamerules.GameRules;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jspecify.annotations.Nullable;

public class FrostGiantEntity extends PathfinderMob implements Enemy {

    private static final EntityDataAccessor<Holder<FrostGiantVariant>> FROST_GIANT_VARIANT_ID = SynchedEntityData.defineId(FrostGiantEntity.class, EntityDataSerializersFU.FROST_GIANT_VARIANT.get());

    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState attackAnimationState = new AnimationState();
    private int idleAnimationTimeout = 0;

    public FrostGiantEntity(EntityType<? extends PathfinderMob> type, Level level) {
        super(type, level);
        this.xpReward = 10;
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(4, new MeleeAttackGoal(this, 0.75F, true));
        this.goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.4));
        this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 6.0F));
        this.goalSelector.addGoal(10, new LookAtPlayerGoal(this, Mob.class, 8.0F));

        this.targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override
    public void tick() {
        super.tick();

        if (this.level().isClientSide()) {
            this.setupAnimationStates();
        }
    }

    private void setupAnimationStates() {
        if (this.idleAnimationTimeout <= 0) {
            this.idleAnimationTimeout = this.random.nextInt(50) + 100;
            this.idleAnimationState.start(this.tickCount);
        } else {
            --this.idleAnimationTimeout;
        }
    }

    @Override
    public @Nullable SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, EntitySpawnReason spawnReason, @Nullable SpawnGroupData groupData) {
        VariantUtils.selectVariantToSpawn(SpawnContext.create(level, this.blockPosition()), DynamicRegistriesFU.FROST_GIANT_VARIANT).ifPresent(this::setFrostGiantVariant);

        ItemStack stack;
        int i = level.getRandom().nextInt(100);
        if (MathUtils.isWithinRange(i, 0, 25)) stack = new ItemStack(ItemsFU.FROST_SWORD.get());
        else if (MathUtils.isWithinRange(i, 26, 50)) stack = new ItemStack(ItemsFU.FROST_SPEAR.get());
        else stack = ItemStack.EMPTY;
        this.setItemSlot(EquipmentSlot.MAINHAND, stack);

        return super.finalizeSpawn(level, difficulty, spawnReason, groupData);
    }

    @Override
    public boolean doHurtTarget(ServerLevel level, Entity target) {
        level.broadcastEntityEvent(this, (byte)4);
        return super.doHurtTarget(level, target);
    }

    public void handleEntityEvent(@EntityEvent.Value byte id) {
        if (id == 4) {
            this.attackAnimationState.start(this.tickCount);
        }
    }

    @Override
    protected void readAdditionalSaveData(ValueInput input) {
        super.readAdditionalSaveData(input);

        VariantUtils.readVariant(input, DynamicRegistriesFU.FROST_GIANT_VARIANT).ifPresent(this::setFrostGiantVariant);
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput output) {
        super.addAdditionalSaveData(output);

        VariantUtils.writeVariant(output, this.getVariant());
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder entityData) {
        super.defineSynchedData(entityData);

        entityData.define(FROST_GIANT_VARIANT_ID, VariantUtils.getDefaultOrAny(this.registryAccess(), FrostGiantVariants.FROST_GIANT));
    }

    private void setFrostGiantVariant(Holder<FrostGiantVariant> variant) {
        this.entityData.set(FROST_GIANT_VARIANT_ID, variant);
    }

    public Holder<FrostGiantVariant> getVariant() {
        return this.entityData.get(FROST_GIANT_VARIANT_ID);
    }

    @Override
    protected @Nullable SoundEvent getAmbientSound() {
        return SoundsFU.FROST_GIANT_IDLE.get();
    }

    @Override
    protected SoundEvent getDeathSound() {
        return SoundsFU.FROST_GIANT_DEATH.get();
    }

    @Override
    protected SoundEvent getHurtSound(DamageSource source) {
        return SoundsFU.FROST_GIANT_HURT.get();
    }

    protected void playStepSound(BlockPos pos, BlockState blockState) {
        this.playSound(SoundEvents.RAVAGER_STEP, 0.15F, 0.7F);
    }

    public boolean shouldDropExperience() {
        return true;
    }

    protected boolean shouldDropLoot(ServerLevel level) {
        return level.getGameRules().get(GameRules.MOB_DROPS);
    }
}
