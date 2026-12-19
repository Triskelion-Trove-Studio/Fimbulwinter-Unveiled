package com.triskeliontrove.fimbelwinterunveiled.entities;

import com.triskeliontrove.fimbelwinterunveiled.FimbulwinterUnveiled;
import com.triskeliontrove.fimbelwinterunveiled.registries.FrostGiantVariant;
import net.minecraft.core.Holder;
import net.minecraft.network.syncher.EntityDataSerializer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;

public class EntityDataSerializersFU {
    public static final DeferredRegister<EntityDataSerializer<?>> ENTITY_DATA_SERIALIZERS = DeferredRegister.create(NeoForgeRegistries.ENTITY_DATA_SERIALIZERS.key(), FimbulwinterUnveiled.MOD_ID);

    public static final Supplier<EntityDataSerializer<Holder<FrostGiantVariant>>> FROST_GIANT_VARIANT = ENTITY_DATA_SERIALIZERS.register("frost_giant_variant", () -> EntityDataSerializer.forValueType(FrostGiantVariant.STREAM_CODEC));

    public static void register(IEventBus eventBus){
        ENTITY_DATA_SERIALIZERS.register(eventBus);
    }
}
