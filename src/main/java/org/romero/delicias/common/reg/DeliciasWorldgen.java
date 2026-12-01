package org.romero.delicias.common.reg;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import org.romero.delicias.DeliciasFD;

public final class DeliciasWorldgen {

    public static final ResourceKey<ConfiguredFeature<?, ?>> PATCH_WILD_GARLIC = configured("patch_wild_garlic");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WILD_RED_GRAPES = configured("wild_red_grapes");
    public static final ResourceKey<ConfiguredFeature<?, ?>> WILD_WHITE_GRAPES = configured("wild_white_grapes");
    public static final ResourceKey<ConfiguredFeature<?, ?>> OLIVE_TREE = configured("olive_tree");

    public static final ResourceKey<PlacedFeature> PATCH_WILD_GARLIC_PLACED = placed("patch_wild_garlic");
    public static final ResourceKey<PlacedFeature> WILD_RED_GRAPES_PLACED = placed("wild_red_grapes");
    public static final ResourceKey<PlacedFeature> WILD_WHITE_GRAPES_PLACED = placed("wild_white_grapes");
    public static final ResourceKey<PlacedFeature> OLIVE_TREE_PLACED = placed("olive_tree");

    private DeliciasWorldgen() {}

    private static ResourceKey<ConfiguredFeature<?, ?>> configured(String name) {
        return ResourceKey.create(Registries.CONFIGURED_FEATURE, DeliciasFD.id(name));
    }

    private static ResourceKey<PlacedFeature> placed(String name) {
        return ResourceKey.create(Registries.PLACED_FEATURE, DeliciasFD.id(name));
    }
}
