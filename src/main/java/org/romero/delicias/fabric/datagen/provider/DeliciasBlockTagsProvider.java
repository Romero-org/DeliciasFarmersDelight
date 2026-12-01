package org.romero.delicias.fabric.datagen.provider;

//? fabric {
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import org.romero.delicias.common.reg.DeliciasBlockTags;
import org.romero.delicias.common.reg.ids.DeliciasBlockIds;
import org.romero.delicias.common.reg.ids.DeliciasBlockItemIds;
import vectorwing.farmersdelight.common.tag.ModTags;

import java.util.concurrent.CompletableFuture;

public final class DeliciasBlockTagsProvider extends FabricTagProvider.BlockTagProvider {

    private static final TagKey<Block> CAULDRONS = TagKey.create(Registries.BLOCK, ResourceLocation.withDefaultNamespace("cauldrons"));
    private static final TagKey<Block> LOGS = TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath("c", "logs"));

    public DeliciasBlockTagsProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider wrapperLookup) {
        tag(DeliciasBlockTags.GRAPES)
                .add(DeliciasBlockItemIds.RED_GRAPES.block())
                .add(DeliciasBlockItemIds.WHITE_GRAPES.block());
        tag(BlockTags.CROPS)
                .add(DeliciasBlockItemIds.GARLIC_CROP.block());
        tag(BlockTags.MAINTAINS_FARMLAND)
                .add(DeliciasBlockItemIds.GARLIC_CROP.block());
        tag(BlockTags.SMALL_FLOWERS)
                .add(DeliciasBlockItemIds.WILD_GARLIC.block())
                .add(DeliciasBlockItemIds.ROSEMARY.block())
                .add(DeliciasBlockItemIds.ROSE.block());
        tag(ModTags.Blocks.WILD_CROPS)
                .add(DeliciasBlockItemIds.WILD_GARLIC.block());
        tag(BlockTags.CLIMBABLE)
                .add(DeliciasBlockItemIds.RED_GRAPES.block())
                .add(DeliciasBlockItemIds.WHITE_GRAPES.block())
                .add(DeliciasBlockItemIds.TRELLIS.block());
        tag(BlockTags.MINEABLE_WITH_AXE)
                .add(DeliciasBlockItemIds.HAM_STAND.block())
                .add(DeliciasBlockItemIds.TRELLIS.block())
                .add(DeliciasBlockItemIds.WINE_RACK.block())
                .add(DeliciasBlockItemIds.OLIVE_LOG.block())
                .add(DeliciasBlockItemIds.STRIPPED_OLIVE_LOG.block())
                .add(DeliciasBlockItemIds.OLIVE_WOOD.block())
                .add(DeliciasBlockItemIds.STRIPPED_OLIVE_WOOD.block())
                .add(DeliciasBlockItemIds.OLIVE_PLANKS.block())
                .add(DeliciasBlockItemIds.OLIVE_DOOR.block())
                .add(DeliciasBlockItemIds.OLIVE_TRAPDOOR.block())
                .add(DeliciasBlockItemIds.OLIVE_BOOKSHELF.block())
                .add(DeliciasBlockItemIds.OLIVE_CABINET.block());
        tag(BlockTags.MINEABLE_WITH_HOE)
                .add(DeliciasBlockItemIds.OLIVE_LEAVES.block());
        tag(BlockTags.MINEABLE_WITH_SHOVEL)
                .add(DeliciasBlockItemIds.OLIVE_SACK.block())
                .add(DeliciasBlockItemIds.GARLIC_CRATE.block())
                .add(DeliciasBlockItemIds.RED_GRAPE_CRATE.block())
                .add(DeliciasBlockItemIds.WHITE_GRAPE_CRATE.block());
        tag(BlockTags.LEAVES)
                .add(DeliciasBlockItemIds.OLIVE_LEAVES.block());
        tag(BlockTags.SAPLINGS)
                .add(DeliciasBlockItemIds.OLIVE_SAPLING.block());
        tag(CAULDRONS)
                .add(DeliciasBlockIds.RED_GRAPE_MUST_CAULDRON)
                .add(DeliciasBlockIds.WHITE_GRAPE_MUST_CAULDRON)
                .add(DeliciasBlockIds.RED_GRAPE_JUICE_CAULDRON)
                .add(DeliciasBlockIds.WHITE_GRAPE_JUICE_CAULDRON);
        tag(LOGS)
                .add(DeliciasBlockItemIds.OLIVE_LOG.block())
                .add(DeliciasBlockItemIds.STRIPPED_OLIVE_LOG.block())
                .add(DeliciasBlockItemIds.OLIVE_WOOD.block())
                .add(DeliciasBlockItemIds.STRIPPED_OLIVE_WOOD.block());
    }
}
//?}