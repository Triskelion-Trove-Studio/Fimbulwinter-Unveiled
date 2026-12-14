package com.triskeliontrove.fimbelwinterunveiled.datagen.providers.client;

import com.triskeliontrove.fimbelwinterunveiled.blocks.BlocksFU;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.data.models.model.TexturedModel;
import net.minecraft.data.PackOutput;

public class ModelProviderFU extends ModelProvider {

    public ModelProviderFU(PackOutput output) {
        super(output);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {

        blockModels.createTrivialCube(BlocksFU.FROSTSOIL.get());

        MultiVariant snowyFrostsoilModel = BlockModelGenerators.createRotatedVariants(
                BlockModelGenerators. plainModel(
                        TexturedModel.CUBE_BOTTOM_TOP
                                .get(BlocksFU.SNOWY_FROSTSOIL.get())
                                .updateTextures(m -> m.put(TextureSlot.BOTTOM, TextureMapping.getBlockTexture(BlocksFU.FROSTSOIL.get())))
                                .create(BlocksFU.SNOWY_FROSTSOIL.get(), blockModels.modelOutput)
                )
        );
        blockModels.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(BlocksFU.SNOWY_FROSTSOIL.get(), snowyFrostsoilModel));

        blockModels.createTrivialCube(BlocksFU.JOTUNROCK.get());
    }
}
