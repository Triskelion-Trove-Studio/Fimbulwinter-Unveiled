package com.triskeliontrove.fimbelwinterunveiled.items;

import com.triskeliontrove.fimbelwinterunveiled.FimbulwinterUnveiled;
import com.triskeliontrove.fimbelwinterunveiled.entities.EntitiesFU;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ItemsFU {

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(FimbulwinterUnveiled.MOD_ID);

    public static final DeferredItem<Item> FROST_SPEAR = ITEMS.registerItem("frost_spear", Item::new,
            properties -> properties.spear(ToolMaterial.IRON, 0.95F, 0.95F, 0.6F, 2.5F, 11.0F, 6.75F, 5.1F, 11.25F, 4.6F));

    public static final DeferredItem<SpawnEggItem> FROST_GIANT_SPAWN_EGG = ITEMS.registerItem("frost_giant_spawn_egg", SpawnEggItem::new,
            properties -> properties.spawns(EntitiesFU.FROST_GIANT.get()));

    public static final DeferredItem<SpawnEggItem> WOOLY_SPAWN_EGG = ITEMS.registerItem("wooly_spawn_egg", SpawnEggItem::new,
            properties -> properties.spawns(EntitiesFU.WOOLY.get()));

    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }

    public static ResourceKey<Item> getRK(Item item) {
        return BuiltInRegistries.ITEM.getResourceKey(item).get();
    }
}
