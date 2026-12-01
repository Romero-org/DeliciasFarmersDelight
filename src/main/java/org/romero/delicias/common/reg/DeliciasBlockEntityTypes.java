package org.romero.delicias.common.reg;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import org.romero.delicias.DeliciasFD;
import org.romero.delicias.common.block.entity.GlassCupBlockEntity;
import org.romero.delicias.common.block.entity.WineRackBlockEntity;

public final class DeliciasBlockEntityTypes {

    public static final BlockEntityType<WineRackBlockEntity> WINE_RACK = Registry.register(
            BuiltInRegistries.BLOCK_ENTITY_TYPE, DeliciasFD.id("wine_rack"),
            BlockEntityType.Builder.of(WineRackBlockEntity::new, DeliciasBlocks.WINE_RACK).build(null));

    public static final BlockEntityType<GlassCupBlockEntity> GLASS_CUP = Registry.register(
            BuiltInRegistries.BLOCK_ENTITY_TYPE, DeliciasFD.id("glass_cup"),
            BlockEntityType.Builder.of(GlassCupBlockEntity::new, DeliciasBlocks.GLASS_CUP).build(null));

    private DeliciasBlockEntityTypes() {}

    public static void init() {
    }
}
