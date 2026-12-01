package org.romero.delicias.common.reg.ids;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import org.romero.delicias.DeliciasFD;

public final class DeliciasBlockIds {

    public static final ResourceKey<Block> POTTED_ROSEMARY = create("potted_rosemary");
    public static final ResourceKey<Block> POTTED_ROSE = create("potted_rose");

    public static final ResourceKey<Block> RED_GRAPE_MUST_CAULDRON = create("red_grape_must_cauldron");
    public static final ResourceKey<Block> WHITE_GRAPE_MUST_CAULDRON = create("white_grape_must_cauldron");
    public static final ResourceKey<Block> RED_GRAPE_JUICE_CAULDRON = create("red_grape_juice_cauldron");
    public static final ResourceKey<Block> WHITE_GRAPE_JUICE_CAULDRON = create("white_grape_juice_cauldron");

    private DeliciasBlockIds() {}

    private static ResourceKey<Block> create(String name) {
        return ResourceKey.create(Registries.BLOCK, DeliciasFD.id(name));
    }
}
