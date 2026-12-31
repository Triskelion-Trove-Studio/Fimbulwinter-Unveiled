package com.triskeliontrove.fimbelwinterunveiled.blocks.custom;

import com.triskeliontrove.fimbelwinterunveiled.FimbulwinterUnveiled;
import com.triskeliontrove.fimbelwinterunveiled.entities.EntitiesFU;
import com.triskeliontrove.fimbelwinterunveiled.entities.wooly.Wooly;
import com.triskeliontrove.fimbelwinterunveiled.particles.ParticlesFU;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.portal.TeleportTransition;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.Tags;

public class JotunheimPortalBlock extends Block {

    public static final BooleanProperty FILLED = BooleanProperty.create("filled");

    public JotunheimPortalBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.getStateDefinition().any().setValue(FILLED, false));
    }

    @Override
    protected InteractionResult useItemOn(ItemStack itemStack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (itemStack.is(Items.ICE_CRYSTAL) && level.getBiome(pos).is(Tags.Biomes.IS_SNOWY)){
            itemStack.consume(1, player);

            updateBlock(state, level, pos, player, true);
            return InteractionResult.CONSUME;
        } else {
            return super.useItemOn(itemStack, state, level, pos, player, hand, hitResult);

        }
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (state.getValue(FILLED) && level.getBiome(pos).is(Tags.Biomes.IS_SNOWY)){
            if (level instanceof ServerLevel serverLevel) {
                ResourceKey<Level> jotunheim = ResourceKey.create(Registries.DIMENSION, FimbulwinterUnveiled.id("jotunheim"));
                ResourceKey<Level> newDimension = serverLevel.dimension() == jotunheim ? Level.OVERWORLD : jotunheim;
                if (serverLevel.getServer().getLevel(newDimension) != null) {
                    updateBlock(state, level, pos, player, false);
                    level.playSound(null, (double) pos.getX() + (double) 0.5F, (double) pos.getY() + (double) 0.5F, (double) pos.getZ() + (double) 0.5F, SoundEvents.ICE_BLOCK_AMBIENT, SoundSource.BLOCKS);
                    if (newDimension == jotunheim) {
                        serverLevel.getServer().getLevel(newDimension).setBlock(pos, state.setValue(FILLED, false), 3);
                    }
                    if (player.getControlledVehicle() instanceof Wooly wooly){
                        wooly.teleport(new TeleportTransition(serverLevel.getServer().getLevel(newDimension), new Vec3(player.getX(), player.getY(), player.getZ()), Vec3.ZERO, player.getYRot(), player.getXRot(), _ -> {}));
                    }
                    player.teleport(new TeleportTransition(serverLevel.getServer().getLevel(newDimension), new Vec3(player.getX(), player.getY(), player.getZ()), Vec3.ZERO, player.getYRot(), player.getXRot(), _ -> {}));
                }
            }
        }
        return super.useWithoutItem(state, level, pos, player, hitResult);
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FILLED);
    }

    private void updateBlock(BlockState state, Level level, BlockPos pos, Player player, boolean filled){
        BlockState newState = state.setValue(FILLED, filled);
        level.setBlockAndUpdate(pos, newState);
        level.gameEvent(GameEvent.BLOCK_CHANGE, pos, GameEvent.Context.of(player, newState));
        level.playSound(null, (double)pos.getX() + (double)0.5F, (double)pos.getY() + (double)0.5F, (double)pos.getZ() + (double)0.5F, SoundEvents.ICE_CRYSTAL_AMBIENT, SoundSource.BLOCKS);

    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (state.getValue(FILLED) && level.getBiome(pos).is(Tags.Biomes.IS_SNOWY)){
            double x = (double)pos.getX() + random.nextDouble() * (double)5.0F - (double)3.0F;
            double y = (double)pos.getY() + random.nextDouble() * (double)3.0F;
            double z = (double)pos.getZ() + random.nextDouble() * (double)5.0F - (double)3.0F;
            level.addParticle(ParticlesFU.JOTUNHEIM_SNOW_PARTICLE.get(), x, y, z, 0.0F, 0.0F, 0.0F);
        }
    }
}
