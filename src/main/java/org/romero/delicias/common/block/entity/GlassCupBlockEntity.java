package org.romero.delicias.common.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.romero.delicias.common.reg.DeliciasBlockEntityTypes;

public class GlassCupBlockEntity extends BlockEntity {

    private ItemStack drink = ItemStack.EMPTY;

    public GlassCupBlockEntity(BlockPos pos, BlockState state) {
        super(DeliciasBlockEntityTypes.GLASS_CUP, pos, state);
    }

    public ItemStack getDrink() {
        return drink;
    }

    public void setDrink(ItemStack drink) {
        this.drink = drink;
        setChanged();
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        if (!drink.isEmpty()) {
            tag.put("Drink", drink.save(registries, new CompoundTag()));
        }
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        drink = tag.contains("Drink") ? ItemStack.parse(registries, tag.getCompound("Drink")).orElse(ItemStack.EMPTY) : ItemStack.EMPTY;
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
