package com.triskeliontrove.fimbelwinterunveiled.datagen.providers.server;

import com.triskeliontrove.fimbelwinterunveiled.blocks.BlocksFU;
import net.minecraft.core.Holder;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.world.flag.FeatureFlagSet;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

import java.util.Set;

public class BlockLootTableProviderFU extends BlockLootSubProvider {

    public BlockLootTableProviderFU(Context context) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), context);
    }

    @Override
    protected void generate() {
        dropSelf(BlocksFU.JOTUNHEIM_PORTAL.get());

        add(BlocksFU.SNOWY_FROSTSOIL.get(), block -> this.createSingleItemTableWithSilkTouch(block, BlocksFU.FROSTSOIL.get()));
        dropSelf(BlocksFU.FROSTSOIL.get());

        dropSelf(BlocksFU.JOTUNROCK.get());
        add(BlocksFU.JOTUNROCK_SLAB.get(), createSlabItemTable(BlocksFU.JOTUNROCK_SLAB.get()));
        dropSelf(BlocksFU.JOTUNROCK_STAIRS.get());
        dropSelf(BlocksFU.JOTUNROCK_WALL.get());

        dropSelf(BlocksFU.POLISHED_JOTUNROCK.get());
        add(BlocksFU.POLISHED_JOTUNROCK_SLAB.get(), createSlabItemTable(BlocksFU.POLISHED_JOTUNROCK_SLAB.get()));
        dropSelf(BlocksFU.POLISHED_JOTUNROCK_STAIRS.get());
        dropSelf(BlocksFU.POLISHED_JOTUNROCK_WALL.get());

        dropSelf(BlocksFU.JOTUNROCK_BRICKS.get());
        add(BlocksFU.JOTUNROCK_BRICK_SLAB.get(), createSlabItemTable(BlocksFU.JOTUNROCK_BRICK_SLAB.get()));
        dropSelf(BlocksFU.JOTUNROCK_BRICK_STAIRS.get());
        dropSelf(BlocksFU.JOTUNROCK_BRICK_WALL.get());

        dropSelf(BlocksFU.SNOWY_JOTUNROCK_BRICKS.get());
        add(BlocksFU.SNOWY_JOTUNROCK_BRICK_SLAB.get(), createSlabItemTable(BlocksFU.SNOWY_JOTUNROCK_BRICK_SLAB.get()));
        dropSelf(BlocksFU.SNOWY_JOTUNROCK_BRICK_STAIRS.get());
        dropSelf(BlocksFU.SNOWY_JOTUNROCK_BRICK_WALL.get());

        dropSelf(BlocksFU.CHISELED_JOTUNROCK.get());

        add(BlocksFU.SNOWCAPPED_SHRUB.get(), createGrassDrops(BlocksFU.SNOWCAPPED_SHRUB.get()));

        add(BlocksFU.JOTUNROCK_COPPER_ORE.get(), createCopperOreDrops(BlocksFU.JOTUNROCK_COPPER_ORE.get()));
        add(BlocksFU.JOTUNROCK_IRON_ORE.get(), createOreDrop(BlocksFU.JOTUNROCK_COPPER_ORE.get(), Items.RAW_IRON));
        add(BlocksFU.JOTUNROCK_LAPIS_ORE.get(), createLapisOreDrops(BlocksFU.JOTUNROCK_LAPIS_ORE.get()));

        dropSelf(BlocksFU.JOTUNITE_BLOCK.get());
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return BlocksFU.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
    }
}
