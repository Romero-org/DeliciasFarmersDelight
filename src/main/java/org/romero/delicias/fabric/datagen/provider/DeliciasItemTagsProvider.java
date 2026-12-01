package org.romero.delicias.fabric.datagen.provider;

//? fabric {
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import org.romero.delicias.common.reg.DeliciasItemTags;
import org.romero.delicias.common.reg.ids.DeliciasBlockItemIds;
import org.romero.delicias.common.reg.ids.DeliciasItemIds;
import vectorwing.farmersdelight.common.tag.ModTags;

import java.util.concurrent.CompletableFuture;

public final class DeliciasItemTagsProvider extends FabricTagProvider.ItemTagProvider {

    private static final TagKey<Item> CROPS_GARLIC = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "crops/garlic"));
    private static final TagKey<Item> VEGETABLES = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "vegetables"));
    private static final TagKey<Item> FRUITS_GRAPES = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "fruits/grapes"));

    public DeliciasItemTagsProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider wrapperLookup) {
        tag(DeliciasItemTags.GRAPES)
                .add(DeliciasBlockItemIds.RED_GRAPES.item())
                .add(DeliciasBlockItemIds.WHITE_GRAPES.item());
        tag(FRUITS_GRAPES)
                .add(DeliciasBlockItemIds.RED_GRAPES.item())
                .add(DeliciasBlockItemIds.WHITE_GRAPES.item());
        tag(CROPS_GARLIC)
                .add(DeliciasBlockItemIds.GARLIC_CROP.item())
                .add(DeliciasBlockItemIds.WILD_GARLIC.item());
        tag(VEGETABLES)
                .add(DeliciasBlockItemIds.GARLIC_CROP.item())
                .add(DeliciasBlockItemIds.WILD_GARLIC.item());
        tag(DeliciasItemTags.WINES)
                .add(DeliciasItemIds.RED_WINE)
                .add(DeliciasItemIds.WHITE_WINE)
                .add(DeliciasItemIds.ROSE_WINE)
                .add(DeliciasItemIds.CIDER)
                .add(DeliciasItemIds.CAVA)
                .add(DeliciasItemIds.GRAPE_JUICE)
                .add(DeliciasItemIds.SANGRIA);
        tag(DeliciasItemTags.OLIVE_LOGS)
                .add(DeliciasBlockItemIds.OLIVE_LOG.item())
                .add(DeliciasBlockItemIds.STRIPPED_OLIVE_LOG.item())
                .add(DeliciasBlockItemIds.OLIVE_WOOD.item())
                .add(DeliciasBlockItemIds.STRIPPED_OLIVE_WOOD.item());
        tag(ItemTags.SMALL_FLOWERS)
                .add(DeliciasBlockItemIds.WILD_GARLIC.item())
                .add(DeliciasBlockItemIds.ROSEMARY.item())
                .add(DeliciasBlockItemIds.ROSE.item());
        tag(ModTags.Items.WILD_CROPS)
                .add(DeliciasBlockItemIds.WILD_GARLIC.item());
    }
}
//?}