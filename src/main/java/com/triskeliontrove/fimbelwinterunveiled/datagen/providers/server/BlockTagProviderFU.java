package com.triskeliontrove.fimbelwinterunveiled.datagen.providers.server;

import com.triskeliontrove.fimbelwinterunveiled.FimbulwinterUnveiled;
import com.triskeliontrove.fimbelwinterunveiled.blocks.BlocksFU;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.neoforged.neoforge.common.data.BlockTagsProvider;

import java.util.concurrent.CompletableFuture;

public class BlockTagProviderFU extends BlockTagsProvider {

    public BlockTagProviderFU(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(BlockTags.MINEABLE_WITH_SHOVEL)
                .add(BlocksFU.getRK(BlocksFU.SNOWY_FROSTSOIL.get()))
                .add(BlocksFU.getRK(BlocksFU.FROSTSOIL.get()));

        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(BlocksFU.getRK(BlocksFU.JOTUNHEIM_PORTAL.get()))

                .add(BlocksFU.getRK(BlocksFU.JOTUNROCK.get()))
                .add(BlocksFU.getRK(BlocksFU.JOTUNROCK_SLAB.get()))
                .add(BlocksFU.getRK(BlocksFU.JOTUNROCK_STAIRS.get()))
                .add(BlocksFU.getRK(BlocksFU.JOTUNROCK_WALL.get()))

                .add(BlocksFU.getRK(BlocksFU.POLISHED_JOTUNROCK.get()))
                .add(BlocksFU.getRK(BlocksFU.POLISHED_JOTUNROCK_SLAB.get()))
                .add(BlocksFU.getRK(BlocksFU.POLISHED_JOTUNROCK_STAIRS.get()))
                .add(BlocksFU.getRK(BlocksFU.POLISHED_JOTUNROCK_WALL.get()))

                .add(BlocksFU.getRK(BlocksFU.JOTUNROCK_BRICKS.get()))
                .add(BlocksFU.getRK(BlocksFU.JOTUNROCK_BRICK_SLAB.get()))
                .add(BlocksFU.getRK(BlocksFU.JOTUNROCK_BRICK_STAIRS.get()))
                .add(BlocksFU.getRK(BlocksFU.JOTUNROCK_BRICK_WALL.get()))

                .add(BlocksFU.getRK(BlocksFU.SNOWY_JOTUNROCK_BRICKS.get()))
                .add(BlocksFU.getRK(BlocksFU.SNOWY_JOTUNROCK_BRICK_SLAB.get()))
                .add(BlocksFU.getRK(BlocksFU.SNOWY_JOTUNROCK_BRICK_STAIRS.get()))
                .add(BlocksFU.getRK(BlocksFU.SNOWY_JOTUNROCK_BRICK_WALL.get()))

                .add(BlocksFU.getRK(BlocksFU.JOTUNROCK_COPPER_ORE.get()))
                .add(BlocksFU.getRK(BlocksFU.JOTUNROCK_IRON_ORE.get()))
                .add(BlocksFU.getRK(BlocksFU.JOTUNROCK_LAPIS_ORE.get()))
                .add(BlocksFU.getRK(BlocksFU.JOTUNITE_BLOCK.get()));

        tag(BlockTags.NEEDS_IRON_TOOL)
                .add(BlocksFU.getRK(BlocksFU.JOTUNITE_BLOCK.get()));

        tag(BlockTags.COPPER_ORES)
                .add(BlocksFU.getRK(BlocksFU.JOTUNROCK_COPPER_ORE.get()));

        tag(BlockTags.IRON_ORES)
                .add(BlocksFU.getRK(BlocksFU.JOTUNROCK_IRON_ORE.get()));

        tag(BlockTags.SNOW)
                .add(BlocksFU.getRK(BlocksFU.SNOWY_FROSTSOIL.get()));

        tag(BlockTags.ICE_CREVASSE_REPLACEABLES)
                .add(BlocksFU.getRK(BlocksFU.FROSTSOIL.get()))
                .add(BlocksFU.getRK(BlocksFU.SNOWY_FROSTSOIL.get()))
                .add(BlocksFU.getRK(BlocksFU.JOTUNROCK.get()));

        tag(TagKey.create(Registries.BLOCK, FimbulwinterUnveiled.id("jotunrock_ore_replaceables")))
                .add(BlocksFU.getRK(BlocksFU.JOTUNROCK.get()));

        tag(BlockTags.ICE_CAVE_ORE_REPLACEABLES)
                .add(BlocksFU.getRK(BlocksFU.JOTUNROCK.get()));

        tag(BlockTags.LARGE_ICICLE_REPLACEABLE)
                .add(BlocksFU.getRK(BlocksFU.JOTUNROCK.get()));

        tag(BlockTags.SUPPORTS_VEGETATION)
                .add(BlocksFU.getRK(BlocksFU.FROSTSOIL.get()))
                .add(BlocksFU.getRK(BlocksFU.SNOWY_FROSTSOIL.get()));

        tag(BlockTags.BLOCKS_MOTION_IN_HEIGHTMAP_NO_LEAVES)
                .add(BlocksFU.getRK(BlocksFU.SNOWY_FROSTSOIL.get()))
                .add(BlocksFU.getRK(BlocksFU.FROSTSOIL.get()))

                .add(BlocksFU.getRK(BlocksFU.JOTUNROCK.get()))
                .add(BlocksFU.getRK(BlocksFU.JOTUNROCK_SLAB.get()))
                .add(BlocksFU.getRK(BlocksFU.JOTUNROCK_STAIRS.get()))
                .add(BlocksFU.getRK(BlocksFU.JOTUNROCK_WALL.get()))

                .add(BlocksFU.getRK(BlocksFU.POLISHED_JOTUNROCK.get()))
                .add(BlocksFU.getRK(BlocksFU.POLISHED_JOTUNROCK_SLAB.get()))
                .add(BlocksFU.getRK(BlocksFU.POLISHED_JOTUNROCK_STAIRS.get()))
                .add(BlocksFU.getRK(BlocksFU.POLISHED_JOTUNROCK_WALL.get()))

                .add(BlocksFU.getRK(BlocksFU.JOTUNROCK_BRICKS.get()))
                .add(BlocksFU.getRK(BlocksFU.JOTUNROCK_BRICK_SLAB.get()))
                .add(BlocksFU.getRK(BlocksFU.JOTUNROCK_BRICK_STAIRS.get()))
                .add(BlocksFU.getRK(BlocksFU.JOTUNROCK_BRICK_WALL.get()))

                .add(BlocksFU.getRK(BlocksFU.SNOWY_JOTUNROCK_BRICKS.get()))
                .add(BlocksFU.getRK(BlocksFU.SNOWY_JOTUNROCK_BRICK_SLAB.get()))
                .add(BlocksFU.getRK(BlocksFU.SNOWY_JOTUNROCK_BRICK_STAIRS.get()))
                .add(BlocksFU.getRK(BlocksFU.SNOWY_JOTUNROCK_BRICK_WALL.get()));

        tag(BlockTags.BLOCKS_MOTION)
                .add(BlocksFU.getRK(BlocksFU.SNOWY_FROSTSOIL.get()))
                .add(BlocksFU.getRK(BlocksFU.FROSTSOIL.get()))

                .add(BlocksFU.getRK(BlocksFU.JOTUNROCK.get()))
                .add(BlocksFU.getRK(BlocksFU.JOTUNROCK_SLAB.get()))
                .add(BlocksFU.getRK(BlocksFU.JOTUNROCK_STAIRS.get()))
                .add(BlocksFU.getRK(BlocksFU.JOTUNROCK_WALL.get()))

                .add(BlocksFU.getRK(BlocksFU.POLISHED_JOTUNROCK.get()))
                .add(BlocksFU.getRK(BlocksFU.POLISHED_JOTUNROCK_SLAB.get()))
                .add(BlocksFU.getRK(BlocksFU.POLISHED_JOTUNROCK_STAIRS.get()))
                .add(BlocksFU.getRK(BlocksFU.POLISHED_JOTUNROCK_WALL.get()))

                .add(BlocksFU.getRK(BlocksFU.JOTUNROCK_BRICKS.get()))
                .add(BlocksFU.getRK(BlocksFU.JOTUNROCK_BRICK_SLAB.get()))
                .add(BlocksFU.getRK(BlocksFU.JOTUNROCK_BRICK_STAIRS.get()))
                .add(BlocksFU.getRK(BlocksFU.JOTUNROCK_BRICK_WALL.get()))

                .add(BlocksFU.getRK(BlocksFU.SNOWY_JOTUNROCK_BRICKS.get()))
                .add(BlocksFU.getRK(BlocksFU.SNOWY_JOTUNROCK_BRICK_SLAB.get()))
                .add(BlocksFU.getRK(BlocksFU.SNOWY_JOTUNROCK_BRICK_STAIRS.get()))
                .add(BlocksFU.getRK(BlocksFU.SNOWY_JOTUNROCK_BRICK_WALL.get()));

        tag(BlockTags.BLOCKS_MOTION_IN_HEIGHTMAP)
                .add(BlocksFU.getRK(BlocksFU.SNOWY_FROSTSOIL.get()))
                .add(BlocksFU.getRK(BlocksFU.FROSTSOIL.get()))

                .add(BlocksFU.getRK(BlocksFU.JOTUNROCK.get()))
                .add(BlocksFU.getRK(BlocksFU.JOTUNROCK_SLAB.get()))
                .add(BlocksFU.getRK(BlocksFU.JOTUNROCK_STAIRS.get()))
                .add(BlocksFU.getRK(BlocksFU.JOTUNROCK_WALL.get()))

                .add(BlocksFU.getRK(BlocksFU.POLISHED_JOTUNROCK.get()))
                .add(BlocksFU.getRK(BlocksFU.POLISHED_JOTUNROCK_SLAB.get()))
                .add(BlocksFU.getRK(BlocksFU.POLISHED_JOTUNROCK_STAIRS.get()))
                .add(BlocksFU.getRK(BlocksFU.POLISHED_JOTUNROCK_WALL.get()))

                .add(BlocksFU.getRK(BlocksFU.JOTUNROCK_BRICKS.get()))
                .add(BlocksFU.getRK(BlocksFU.JOTUNROCK_BRICK_SLAB.get()))
                .add(BlocksFU.getRK(BlocksFU.JOTUNROCK_BRICK_STAIRS.get()))
                .add(BlocksFU.getRK(BlocksFU.JOTUNROCK_BRICK_WALL.get()))

                .add(BlocksFU.getRK(BlocksFU.SNOWY_JOTUNROCK_BRICKS.get()))
                .add(BlocksFU.getRK(BlocksFU.SNOWY_JOTUNROCK_BRICK_SLAB.get()))
                .add(BlocksFU.getRK(BlocksFU.SNOWY_JOTUNROCK_BRICK_STAIRS.get()))
                .add(BlocksFU.getRK(BlocksFU.SNOWY_JOTUNROCK_BRICK_WALL.get()));

        tag(BlockTags.WALLS)
                .add(BlocksFU.getRK(BlocksFU.JOTUNROCK_WALL.get()))
                .add(BlocksFU.getRK(BlocksFU.POLISHED_JOTUNROCK_WALL.get()))
                .add(BlocksFU.getRK(BlocksFU.JOTUNROCK_BRICK_WALL.get()))
                .add(BlocksFU.getRK(BlocksFU.SNOWY_JOTUNROCK_BRICK_WALL.get()));
    }
}
