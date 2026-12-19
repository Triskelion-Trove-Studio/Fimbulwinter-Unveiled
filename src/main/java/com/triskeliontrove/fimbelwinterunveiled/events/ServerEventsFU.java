package com.triskeliontrove.fimbelwinterunveiled.events;

import com.triskeliontrove.fimbelwinterunveiled.FimbulwinterUnveiled;
import com.triskeliontrove.fimbelwinterunveiled.entities.EntitiesFU;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;

@EventBusSubscriber(modid = FimbulwinterUnveiled.MOD_ID)
public class ServerEventsFU {

    @SubscribeEvent
    public static void addDefaultAttributes(EntityAttributeCreationEvent event){
        event.put(EntitiesFU.FROST_GIANT.get(), Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 60.0F)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.75F)
                .add(Attributes.ATTACK_DAMAGE, 10.0F)
                .add(Attributes.ATTACK_KNOCKBACK, 1.5F)
                .add(Attributes.FOLLOW_RANGE, 32.0F)
                .add(Attributes.STEP_HEIGHT, 1.0F)
                .build());

        event.put(EntitiesFU.WOOLY.get(), Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 20.0F)
                .add(Attributes.MOVEMENT_SPEED, 0.15)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.75F)
                .add(Attributes.STEP_HEIGHT, 1.0F)
                .build());
    }
}
