package com.triskeliontrove.fimbelwinterunveiled.datagen.providers.client;

import com.triskeliontrove.fimbelwinterunveiled.FimbulwinterUnveiled;
import com.triskeliontrove.fimbelwinterunveiled.blocks.BlocksFU;
import com.triskeliontrove.fimbelwinterunveiled.blocks.custom.JotunheimPortalBlock;
import com.triskeliontrove.fimbelwinterunveiled.items.ItemsFU;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.data.models.model.TexturedModel;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.Holder;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.client.model.item.TrimmedArmorModel;
import net.neoforged.neoforge.registries.DeferredBlock;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class ModelProviderFU extends ModelProvider {

    private final List<DeferredBlock> noDatagenBlocks = new ArrayList<>();

    public ModelProviderFU(PackOutput output) {
        super(output);
        noDatagenBlocks.add(BlocksFU.SNOWY_JOTUNROCK_BRICK_STAIRS);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        blockModels.createTrivialCube(BlocksFU.FROSTSOIL.get());

        MultiVariant snowyFrostsoilModel = BlockModelGenerators.createRotatedVariants(
                BlockModelGenerators.plainModel(
                        TexturedModel.CUBE_BOTTOM_TOP
                                .get(BlocksFU.SNOWY_FROSTSOIL.get())
                                .updateTextures(m -> m.put(TextureSlot.BOTTOM, TextureMapping.getBlockTexture(BlocksFU.FROSTSOIL.get())))
                                .create(BlocksFU.SNOWY_FROSTSOIL.get(), blockModels.modelOutput)
                )
        );

        blockModels.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(BlocksFU.SNOWY_FROSTSOIL.get(), snowyFrostsoilModel));

        TextureMapping texture = TextureMapping.cube(BlocksFU.JOTUNHEIM_PORTAL.get());
        TextureMapping filledTexture = TextureMapping.cube(TextureMapping.getBlockTexture(BlocksFU.JOTUNHEIM_PORTAL.get(), "_filled"));
        MultiVariant model = BlockModelGenerators.plainVariant(ModelTemplates.CUBE_ALL.create(BlocksFU.JOTUNHEIM_PORTAL.get(), texture, blockModels.modelOutput));
        MultiVariant modelFilled = BlockModelGenerators.plainVariant(ModelTemplates.CUBE_ALL.createWithSuffix(BlocksFU.JOTUNHEIM_PORTAL.get(), "_filled", filledTexture, blockModels.modelOutput));
        blockModels.blockStateOutput.accept(MultiVariantGenerator.dispatch(BlocksFU.JOTUNHEIM_PORTAL.get()).with(BlockModelGenerators.createBooleanModelDispatch(JotunheimPortalBlock.FILLED, modelFilled, model)));

        blockModels.family(BlocksFU.JOTUNROCK.get())
                .slab(BlocksFU.JOTUNROCK_SLAB.get())
                .stairs(BlocksFU.JOTUNROCK_STAIRS.get())
                .wall(BlocksFU.JOTUNROCK_WALL.get());

        blockModels.family(BlocksFU.POLISHED_JOTUNROCK.get())
                .slab(BlocksFU.POLISHED_JOTUNROCK_SLAB.get())
                .stairs(BlocksFU.POLISHED_JOTUNROCK_STAIRS.get())
                .wall(BlocksFU.POLISHED_JOTUNROCK_WALL.get());

        blockModels.family(BlocksFU.JOTUNROCK_BRICKS.get())
                .slab(BlocksFU.JOTUNROCK_BRICK_SLAB.get())
                .stairs(BlocksFU.JOTUNROCK_BRICK_STAIRS.get())
                .wall(BlocksFU.JOTUNROCK_BRICK_WALL.get());

        new BlockModelGenerators(blockModels.blockStateOutput, blockModels.itemModelOutput, blockModels.modelOutput)
                .new BlockFamilyProvider(new TextureMapping()
                .put(TextureSlot.SIDE, TextureMapping.getBlockTexture(BlocksFU.SNOWY_JOTUNROCK_BRICKS.get()))
                .put(TextureSlot.WALL, TextureMapping.getBlockTexture(BlocksFU.SNOWY_JOTUNROCK_BRICKS.get()))
                .put(TextureSlot.BOTTOM, new Material(FimbulwinterUnveiled.id("block/jotunrock_bricks")))
                .put(TextureSlot.TOP, new Material(FimbulwinterUnveiled.id("block/snowy_frostsoil_top"))))
                .fullBlock(BlocksFU.SNOWY_JOTUNROCK_BRICKS.get(), ModelTemplates.CUBE_BOTTOM_TOP)
                .slab(BlocksFU.SNOWY_JOTUNROCK_BRICK_SLAB.get())
                .wall(BlocksFU.SNOWY_JOTUNROCK_BRICK_WALL.get());

        blockModels.createTrivialCube(BlocksFU.CHISELED_JOTUNROCK.get());

        blockModels.createCrossBlockWithDefaultItem(BlocksFU.SNOWCAPPED_SHRUB.get(), BlockModelGenerators.PlantType.NOT_TINTED);

        blockModels.createTrivialCube(BlocksFU.JOTUNROCK_COPPER_ORE.get());
        blockModels.createTrivialCube(BlocksFU.JOTUNROCK_IRON_ORE.get());
        blockModels.createTrivialCube(BlocksFU.JOTUNROCK_LAPIS_ORE.get());

        blockModels.createTrivialCube(BlocksFU.JOTUNITE_BLOCK.get());

        itemModels.generateFlatItem(ItemsFU.FROST_GIANT_HEART.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsFU.FROZEN_WOOLY.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsFU.COOKED_WOOLY.get(), ModelTemplates.FLAT_ITEM);

        itemModels.generateFlatItem(ItemsFU.JOTUNITE_SCRAP.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsFU.JOTUNITE_INGOT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsFU.JOTUNITE_UPGRADE_SMITHING_TEMPLATE.get(), ModelTemplates.FLAT_ITEM);

        itemModels.generateFlatItem(ItemsFU.JOTUNITE_SWORD.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateSpear(ItemsFU.JOTUNITE_SPEAR.get());
        itemModels.generateFlatItem(ItemsFU.JOTUNITE_PICKAXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ItemsFU.JOTUNITE_AXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ItemsFU.JOTUNITE_SHOVEL.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ItemsFU.JOTUNITE_HOE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);

        itemModels.createFlatItemModel(ItemsFU.JOTUNITE_HELMET.get(), ModelTemplates.FLAT_ITEM);
        itemModels.createFlatItemModel(ItemsFU.JOTUNITE_CHESTPLATE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.createFlatItemModel(ItemsFU.JOTUNITE_LEGGINGS.get(), ModelTemplates.FLAT_ITEM);
        itemModels.createFlatItemModel(ItemsFU.JOTUNITE_BOOTS.get(), ModelTemplates.FLAT_ITEM);

        itemModels.generateDynamicTrimmableArmorSet(ItemsFU.JOTUNITE_HELMET.get(), ItemsFU.JOTUNITE_CHESTPLATE.get(), ItemsFU.JOTUNITE_LEGGINGS.get(), ItemsFU.JOTUNITE_BOOTS.get(), new TrimmedArmorModel.PaletteTransform(FimbulwinterUnveiled.id("jotunite"), FimbulwinterUnveiled.id("jotunite_darker")));

        itemModels.generateSpear(ItemsFU.FROST_SWORD.get());
        itemModels.generateSpear(ItemsFU.FROST_SPEAR.get());

        itemModels.generateFlatItem(ItemsFU.FROST_GIANT_SPAWN_EGG.get(), ModelTemplates.FLAT_ITEM);

        itemModels.generateFlatItem(ItemsFU.WOOLY_SPAWN_EGG.get(), ModelTemplates.FLAT_ITEM);
    }

    @Override
    protected Stream<? extends Holder<Block>> getKnownBlocks() {
        return super.getKnownBlocks().filter(block -> !noDatagenBlocks.contains(block));
    }
}
