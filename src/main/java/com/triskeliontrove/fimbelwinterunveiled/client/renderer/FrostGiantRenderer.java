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

public class FrostGiantRenderer extends MobRenderer<FrostGiantEntity, FrostGiantRenderState, FrostGiantModel> {
    public static final ModelLayerLocation FROST_GIANT = new ModelLayerLocation(FimbulwinterUnveiled.id("frost_giant"), "main");

    public FrostGiantRenderer(EntityRendererProvider.Context context) {
        super(context, new FrostGiantModel(context.bakeLayer(FROST_GIANT)), 1.0f);
    }

    @Override
    public FrostGiantRenderState createRenderState() {
        return new FrostGiantRenderState();
    }

    @Override
    public Identifier getTextureLocation(FrostGiantRenderState livingEntityRenderState) {
        return livingEntityRenderState.variant.assetId.withSuffix(".png");
    }

    @Override
    public void extractRenderState(FrostGiantEntity entity, FrostGiantRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        state.idleAnimationState.copyFrom(entity.idleAnimationState);
        state.attackAnimationState.copyFrom(entity.attackAnimationState);

        state.variant = entity.getVariant().value();
    }
}
