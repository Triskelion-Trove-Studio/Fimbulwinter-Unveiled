package com.triskeliontrove.fimbelwinterunveiled.datagen.providers.client;

import com.triskeliontrove.fimbelwinterunveiled.FimbulwinterUnveiled;
import com.triskeliontrove.fimbelwinterunveiled.blocks.BlocksFU;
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
