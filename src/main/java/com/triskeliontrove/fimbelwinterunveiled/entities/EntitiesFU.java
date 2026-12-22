package com.triskeliontrove.fimbelwinterunveiled.entities;

import com.triskeliontrove.fimbelwinterunveiled.FimbulwinterUnveiled;
import com.triskeliontrove.fimbelwinterunveiled.entities.frostgiant.FrostGiantEntity;
import com.triskeliontrove.fimbelwinterunveiled.entities.wooly.Wooly;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypeIds;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.animal.pig.Pig;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class EntitiesFU {

    public static final DeferredRegister.Entities ENTITIES = DeferredRegister.createEntities(FimbulwinterUnveiled.MOD_ID);

    public static final DeferredHolder<EntityType<?>, EntityType<FrostGiantEntity>> FROST_GIANT = ENTITIES.registerEntityType("frost_giant", FrostGiantEntity::new, MobCategory.MONSTER,
            builder -> builder.sized(1.8f, 4.5f).eyeHeight(4.15f).clientTrackingRange(10).notInPeaceful());

    public static final DeferredHolder<EntityType<?>, EntityType<Wooly>> WOOLY = ENTITIES.registerEntityType("wooly", Wooly::new, MobCategory.CREATURE,
            builder -> builder.sized(1.5f, 1.65f).eyeHeight(1f));


    public static void register(IEventBus eventBus){
        ENTITIES.register(eventBus);
    }
}
