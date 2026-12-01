package org.romero.delicias.client;

import dev.yumi.mc.core.api.ModContainer;
import dev.yumi.mc.core.api.entrypoint.client.ClientModInitializer;
import net.minecraft.client.renderer.RenderType;
import org.romero.delicias.Platform;
import org.romero.delicias.common.reg.DeliciasBlocks;

public class DeliciasFDClient implements ClientModInitializer {

    @Override
    public void onInitializeClient(ModContainer mod) {
        Platform.INSTANCE.registerRenderType(RenderType.cutout(),
                DeliciasBlocks.WILD_GARLIC,
                DeliciasBlocks.GARLIC,
                DeliciasBlocks.ROSEMARY,
                DeliciasBlocks.POTTED_ROSEMARY,
                DeliciasBlocks.ROSE,
                DeliciasBlocks.POTTED_ROSE,
                DeliciasBlocks.RED_GRAPE_VINE,
                DeliciasBlocks.WHITE_GRAPE_VINE,
                DeliciasBlocks.HAM_STAND,
                DeliciasBlocks.TRELLIS,
                DeliciasBlocks.WINE_RACK,
                DeliciasBlocks.RED_GRAPE_MUST_CAULDRON,
                DeliciasBlocks.WHITE_GRAPE_MUST_CAULDRON,
                DeliciasBlocks.RED_GRAPE_JUICE_CAULDRON,
                DeliciasBlocks.WHITE_GRAPE_JUICE_CAULDRON,
                DeliciasBlocks.OLIVE_SAPLING,
                DeliciasBlocks.OLIVE_DOOR,
                DeliciasBlocks.OLIVE_TRAPDOOR
        );
        Platform.INSTANCE.registerRenderType(RenderType.cutoutMipped(),
                DeliciasBlocks.OLIVE_LEAVES
        );
        Platform.INSTANCE.registerRenderType(RenderType.translucent(),
                DeliciasBlocks.GLASS_CUP
        );
    }
}
