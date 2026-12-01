package org.romero.delicias.common.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.phys.BlockHitResult;
import org.jspecify.annotations.Nullable;
import org.romero.delicias.common.reg.DeliciasBlocks;
import org.romero.delicias.common.reg.DeliciasItems;

public class TrellisBlock extends TrapDoorBlock {
    public static final MapCodec<TrellisBlock> CODEC = simpleCodec(props -> new TrellisBlock(BlockSetType.OAK, props));

    public TrellisBlock(BlockSetType blockSetType, Properties properties) {
        super(blockSetType, properties);
    }

    @Override
    public MapCodec<? extends TrapDoorBlock> codec() {
        return CODEC;
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        Block vine = vineFor(stack);
        if (state.getValue(OPEN)) {
            return super.useItemOn(stack, state, level, pos, player, hand, hit);
        }
        Direction face = hit.getDirection();
        if (face == Direction.DOWN) {
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }
        BlockPos target = pos.relative(face);
        BlockState targetState = level.getBlockState(target);
        if (targetState.canBeReplaced() && level.getBlockState(pos).is(this)) {
            BlockState vineState = vine.defaultBlockState()
                    .setValue(GrapeVineBlock.getPropertyForFace(face.getOpposite()), true);
            if (GrapeVineBlock.isAcceptableNeighbour(level, pos, face) && vineState.canSurvive(level, target)) {
                if (!level.isClientSide) {
                    level.setBlock(target, vineState, 3);
                    level.playSound(null, target, SoundEvents.CROP_PLANTED, SoundSource.BLOCKS, 1.0F, 1.0F);
                    if (!player.getAbilities().instabuild) {
                        stack.shrink(1);
                    }
                }
                return ItemInteractionResult.sidedSuccess(level.isClientSide);
            }
        }
        return super.useItemOn(stack, state, level, pos, player, hand, hit);
    }

    private static @Nullable Block vineFor(ItemStack stack) {
        if (stack.is(DeliciasItems.RED_GRAPES)) {
            return DeliciasBlocks.RED_GRAPE_VINE;
        }
        if (stack.is(DeliciasItems.WHITE_GRAPES)) {
            return DeliciasBlocks.WHITE_GRAPE_VINE;
        }
        return null;
    }
}
