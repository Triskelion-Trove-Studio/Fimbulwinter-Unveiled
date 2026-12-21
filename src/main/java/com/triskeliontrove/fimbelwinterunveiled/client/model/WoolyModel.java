package com.triskeliontrove.fimbelwinterunveiled.client.model;

import com.triskeliontrove.fimbelwinterunveiled.client.renderer.WoolyRenderState;
import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public class WoolyModel extends EntityModel<WoolyRenderState> {
    private final ModelPart head;

    private final KeyframeAnimation walkAnimation;
    private final KeyframeAnimation loafAnimation;

    public WoolyModel(ModelPart root) {
        super(root);

        this.head = root.getChild("root").getChild("body").getChild("head");

        this.walkAnimation = WoolyAnimations.WALK.bake(root);
        this.loafAnimation = WoolyAnimations.LOAF.bake(root);
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 9.0F, 0.0F));


        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0).addBox(-10.0F, -11.0F, -10.0F, 20.0F, 20.0F, 20.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(0, 64).addBox(-4.0F, -4.0F, 0.0F, 8.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, -1.0F, 9.0F));

        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-3.0F, 2.0F, -9.0F, 6.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(0, 40).addBox(-6.0F, -9.0F, -7.0F, 12.0F, 14.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(46, 57).mirror().addBox(-17.0F, -7.0F, -4.0F, 11.0F, 10.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(51, 41).mirror().addBox(-17.0F, -17.0F, -4.0F, 6.0F, 10.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(46, 57).addBox(6.0F, -7.0F, -4.0F, 11.0F, 10.0F, 6.0F, new CubeDeformation(0.0F))
                .texOffs(51, 41).addBox(11.0F, -17.0F, -4.0F, 6.0F, 10.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 1.0F, -10.0F));

        PartDefinition leg_back_right = root.addOrReplaceChild("leg_back_right", CubeListBuilder.create().texOffs(31, 75).mirror().addBox(-3.5F, -1.0F, -4.0F, 7.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(-5.5F, 8.0F, 5.0F));

        PartDefinition leg_back_left = root.addOrReplaceChild("leg_back_left", CubeListBuilder.create().texOffs(31, 75).addBox(-3.5F, -1.0F, -4.0F, 7.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(5.5F, 8.0F, 5.0F));

        PartDefinition leg_front_left = root.addOrReplaceChild("leg_front_left", CubeListBuilder.create().texOffs(31, 75).addBox(-3.5F, -1.0F, -4.0F, 7.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)), PartPose.offset(5.5F, 8.0F, -5.0F));

        PartDefinition leg_front_right = root.addOrReplaceChild("leg_front_right", CubeListBuilder.create().texOffs(31, 75).mirror().addBox(-3.5F, -1.0F, -4.0F, 7.0F, 8.0F, 8.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(-5.5F, 8.0F, -5.0F));

        return LayerDefinition.create(meshdefinition, 80, 96);
    }

    @Override
    public void setupAnim(WoolyRenderState state) {
        super.setupAnim(state);

        this.head.xRot = state.xRot * ((float)Math.PI / 180F);
        this.head.yRot = state.yRot * ((float)Math.PI / 180F);

        if(state.slidingAnimationState.isStarted())
            this.loafAnimation.apply(0, 2.5F);
        else
            this.walkAnimation.applyWalk(state.walkAnimationPos, state.walkAnimationSpeed, 2.5F, 2.5F);
    }
}
