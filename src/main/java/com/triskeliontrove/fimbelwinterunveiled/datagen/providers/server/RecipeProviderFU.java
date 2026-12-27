package com.triskeliontrove.fimbelwinterunveiled.datagen.providers.server;

import com.triskeliontrove.fimbelwinterunveiled.blocks.BlocksFU;
import com.triskeliontrove.fimbelwinterunveiled.items.ItemsFU;
import com.triskeliontrove.fimbelwinterunveiled.utils.ItemTagsFU;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.registries.MultiRegistryBootstrap;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.data.recipes.SmithingTransformRecipeBuilder;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.block.Blocks;

import java.util.List;

public class RecipeProviderFU extends RecipeProvider {

    protected RecipeProviderFU(BootstrapContext<Recipe<?>> recipeOutput, BootstrapContext<Advancement> advancementOutput) {
        super(recipeOutput, advancementOutput);
    }

    public static MultiRegistryBootstrap create() {
        return RecipeProvider.asBootstrap(RecipeProviderFU::new);
    }

    @Override
    protected void buildRecipes() {
        shaped(RecipeCategory.BUILDING_BLOCKS, BlocksFU.JOTUNHEIM_PORTAL.get(), 1)
                .define('S', Blocks.CHISELED_PACKED_ICE)
                .define('I', Blocks.IRON_BLOCK)
                .define('C', Blocks.ICE_CRYSTAL)
                .pattern("SCS")
                .pattern("CIC")
                .pattern("SCS")
                .unlockedBy(getHasName(Blocks.ICE_CRYSTAL), has(Blocks.ICE_CRYSTAL))
                .save(output);

        slabBuilder(RecipeCategory.BUILDING_BLOCKS, BlocksFU.JOTUNROCK_SLAB.get(), Ingredient.of(BlocksFU.JOTUNROCK.get()))
                .unlockedBy(getHasName(BlocksFU.JOTUNROCK.get()), has(BlocksFU.JOTUNROCK.get()))
                .save(this.output);
        stairBuilder(BlocksFU.JOTUNROCK_STAIRS.get(), Ingredient.of(BlocksFU.JOTUNROCK.get()))
                .unlockedBy(getHasName(BlocksFU.JOTUNROCK.get()), has(BlocksFU.JOTUNROCK.get()))
                .save(this.output);
        wallBuilder(RecipeCategory.BUILDING_BLOCKS, BlocksFU.JOTUNROCK_WALL.get(), Ingredient.of(BlocksFU.JOTUNROCK.get()))
                .unlockedBy(getHasName(BlocksFU.JOTUNROCK.get()), has(BlocksFU.JOTUNROCK.get()))
                .save(this.output);

        shaped(RecipeCategory.BUILDING_BLOCKS, BlocksFU.POLISHED_JOTUNROCK.get(), 4)
                .define('R', BlocksFU.JOTUNROCK.get())
                .pattern("RR")
                .pattern("RR")
                .unlockedBy(getHasName(BlocksFU.JOTUNROCK.get()), has(BlocksFU.JOTUNROCK.get()))
                .save(output);
        slabBuilder(RecipeCategory.BUILDING_BLOCKS, BlocksFU.POLISHED_JOTUNROCK_SLAB.get(), Ingredient.of(BlocksFU.POLISHED_JOTUNROCK.get()))
                .unlockedBy(getHasName(BlocksFU.POLISHED_JOTUNROCK.get()), has(BlocksFU.POLISHED_JOTUNROCK.get()))
                .save(this.output);
        stairBuilder(BlocksFU.POLISHED_JOTUNROCK_STAIRS.get(), Ingredient.of(BlocksFU.POLISHED_JOTUNROCK.get()))
                .unlockedBy(getHasName(BlocksFU.POLISHED_JOTUNROCK.get()), has(BlocksFU.POLISHED_JOTUNROCK.get()))
                .save(this.output);
        wallBuilder(RecipeCategory.BUILDING_BLOCKS, BlocksFU.POLISHED_JOTUNROCK_WALL.get(), Ingredient.of(BlocksFU.POLISHED_JOTUNROCK.get()))
                .unlockedBy(getHasName(BlocksFU.POLISHED_JOTUNROCK.get()), has(BlocksFU.POLISHED_JOTUNROCK.get()))
                .save(this.output);

        shaped(RecipeCategory.BUILDING_BLOCKS, BlocksFU.JOTUNROCK_BRICKS.get(), 4)
                .define('P', BlocksFU.POLISHED_JOTUNROCK.get())
                .pattern("PP")
                .pattern("PP")
                .unlockedBy(getHasName(BlocksFU.POLISHED_JOTUNROCK.get()), has(BlocksFU.POLISHED_JOTUNROCK.get()))
                .save(output);
        slabBuilder(RecipeCategory.BUILDING_BLOCKS, BlocksFU.JOTUNROCK_BRICK_SLAB.get(), Ingredient.of(BlocksFU.JOTUNROCK_BRICKS.get()))
                .unlockedBy(getHasName(BlocksFU.JOTUNROCK_BRICKS.get()), has(BlocksFU.JOTUNROCK_BRICKS.get()))
                .save(this.output);
        stairBuilder(BlocksFU.JOTUNROCK_BRICK_STAIRS.get(), Ingredient.of(BlocksFU.JOTUNROCK_BRICKS.get()))
                .unlockedBy(getHasName(BlocksFU.JOTUNROCK_BRICKS.get()), has(BlocksFU.JOTUNROCK_BRICKS.get()))
                .save(this.output);
        wallBuilder(RecipeCategory.BUILDING_BLOCKS, BlocksFU.JOTUNROCK_BRICK_WALL.get(), Ingredient.of(BlocksFU.JOTUNROCK_BRICKS.get()))
                .unlockedBy(getHasName(BlocksFU.JOTUNROCK_BRICKS.get()), has(BlocksFU.JOTUNROCK_BRICKS.get()))
                .save(this.output);

        shaped(RecipeCategory.BUILDING_BLOCKS, BlocksFU.SNOWY_JOTUNROCK_BRICKS.get(), 4)
                .define('S', Blocks.SNOW_BLOCK)
                .define('B', BlocksFU.JOTUNROCK_BRICKS.get())
                .pattern("SB")
                .pattern("BS")
                .unlockedBy(getHasName(BlocksFU.JOTUNROCK_BRICKS.get()), has(BlocksFU.JOTUNROCK_BRICKS.get()))
                .save(output);
        slabBuilder(RecipeCategory.BUILDING_BLOCKS, BlocksFU.SNOWY_JOTUNROCK_BRICK_SLAB.get(), Ingredient.of(BlocksFU.SNOWY_JOTUNROCK_BRICKS.get()))
                .unlockedBy(getHasName(BlocksFU.SNOWY_JOTUNROCK_BRICKS.get()), has(BlocksFU.SNOWY_JOTUNROCK_BRICKS.get()))
                .save(this.output);
        stairBuilder(BlocksFU.SNOWY_JOTUNROCK_BRICK_STAIRS.get(), Ingredient.of(BlocksFU.SNOWY_JOTUNROCK_BRICKS.get()))
                .unlockedBy(getHasName(BlocksFU.SNOWY_JOTUNROCK_BRICKS.get()), has(BlocksFU.SNOWY_JOTUNROCK_BRICKS.get()))
                .save(this.output);
        wallBuilder(RecipeCategory.BUILDING_BLOCKS, BlocksFU.SNOWY_JOTUNROCK_BRICK_WALL.get(), Ingredient.of(BlocksFU.SNOWY_JOTUNROCK_BRICKS.get()))
                .unlockedBy(getHasName(BlocksFU.SNOWY_JOTUNROCK_BRICKS.get()), has(BlocksFU.SNOWY_JOTUNROCK_BRICKS.get()))
                .save(this.output);

        chiseledBuilder(RecipeCategory.BUILDING_BLOCKS, BlocksFU.CHISELED_JOTUNROCK.get(), Ingredient.of(BlocksFU.JOTUNROCK_BRICK_SLAB.get()))
                .unlockedBy(getHasName(BlocksFU.JOTUNROCK_BRICK_SLAB.get()), this.has(BlocksFU.JOTUNROCK_BRICK_SLAB.get()))
                .save(output);

        oreSmelting(List.of(BlocksFU.JOTUNROCK_COPPER_ORE.get()), RecipeCategory.MISC, CookingBookCategory.MISC, Items.RAW_COPPER, 0.7f, 200, "copper_ingot");
        oreBlasting(List.of(BlocksFU.JOTUNROCK_COPPER_ORE.get()), RecipeCategory.MISC, CookingBookCategory.MISC, Items.RAW_COPPER, 0.7f, 200, "copper_ingot");
        oreSmelting(List.of(BlocksFU.JOTUNROCK_IRON_ORE.get()), RecipeCategory.MISC, CookingBookCategory.MISC, Items.RAW_IRON, 0.7f, 200, "iron_ingot");
        oreBlasting(List.of(BlocksFU.JOTUNROCK_IRON_ORE.get()), RecipeCategory.MISC, CookingBookCategory.MISC, Items.RAW_IRON, 0.7f, 200, "iron_ingot");
        oreSmelting(List.of(BlocksFU.JOTUNROCK_LAPIS_ORE.get()), RecipeCategory.MISC, CookingBookCategory.MISC, Items.RAW_IRON, 0.2f, 200, "lapis_lazuli");
        oreBlasting(List.of(BlocksFU.JOTUNROCK_LAPIS_ORE.get()), RecipeCategory.MISC, CookingBookCategory.MISC, Items.RAW_IRON, 0.2f, 200, "lapis_lazuli");

        shaped(RecipeCategory.BUILDING_BLOCKS, ItemsFU.JOTUNITE_UPGRADE_SMITHING_TEMPLATE.get(), 2)
                .define('S', ItemsFU.JOTUNITE_SCRAP.get())
                .define('B', BlocksFU.JOTUNROCK.get())
                .define('U', ItemsFU.JOTUNITE_UPGRADE_SMITHING_TEMPLATE.get())
                .pattern("BSB")
                .pattern("BUB")
                .pattern("BBB")
                .unlockedBy(getHasName(ItemsFU.JOTUNITE_UPGRADE_SMITHING_TEMPLATE.get()), has(ItemsFU.JOTUNITE_UPGRADE_SMITHING_TEMPLATE.get()))
                .save(output);

        shaped(RecipeCategory.BUILDING_BLOCKS, ItemsFU.JOTUNITE_INGOT.get(), 1)
                .define('S', ItemsFU.JOTUNITE_SCRAP.get())
                .define('I', Items.IRON_INGOT)
                .define('H', ItemsFU.FROST_GIANT_HEART.get())
                .pattern("SSS")
                .pattern("SHI")
                .pattern("III")
                .unlockedBy(getHasName(ItemsFU.FROST_GIANT_HEART.get()), has(ItemsFU.FROST_GIANT_HEART.get()))
                .save(output);

        jotuniteSmithing(Items.DIAMOND_SWORD, RecipeCategory.COMBAT, ItemsFU.JOTUNITE_SWORD.get());
        jotuniteSmithing(Items.DIAMOND_SPEAR, RecipeCategory.COMBAT, ItemsFU.JOTUNITE_SPEAR.get());
        jotuniteSmithing(Items.DIAMOND_PICKAXE, RecipeCategory.TOOLS, ItemsFU.JOTUNITE_PICKAXE.get());
        jotuniteSmithing(Items.DIAMOND_AXE, RecipeCategory.TOOLS, ItemsFU.JOTUNITE_AXE.get());
        jotuniteSmithing(Items.DIAMOND_SHOVEL, RecipeCategory.TOOLS, ItemsFU.JOTUNITE_SHOVEL.get());
        jotuniteSmithing(Items.DIAMOND_HOE, RecipeCategory.TOOLS, ItemsFU.JOTUNITE_HOE.get());

        jotuniteSmithing(Items.DIAMOND_HELMET, RecipeCategory.COMBAT, ItemsFU.JOTUNITE_HELMET.get());
        jotuniteSmithing(Items.DIAMOND_CHESTPLATE, RecipeCategory.COMBAT, ItemsFU.JOTUNITE_CHESTPLATE.get());
        jotuniteSmithing(Items.DIAMOND_LEGGINGS, RecipeCategory.COMBAT, ItemsFU.JOTUNITE_LEGGINGS.get());
        jotuniteSmithing(Items.DIAMOND_BOOTS, RecipeCategory.COMBAT, ItemsFU.JOTUNITE_BOOTS.get());

        shaped(RecipeCategory.BUILDING_BLOCKS, BlocksFU.JOTUNITE_BLOCK.get(), 1)
                .define('I', ItemsFU.JOTUNITE_INGOT.get())
                .pattern("III")
                .pattern("III")
                .pattern("III")
                .unlockedBy(getHasName(ItemsFU.JOTUNITE_INGOT.get()), has(ItemsFU.JOTUNITE_INGOT.get()))
                .save(output);

        shapeless(RecipeCategory.MISC, ItemsFU.JOTUNITE_INGOT.get(), 9)
                .requires(BlocksFU.JOTUNITE_BLOCK.asItem())
                .unlockedBy(getHasName(BlocksFU.JOTUNITE_BLOCK.asItem()), has(BlocksFU.JOTUNITE_BLOCK.asItem()))
                .save(output, "jotunite_ingot_from_block");

        SimpleCookingRecipeBuilder.smelting(Ingredient.of(ItemsFU.FROZEN_WOOLY.get()), RecipeCategory.FOOD, CookingBookCategory.FOOD, ItemsFU.COOKED_WOOLY.get(), 0.45F, 600)
                .unlockedBy("has_frozen_wooly", this.has(ItemsFU.FROZEN_WOOLY.get()))
                .save(this.output);
        this.simpleCookingRecipe("smoking", SmokingRecipe::new, 500, ItemsFU.FROZEN_WOOLY, ItemsFU.COOKED_WOOLY, 0.55F);
        this.simpleCookingRecipe("campfire_cooking", CampfireCookingRecipe::new, 1000, ItemsFU.FROZEN_WOOLY, ItemsFU.COOKED_WOOLY, 0.45F);
    }

    protected void jotuniteSmithing(Item base, RecipeCategory category, Item result) {
        SmithingTransformRecipeBuilder.smithing(
                Ingredient.of(ItemsFU.JOTUNITE_UPGRADE_SMITHING_TEMPLATE.get()),
                        Ingredient.of(base),
                        this.tag(ItemTagsFU.JOTUNITE_TOOL_MATERIALS), category, result)
                .unlocks("has_jotunite_ingot", this.has(ItemTagsFU.JOTUNITE_TOOL_MATERIALS))
                .save(this.output, getItemName(result) + "_smithing");
    }
}
