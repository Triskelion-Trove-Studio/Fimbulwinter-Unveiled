package com.triskeliontrove.fimbelwinterunveiled.events;

import com.triskeliontrove.fimbelwinterunveiled.FimbulwinterUnveiled;
import com.triskeliontrove.fimbelwinterunveiled.entities.EntitiesFU;
import net.minecraft.world.entity.monster.Monster;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;

@EventBusSubscriber(modid = FimbulwinterUnveiled.MOD_ID)
public class ServerEventsFU {

    @SubscribeEvent
    public static void addDefaultAttributes(EntityAttributeCreationEvent event){
        event.put(EntitiesFU.FROST_GIANT.get(), Monster.createMonsterAttributes()
                .build());
    }
}
