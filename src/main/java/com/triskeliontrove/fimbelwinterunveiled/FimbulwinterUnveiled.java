package com.triskeliontrove.fimbelwinterunveiled;

import com.mojang.logging.LogUtils;
import com.triskeliontrove.fimbelwinterunveiled.blocks.BlocksFU;
import com.triskeliontrove.fimbelwinterunveiled.entities.EntitiesFU;
import com.triskeliontrove.fimbelwinterunveiled.items.CreativeTabsFU;
import com.triskeliontrove.fimbelwinterunveiled.items.ItemsFU;
import com.triskeliontrove.fimbelwinterunveiled.particles.ParticlesFU;
import net.minecraft.resources.Identifier;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import org.slf4j.Logger;

@Mod(FimbulwinterUnveiled.MOD_ID)
public class FimbulwinterUnveiled {

    //TODO underground rules
    //TODO tags + loottables for all blocks
    //TODO sunset colors need to be tweaked
    //TODO powdered snow sounds for snowy frostoil
    //TODO monsters no burny during day
    //TODO water give freezing effect
    //TODO water not freezing
    //TODO motion blocking snow weather -> vanilla bug, to test again in 26.4.1
    //TODO snowy frostsoil silly occlusion
    //TODO add frost giant variants
    //TODO frost spear tags + recipe

    public static final String MOD_ID = "fimbulwinterunveiled";
    public static final Logger LOGGER = LogUtils.getLogger();

    public FimbulwinterUnveiled(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);

        BlocksFU.register(modEventBus);
        ItemsFU.register(modEventBus);
        CreativeTabsFU.register(modEventBus);

        ParticlesFU.register(modEventBus);

        EntitiesFU.register(modEventBus);

        NeoForge.EVENT_BUS.register(this);

        modContainer.registerConfig(ModConfig.Type.LOCAL, Config.SPEC);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {

    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }
}
