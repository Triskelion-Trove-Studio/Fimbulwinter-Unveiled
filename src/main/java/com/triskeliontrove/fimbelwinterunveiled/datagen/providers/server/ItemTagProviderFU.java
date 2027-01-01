package com.triskeliontrove.fimbelwinterunveiled.datagen.providers.server;

import com.triskeliontrove.fimbelwinterunveiled.blocks.BlocksFU;
import com.triskeliontrove.fimbelwinterunveiled.items.ItemsFU;
import com.triskeliontrove.fimbelwinterunveiled.utils.ItemTagsFU;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.data.ItemTagsProvider;

import java.util.concurrent.CompletableFuture;

public class ItemTagProviderFU extends ItemTagsProvider {

    public ItemTagProviderFU(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(ItemTags.SULFUR_CUBE_ARCHETYPE_REGULAR)
                .add(ItemsFU.getRK(BlocksFU.JOTUNROCK.get().asItem()))
                .add(ItemsFU.getRK(BlocksFU.POLISHED_JOTUNROCK.get().asItem()))
                .add(ItemsFU.getRK(BlocksFU.JOTUNROCK_BRICKS.get().asItem()))
                .add(ItemsFU.getRK(BlocksFU.SNOWY_JOTUNROCK_BRICKS.get().asItem()))
                .add(ItemsFU.getRK(BlocksFU.CHISELED_JOTUNROCK.get().asItem()));

        tag(ItemTags.SULFUR_CUBE_ARCHETYPE_FAST_SLIDING)
                .add(ItemsFU.getRK(BlocksFU.SNOWY_FROSTSOIL.get().asItem()))
                .add(ItemsFU.getRK(BlocksFU.FROSTSOIL.get().asItem()));

        tag(ItemTags.STONE_CRAFTING_MATERIALS)
                .add(ItemsFU.getRK(BlocksFU.JOTUNROCK.asItem()));

        tag(ItemTags.STONE_TOOL_MATERIALS)
                .add(ItemsFU.getRK(BlocksFU.JOTUNROCK.asItem()));

        tag(ItemTags.SWORDS)
                .add(ItemsFU.getRK(ItemsFU.FROST_SWORD.get()))
                .add(ItemsFU.getRK(ItemsFU.JOTUNITE_SWORD.get()));

        tag(ItemTags.SPEARS)
                .add(ItemsFU.getRK(ItemsFU.JOTUNITE_SPEAR.get()))
                .add(ItemsFU.getRK(ItemsFU.FROST_SPEAR.get()));

        tag(ItemTags.PICKAXES)
                .add(ItemsFU.getRK(ItemsFU.JOTUNITE_PICKAXE.get()));

        tag(ItemTags.AXES)
                .add(ItemsFU.getRK(ItemsFU.JOTUNITE_AXE.get()));

        tag(ItemTags.SHOVELS)
                .add(ItemsFU.getRK(ItemsFU.JOTUNITE_SHOVEL.get()));

        tag(ItemTags.HOES)
                .add(ItemsFU.getRK(ItemsFU.JOTUNITE_HOE.get()));

        tag(ItemTags.HEAD_ARMOR)
                .add(ItemsFU.getRK(ItemsFU.JOTUNITE_HELMET.get()));

        tag(ItemTags.CHEST_ARMOR)
                .add(ItemsFU.getRK(ItemsFU.JOTUNITE_CHESTPLATE.get()));

        tag(ItemTags.LEG_ARMOR)
                .add(ItemsFU.getRK(ItemsFU.JOTUNITE_LEGGINGS.get()));

        tag(ItemTags.FOOT_ARMOR)
                .add(ItemsFU.getRK(ItemsFU.JOTUNITE_BOOTS.get()));

        tag(ItemTags.TRIM_MATERIALS)
                .add(ItemsFU.getRK(ItemsFU.JOTUNITE_INGOT.get()));

        tag(ItemTagsFU.REPAIRS_JOTUNITE_ARMOR)
                .add(ItemsFU.getRK(ItemsFU.JOTUNITE_INGOT.get()));

        tag(ItemTagsFU.JOTUNITE_TOOL_MATERIALS)
                .add(ItemsFU.getRK(ItemsFU.JOTUNITE_INGOT.get()));

        tag(ItemTagsFU.FROST_TOOL_MATERIALS)
                .add(ItemsFU.getRK(Items.ICE_CRYSTAL));

        tag(ItemTags.FREEZE_IMMUNE_WEARABLES)
                .add(ItemsFU.getRK(ItemsFU.JOTUNITE_HELMET.get()))
                .add(ItemsFU.getRK(ItemsFU.JOTUNITE_CHESTPLATE.get()))
                .add(ItemsFU.getRK(ItemsFU.JOTUNITE_LEGGINGS.get()))
                .add(ItemsFU.getRK(ItemsFU.JOTUNITE_BOOTS.get()));
    }
}