package com.triskeliontrove.fimbelwinterunveiled.client.renderer;

import com.triskeliontrove.fimbelwinterunveiled.FimbulwinterUnveiled;
import com.triskeliontrove.fimbelwinterunveiled.client.model.AdultWoolyModel;
import com.triskeliontrove.fimbelwinterunveiled.client.model.BabyWoolyModel;
import com.triskeliontrove.fimbelwinterunveiled.client.model.WoolyModel;
import com.triskeliontrove.fimbelwinterunveiled.entities.wooly.Wooly;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.AgeableMobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.Identifier;

public class WoolyRenderer extends AgeableMobRenderer<Wooly, WoolyRenderState, WoolyModel> {
    public static final ModelLayerLocation WOOLY = new ModelLayerLocation(FimbulwinterUnveiled.id("wooly"), "main");
    public static final ModelLayerLocation WOOLY_BABY = new ModelLayerLocation(FimbulwinterUnveiled.id("wooly_baby"), "main");

    private static final Identifier WOOLY_LOCATION = FimbulwinterUnveiled.id("textures/entity/wooly/wooly.png");
    private static final Identifier WOOLY_BABY_LOCATION = FimbulwinterUnveiled.id("textures/entity/wooly/wooly_baby.png");

    public WoolyRenderer(EntityRendererProvider.Context context) {
        super(context, new AdultWoolyModel(context.bakeLayer(WOOLY)), new BabyWoolyModel(context.bakeLayer(WOOLY_BABY)), 1.0F);
    }

    @Override
    public WoolyRenderState createRenderState() {
        return new WoolyRenderState();
    }

    @Override
    protected void finalizeRenderState(Wooly entity, WoolyRenderState state) {
        state.shouldRun = entity.isRunning();
        state.isSliding = entity.isSliding();

        super.finalizeRenderState(entity, state);
    }

    @Override
    public Identifier getTextureLocation(WoolyRenderState state) {
        return state.isBaby ? WOOLY_BABY_LOCATION : WOOLY_LOCATION;
    }

    @Override
    public void extractRenderState(Wooly entity, WoolyRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        state.idleAnimationState.copyFrom(entity.idleAnimationState);
    }
}
