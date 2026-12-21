package com.triskeliontrove.fimbelwinterunveiled.datagen.providers.server;

import com.triskeliontrove.fimbelwinterunveiled.blocks.BlocksFU;
import com.triskeliontrove.fimbelwinterunveiled.items.ItemsFU;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.ItemTags;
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

        tag(ItemTags.SPEARS)
                .add(ItemsFU.getRK(ItemsFU.FROST_SPEAR.get()));
    }
}