package com.triskeliontrove.fimbelwinterunveiled;

import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

@Mod(value = FimbulwinterUnveiled.MODID, dist = Dist.CLIENT)
@EventBusSubscriber(modid = FimbulwinterUnveiled.MODID, value = Dist.CLIENT)
public class FimbulwinterUnveiledClient {
    public FimbulwinterUnveiledClient(ModContainer container) {
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {
        FimbulwinterUnveiled.LOGGER.info("HELLO FROM CLIENT SETUP");
        FimbulwinterUnveiled.LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().getUser().getName());
    }
}
