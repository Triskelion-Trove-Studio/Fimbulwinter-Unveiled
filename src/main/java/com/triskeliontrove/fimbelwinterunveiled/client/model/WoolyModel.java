package com.triskeliontrove.fimbelwinterunveiled.client.model;

import com.triskeliontrove.fimbelwinterunveiled.client.renderer.WoolyRenderState;
import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;

public abstract class WoolyModel extends EntityModel<WoolyRenderState> {
    protected final ModelPart head;

    private final KeyframeAnimation walkAnimation;
    private final KeyframeAnimation idleAnimation;
    private final KeyframeAnimation loafAnimation;

    public WoolyModel(ModelPart root) {
        super(root);
        ModelPart body = root.getChild("root").getChild("body");
        this.head = body.getChild("head");
        this.walkAnimation = WoolyAnimations.WALK.bake(root);
        this.idleAnimation = WoolyAnimations.IDLE.bake(root);
        this.loafAnimation = WoolyAnimations.LOAF.bake(root);
    }

    public void setupAnim(WoolyRenderState state) {
        super.setupAnim(state);
        this.applyHeadRotation(state.yRot, state.xRot);


        this.walkAnimation.applyWalk(state.walkAnimationPos, state.walkAnimationSpeed, state.isBaby ? 7.0f : 10.0F, 1.0F);
        this.idleAnimation.apply(state.idleAnimationState, state.ageInTicks);
        this.loafAnimation.apply(state.loafAnimationState, state.ageInTicks);
    }

    private void applyHeadRotation( float yRot, float xRot) {
        this.head.xRot = xRot * ((float)Math.PI / 180F);
        this.head.yRot = yRot * ((float)Math.PI / 180F);
    }
}
