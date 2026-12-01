package org.romero.delicias.common.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.block.LayeredCauldronBlock;
import org.romero.delicias.common.reg.DeliciasBlocks;

public class WhiteGrapeMustCauldronBlock extends GrapeMustCauldronBlock {
    public static final MapCodec<LayeredCauldronBlock> CODEC = simpleCodec(WhiteGrapeMustCauldronBlock::new);

    public WhiteGrapeMustCauldronBlock(Properties properties) {
        super(properties, () -> DeliciasBlocks.WHITE_GRAPE_JUICE_CAULDRON);
    }

    @Override
    public MapCodec<LayeredCauldronBlock> codec() {
        return CODEC;
    }
}
