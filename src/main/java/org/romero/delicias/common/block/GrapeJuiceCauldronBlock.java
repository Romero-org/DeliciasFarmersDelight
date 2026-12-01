package org.romero.delicias.common.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.block.AbstractCauldronBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.romero.delicias.common.reg.DeliciasCauldronInteractions;

public class GrapeJuiceCauldronBlock extends AbstractCauldronBlock {
    public static final MapCodec<GrapeJuiceCauldronBlock> CODEC = simpleCodec(GrapeJuiceCauldronBlock::new);

    public GrapeJuiceCauldronBlock(Properties properties) {
        super(properties, DeliciasCauldronInteractions.GRAPE);
    }

    @Override
    protected MapCodec<? extends AbstractCauldronBlock> codec() {
        return CODEC;
    }

    @Override
    public boolean isFull(BlockState state) {
        return true;
    }
}
