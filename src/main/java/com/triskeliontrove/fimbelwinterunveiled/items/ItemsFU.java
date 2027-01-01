package com.triskeliontrove.fimbelwinterunveiled.items;

import com.triskeliontrove.fimbelwinterunveiled.FimbulwinterUnveiled;
import com.triskeliontrove.fimbelwinterunveiled.entities.EntitiesFU;
import com.triskeliontrove.fimbelwinterunveiled.items.custom.FrostWeapon;
import com.triskeliontrove.fimbelwinterunveiled.items.custom.JotuniteSmithingTemplate;
import com.triskeliontrove.fimbelwinterunveiled.utils.TrimMaterialsFU;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ItemsFU {

    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(FimbulwinterUnveiled.MOD_ID);

    public static final DeferredItem<Item> FROST_GIANT_HEART = ITEMS.registerItem("frost_giant_heart", Item::new,
            properties -> properties);

    public static final DeferredItem<Item> FROZEN_WOOLY = ITEMS.registerItem("frozen_wooly", Item::new,
            properties -> properties);

    public static final DeferredItem<Item> COOKED_WOOLY = ITEMS.registerItem("cooked_wooly", Item::new,
            properties -> properties.food(new FoodProperties.Builder().nutrition(3).saturationModifier(0.7F).build()));

    public static final DeferredItem<Item> JOTUNITE_SCRAP = ITEMS.registerItem("jotunite_scrap", Item::new,
            properties -> properties);

    public static final DeferredItem<Item> JOTUNITE_INGOT = ITEMS.registerItem("jotunite_ingot", Item::new,
            properties -> properties.trimMaterial(TrimMaterialsFU.JOTUNITE));

    public static final DeferredItem<JotuniteSmithingTemplate> JOTUNITE_UPGRADE_SMITHING_TEMPLATE = ITEMS.registerItem("jotunite_upgrade_smithing_template", JotuniteSmithingTemplate::new,
            properties -> properties);

    public static final DeferredItem<Item> JOTUNITE_SWORD = ITEMS.registerItem("jotunite_sword", Item::new,
            properties -> properties.sword(MaterialsFU.JOTUNITE_TOOL_MATERIAL, 3.0F, -2.4F));
    public static final DeferredItem<Item> JOTUNITE_SPEAR = ITEMS.registerItem("jotunite_spear", Item::new,
            properties -> properties.spear(MaterialsFU.JOTUNITE_TOOL_MATERIAL, 1.15F, 1.2F, 0.4F, 2.5F, 9.0F, 5.5F, 5.1F, 8.75F, 4.6F));
    public static final DeferredItem<Item> JOTUNITE_PICKAXE = ITEMS.registerItem("jotunite_pickaxe", Item::new,
            properties -> properties.pickaxe(MaterialsFU.JOTUNITE_TOOL_MATERIAL, 1.0F, -2.8F));
    public static final DeferredItem<Item> JOTUNITE_AXE = ITEMS.registerItem("jotunite_axe", Item::new,
            properties -> properties.axe(MaterialsFU.JOTUNITE_TOOL_MATERIAL, 5.0F, -3.0F));
    public static final DeferredItem<Item> JOTUNITE_SHOVEL = ITEMS.registerItem("jotunite_shovel", Item::new,
            properties -> properties.shovel(MaterialsFU.JOTUNITE_TOOL_MATERIAL, 1.5F, -3.0F));
    public static final DeferredItem<Item> JOTUNITE_HOE = ITEMS.registerItem("jotunite_hoe", Item::new,
            properties -> properties.hoe(MaterialsFU.JOTUNITE_TOOL_MATERIAL, -4.0F, 0.0F));

    public static final DeferredItem<Item> JOTUNITE_HELMET = ITEMS.registerItem("jotunite_helmet", Item::new,
            properties -> properties.humanoidArmor(MaterialsFU.JOTUNITE_ARMOR_MATERIAL, ArmorType.HELMET));
    public static final DeferredItem<Item> JOTUNITE_CHESTPLATE = ITEMS.registerItem("jotunite_chestplate", Item::new,
            properties -> properties.humanoidArmor(MaterialsFU.JOTUNITE_ARMOR_MATERIAL, ArmorType.CHESTPLATE));
    public static final DeferredItem<Item> JOTUNITE_LEGGINGS = ITEMS.registerItem("jotunite_leggings", Item::new,
            properties -> properties.humanoidArmor(MaterialsFU.JOTUNITE_ARMOR_MATERIAL, ArmorType.LEGGINGS));
    public static final DeferredItem<Item> JOTUNITE_BOOTS = ITEMS.registerItem("jotunite_boots", Item::new,
            properties -> properties.humanoidArmor(MaterialsFU.JOTUNITE_ARMOR_MATERIAL, ArmorType.BOOTS));

    public static final DeferredItem<Item> FROST_SWORD = ITEMS.registerItem("frost_sword", FrostWeapon::new,
            properties -> properties.sword(MaterialsFU.JOTUNITE_TOOL_MATERIAL, 1.0F, -2.4F));
    public static final DeferredItem<Item> FROST_SPEAR = ITEMS.registerItem("frost_spear", FrostWeapon::new,
            properties -> properties.spear(MaterialsFU.JOTUNITE_TOOL_MATERIAL, 0.95F, 0.95F, 0.6F, 2.5F, 11.0F, 6.75F, 5.1F, 11.25F, 4.6F));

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
