package org.romero.delicias.common.reg;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import org.romero.delicias.DeliciasFD;
import org.romero.delicias.common.recipe.KeepShapelessRecipe;

public final class DeliciasRecipeSerializers {

    public static final RecipeSerializer<KeepShapelessRecipe> KEEP_SHAPELESS = Registry.register(
            BuiltInRegistries.RECIPE_SERIALIZER, DeliciasFD.id("keep_shapeless"), new KeepShapelessRecipe.Serializer());

    private DeliciasRecipeSerializers() {}

    public static void init() {
    }
}
