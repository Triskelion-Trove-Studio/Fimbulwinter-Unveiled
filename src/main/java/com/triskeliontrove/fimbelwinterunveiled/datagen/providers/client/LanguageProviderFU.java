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
        add(BlocksFU.JOTUNHEIM_PORTAL.get(), "Jötunheim Portal");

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

        add(BlocksFU.JOTUNITE_BLOCK.get(), "Jötunite Block");

        add(ItemsFU.FROST_GIANT_HEART.get(), "Frost Giant Heart");

        add(ItemsFU.FROZEN_WOOLY.get(), "Frozen Wooly");
        add(ItemsFU.COOKED_WOOLY.get(), "Cooked Wooly");

        add(ItemsFU.JOTUNITE_SCRAP.get(), "Jötunite Scrap");
        add(ItemsFU.JOTUNITE_INGOT.get(), "Jötunite Ingot");
        add(ItemsFU.JOTUNITE_UPGRADE_SMITHING_TEMPLATE.get(), "Jötunite Upgrade Smithing Template");
        
        add(ItemsFU.JOTUNITE_SWORD.get(), "Jötunite Sword");
        add(ItemsFU.JOTUNITE_SPEAR.get(), "Jötunite Spear");
        add(ItemsFU.JOTUNITE_PICKAXE.get(), "Jötunite Pickaxe");
        add(ItemsFU.JOTUNITE_AXE.get(), "Jötunite Axe");
        add(ItemsFU.JOTUNITE_SHOVEL.get(), "Jötunite Shovel");
        add(ItemsFU.JOTUNITE_HOE.get(), "Jötunite Hoe");

        add(ItemsFU.JOTUNITE_HELMET.get(), "Jötunite Helmet");
        add(ItemsFU.JOTUNITE_CHESTPLATE.get(), "Jötunite Chestplate");
        add(ItemsFU.JOTUNITE_LEGGINGS.get(), "Jötunite Leggings");
        add(ItemsFU.JOTUNITE_BOOTS.get(), "Jötunite Boots");
        
        add(ItemsFU.FROST_SWORD.get(), "Frost Sword");
        add(ItemsFU.FROST_SPEAR.get(), "Frost Spear");

        add(ItemsFU.FROST_GIANT_SPAWN_EGG.get(), "Frost Giant Spawn Egg");
        add(ItemsFU.WOOLY_SPAWN_EGG.get(), "Wooly Spawn Egg");

        add(EntitiesFU.FROST_GIANT.get(), "Frost Giant");
        add(EntitiesFU.WOOLY.get(), "Wooly");

        add(FimbulwinterUnveiled.id("fimbulwinter_unveiled_tab").toLanguageKey("itemGroup"), "Fimbulwinter Unveiled");
        
        add("item.fimbulwinterunveiled.smithing_template.jotunite_upgrade.additions_slot_description", "Add Jötunite Ingot");
        add("item.fimbulwinterunveiled.smithing_template.jotunite_upgrade.applies_to", "Diamond Equipment");
        add("item.fimbulwinterunveiled.smithing_template.jotunite_upgrade.base_slot_description", "Add diamond armor, weapon, or tool");
        add("item.fimbulwinterunveiled.smithing_template.jotunite_upgrade.ingredients", "Jötunite Ingot");

        add("subtitles.fimnulwinterunveiled.frost_giant_hurt", "Frost Giant is hurt");
        add("subtitles.fimnulwinterunveiled.frost_giant_idle", "Frost Giant grunts");
        add("subtitles.fimnulwinterunveiled.frost_giant_death", "Frost Giant dies");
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
