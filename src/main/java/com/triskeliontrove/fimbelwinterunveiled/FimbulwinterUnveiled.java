package com.triskeliontrove.fimbelwinterunveiled;

import com.mojang.logging.LogUtils;
import com.triskeliontrove.fimbelwinterunveiled.blocks.BlocksFU;
import com.triskeliontrove.fimbelwinterunveiled.entities.EntitiesFU;
import com.triskeliontrove.fimbelwinterunveiled.entities.EntityDataSerializersFU;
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

    //TODO try to remove lava bottom world
    //TODO adjust frost giant spawning for structures
    //TODO jotunite stuff stats -> higher durability + snow walking
    //TODO frost giant closed captions if no custom sounds
    //TODO frost giant able to hold items
    //TODO snowy stairs and walls custom model uvs
    //TODO improve tree shapes
    //TODO wooly portal tp
    //TODO portal polish
    //TODO add big frost sword
    //TODO improve loot tables + structure placement
    //TODO Wooly : Add knockback when sprinting (no damage)
    //TODO Wooly : Improve sliding
    //TODO Wooly : Fix texture
    //TODO Wooly : Add idle animation when not moving

    public static final String MOD_ID = "fimbulwinterunveiled";
    public static final Logger LOGGER = LogUtils.getLogger();

    public FimbulwinterUnveiled(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);

        BlocksFU.register(modEventBus);
        ItemsFU.register(modEventBus);
        CreativeTabsFU.register(modEventBus);

        ParticlesFU.register(modEventBus);

        EntityDataSerializersFU.register(modEventBus);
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
