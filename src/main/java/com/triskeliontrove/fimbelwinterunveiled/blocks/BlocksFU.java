package com.triskeliontrove.fimbelwinterunveiled.blocks;

import com.triskeliontrove.fimbelwinterunveiled.FimbulwinterUnveiled;
import com.triskeliontrove.fimbelwinterunveiled.items.ItemsFU;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Function;

public class BlocksFU {

    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(FimbulwinterUnveiled.MOD_ID);

    public static final DeferredBlock<Block> SNOWY_FROSTSOIL = registerBlock("snowy_frostsoil", Block::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.POWDER_SNOW));
    public static final DeferredBlock<Block> FROSTSOIL = registerBlock("frostsoil", Block::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.ROOTED_DIRT));

    public static final DeferredBlock<Block> JOTUNROCK = registerBlock("jotunrock", Block::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.PACKED_ICE));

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
