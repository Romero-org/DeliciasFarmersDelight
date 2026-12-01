package org.romero.delicias.common.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;
import org.romero.delicias.common.block.entity.WineRackBlockEntity;
import org.romero.delicias.common.item.WineItem;
import org.romero.delicias.common.reg.DeliciasBlockEntityTypes;
import org.romero.delicias.common.reg.DeliciasItemTags;

public class WineRackBlock extends Block implements EntityBlock {
    public static final MapCodec<WineRackBlock> CODEC = simpleCodec(WineRackBlock::new);
    private static final VoxelShape SHAPE = Block.box(0.0, 0.0, 0.0, 16.0, 16.0, 16.0);

    public WineRackBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<? extends Block> codec() {
        return CODEC;
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new WineRackBlockEntity(pos, state);
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        if (level.isClientSide || type != DeliciasBlockEntityTypes.WINE_RACK) {
            return null;
        }
        return (l, pos, s, blockEntity) -> WineRackBlockEntity.tick(l, pos, s, (WineRackBlockEntity) blockEntity);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit) {
        if (!stack.is(DeliciasItemTags.WINES)) {
            return super.useItemOn(stack, state, level, pos, player, hand, hit);
        }
        if (level.getBlockEntity(pos) instanceof WineRackBlockEntity rack) {
            int slot = slotFor(hit, pos, player);
            if (rack.getBottle(slot).isEmpty()) {
                if (!level.isClientSide) {
                    rack.setBottle(slot, stack.copyWithCount(1));
                    level.playSound(null, pos, SoundEvents.BREWING_STAND_BREW, SoundSource.BLOCKS, 1.0F, 1.0F);
                    if (!player.getAbilities().instabuild) {
                        stack.shrink(1);
                    }
                }
                return ItemInteractionResult.sidedSuccess(level.isClientSide);
            }
        }
        return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (level.getBlockEntity(pos) instanceof WineRackBlockEntity rack) {
            int slot = player.isShiftKeyDown() ? rack.firstFilledSlot() : slotFor(hit, pos, player);
            if (slot >= 0 && !rack.getBottle(slot).isEmpty()) {
                if (!level.isClientSide) {
                    ItemStack bottle = rack.takeBottle(slot);
                    if (bottle.getItem() instanceof WineItem) {
                        WineItem.withAge(bottle, rack.getAge(slot));
                    }
                    if (!player.getInventory().add(bottle)) {
                        popResource(level, pos, bottle);
                    }
                    level.playSound(null, pos, SoundEvents.ITEM_FRAME_REMOVE_ITEM, SoundSource.BLOCKS, 1.0F, 1.0F);
                }
                return InteractionResult.sidedSuccess(level.isClientSide);
            }
        }
        return InteractionResult.PASS;
    }

    private static int slotFor(BlockHitResult hit, BlockPos pos, Player player) {
        Direction direction = hit.getDirection();
        if (direction.getAxis().isHorizontal()) {
            return WineRackBlockEntity.slotOf(direction);
        }
        // Clicked top or bottom: pick the horizontal face closest to the click point
        double dx = hit.getLocation().x - (pos.getX() + 0.5);
        double dz = hit.getLocation().z - (pos.getZ() + 0.5);
        Direction horizontal = Math.abs(dx) > Math.abs(dz)
                ? (dx > 0 ? Direction.EAST : Direction.WEST)
                : (dz > 0 ? Direction.SOUTH : Direction.NORTH);
        return WineRackBlockEntity.slotOf(horizontal);
    }

    @Override
    protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean moved) {
        if (!state.is(newState.getBlock()) && level.getBlockEntity(pos) instanceof WineRackBlockEntity rack) {
            rack.dropContents(level, pos);
        }
        super.onRemove(state, level, pos, newState, moved);
    }
}
