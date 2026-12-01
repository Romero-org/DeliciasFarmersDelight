package org.romero.delicias.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LayeredCauldronBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.romero.delicias.common.reg.DeliciasCauldronInteractions;

import java.util.function.Supplier;

public abstract class GrapeMustCauldronBlock extends LayeredCauldronBlock {

    private final Supplier<Block> juiceBlock;

    public GrapeMustCauldronBlock(Properties properties, Supplier<Block> juiceBlock) {
        super(Biome.Precipitation.NONE, DeliciasCauldronInteractions.GRAPE, properties);
        this.juiceBlock = juiceBlock;
    }

    @Override
    public void entityInside(BlockState state, Level level, BlockPos pos, Entity entity) {
        if (this.isFull(state) && !entity.onGround()) {
            juiceBlock.get();
            if (!level.isClientSide) {
                level.setBlock(pos, juiceBlock.get().defaultBlockState(), 3);
                level.playSound(null, pos, SoundEvents.GENERIC_SPLASH, SoundSource.BLOCKS, 1.0F, 1.0F);
                if (level instanceof ServerLevel serverLevel) {
                    serverLevel.sendParticles(ParticleTypes.SPLASH,
                            pos.getX() + 0.5, pos.getY() + 0.8, pos.getZ() + 0.5,
                            24, 0.2, 0.1, 0.2, 0.05);
                }
            }
            return;
        }
        super.entityInside(state, level, pos, entity);
    }
}
