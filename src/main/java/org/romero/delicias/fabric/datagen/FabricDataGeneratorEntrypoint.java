package org.romero.delicias.fabric.datagen;

//? fabric {
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import org.romero.delicias.fabric.datagen.provider.DeliciasBlockStateProvider;
import org.romero.delicias.fabric.datagen.provider.DeliciasBlockTagsProvider;
import org.romero.delicias.fabric.datagen.provider.DeliciasItemTagsProvider;import org.romero.delicias.fabric.datagen.provider.DeliciasRecipeProvider;

public class FabricDataGeneratorEntrypoint implements DataGeneratorEntrypoint {

    @Override
    public void onInitializeDataGenerator(FabricDataGenerator generator) {
        final FabricDataGenerator.Pack pack = generator.createPack();

        pack.addProvider(DeliciasBlockStateProvider::new);
        pack.addProvider(DeliciasBlockTagsProvider::new);
        pack.addProvider(DeliciasItemTagsProvider::new);
        pack.addProvider(DeliciasRecipeProvider::new);
    }

}
//?}

