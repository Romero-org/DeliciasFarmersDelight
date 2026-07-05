package org.romero.delicias.fabric.datagen.provider;

//? fabric {
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.ItemTags;
import org.romero.delicias.common.reg.DeliciasItemTags;
import org.romero.delicias.common.reg.ids.DeliciasBlockItemIds;
import vectorwing.farmersdelight.common.tag.ModTags;

import java.util.concurrent.CompletableFuture;

public final class DeliciasItemTagsProvider extends FabricTagProvider.ItemTagProvider {

    public DeliciasItemTagsProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider wrapperLookup) {
        tag(DeliciasItemTags.GRAPES)
                .add(DeliciasBlockItemIds.RED_GRAPES.item())
                .add(DeliciasBlockItemIds.WHITE_GRAPES.item());
        tag(ItemTags.SMALL_FLOWERS)
                .add(DeliciasBlockItemIds.WILD_GARLIC.item())
                .add(DeliciasBlockItemIds.ROSEMARY.item())
                .add(DeliciasBlockItemIds.ROSE.item());
        tag(ModTags.Items.WILD_CROPS)
                .add(DeliciasBlockItemIds.WILD_GARLIC.item());
    }
}
//?}