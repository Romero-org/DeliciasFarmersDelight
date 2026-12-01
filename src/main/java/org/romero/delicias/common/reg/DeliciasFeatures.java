package org.romero.delicias.common.reg;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.SimpleBlockConfiguration;
import org.romero.delicias.DeliciasFD;
import org.romero.delicias.common.worldgen.WildGrapesFeature;

public final class DeliciasFeatures {

    public static final Feature<SimpleBlockConfiguration> WILD_GRAPES = Registry.register(
            BuiltInRegistries.FEATURE, DeliciasFD.id("wild_grapes"), new WildGrapesFeature(SimpleBlockConfiguration.CODEC));

    private DeliciasFeatures() {}

    public static void init() {
    }
}
