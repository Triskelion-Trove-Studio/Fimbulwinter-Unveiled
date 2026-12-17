package com.triskeliontrove.fimbelwinterunveiled.client.renderer;

import com.triskeliontrove.fimbelwinterunveiled.registries.FrostGiantVariant;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.item.ItemStack;

public class FrostGiantRenderState extends LivingEntityRenderState {

    public final AnimationState idleAnimationState;
    public final AnimationState attackAnimationState;
    public FrostGiantVariant variant;

    public FrostGiantRenderState() {
        this.idleAnimationState = new AnimationState();
        this.attackAnimationState = new AnimationState();
    }
}
