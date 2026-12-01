package org.romero.delicias.common.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.romero.delicias.common.reg.DeliciasBlockEntityTypes;

import java.util.List;

public class WineRackBlockEntity extends BlockEntity {
    public static final int SLOTS = 4;
    private static final List<Direction> FACES = List.of(Direction.NORTH, Direction.EAST, Direction.SOUTH, Direction.WEST);
    private static final int TICKS_PER_AGE = 20;

    private final NonNullList<ItemStack> bottles = NonNullList.withSize(SLOTS, ItemStack.EMPTY);
    private final int[] ages = new int[SLOTS];

    public WineRackBlockEntity(BlockPos pos, BlockState state) {
        super(DeliciasBlockEntityTypes.WINE_RACK, pos, state);
    }

    public static int slotOf(Direction direction) {
        int index = FACES.indexOf(direction);
        return Math.max(index, 0);
    }

    public ItemStack getBottle(int slot) {
        return bottles.get(slot);
    }

    public void setBottle(int slot, ItemStack stack) {
        bottles.set(slot, stack);
        ages[slot] = 0;
        setChanged();
    }

    public ItemStack takeBottle(int slot) {
        ItemStack stack = bottles.get(slot);
        bottles.set(slot, ItemStack.EMPTY);
        ages[slot] = 0;
        setChanged();
        return stack;
    }

    public int getAge(int slot) {
        return ages[slot];
    }

    public int firstFilledSlot() {
        for (int i = 0; i < SLOTS; i++) {
            if (!bottles.get(i).isEmpty()) {
                return i;
            }
        }
        return -1;
    }

    public void dropContents(Level level, BlockPos pos) {
        for (int i = 0; i < SLOTS; i++) {
            ItemStack stack = bottles.get(i);
            if (!stack.isEmpty()) {
                Block.popResource(level, pos, stack);
                bottles.set(i, ItemStack.EMPTY);
            }
        }
    }

    public static void tick(Level level, BlockPos pos, BlockState state, WineRackBlockEntity rack) {
        boolean anyBottle = false;
        for (int i = 0; i < SLOTS; i++) {
            if (!rack.bottles.get(i).isEmpty()) {
                anyBottle = true;
                rack.ages[i]++;
            }
        }
        if (anyBottle && level.getGameTime() % 100 == 0 && level instanceof ServerLevel serverLevel) {
            // Small potion-like particles above bottles that are actually aging
            serverLevel.sendParticles(ParticleTypes.WITCH,
                    pos.getX() + 0.5, pos.getY() + 1.0, pos.getZ() + 0.5,
                    2, 0.3, 0.2, 0.3, 0.0);
        }
        if (anyBottle && level.getGameTime() % TICKS_PER_AGE == 0) {
            rack.setChanged();
        }
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        for (int i = 0; i < SLOTS; i++) {
            if (!bottles.get(i).isEmpty()) {
                CompoundTag slotTag = new CompoundTag();
                bottles.get(i).save(registries, slotTag);
                slotTag.putInt("Age", ages[i]);
                tag.put("Slot" + i, slotTag);
            }
        }
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        for (int i = 0; i < SLOTS; i++) {
            if (tag.contains("Slot" + i)) {
                CompoundTag slotTag = tag.getCompound("Slot" + i);
                bottles.set(i, ItemStack.parse(registries, slotTag).orElse(ItemStack.EMPTY));
                ages[i] = slotTag.getInt("Age");
            } else {
                bottles.set(i, ItemStack.EMPTY);
                ages[i] = 0;
            }
        }
    }

    @Override
    public ClientboundBlockEntityDataPacket getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        CompoundTag tag = new CompoundTag();
        saveAdditional(tag, registries);
        return tag;
    }
}
