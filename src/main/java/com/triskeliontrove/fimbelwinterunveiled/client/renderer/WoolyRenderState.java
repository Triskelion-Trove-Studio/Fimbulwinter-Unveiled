package com.triskeliontrove.fimbelwinterunveiled.client.renderer;

import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.AnimationState;

public class WoolyRenderState extends LivingEntityRenderState {
    public final AnimationState idleAnimationState;
    public final AnimationState slidingAnimationState;
    public final AnimationState loafAnimationState;

    public WoolyRenderState() {
        this.idleAnimationState = new AnimationState();
        this.slidingAnimationState = new AnimationState();
        this.loafAnimationState = new AnimationState();
    }
}
