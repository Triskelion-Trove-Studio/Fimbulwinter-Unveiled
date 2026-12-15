package com.triskeliontrove.fimbelwinterunveiled.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.triskeliontrove.fimbelwinterunveiled.FimbulwinterUnveiled;
import com.triskeliontrove.fimbelwinterunveiled.client.model.FrostGiantModel;
import com.triskeliontrove.fimbelwinterunveiled.entities.frostgiant.FrostGiantEntity;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;

public class FrostGiantRenderer extends MobRenderer<FrostGiantEntity, LivingEntityRenderState, FrostGiantModel> {
    public static final ModelLayerLocation FROST_GIANT = new ModelLayerLocation(FimbulwinterUnveiled.id("frost_giant"), "main");
    private static final Identifier TEXTURE = FimbulwinterUnveiled.id("textures/entity/frost_giant/frost_giant.png");

    public FrostGiantRenderer(EntityRendererProvider.Context context) {
        super(context, new FrostGiantModel(context.bakeLayer(FROST_GIANT)), 1.0f);
    }

    @Override
    public LivingEntityRenderState createRenderState() {
        return new LivingEntityRenderState();
    }

    @Override
    public Identifier getTextureLocation(LivingEntityRenderState livingEntityRenderState) {
        return TEXTURE;
    }
}
