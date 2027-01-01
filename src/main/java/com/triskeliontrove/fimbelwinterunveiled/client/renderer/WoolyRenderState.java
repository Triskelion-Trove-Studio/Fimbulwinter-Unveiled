package com.triskeliontrove.fimbelwinterunveiled.client.renderer;

import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.AnimationState;

public class WoolyRenderState extends LivingEntityRenderState {
    public final AnimationState idleAnimationState;
    public final AnimationState slideAnimationState;

    public boolean shouldRun;
    public boolean isSliding;

    public WoolyRenderState() {
        this.idleAnimationState = new AnimationState();
        this.slideAnimationState = new AnimationState();

        this.shouldRun = false;
        this.isSliding = false;
    }
}
