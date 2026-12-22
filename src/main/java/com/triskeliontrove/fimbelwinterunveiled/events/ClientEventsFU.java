package com.triskeliontrove.fimbelwinterunveiled.events;

import com.triskeliontrove.fimbelwinterunveiled.FimbulwinterUnveiled;
import com.triskeliontrove.fimbelwinterunveiled.client.model.BabyWoolyModel;
import com.triskeliontrove.fimbelwinterunveiled.client.model.FrostGiantModel;
import com.triskeliontrove.fimbelwinterunveiled.client.model.AdultWoolyModel;
import com.triskeliontrove.fimbelwinterunveiled.client.renderer.FrostGiantRenderer;
import com.triskeliontrove.fimbelwinterunveiled.client.renderer.WoolyRenderer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid = FimbulwinterUnveiled.MOD_ID)
public class ClientEventsFU {

    @SubscribeEvent
    public static void registerModelLayers(EntityRenderersEvent.RegisterLayerDefinitions event){
        event.registerLayerDefinition(FrostGiantRenderer.FROST_GIANT, FrostGiantModel::createBodyLayer);
        event.registerLayerDefinition(WoolyRenderer.WOOLY, AdultWoolyModel::createBodyLayer);
        event.registerLayerDefinition(WoolyRenderer.WOOLY_BABY, BabyWoolyModel::createBodyLayer);
    }
}
