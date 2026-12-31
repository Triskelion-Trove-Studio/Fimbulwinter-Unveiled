package com.triskeliontrove.fimbelwinterunveiled.client.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.triskeliontrove.fimbelwinterunveiled.client.renderer.FrostGiantRenderState;
import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.client.animation.definitions.WardenAnimation;
import net.minecraft.client.model.ArmedModel;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.HeadedModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.entity.state.CopperGolemRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.animal.golem.CopperGolemState;

public class FrostGiantModel extends EntityModel<FrostGiantRenderState> implements ArmedModel<FrostGiantRenderState>, HeadedModel {

    private final ModelPart head;
    private final ModelPart rightArm;

    private final KeyframeAnimation walkAnimation;
    private final KeyframeAnimation idleAnimation;
    private final KeyframeAnimation attackAnimation;

    public FrostGiantModel(ModelPart root) {
        super(root);

        this.head = root.getChild("root").getChild("body").getChild("head");
        this.rightArm = root.getChild("root").getChild("body").getChild("right_arm");

        this.walkAnimation = FrostGiantAnimations.WALK.bake(root);
        this.idleAnimation = FrostGiantAnimations.IDLE.bake(root);
        this.attackAnimation = FrostGiantAnimations.ATTACK.bake(root);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, -6.0F, 0.0F));

        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition torso = body.addOrReplaceChild("torso", CubeListBuilder.create().texOffs(0, 30).addBox(-14.0F, -22.5F, -7.75F, 28.0F, 19.0F, 14.0F, new CubeDeformation(0.0F))
                .texOffs(0, 63).addBox(-11.0F, -3.5F, -4.75F, 22.0F, 13.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -9.5F, -0.25F));

        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-7.0F, -12.0F, -6.0F, 14.0F, 15.0F, 14.0F, new CubeDeformation(0.0F))
                .texOffs(0, 1).addBox(-2.0F, -4.0F, -9.0F, 4.0F, 5.0F, 3.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -32.0F, -8.0F));

        PartDefinition beard = head.addOrReplaceChild("beard", CubeListBuilder.create().texOffs(59, 0).addBox(-7.0F, -0.5F, 0.0F, 14.0F, 15.0F, 14.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 3.5F, -6.0F));

        PartDefinition helmet = head.addOrReplaceChild("helmet", CubeListBuilder.create().texOffs(104, 31).addBox(-7.0F, -5.1667F, -6.3333F, 14.0F, 15.0F, 14.0F, new CubeDeformation(0.4F)), PartPose.offset(0.0F, -6.8333F, 0.3333F));

        PartDefinition left_horn = helmet.addOrReplaceChild("left_horn", CubeListBuilder.create().texOffs(92, 60).addBox(7.0F, 3.0F, -3.0F, 5.0F, 11.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(112, 61).addBox(2.0F, 11.0F, -3.0F, 5.0F, 3.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(126, 65).addBox(0.0F, -3.0F, -3.0F, 12.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(7.0F, -1.1667F, -0.3333F));

        PartDefinition right_horn = helmet.addOrReplaceChild("right_horn", CubeListBuilder.create().texOffs(92, 60).mirror().addBox(-12.0F, 3.0F, -3.0F, 5.0F, 11.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(112, 61).mirror().addBox(-7.0F, 11.0F, -3.0F, 5.0F, 3.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(126, 65).mirror().addBox(-12.0F, -3.0F, -3.0F, 12.0F, 6.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(-7.0F, -1.1667F, -0.3333F));

        PartDefinition left_arm = body.addOrReplaceChild("left_arm", CubeListBuilder.create().texOffs(46, 87).mirror().addBox(0.0F, -4.0F, -6.0F, 11.0F, 30.0F, 11.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(14.0F, -28.0F, 1.0F));

        PartDefinition right_arm = body.addOrReplaceChild("right_arm", CubeListBuilder.create().texOffs(46, 87).addBox(-11.0F, -5.0F, -6.0F, 11.0F, 30.0F, 11.0F, new CubeDeformation(0.0F)), PartPose.offset(-14.0F, -27.0F, 1.0F));

        PartDefinition left_leg = root.addOrReplaceChild("left_leg", CubeListBuilder.create().texOffs(0, 87).mirror().addBox(-6.0F, 0.0F, -6.0F, 11.0F, 30.0F, 11.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(69, 76).mirror().addBox(-6.0F, 26.0F, -10.0F, 11.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(6.0F, 0.0F, 1.0F));

        PartDefinition right_leg = root.addOrReplaceChild("right_leg", CubeListBuilder.create().texOffs(0, 87).addBox(-5.0F, 0.0F, -6.0F, 11.0F, 30.0F, 11.0F, new CubeDeformation(0.0F))
                .texOffs(69, 76).addBox(-5.0F, 26.0F, -10.0F, 11.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(-6.0F, 0.0F, 1.0F));

        return LayerDefinition.create(meshdefinition, 160, 160);
    }

    @Override
    public void setupAnim(FrostGiantRenderState state) {
        super.setupAnim(state);

        this.head.xRot = state.xRot * ((float)Math.PI / 180F);
        this.head.yRot = state.yRot * ((float)Math.PI / 180F);

        this.walkAnimation.applyWalk(state.walkAnimationPos, state.walkAnimationSpeed, 2.5F, 2.5F);

        this.idleAnimation.apply(state.idleAnimationState, state.ageInTicks);

        this.attackAnimation.apply(state.attackAnimationState, state.ageInTicks);
    }

    @Override
    public ModelPart getHead() {
        return this.head;
    }

    @Override
    public void translateToHand(FrostGiantRenderState frostGiantRenderState, HumanoidArm humanoidArm, PoseStack poseStack) {
        this.root.translateAndRotate(poseStack);

        this.rightArm.translateAndRotate(poseStack);

        poseStack.rotateDegrees(Axis.YP, 0.0F);
        poseStack.scale(2.0F, 2.0F, 2.0F);
        poseStack.translate(-0.15F, -0.15F, 0.0F);
    }
}
