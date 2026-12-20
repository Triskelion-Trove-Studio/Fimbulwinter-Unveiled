package com.triskeliontrove.fimbelwinterunveiled.datagen;


import com.triskeliontrove.fimbelwinterunveiled.FimbulwinterUnveiled;
import com.triskeliontrove.fimbelwinterunveiled.content.FrostGiantVariants;
import com.triskeliontrove.fimbelwinterunveiled.datagen.providers.client.LanguageProviderFU;
import com.triskeliontrove.fimbelwinterunveiled.datagen.providers.client.ModelProviderFU;
import com.triskeliontrove.fimbelwinterunveiled.datagen.providers.server.BlockLootTableProviderFU;
import com.triskeliontrove.fimbelwinterunveiled.datagen.providers.server.BlockTagProviderFU;
import com.triskeliontrove.fimbelwinterunveiled.datagen.providers.server.ItemTagProviderFU;
import com.triskeliontrove.fimbelwinterunveiled.datagen.providers.server.RecipeProviderFU;
import com.triskeliontrove.fimbelwinterunveiled.registries.DynamicRegistriesFU;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

import java.util.List;
import java.util.Set;

@EventBusSubscriber(modid = FimbulwinterUnveiled.MOD_ID)
public class FimbulwinterUnveiledDataGenerators {

    @SubscribeEvent
    public static void gatherClientData(GatherDataEvent.Client event){
        event.addProvider(ModelProviderFU::new);
        event.addProvider(LanguageProviderFU::new);

        event.addProvider(BlockTagProviderFU::new);
        event.addProvider(ItemTagProviderFU::new);
    }

    @SubscribeEvent
    public static void gatherServerData(GatherDataRegistryEntriesEvent event){
        event.gatherFor(FimbulwinterUnveiled.MOD_ID)
                .add(DynamicRegistriesFU.FROST_GIANT_VARIANT, registry -> FrostGiantVariants.frostGiantVariantMap.forEach(registry::register));
    }

    @SubscribeEvent
    public static void gatherRegistryData(GatherDataRegistryEntriesEvent event){
        event.gatherFor(FimbulwinterUnveiled.MOD_ID, Identifier.DEFAULT_NAMESPACE)
                .add(Registries.LOOT_TABLE, new LootTableProvider(Set.of(), List.of(
                        new LootTableProvider.SubProviderEntry(BlockLootTableProviderFU::new, LootContextParamSets.BLOCK)
                )))
                .add(RecipeProviderFU.create());
    }
}
