package org.romero.delicias.common.worldgen;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.SimpleBlockConfiguration;
import org.romero.delicias.common.block.GrapeVineBlock;

public class WildGrapesFeature extends Feature<SimpleBlockConfiguration> {

    public WildGrapesFeature(Codec<SimpleBlockConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<SimpleBlockConfiguration> context) {
        LevelAccessor level = context.level();
        RandomSource random = context.random();
        BlockPos origin = context.origin();
        SimpleBlockConfiguration config = context.config();
        boolean placed = false;
        for (int i = 0; i < 24; i++) {
            BlockPos pos = origin.offset(random.nextInt(7) - 3, -1 + random.nextInt(5), random.nextInt(7) - 3);
            if (!level.getBlockState(pos).isAir()) {
                continue;
            }
            BlockState vine = config.toPlace().getState(random, pos);
            if (!(vine.getBlock() instanceof GrapeVineBlock)) {
                continue;
            }
            if (GrapeVineBlock.isAcceptableNeighbour(level, pos.above(), Direction.DOWN)) {
                level.setBlock(pos, vine.setValue(GrapeVineBlock.UP, true), 2);
                placed = true;
                continue;
            }
            for (Direction direction : Direction.Plane.HORIZONTAL) {
                if (GrapeVineBlock.isAcceptableNeighbour(level, pos.relative(direction), direction)) {
                    level.setBlock(pos, vine.setValue(GrapeVineBlock.getPropertyForFace(direction), true), 2);
                    placed = true;
                    break;
                }
            }
        }
        return placed;
    }
}
