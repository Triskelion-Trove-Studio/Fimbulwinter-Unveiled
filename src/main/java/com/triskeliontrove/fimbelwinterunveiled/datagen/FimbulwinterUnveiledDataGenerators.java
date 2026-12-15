package com.triskeliontrove.fimbelwinterunveiled.datagen;


import com.triskeliontrove.fimbelwinterunveiled.FimbulwinterUnveiled;
import com.triskeliontrove.fimbelwinterunveiled.datagen.providers.client.LanguageProviderFU;
import com.triskeliontrove.fimbelwinterunveiled.datagen.providers.client.ModelProviderFU;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@EventBusSubscriber(modid = FimbulwinterUnveiled.MOD_ID)
public class FimbulwinterUnveiledDataGenerators {

    @SubscribeEvent
    public static void gatherClientData(GatherDataEvent.Client event){
        event.addProvider(ModelProviderFU::new);
        event.addProvider(LanguageProviderFU::new);
    }
}
