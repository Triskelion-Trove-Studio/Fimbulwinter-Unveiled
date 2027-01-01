package com.triskeliontrove.fimbelwinterunveiled.items;

import com.triskeliontrove.fimbelwinterunveiled.FimbulwinterUnveiled;
import com.triskeliontrove.fimbelwinterunveiled.utils.ItemTagsFU;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;

import java.util.EnumMap;
import java.util.Map;

public interface MaterialsFU {

    ResourceKey<EquipmentAsset> JOTUNITE_EQUIPMENT_ASSET_KEY = ResourceKey.create(ResourceKey.createRegistryKey(Identifier.withDefaultNamespace("equipment_asset")), FimbulwinterUnveiled.id("jotunite"));

    ArmorMaterial JOTUNITE_ARMOR_MATERIAL = new ArmorMaterial(45, makeDefense(3, 6, 8, 3, 19), 15, SoundEvents.ARMOR_EQUIP_NETHERITE, 2.5F, 0.05F, ItemTagsFU.REPAIRS_JOTUNITE_ARMOR, JOTUNITE_EQUIPMENT_ASSET_KEY);

    ToolMaterial JOTUNITE_TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_NETHERITE_TOOL, 2562, 9.0F, 4.0F, 15, ItemTagsFU.JOTUNITE_TOOL_MATERIALS);
    ToolMaterial FROST_TOOL_MATERIAL = new ToolMaterial(BlockTags.INCORRECT_FOR_IRON_TOOL, 250, 6.0F, 2.0F, 14, ItemTagsFU.FROST_TOOL_MATERIALS);

    private static Map<ArmorType, Integer> makeDefense(int boots, int legs, int chest, int helm, int body) {
        return new EnumMap<>(Map.of(ArmorType.BOOTS, boots, ArmorType.LEGGINGS, legs, ArmorType.CHESTPLATE, chest, ArmorType.HELMET, helm, ArmorType.BODY, body));
    }
}
