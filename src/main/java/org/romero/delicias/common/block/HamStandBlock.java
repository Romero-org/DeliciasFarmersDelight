package org.romero.delicias.common.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.romero.delicias.common.reg.DeliciasItems;
import vectorwing.farmersdelight.common.registry.ModItems;
import vectorwing.farmersdelight.common.tag.ModTags;

public class HamStandBlock extends Block {
    public static final MapCodec<HamStandBlock> CODEC = simpleCodec(HamStandBlock::new);
    public static final IntegerProperty STAGE = IntegerProperty.create("stage", 0, 5);
    public static final int FULL_STAGE = 5;
    private static final VoxelShape SHAPE = Block.box(2.0, 0.0, 2.0, 14.0, 16.0, 14.0);

    public HamStandBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(STAGE, 0));
    }

    @Override
    protected MapCodec<? extends Block> codec() {
        return CODEC;
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(STAGE);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        int stage = state.getValue(STAGE);
        if (stage == 0 && stack.is(ModItems.HAM.get())) {
            if (!level.isClientSide) {
                level.setBlock(pos, state.setValue(STAGE, FULL_STAGE), 2);
                level.playSound(null, pos, SoundEvents.WOOD_PLACE, SoundSource.BLOCKS, 1.0F, 0.8F);
                if (!player.getAbilities().instabuild) {
                    stack.shrink(1);
                }
            }
            return ItemInteractionResult.sidedSuccess(level.isClientSide);
        }
        if (stage > 0 && stack.is(ModTags.Items.KNIVES)) {
            if (!level.isClientSide) {
                sliceHam(level, pos, state, player, stage == 1);
            }
            return ItemInteractionResult.sidedSuccess(level.isClientSide);
        }
        return super.useItemOn(stack, state, level, pos, player, hand, hit);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        int stage = state.getValue(STAGE);
        if (player.isShiftKeyDown() && stage == FULL_STAGE) {
            // Recover the uncut ham
            if (!level.isClientSide) {
                level.setBlock(pos, state.setValue(STAGE, 0), 2);
                popResource(level, pos, new ItemStack(ModItems.HAM.get()));
                level.playSound(null, pos, SoundEvents.ITEM_FRAME_REMOVE_ITEM, SoundSource.BLOCKS, 1.0F, 1.0F);
            }
            return InteractionResult.sidedSuccess(level.isClientSide);
        }
        if (stage == 1) {
            // Final stage: only a bone is left
            if (!level.isClientSide) {
                level.setBlock(pos, state.setValue(STAGE, 0), 2);
                popResource(level, pos, new ItemStack(Items.BONE));
                level.playSound(null, pos, SoundEvents.SKELETON_STEP, SoundSource.BLOCKS, 0.6F, 1.2F);
            }
            return InteractionResult.sidedSuccess(level.isClientSide);
        }
        return InteractionResult.PASS;
    }

    private void sliceHam(Level level, BlockPos pos, BlockState state, Player player, boolean lastStage) {
        int stage = state.getValue(STAGE);
        int slices = lastStage ? 1 : 2;
        level.setBlock(pos, state.setValue(STAGE, stage - 1), 2);
        for (int i = 0; i < slices; i++) {
            popResource(level, pos, new ItemStack(DeliciasItems.HAM_SLICE));
        }
        if (lastStage) {
            popResource(level, pos, new ItemStack(Items.BONE));
        }
        level.playSound(null, pos, SoundEvents.SHEEP_SHEAR, SoundSource.BLOCKS, 1.0F, 1.0F);
    }

    @Override
    public BlockState playerWillDestroy(Level level, BlockPos pos, BlockState state, Player player) {
        if (!level.isClientSide && state.getValue(STAGE) > 0) {
            popResource(level, pos, new ItemStack(ModItems.HAM.get()));
        }
        return super.playerWillDestroy(level, pos, state, player);
    }

    @Override
    protected boolean isRandomlyTicking(BlockState state) {
        return false;
    }
}
