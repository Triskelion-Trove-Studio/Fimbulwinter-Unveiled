package com.triskeliontrove.fimbelwinterunveiled.client.renderer;

import com.triskeliontrove.fimbelwinterunveiled.FimbulwinterUnveiled;
import com.triskeliontrove.fimbelwinterunveiled.client.model.WoolyModel;
import com.triskeliontrove.fimbelwinterunveiled.entities.wooly.Wooly;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.resources.Identifier;

public class WoolyRenderer extends MobRenderer<Wooly, LivingEntityRenderState, WoolyModel> {
    public static final ModelLayerLocation WOOLY = new ModelLayerLocation(FimbulwinterUnveiled.id("wooly"), "main");
    private static final Identifier TEXTURE = FimbulwinterUnveiled.id("textures/entity/wooly/wooly.png");

    public WoolyRenderer(EntityRendererProvider.Context context) {
        super(context, new WoolyModel(context.bakeLayer(WOOLY)), 1.0f);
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
