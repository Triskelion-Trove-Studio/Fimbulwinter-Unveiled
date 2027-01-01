package com.triskeliontrove.fimbelwinterunveiled.items;

import com.triskeliontrove.fimbelwinterunveiled.FimbulwinterUnveiled;
import com.triskeliontrove.fimbelwinterunveiled.blocks.BlocksFU;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class CreativeTabsFU {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, FimbulwinterUnveiled.MOD_ID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> FIMBULWINTER_UNVEILED_TAB = CREATIVE_MODE_TABS.register("fimbulwinter_unveiled_tab", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.fimbulwinterunveiled.fimbulwinter_unveiled_tab"))
            .icon(() -> new ItemStack(BlocksFU.SNOWY_FROSTSOIL))
            .displayItems(((parameters, output) -> {
                output.accept(BlocksFU.JOTUNHEIM_PORTAL);

                output.accept(BlocksFU.SNOWY_FROSTSOIL);
                output.accept(BlocksFU.FROSTSOIL);

                output.accept(BlocksFU.JOTUNROCK);
                output.accept(BlocksFU.JOTUNROCK_SLAB);
                output.accept(BlocksFU.JOTUNROCK_STAIRS);
                output.accept(BlocksFU.JOTUNROCK_WALL);

                output.accept(BlocksFU.POLISHED_JOTUNROCK);
                output.accept(BlocksFU.POLISHED_JOTUNROCK_SLAB);
                output.accept(BlocksFU.POLISHED_JOTUNROCK_STAIRS);
                output.accept(BlocksFU.POLISHED_JOTUNROCK_WALL);

                output.accept(BlocksFU.JOTUNROCK_BRICKS);
                output.accept(BlocksFU.JOTUNROCK_BRICK_SLAB);
                output.accept(BlocksFU.JOTUNROCK_BRICK_STAIRS);
                output.accept(BlocksFU.JOTUNROCK_BRICK_WALL);

                output.accept(BlocksFU.SNOWY_JOTUNROCK_BRICKS);
                output.accept(BlocksFU.SNOWY_JOTUNROCK_BRICK_SLAB);
                output.accept(BlocksFU.SNOWY_JOTUNROCK_BRICK_STAIRS);
                output.accept(BlocksFU.SNOWY_JOTUNROCK_BRICK_WALL);

                output.accept(BlocksFU.CHISELED_JOTUNROCK);

                output.accept(BlocksFU.SNOWCAPPED_SHRUB);

                output.accept(BlocksFU.JOTUNROCK_COPPER_ORE);
                output.accept(BlocksFU.JOTUNROCK_IRON_ORE);
                output.accept(BlocksFU.JOTUNROCK_LAPIS_ORE);

                output.accept(BlocksFU.JOTUNITE_BLOCK);

                output.accept(ItemsFU.JOTUNITE_SWORD);
                output.accept(ItemsFU.JOTUNITE_SPEAR);
                output.accept(ItemsFU.JOTUNITE_PICKAXE);
                output.accept(ItemsFU.JOTUNITE_AXE);
                output.accept(ItemsFU.JOTUNITE_SHOVEL);
                output.accept(ItemsFU.JOTUNITE_HOE);

                output.accept(ItemsFU.FROST_SWORD);
                output.accept(ItemsFU.FROST_SPEAR);

                output.accept(ItemsFU.JOTUNITE_HELMET);
                output.accept(ItemsFU.JOTUNITE_CHESTPLATE);
                output.accept(ItemsFU.JOTUNITE_LEGGINGS);
                output.accept(ItemsFU.JOTUNITE_BOOTS);

                output.accept(ItemsFU.FROST_GIANT_HEART);

                output.accept(ItemsFU.FROZEN_WOOLY);
                output.accept(ItemsFU.COOKED_WOOLY);

                output.accept(ItemsFU.JOTUNITE_SCRAP);
                output.accept(ItemsFU.JOTUNITE_INGOT);
                output.accept(ItemsFU.JOTUNITE_UPGRADE_SMITHING_TEMPLATE);

                output.accept(ItemsFU.FROST_GIANT_SPAWN_EGG);
                output.accept(ItemsFU.WOOLY_SPAWN_EGG);
            })).build());



    public static void register(IEventBus eventBus){
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
