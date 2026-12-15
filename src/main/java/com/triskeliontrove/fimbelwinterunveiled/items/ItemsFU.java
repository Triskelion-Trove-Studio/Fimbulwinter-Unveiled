package com.triskeliontrove.fimbelwinterunveiled.items;

import com.triskeliontrove.fimbelwinterunveiled.FimbulwinterUnveiled;
import com.triskeliontrove.fimbelwinterunveiled.entities.EntitiesFU;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ItemsFU {

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(FimbulwinterUnveiled.MOD_ID);

    public static final DeferredItem<SpawnEggItem> FROST_GIANT_SPAWN_EGG = ITEMS.registerItem("frost_giant_spawn_egg", SpawnEggItem::new,
            properties -> properties.spawns(EntitiesFU.FROST_GIANT.get()));

    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }

    public static ResourceKey<Item> getRK(Item item) {
        return BuiltInRegistries.ITEM.getResourceKey(item).get();
    }
}
