package com.triskeliontrove.fimbelwinterunveiled.mixin;

import com.triskeliontrove.fimbelwinterunveiled.FimbulwinterUnveiled;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.InsideBlockEffectApplier;
import net.minecraft.world.entity.InsideBlockEffectType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gamerules.GameRules;
import net.minecraft.world.level.material.WaterFluid;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(WaterFluid.class)
public class WaterFluidMixin {
    
    @Inject(at = @At("HEAD"), method = "entityInside", cancellable = true)
    private void applyFreezing(Level level, BlockPos pos, Entity entity, InsideBlockEffectApplier effectApplier, CallbackInfo ci){
        if (level.dimension().equals(ResourceKey.create(Registries.DIMENSION, FimbulwinterUnveiled.id("jotunheim")))){
            effectApplier.runBefore(InsideBlockEffectType.EXTINGUISH, (e) -> {
                if (level instanceof ServerLevel serverLevel) {
                    if (e.isOnFire() && (serverLevel.getGameRules().get(GameRules.MOB_GRIEFING) || e instanceof Player) && e.mayInteract(serverLevel, pos)) {
                        level.destroyBlock(pos, false);
                    }
                }

            });
            effectApplier.apply(InsideBlockEffectType.FREEZE);
        }
    }
}
