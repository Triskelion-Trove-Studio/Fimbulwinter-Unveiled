package com.triskeliontrove.fimbelwinterunveiled.client.model;

import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;

public class BabyWoolyModel extends WoolyModel {
    public BabyWoolyModel(ModelPart root) {
        super(root);
    }

    public static LayerDefinition createBodyLayer() {
        return LayerDefinition.create(createBodyMesh(), 80, 96);
    }

    protected static MeshDefinition createBodyMesh() {
        MeshDefinition meshdefinition = new MeshDefinition();
        PartDefinition partdefinition = meshdefinition.getRoot();

        PartDefinition root = partdefinition.addOrReplaceChild("root", CubeListBuilder.create(), PartPose.offset(0.0F, 9.0F, 0.0F));

        PartDefinition body = root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(9, 3).addBox(-6.7F, -3.0F, -10.0F, 13.0F, 13.0F, 17.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 0.0F, 0.0F));

        PartDefinition tail = body.addOrReplaceChild("tail", CubeListBuilder.create().texOffs(4, 66).addBox(-3.0F, -2.0F, -1.0F, 6.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 5.0F, 7.0F));

        PartDefinition head = body.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 0).addBox(-3.0F, 2.0F, -9.0F, 6.0F, 3.0F, 2.0F, new CubeDeformation(0.0F))
                .texOffs(0, 45).addBox(-4.0F, -4.0F, -7.0F, 8.0F, 9.0F, 9.0F, new CubeDeformation(0.0F))
                .texOffs(54, 63).mirror().addBox(-9.0F, -2.0F, -3.0F, 5.0F, 5.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(55, 43).mirror().addBox(-9.0F, -6.0F, -3.0F, 3.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)).mirror(false)
                .texOffs(48, 59).addBox(4.0F, -2.0F, -3.0F, 5.0F, 5.0F, 4.0F, new CubeDeformation(0.0F))
                .texOffs(54, 43).addBox(6.0F, -6.0F, -3.0F, 3.0F, 4.0F, 4.0F, new CubeDeformation(0.0F)), PartPose.offset(0.0F, 6.0F, -10.0F));

        PartDefinition leg_front_left = root.addOrReplaceChild("leg_front_left", CubeListBuilder.create().texOffs(35, 77).addBox(-3.5F, 1.0F, -3.0F, 5.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(4.5F, 8.0F, -6.0F));

        PartDefinition leg_front_right = root.addOrReplaceChild("leg_front_right", CubeListBuilder.create().texOffs(35, 77).mirror().addBox(-2.5F, 1.0F, -3.0F, 5.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(-3.5F, 8.0F, -6.0F));

        PartDefinition leg_back_right = root.addOrReplaceChild("leg_back_right", CubeListBuilder.create().texOffs(35, 77).mirror().addBox(-2.5F, 1.0F, -3.0F, 5.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)).mirror(false), PartPose.offset(-3.5F, 8.0F, 3.0F));

        PartDefinition leg_back_left = root.addOrReplaceChild("leg_back_left", CubeListBuilder.create().texOffs(35, 77).addBox(-3.5F, 1.0F, -3.0F, 5.0F, 6.0F, 6.0F, new CubeDeformation(0.0F)), PartPose.offset(4.5F, 8.0F, 3.0F));
        return meshdefinition;
    }
}
