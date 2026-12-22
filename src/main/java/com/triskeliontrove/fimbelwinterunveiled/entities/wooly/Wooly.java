package com.triskeliontrove.fimbelwinterunveiled.entities.wooly;

import com.triskeliontrove.fimbelwinterunveiled.blocks.BlocksFU;
import com.triskeliontrove.fimbelwinterunveiled.entities.EntitiesFU;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.cow.CowSoundVariant;
import net.minecraft.world.entity.animal.cow.CowSoundVariants;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.Nullable;

public class Wooly extends Animal {
    public final AnimationState idleAnimationState = new AnimationState();
    public final AnimationState loafAnimationState = new AnimationState();

    private static final EntityDimensions BABY_DIMENSIONS;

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
        this.goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.4));
        this.goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 6.0F));
        this.goalSelector.addGoal(10, new LookAtPlayerGoal(this, Mob.class, 8.0F));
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
        this.getSoundSet().stepSound().ifPresent((s) -> this.playSound(s, 0.15F, 1.0F));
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

        if (this.level().isClientSide()) {
            this.setupAnimationStates();
        }
    }

    private void setupAnimationStates() {
        if(this.getBlockStateOn().is(Blocks.ICE))
            this.loafAnimationState.start(0);
        else
            this.loafAnimationState.stop();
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

    static {
        BABY_DIMENSIONS = EntityDimensions.scalable(0.85F, 1.15F).withEyeHeight(0.69F).withAttachments(EntityAttachments.builder().attach(EntityAttachment.PASSENGER, 0.0F, 0.75F, 0.0F));
    }
}
