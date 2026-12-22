package com.triskeliontrove.fimbelwinterunveiled.datagen.providers.client;

import com.triskeliontrove.fimbelwinterunveiled.FimbulwinterUnveiled;
import com.triskeliontrove.fimbelwinterunveiled.blocks.BlocksFU;
import com.triskeliontrove.fimbelwinterunveiled.entities.EntitiesFU;
import com.triskeliontrove.fimbelwinterunveiled.items.ItemsFU;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class LanguageProviderFU extends LanguageProvider {

    public LanguageProviderFU(PackOutput output) {
        super(output, "en_us");
    }

    @Override
    protected void addTranslations() {
        add(BlocksFU.SNOWY_FROSTSOIL.get(), "Snowy Frostsoil");
        add(BlocksFU.FROSTSOIL.get(), "Frostsoil");

        add(BlocksFU.JOTUNROCK.get(), "Jötunrock");
        add(BlocksFU.JOTUNROCK_SLAB.get(), "Jötunrock Slab");
        add(BlocksFU.JOTUNROCK_STAIRS.get(), "Jötunrock Stairs");
        add(BlocksFU.JOTUNROCK_WALL.get(), "Jötunrock Wall");

        add(BlocksFU.POLISHED_JOTUNROCK.get(), "Polished Jötunrock");
        add(BlocksFU.POLISHED_JOTUNROCK_SLAB.get(), "Polished Jötunrock Slab");
        add(BlocksFU.POLISHED_JOTUNROCK_STAIRS.get(), "Polished Jötunrock Stairs");
        add(BlocksFU.POLISHED_JOTUNROCK_WALL.get(), "Polished Jötunrock Wall");

        add(BlocksFU.JOTUNROCK_BRICKS.get(), "Jötunrock Bricks");
        add(BlocksFU.JOTUNROCK_BRICK_SLAB.get(), "Jötunrock Brick Slab");
        add(BlocksFU.JOTUNROCK_BRICK_STAIRS.get(), "Jötunrock Brick Stairs");
        add(BlocksFU.JOTUNROCK_BRICK_WALL.get(), "Jötunrock Brick Wall");

        add(BlocksFU.SNOWY_JOTUNROCK_BRICKS.get(), "Snowy Jötunrock Bricks");
        add(BlocksFU.SNOWY_JOTUNROCK_BRICK_SLAB.get(), "Snowy Jötunrock Brick Slab");
        add(BlocksFU.SNOWY_JOTUNROCK_BRICK_STAIRS.get(), "Snowy Jötunrock Brick Stairs");
        add(BlocksFU.SNOWY_JOTUNROCK_BRICK_WALL.get(), "Snowy Jötunrock Brick Wall");

        add(BlocksFU.CHISELED_JOTUNROCK.get(), "Chiseled Jötunrock");

        add(BlocksFU.SNOWCAPPED_SHRUB.get(), "Snowcapped Shrub");

        add(BlocksFU.JOTUNROCK_COPPER_ORE.get(), "Jötunrock Copper Ore");
        add(BlocksFU.JOTUNROCK_IRON_ORE.get(), "Jötunrock Iron Ore");
        add(BlocksFU.JOTUNROCK_LAPIS_ORE.get(), "Jötunrock Lapis Ore");

        add(ItemsFU.FROST_SPEAR.get(), "Frost Spear");

        add(ItemsFU.FROST_GIANT_SPAWN_EGG.get(), "Frost Giant Spawn Egg");
        add(ItemsFU.WOOLY_SPAWN_EGG.get(), "Wooly Spawn Egg");

        add(EntitiesFU.FROST_GIANT.get(), "Frost Giant");
        add(EntitiesFU.WOOLY.get(), "Wooly");

        add(FimbulwinterUnveiled.id("fimbulwinter_unveiled_tab").toLanguageKey("itemGroup"), "Fimbulwinter Unveiled");
    }

    public String generateName(String registryName) {

        String[] splitName = registryName.split("[_.]");

        for (int i = 0; i < splitName.length; i++) {
            char[] characters = splitName[i].toCharArray();
            characters[0] = Character.toUpperCase(characters[0]);
            splitName[i] = new String(characters);
        }

        String result = String.join(" ", splitName);

        result = result.replace(" Of ", " of ");
        result = result.replace(" The ", " the ");

        return result;
    }
}
