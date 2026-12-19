package com.triskeliontrove.fimbelwinterunveiled.content;

import com.triskeliontrove.fimbelwinterunveiled.FimbulwinterUnveiled;
import com.triskeliontrove.fimbelwinterunveiled.registries.DynamicRegistriesFU;
import com.triskeliontrove.fimbelwinterunveiled.registries.FrostGiantVariant;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.variant.SpawnPrioritySelectors;

import java.util.HashMap;
import java.util.Map;

public class FrostGiantVariants {

    public static Map<ResourceKey<FrostGiantVariant>, FrostGiantVariant> frostGiantVariantMap = new HashMap<>();

    public static final ResourceKey<FrostGiantVariant> FROST_GIANT = createFrostGiantVariant("frost_giant");
    public static final ResourceKey<FrostGiantVariant> FROST_GIANT_FUR = createFrostGiantVariant("frost_giant_fur");
    public static final ResourceKey<FrostGiantVariant> FROST_GIANT_HELMET = createFrostGiantVariant("frost_giant_helmet");
    public static final ResourceKey<FrostGiantVariant> FROST_GIANT_HELMET_HORNS = createFrostGiantVariant("frost_giant_helmet_horns");

    public static ResourceKey<FrostGiantVariant> createFrostGiantVariant(String path) {
        FrostGiantVariant part = new FrostGiantVariant(FimbulwinterUnveiled.id( "textures/entity/frost_giant/" + path), SpawnPrioritySelectors.fallback(0));
        ResourceKey<FrostGiantVariant> resourceKey = (ResourceKey.create(DynamicRegistriesFU.FROST_GIANT_VARIANT, FimbulwinterUnveiled.id(path)));
        frostGiantVariantMap.put(resourceKey, part);
        return resourceKey;
    }
}
