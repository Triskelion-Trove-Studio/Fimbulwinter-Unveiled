package com.triskeliontrove.fimbelwinterunveiled.registries;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.variant.PriorityProvider;
import net.minecraft.world.entity.variant.SpawnCondition;
import net.minecraft.world.entity.variant.SpawnContext;
import net.minecraft.world.entity.variant.SpawnPrioritySelectors;

import java.util.List;

public class FrostGiantVariant implements PriorityProvider<SpawnContext, SpawnCondition> {

    public static final Codec<FrostGiantVariant> CODEC = RecordCodecBuilder.create(
            instance -> instance.group(
                            Identifier.CODEC.fieldOf("assetId").forGetter(FrostGiantVariant::getAssetId),
                            SpawnPrioritySelectors.CODEC.fieldOf("spawn_conditions").forGetter(FrostGiantVariant::getSpawnConditions)
                    )
                    .apply(instance, FrostGiantVariant::new)
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, Holder<FrostGiantVariant>> STREAM_CODEC = ByteBufCodecs.holderRegistry(DynamicRegistriesFU.FROST_GIANT_VARIANT);

    public Identifier assetId;
    public SpawnPrioritySelectors spawnConditions;

    public FrostGiantVariant(Identifier assetId, SpawnPrioritySelectors spawnConditions){
        this.assetId = assetId;
        this.spawnConditions = spawnConditions;
    }

    public Identifier getAssetId() {
        return assetId;
    }

    public SpawnPrioritySelectors getSpawnConditions() {
        return spawnConditions;
    }

    @Override
    public List<Selector<SpawnContext, SpawnCondition>> selectors() {
        return this.spawnConditions.selectors();
    }
}
