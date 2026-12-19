package com.triskeliontrove.fimbelwinterunveiled;

import com.triskeliontrove.fimbelwinterunveiled.client.renderer.FrostGiantRenderer;
import com.triskeliontrove.fimbelwinterunveiled.client.renderer.WoolyRenderer;
import com.triskeliontrove.fimbelwinterunveiled.entities.EntitiesFU;
import com.triskeliontrove.fimbelwinterunveiled.particles.ParticlesFU;
import com.triskeliontrove.fimbelwinterunveiled.particles.custom.JotunheimSnowParticle;
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.FallingLeavesParticle;
import net.minecraft.client.particle.ParticleResources;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;

@Mod(value = FimbulwinterUnveiled.MOD_ID, dist = Dist.CLIENT)
@EventBusSubscriber(modid = FimbulwinterUnveiled.MOD_ID, value = Dist.CLIENT)
public class FimbulwinterUnveiledClient {
    private static final DependentDeferredRegister.EntityRenderers ENTITY_RENDERERS = DependentDeferredRegister.createEntityRenderers(FimbulwinterUnveiled.MOD_ID);
    private static final DependentDeferredRegister.ParticleProviders PARTICLE_PROVIDERS = DependentDeferredRegister.createParticleProviders(FimbulwinterUnveiled.MOD_ID);

    public FimbulwinterUnveiledClient(IEventBus eventBus) {
        ENTITY_RENDERERS.register(eventBus);
        PARTICLE_PROVIDERS.register(eventBus);

        ENTITY_RENDERERS.registerRenderer(EntitiesFU.FROST_GIANT, FrostGiantRenderer::new);
        ENTITY_RENDERERS.registerRenderer(EntitiesFU.WOOLY, WoolyRenderer::new);

        PARTICLE_PROVIDERS.register(ParticlesFU.JOTUNHEIM_SNOW_PARTICLE.getId().getPath(), _ -> ParticleResources.instantiateSpriteParticleRegistration(ParticlesFU.JOTUNHEIM_SNOW_PARTICLE.value(), JotunheimSnowParticle.JotunheimSnowProvider::new));
    }

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {
    }
}
