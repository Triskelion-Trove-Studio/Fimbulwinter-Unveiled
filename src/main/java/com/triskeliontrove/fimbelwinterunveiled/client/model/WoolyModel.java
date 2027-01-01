package com.triskeliontrove.fimbelwinterunveiled.client.model;

import com.triskeliontrove.fimbelwinterunveiled.client.renderer.WoolyRenderState;
import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;

public abstract class WoolyModel extends EntityModel<WoolyRenderState> {
    protected final ModelPart head;

    private final KeyframeAnimation walkAnimation;
    private final KeyframeAnimation runAnimation;
    private final KeyframeAnimation idleAnimation;
    private final KeyframeAnimation slideAnimation;

    public WoolyModel(ModelPart root) {
        super(root);
        ModelPart body = root.getChild("root").getChild("core");
        this.head = body.getChild("head");
        this.walkAnimation = WoolyAnimations.WALK.bake(root);
        this.runAnimation = WoolyAnimations.RUN.bake(root);
        this.idleAnimation = WoolyAnimations.IDLE.bake(root);
        this.slideAnimation = WoolyAnimations.SLIDE.bake(root);
    }

    public void setupAnim(WoolyRenderState state) {
        super.setupAnim(state);
        if(!state.shouldRun)
            this.applyHeadRotation(state.yRot, state.xRot);

        if(state.shouldRun)
            this.runAnimation.applyWalk(state.walkAnimationPos, state.walkAnimationSpeed, state.isBaby ? 2f : 3F, 2.5F);
        else if(state.isSliding)
            this.slideAnimation.applyWalk(state.walkAnimationPos, state.walkAnimationSpeed, state.isBaby ? 2f : 3F, 2.5F);
        else
            this.walkAnimation.applyWalk(state.walkAnimationPos, state.walkAnimationSpeed, state.isBaby ? 2f : 3F, 2.5F);

        this.idleAnimation.apply(state.idleAnimationState, state.ageInTicks);
        this.slideAnimation.apply(state.slideAnimationState, state.ageInTicks);
    }

    private void applyHeadRotation( float yRot, float xRot) {
        this.head.xRot = xRot * ((float)Math.PI / 180F);
        this.head.yRot = yRot * ((float)Math.PI / 180F);
    }
}
