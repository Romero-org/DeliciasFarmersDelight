package org.romero.delicias.common.reg;

import net.minecraft.core.BlockPos;
import net.minecraft.core.cauldron.CauldronInteraction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LayeredCauldronBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.romero.delicias.common.block.GrapeJuiceCauldronBlock;
import org.romero.delicias.common.block.GrapeMustCauldronBlock;

public final class DeliciasCauldronInteractions {

    public static final CauldronInteraction.InteractionMap GRAPE = CauldronInteraction.newInteractionMap("delicias_farmersdelight_grape");

    private DeliciasCauldronInteractions() {}

    public static void init() {
        // Grapes on a water cauldron start a must cauldron
        CauldronInteraction.WATER.map().put(DeliciasItems.RED_GRAPES, (state, level, pos, player, hand, stack) -> startMust(state, level, pos, player, stack, DeliciasBlocks.RED_GRAPE_MUST_CAULDRON));
        CauldronInteraction.WATER.map().put(DeliciasItems.WHITE_GRAPES, (state, level, pos, player, hand, stack) -> startMust(state, level, pos, player, stack, DeliciasBlocks.WHITE_GRAPE_MUST_CAULDRON));

        // Grapes on a must cauldron add a layer
        GRAPE.map().put(DeliciasItems.RED_GRAPES, (state, level, pos, player, hand, stack) -> addLayer(state, level, pos, player, stack));
        GRAPE.map().put(DeliciasItems.WHITE_GRAPES, (state, level, pos, player, hand, stack) -> addLayer(state, level, pos, player, stack));

        // Bucket collects the juice
        GRAPE.map().put(Items.BUCKET, (state, level, pos, player, hand, stack) -> collect(state, level, pos, player, hand, stack,
                juiceBucketFor(state), SoundEvents.BUCKET_FILL));
        // Glass bottle fills with grape juice
        GRAPE.map().put(Items.GLASS_BOTTLE, (state, level, pos, player, hand, stack) -> collect(state, level, pos, player, hand, stack,
                DeliciasItems.GRAPE_JUICE, SoundEvents.BOTTLE_FILL));
    }

    private static ItemInteractionResult startMust(BlockState state, Level level, BlockPos pos, Player player, ItemStack stack, Block mustBlock) {
        if (state.is(Blocks.WATER_CAULDRON)) {
            if (!level.isClientSide) {
                level.setBlock(pos, mustBlock.defaultBlockState().setValue(LayeredCauldronBlock.LEVEL, LayeredCauldronBlock.MIN_FILL_LEVEL), 3);
                level.playSound(null, pos, SoundEvents.COMPOSTER_FILL, SoundSource.BLOCKS, 1.0F, 0.6F + level.random.nextFloat() * 0.4F);
                if (!player.getAbilities().instabuild) {
                    stack.shrink(1);
                }
            }
            return ItemInteractionResult.sidedSuccess(level.isClientSide);
        }
        return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }

    private static ItemInteractionResult addLayer(BlockState state, Level level, BlockPos pos, Player player, ItemStack stack) {
        if (state.getBlock() instanceof GrapeMustCauldronBlock && state.getValue(LayeredCauldronBlock.LEVEL) < LayeredCauldronBlock.MAX_FILL_LEVEL) {
            if (!level.isClientSide) {
                int next = state.getValue(LayeredCauldronBlock.LEVEL) + 1;
                level.setBlock(pos, state.setValue(LayeredCauldronBlock.LEVEL, next), 3);
                level.playSound(null, pos, SoundEvents.COMPOSTER_FILL, SoundSource.BLOCKS, 1.0F, 0.6F + level.random.nextFloat() * 0.4F);
                if (!player.getAbilities().instabuild) {
                    stack.shrink(1);
                }
            }
            return ItemInteractionResult.sidedSuccess(level.isClientSide);
        }
        return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }

    private static Item juiceBucketFor(BlockState state) {
        return state.is(DeliciasBlocks.RED_GRAPE_JUICE_CAULDRON) ? DeliciasItems.RED_GRAPE_JUICE_BUCKET : DeliciasItems.WHITE_GRAPE_JUICE_BUCKET;
    }

    private static ItemInteractionResult collect(BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, ItemStack stack, Item resultItem, net.minecraft.sounds.SoundEvent sound) {
        if (state.getBlock() instanceof GrapeJuiceCauldronBlock) {
            if (!level.isClientSide) {
                level.setBlock(pos, Blocks.CAULDRON.defaultBlockState(), 3);
                level.playSound(null, pos, sound, SoundSource.BLOCKS, 1.0F, 1.0F);
                if (!player.getAbilities().instabuild) {
                    stack.shrink(1);
                    ItemStack result = new ItemStack(resultItem);
                    if (stack.isEmpty()) {
                        player.setItemInHand(hand, result);
                    } else if (!player.getInventory().add(result)) {
                        Block.popResource(level, pos, result);
                    }
                }
            }
            return ItemInteractionResult.sidedSuccess(level.isClientSide);
        }
        return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }
}
