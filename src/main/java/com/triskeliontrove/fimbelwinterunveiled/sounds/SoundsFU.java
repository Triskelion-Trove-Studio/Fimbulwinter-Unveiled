package com.triskeliontrove.fimbelwinterunveiled.sounds;

import com.triskeliontrove.fimbelwinterunveiled.FimbulwinterUnveiled;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class SoundsFU {

    public static final DeferredRegister<SoundEvent> SOUND_EVENTS = DeferredRegister.create(BuiltInRegistries.SOUND_EVENT.key(), FimbulwinterUnveiled.MOD_ID);

    public static final Supplier<SoundEvent> FROST_GIANT_IDLE = SOUND_EVENTS.register("frost_giant_idle", () -> SoundEvent.createVariableRangeEvent(FimbulwinterUnveiled.id("frost_giant_idle")));
    public static final Supplier<SoundEvent> FROST_GIANT_HURT = SOUND_EVENTS.register("frost_giant_hurt", () -> SoundEvent.createVariableRangeEvent(FimbulwinterUnveiled.id("frost_giant_hurt")));
    public static final Supplier<SoundEvent> FROST_GIANT_DEATH = SOUND_EVENTS.register("frost_giant_death", () -> SoundEvent.createVariableRangeEvent(FimbulwinterUnveiled.id("frost_giant_death")));

    public static void register(IEventBus eventBus){
        SOUND_EVENTS.register(eventBus);
    }
}
