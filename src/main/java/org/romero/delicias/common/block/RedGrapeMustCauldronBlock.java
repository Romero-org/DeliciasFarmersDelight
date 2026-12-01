package org.romero.delicias.common.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.block.LayeredCauldronBlock;
import org.romero.delicias.common.reg.DeliciasBlocks;

public class RedGrapeMustCauldronBlock extends GrapeMustCauldronBlock {
    public static final MapCodec<LayeredCauldronBlock> CODEC = simpleCodec(RedGrapeMustCauldronBlock::new);

    public RedGrapeMustCauldronBlock(Properties properties) {
        super(properties, () -> DeliciasBlocks.RED_GRAPE_JUICE_CAULDRON);
    }

    @Override
    public MapCodec<LayeredCauldronBlock> codec() {
        return CODEC;
    }
}
