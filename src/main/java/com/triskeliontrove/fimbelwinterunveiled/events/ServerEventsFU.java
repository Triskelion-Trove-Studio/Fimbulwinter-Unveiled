package com.triskeliontrove.fimbelwinterunveiled.events;

import com.triskeliontrove.fimbelwinterunveiled.FimbulwinterUnveiled;
import com.triskeliontrove.fimbelwinterunveiled.entities.EntitiesFU;
import com.triskeliontrove.fimbelwinterunveiled.entities.frostgiant.FrostGiantEntity;
import com.triskeliontrove.fimbelwinterunveiled.registries.DynamicRegistriesFU;
import com.triskeliontrove.fimbelwinterunveiled.registries.FrostGiantVariant;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.levelgen.Heightmap;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.event.entity.RegisterSpawnPlacementsEvent;
import net.neoforged.neoforge.registries.NewDatapackRegistryEvent;

@EventBusSubscriber(modid = FimbulwinterUnveiled.MOD_ID)
public class ServerEventsFU {

    @SubscribeEvent
    public static void addDefaultAttributes(EntityAttributeCreationEvent event){
        event.put(EntitiesFU.FROST_GIANT.get(), Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 60.0F)
                .add(Attributes.MOVEMENT_SPEED, 0.45)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.75F)
                .add(Attributes.ATTACK_DAMAGE, 10.0F)
                .add(Attributes.ATTACK_KNOCKBACK, 1.5F)
                .add(Attributes.FOLLOW_RANGE, 32.0F)
                .add(Attributes.STEP_HEIGHT, 1.0F)
                .build());

        event.put(EntitiesFU.WOOLY.get(), Animal.createAnimalAttributes()
                .add(Attributes.MAX_HEALTH, 30.0F)
                .add(Attributes.MOVEMENT_SPEED, 0.175f)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.75F)
                .add(Attributes.STEP_HEIGHT, 1.1F)
                .build());
    }

    @SubscribeEvent
    public static void registerSpawnPlacements(RegisterSpawnPlacementsEvent event) {
        event.register(EntitiesFU.FROST_GIANT.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, ((entityType, serverLevelAccessor, entitySpawnReason, blockPos, randomSource) ->
        {
            if (entitySpawnReason.equals(EntitySpawnReason.NATURAL) || (entitySpawnReason.equals(EntitySpawnReason.CHUNK_GENERATION))){
                return serverLevelAccessor.getBlockState(blockPos.below()).is(BlockTags.SNOW) && serverLevelAccessor.canSeeSky(blockPos);
            } else {
                return true;
            }
        }), RegisterSpawnPlacementsEvent.Operation.OR);

        event.register(EntitiesFU.WOOLY.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, ((entityType, serverLevelAccessor, entitySpawnReason, blockPos, randomSource) ->
                        serverLevelAccessor.getBlockState(blockPos.below()).is(BlockTags.SNOW) && serverLevelAccessor.canSeeSky(blockPos)),
                RegisterSpawnPlacementsEvent.Operation.OR);
    }

    @SubscribeEvent
    public static void registerDynamicRegistries(NewDatapackRegistryEvent event){
        event.worldRegistry(DynamicRegistriesFU.FROST_GIANT_VARIANT, FrostGiantVariant.CODEC, FrostGiantVariant.CODEC);
    }
}
