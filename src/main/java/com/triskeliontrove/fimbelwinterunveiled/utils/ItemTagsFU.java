package com.triskeliontrove.fimbelwinterunveiled.utils;

import com.triskeliontrove.fimbelwinterunveiled.FimbulwinterUnveiled;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class ItemTagsFU {
    public static final TagKey<Item> REPAIRS_JOTUNITE_ARMOR = TagKey.create(Registries.ITEM, FimbulwinterUnveiled.id("repairs_jotunite_armor"));
    public static final TagKey<Item> JOTUNITE_TOOL_MATERIALS = TagKey.create(Registries.ITEM, FimbulwinterUnveiled.id("jotunite_tool_materials"));
    public static final TagKey<Item> FROST_TOOL_MATERIALS = TagKey.create(Registries.ITEM, FimbulwinterUnveiled.id("frost_tool_materials"));

}
