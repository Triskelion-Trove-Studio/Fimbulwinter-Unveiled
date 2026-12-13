package com.triskeliontrove.fimbelwinterunveiled.particles;

import com.triskeliontrove.fimbelwinterunveiled.FimbulwinterUnveiled;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.core.registries.Registries;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ParticlesFU {

    public static final DeferredRegister<ParticleType<?>> PARTICLE_TYPES = DeferredRegister.create(Registries.PARTICLE_TYPE, FimbulwinterUnveiled.MOD_ID);

    public static final DeferredHolder<ParticleType<?>, SimpleParticleType> JOTUNHEIM_SNOW_PARTICLE = PARTICLE_TYPES.register("jotunheim_snow", () -> new SimpleParticleType(true));

    public static void register(IEventBus eventBus){
        PARTICLE_TYPES.register(eventBus);
    }
}
