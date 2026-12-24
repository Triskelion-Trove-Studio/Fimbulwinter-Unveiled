package com.triskeliontrove.fimbelwinterunveiled.blocks;

import com.triskeliontrove.fimbelwinterunveiled.FimbulwinterUnveiled;
import com.triskeliontrove.fimbelwinterunveiled.blocks.custom.JotunheimPortalBlock;
import com.triskeliontrove.fimbelwinterunveiled.items.ItemsFU;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Function;

public class BlocksFU {

    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(FimbulwinterUnveiled.MOD_ID);

    public static final DeferredBlock<JotunheimPortalBlock> JOTUNHEIM_PORTAL = registerBlock("jotunheim_portal", JotunheimPortalBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.CHISELED_PACKED_ICE)
                    .lightLevel((state) -> state.getValue(JotunheimPortalBlock.FILLED) ? 7 : 0));

    public static final DeferredBlock<Block> SNOWY_FROSTSOIL = registerBlock("snowy_frostsoil", Block::new,
            BlockBehaviour.Properties.of().mapColor(MapColor.SNOW).strength(0.6F).sound(BlockSoundSets.POWDER_SNOW));
    public static final DeferredBlock<Block> FROSTSOIL = registerBlock("frostsoil", Block::new,
            BlockBehaviour.Properties.of().mapColor(MapColor.DIRT).strength(0.5F).sound(BlockSoundSets.GRAVEL));

    public static final DeferredBlock<Block> JOTUNROCK = registerBlock("jotunrock", Block::new,
            BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6.0F).sound(BlockSoundSets.PACKED_ICE));
    public static final DeferredBlock<SlabBlock> JOTUNROCK_SLAB = registerBlock("jotunrock_slab", SlabBlock::new,
            BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(2.0F, 6.0F).sound(BlockSoundSets.PACKED_ICE));
    public static final DeferredBlock<StairBlock> JOTUNROCK_STAIRS = registerBlock("jotunrock_stairs", properties -> new StairBlock(JOTUNROCK.get().defaultBlockState(), properties),
            BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6.0F).sound(BlockSoundSets.PACKED_ICE));
    public static final DeferredBlock<WallBlock> JOTUNROCK_WALL = registerBlock("jotunrock_wall", WallBlock::new,
            BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6.0F).sound(BlockSoundSets.PACKED_ICE));

    public static final DeferredBlock<Block> POLISHED_JOTUNROCK = registerBlock("polished_jotunrock", Block::new,
            BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6.0F).sound(BlockSoundSets.PACKED_ICE));
    public static final DeferredBlock<SlabBlock> POLISHED_JOTUNROCK_SLAB = registerBlock("polished_jotunrock_slab", SlabBlock::new,
            BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6.0F).sound(BlockSoundSets.PACKED_ICE));
    public static final DeferredBlock<StairBlock> POLISHED_JOTUNROCK_STAIRS = registerBlock("polished_jotunrock_stairs", properties -> new StairBlock(POLISHED_JOTUNROCK.get().defaultBlockState(), properties),
            BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6.0F).sound(BlockSoundSets.PACKED_ICE));
    public static final DeferredBlock<WallBlock> POLISHED_JOTUNROCK_WALL = registerBlock("polished_jotunrock_wall", WallBlock::new,
            BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6.0F).sound(BlockSoundSets.PACKED_ICE));

    public static final DeferredBlock<Block> JOTUNROCK_BRICKS = registerBlock("jotunrock_bricks", Block::new,
            BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6.0F).sound(BlockSoundSets.PACKED_ICE));
    public static final DeferredBlock<SlabBlock> JOTUNROCK_BRICK_SLAB = registerBlock("jotunrock_brick_slab", SlabBlock::new,
            BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6.0F).sound(BlockSoundSets.PACKED_ICE));
    public static final DeferredBlock<StairBlock> JOTUNROCK_BRICK_STAIRS = registerBlock("jotunrock_brick_stairs", properties -> new StairBlock(JOTUNROCK_BRICKS.get().defaultBlockState(), properties),
            BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6.0F).sound(BlockSoundSets.PACKED_ICE));
    public static final DeferredBlock<WallBlock> JOTUNROCK_BRICK_WALL = registerBlock("jotunrock_brick_wall", WallBlock::new,
            BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6.0F).sound(BlockSoundSets.PACKED_ICE));

    public static final DeferredBlock<Block> SNOWY_JOTUNROCK_BRICKS = registerBlock("snowy_jotunrock_bricks", Block::new,
            BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6.0F).sound(BlockSoundSets.PACKED_ICE));
    public static final DeferredBlock<SlabBlock> SNOWY_JOTUNROCK_BRICK_SLAB = registerBlock("snowy_jotunrock_brick_slab", SlabBlock::new,
            BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6.0F).sound(BlockSoundSets.PACKED_ICE));
    public static final DeferredBlock<StairBlock> SNOWY_JOTUNROCK_BRICK_STAIRS = registerBlock("snowy_jotunrock_brick_stairs", properties -> new StairBlock(SNOWY_JOTUNROCK_BRICKS.get().defaultBlockState(), properties),
            BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6.0F).sound(BlockSoundSets.PACKED_ICE));
    public static final DeferredBlock<WallBlock> SNOWY_JOTUNROCK_BRICK_WALL = registerBlock("snowy_jotunrock_brick_wall", WallBlock::new,
            BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6.0F).sound(BlockSoundSets.PACKED_ICE));

    public static final DeferredBlock<Block> CHISELED_JOTUNROCK = registerBlock("chiseled_jotunrock", Block::new,
            BlockBehaviour.Properties.of().mapColor(MapColor.TERRACOTTA_BLUE).instrument(NoteBlockInstrument.BASEDRUM).requiresCorrectToolForDrops().strength(1.5F, 6.0F).sound(BlockSoundSets.PACKED_ICE));

    public static final DeferredBlock<TallGrassBlock> SNOWCAPPED_SHRUB = registerBlock("snowcapped_shrub", TallGrassBlock::new,
            BlockBehaviour.Properties.of().mapColor(MapColor.SNOW).replaceable().noCollision().instabreak().sound(BlockSoundSets.GRASS).offsetType(BlockBehaviour.OffsetType.XYZ).ignitedByLava().pushReaction(PushReaction.POPPED));

    public static final DeferredBlock<DropExperienceBlock> JOTUNROCK_COPPER_ORE = registerBlock("jotunrock_copper_ore", properties ->  new DropExperienceBlock(ConstantInt.of(0), properties),
            BlockBehaviour.Properties.ofFullCopy(Blocks.COPPER_ORE).sound(BlockSoundSets.PACKED_ICE));
    public static final DeferredBlock<DropExperienceBlock> JOTUNROCK_IRON_ORE = registerBlock("jotunrock_iron_ore", properties ->  new DropExperienceBlock(ConstantInt.of(0), properties),
            BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_ORE).sound(BlockSoundSets.PACKED_ICE));
    public static final DeferredBlock<DropExperienceBlock> JOTUNROCK_LAPIS_ORE = registerBlock("jotunrock_lapis_ore", properties ->  new DropExperienceBlock(UniformInt.of(2, 5), properties),
            BlockBehaviour.Properties.ofFullCopy(Blocks.LAPIS_ORE).sound(BlockSoundSets.PACKED_ICE));

    public static final DeferredBlock<Block> JOTUNITE_BLOCK = registerBlock("jotunite_block", Block::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.NETHERITE_BLOCK));

    public static <T extends Block> DeferredBlock<T> registerBlock(String name, Function<BlockBehaviour.Properties, T> function, BlockBehaviour.Properties properties) {
        DeferredBlock<T> toReturn = BLOCKS.registerBlock(name, function, () -> properties);
        registerBlockItem(name, toReturn, new Item.Properties());
        return toReturn;
    }

    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block, Item.Properties itemProperties) {
        ItemsFU.ITEMS.registerItem(name, properties -> new BlockItem(block.get(), properties.useBlockDescriptionPrefix()), () -> itemProperties);
    }

    public static ResourceKey<Block> getRK(Block block) {
        return BuiltInRegistries.BLOCK.getResourceKey(block).get();
    }

    public static void register(IEventBus eventBus){
        BLOCKS.register(eventBus);
    }
}
