package org.romero.delicias.fabric.datagen.provider;

//? fabric {
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import org.romero.delicias.DeliciasFD;
import org.romero.delicias.common.reg.DeliciasItemTags;
import org.romero.delicias.common.reg.DeliciasItems;
import vectorwing.farmersdelight.client.recipebook.CookingPotRecipeBookTab;
import vectorwing.farmersdelight.common.registry.ModItems;
import vectorwing.farmersdelight.common.tag.ModTags;
import vectorwing.farmersdelight.data.builder.CookingPotRecipeBuilder;
import vectorwing.farmersdelight.data.builder.CuttingBoardRecipeBuilder;
import vectorwing.farmersdelight.data.recipe.CookingRecipes;

import java.util.concurrent.CompletableFuture;

public final class DeliciasRecipeProvider extends FabricRecipeProvider {

    public DeliciasRecipeProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    public void buildRecipes(RecipeOutput exporter) {
        CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(DeliciasItems.WILD_GARLIC), Ingredient.of(ModTags.Items.KNIVES),
                        DeliciasItems.GARLIC)
                .addResult(Items.LIGHT_GRAY_DYE, 2)
                .addResultWithChance(Items.LIME_DYE, 0.5f)
                .save(exporter);

        // Olive oil is more efficient from olives than from sunflowers
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, DeliciasItems.OIL_BOTTLE, 2)
                .requires(Items.GLASS_BOTTLE)
                .requires(DeliciasItems.OLIVES, 2)
                .unlockedBy(getHasName(DeliciasItems.OLIVES), has(DeliciasItems.OLIVES))
                .save(exporter);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, DeliciasItems.OIL_BOTTLE)
                .requires(Items.GLASS_BOTTLE)
                .requires(Items.SUNFLOWER, 4)
                .unlockedBy(getHasName(Items.SUNFLOWER), has(Items.SUNFLOWER))
                .save(exporter, DeliciasFD.id("oil_bottle_from_sunflowers"));

        SimpleCookingRecipeBuilder.smelting(Ingredient.of(DeliciasItemTags.GRAPES), RecipeCategory.FOOD,
                        DeliciasItems.RAISINS, 0.35F, 200)
                .unlockedBy("has_grape", has(DeliciasItemTags.GRAPES))
                .save(exporter);
        SimpleCookingRecipeBuilder.smoking(Ingredient.of(DeliciasItemTags.GRAPES), RecipeCategory.FOOD,
                        DeliciasItems.RAISINS, 0.35F, 100)
                .unlockedBy("has_grape", has(DeliciasItemTags.GRAPES))
                .save(exporter, DeliciasFD.id("raisins_smoking"));
        SimpleCookingRecipeBuilder.campfireCooking(Ingredient.of(DeliciasItemTags.GRAPES), RecipeCategory.FOOD,
                        DeliciasItems.RAISINS, 0.35F, 600)
                .unlockedBy("has_grape", has(DeliciasItemTags.GRAPES))
                .save(exporter, DeliciasFD.id("raisins_campfire"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, DeliciasItems.RAISIN_BREAD)
                .requires(DeliciasItems.RAISINS)
                .requires(Items.WHEAT, 2)
                .unlockedBy("has_grape", has(DeliciasItemTags.GRAPES))
                .save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, DeliciasItems.GARLIC_BREAD)
                .requires(Items.BREAD)
                .requires(DeliciasItems.GARLIC, 2)
                .unlockedBy(getHasName(Items.BREAD), has(Items.BREAD))
                .unlockedBy(getHasName(DeliciasItems.GARLIC), has(DeliciasItems.GARLIC))
                .save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, DeliciasItems.ALIOLI)
                .requires(DeliciasItems.GARLIC)
                .requires(Items.EGG)
                .requires(DeliciasItems.OIL_BOTTLE)
                .requires(Items.BOWL)
                .unlockedBy(getHasName(DeliciasItems.GARLIC), has(DeliciasItems.GARLIC))
                .unlockedBy(getHasName(Items.EGG), has(Items.EGG))
                .unlockedBy(getHasName(DeliciasItems.OIL_BOTTLE), has(DeliciasItems.OIL_BOTTLE))
                .save(exporter);

        CookingPotRecipeBuilder.cookingPotRecipe(DeliciasItems.CHORIZO, 1, CookingRecipes.FAST_COOKING, CookingRecipes.SMALL_EXP, Items.PORKCHOP)
                .addIngredient(DeliciasItems.GARLIC)
                .addIngredient(Items.REDSTONE)
                .unlockedBy(getHasName(DeliciasItems.GARLIC), has(DeliciasItems.GARLIC))
                .setRecipeBookTab(CookingPotRecipeBookTab.MISC)
                .save(exporter);
        CookingPotRecipeBuilder.cookingPotRecipe(DeliciasItems.MORCILLA, 1, CookingRecipes.FAST_COOKING, CookingRecipes.SMALL_EXP, Items.PORKCHOP)
                .addIngredient(ModItems.RICE.get())
                .addIngredient(ModItems.ONION.get())
                .addIngredient(DeliciasItems.BLOOD_BOTTLE)
                .unlockedByAnyIngredient(DeliciasItems.GARLIC, DeliciasItems.BLOOD_BOTTLE)
                .setRecipeBookTab(CookingPotRecipeBookTab.MISC)
                .save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, DeliciasItems.CROQUETTE)
                .requires(Items.WHEAT)
                .requires(Items.EGG)
                .requires(ModItems.MILK_BOTTLE.get())
                .requires(ModItems.SALMON_SLICE.get())
                .unlockedBy(getHasName(ModItems.SALMON_SLICE.get()), has(ModItems.SALMON_SLICE.get()))
                .unlockedBy(getHasName(Items.EGG), has(Items.EGG))
                .save(exporter, DeliciasFD.id("croquette_with_salmon"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, DeliciasItems.CROQUETTE)
                .requires(Items.WHEAT)
                .requires(Items.EGG)
                .requires(ModItems.MILK_BOTTLE.get())
                .requires(ModItems.COD_SLICE.get())
                .unlockedBy(getHasName(ModItems.COD_SLICE.get()), has(ModItems.COD_SLICE.get()))
                .unlockedBy(getHasName(Items.EGG), has(Items.EGG))
                .save(exporter, DeliciasFD.id("croquette_with_cod"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, DeliciasItems.CROQUETTE)
                .requires(Items.WHEAT)
                .requires(Items.EGG)
                .requires(ModItems.MILK_BOTTLE.get())
                .requires(ModItems.BACON.get())
                .unlockedBy(getHasName(ModItems.BACON.get()), has(ModItems.BACON.get()))
                .unlockedBy(getHasName(Items.EGG), has(Items.EGG))
                .save(exporter, DeliciasFD.id("croquette_with_bacon"));

        CookingPotRecipeBuilder.cookingPotRecipe(DeliciasItems.POTATO_TORTILLA, 1, CookingRecipes.NORMAL_COOKING, CookingRecipes.MEDIUM_EXP)
                .addIngredient(Items.POTATO, 3)
                .addIngredient(ModItems.ONION.get())
                .addIngredient(Items.EGG)
                .addIngredient(DeliciasItems.OIL_BOTTLE)
                .unlockedByAnyIngredient(Items.POTATO, ModItems.ONION.get(), Items.EGG, DeliciasItems.OIL_BOTTLE)
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(exporter);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, DeliciasItems.POTATO_TORTILLA)
                .requires(DeliciasItems.POTATO_TORTILLA_SLICE, 4)
                .unlockedBy(getHasName(DeliciasItems.POTATO_TORTILLA_SLICE), has(DeliciasItems.POTATO_TORTILLA_SLICE))
                .save(exporter);
        CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(DeliciasItems.POTATO_TORTILLA), Ingredient.of(ModTags.Items.KNIVES),
                        DeliciasItems.POTATO_TORTILLA_SLICE, 4)
                .unlockedBy(getHasName(DeliciasItems.POTATO_TORTILLA), has(DeliciasItems.POTATO_TORTILLA))
                .save(exporter);

        CookingPotRecipeBuilder.cookingPotRecipe(DeliciasItems.CHORIZO_TORTILLA, 1, CookingRecipes.NORMAL_COOKING, CookingRecipes.MEDIUM_EXP)
                .addIngredient(Items.POTATO, 3)
                .addIngredient(DeliciasItems.CHORIZO)
                .addIngredient(Items.EGG)
                .addIngredient(DeliciasItems.OIL_BOTTLE)
                .unlockedByAnyIngredient(Items.POTATO, DeliciasItems.CHORIZO, Items.EGG, DeliciasItems.OIL_BOTTLE)
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(exporter);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, DeliciasItems.CHORIZO_TORTILLA)
                .requires(DeliciasItems.CHORIZO_TORTILLA_SLICE, 4)
                .unlockedBy(getHasName(DeliciasItems.CHORIZO_TORTILLA_SLICE), has(DeliciasItems.CHORIZO_TORTILLA_SLICE))
                .save(exporter);
        CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(DeliciasItems.CHORIZO_TORTILLA), Ingredient.of(ModTags.Items.KNIVES),
                        DeliciasItems.CHORIZO_TORTILLA_SLICE, 4)
                .unlockedBy(getHasName(DeliciasItems.CHORIZO_TORTILLA), has(DeliciasItems.CHORIZO_TORTILLA))
                .save(exporter);

        CookingPotRecipeBuilder.cookingPotRecipe(DeliciasItems.CHIPIRONES, 1, CookingRecipes.SLOW_COOKING, CookingRecipes.LARGE_EXP, Items.BOWL)
                .addIngredient(Items.WHEAT)
                .addIngredient(DeliciasItems.CALAMARI, 2)
                .addIngredient(Items.EGG)
                .unlockedByAnyIngredient(Items.WHEAT, DeliciasItems.CALAMARI, Items.EGG)
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(exporter);

        CookingPotRecipeBuilder.cookingPotRecipe(DeliciasItems.FIDEUA, 1, CookingRecipes.SLOW_COOKING, CookingRecipes.LARGE_EXP, DeliciasItems.ALIOLI)
                .addIngredient(ModItems.RAW_PASTA.get())
                .addIngredient(ModItems.COD_SLICE.get())
                .addIngredient(DeliciasItems.CALAMARI)
                .addIngredient(Items.REDSTONE)
                .unlockedByAnyIngredient(ModItems.RAW_PASTA.get(), ModItems.COD_SLICE.get(), DeliciasItems.CALAMARI, Items.REDSTONE)
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(exporter);

        CookingPotRecipeBuilder.cookingPotRecipe(DeliciasItems.BLACK_RICE, 1, CookingRecipes.SLOW_COOKING, CookingRecipes.LARGE_EXP, ModItems.COOKED_RICE.get())
                .addIngredient(Items.INK_SAC)
                .addIngredient(DeliciasItems.GARLIC)
                .addIngredient(DeliciasItems.CALAMARI)
                .unlockedByAnyIngredient(Items.INK_SAC, DeliciasItems.GARLIC, DeliciasItems.CALAMARI)
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, DeliciasItems.GAZPACHO)
                .requires(ModItems.TOMATO_SAUCE.get())
                .requires(Items.BREAD)
                .requires(DeliciasItems.GARLIC)
                .requires(DeliciasItems.OIL_BOTTLE)
                .unlockedBy(getHasName(ModItems.TOMATO_SAUCE.get()), has(ModItems.TOMATO_SAUCE.get()))
                .unlockedBy(getHasName(Items.BREAD), has(Items.BREAD))
                .unlockedBy(getHasName(DeliciasItems.GARLIC), has(DeliciasItems.GARLIC))
                .unlockedBy(getHasName(DeliciasItems.OIL_BOTTLE), has(DeliciasItems.OIL_BOTTLE))
                .save(exporter);

        CookingPotRecipeBuilder.cookingPotRecipe(DeliciasItems.PAELLA, 1, CookingRecipes.SLOW_COOKING, CookingRecipes.LARGE_EXP, ModItems.SKILLET.get())
                .addIngredient(ModItems.RICE.get(), 2)
                .addIngredient(Items.REDSTONE)
                .addIngredient(ModItems.COD_SLICE.get())
                .addIngredient(ModItems.TOMATO.get())
                .addIngredient(DeliciasItems.CALAMARI)
                .unlockedByAnyIngredient(ModItems.RICE.get(), Items.REDSTONE, ModItems.COD_SLICE.get(), ModItems.TOMATO.get(), DeliciasItems.CALAMARI)
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(exporter);

        CookingPotRecipeBuilder.cookingPotRecipe(DeliciasItems.BRAVA_POTATOES, 1, CookingRecipes.SLOW_COOKING, CookingRecipes.LARGE_EXP, Items.BOWL)
                .addIngredient(ModItems.TOMATO_SAUCE.get())
                .addIngredient(Items.REDSTONE)
                .addIngredient(DeliciasItems.ALIOLI)
                .addIngredient(Items.POTATO, 3)
                .unlockedByAnyIngredient(ModItems.TOMATO_SAUCE.get(), Items.REDSTONE, DeliciasItems.ALIOLI, Items.POTATO)
                .setRecipeBookTab(CookingPotRecipeBookTab.MEALS)
                .save(exporter);

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, DeliciasItems.GRAPE_JUICE)
                .requires(Ingredient.of(DeliciasItemTags.GRAPES), 2)
                .requires(Items.SUGAR)
                .requires(Items.GLASS_BOTTLE)
                .unlockedBy("has_grape", has(DeliciasItemTags.GRAPES))
                .unlockedBy(getHasName(Items.SUGAR), has(Items.SUGAR))
                .save(exporter);

        //TODO: sangria: https://app.notion.com/p/Dishes-3866a24451bd80f29132fa5591a360cc

        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, DeliciasItems.GRAPE_JAM)
                .requires(Ingredient.of(DeliciasItemTags.GRAPES), 3)
                .requires(Items.SUGAR)
                .unlockedBy("has_grape", has(DeliciasItemTags.GRAPES))
                .unlockedBy(getHasName(Items.SUGAR), has(Items.SUGAR))
                .save(exporter);

        // Bocatas. The oil bottle returns the glass bottle and the chipirones return
        // the bowl automatically through their crafting remainders.
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, DeliciasItems.TORTILLA_SANDWICH)
                .requires(Items.BREAD)
                .requires(DeliciasItems.POTATO_TORTILLA_SLICE, 2)
                .unlockedBy(getHasName(DeliciasItems.POTATO_TORTILLA_SLICE), has(DeliciasItems.POTATO_TORTILLA_SLICE))
                .save(exporter);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, DeliciasItems.HAM_SANDWICH)
                .requires(Items.BREAD)
                .requires(DeliciasItems.HAM_SLICE)
                .requires(DeliciasItems.OIL_BOTTLE)
                .unlockedBy(getHasName(DeliciasItems.HAM_SLICE), has(DeliciasItems.HAM_SLICE))
                .save(exporter);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.FOOD, DeliciasItems.CALAMARI_SANDWICH)
                .requires(Items.BREAD)
                .requires(DeliciasItems.CHIPIRONES)
                .unlockedBy(getHasName(DeliciasItems.CHIPIRONES), has(DeliciasItems.CHIPIRONES))
                .save(exporter);

        // Compacted storage blocks
        nineByOne(DeliciasItems.GARLIC, DeliciasItems.GARLIC_CRATE, exporter);
        nineByOne(DeliciasItems.OLIVES, DeliciasItems.OLIVE_SACK, exporter);
        nineByOne(DeliciasItems.RED_GRAPES, DeliciasItems.RED_GRAPE_CRATE, exporter);
        nineByOne(DeliciasItems.WHITE_GRAPES, DeliciasItems.WHITE_GRAPE_CRATE, exporter);

        // Olive wood set
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, DeliciasItems.OLIVE_PLANKS, 4)
                .requires(DeliciasItemTags.OLIVE_LOGS)
                .unlockedBy("has_olive_log", has(DeliciasItemTags.OLIVE_LOGS))
                .save(exporter);
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, DeliciasItems.OLIVE_DOOR, 3)
                .pattern("##").pattern("##").pattern("##")
                .define('#', DeliciasItems.OLIVE_PLANKS)
                .unlockedBy(getHasName(DeliciasItems.OLIVE_PLANKS), has(DeliciasItems.OLIVE_PLANKS))
                .save(exporter);
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, DeliciasItems.OLIVE_TRAPDOOR, 2)
                .pattern("###").pattern("###")
                .define('#', DeliciasItems.OLIVE_PLANKS)
                .unlockedBy(getHasName(DeliciasItems.OLIVE_PLANKS), has(DeliciasItems.OLIVE_PLANKS))
                .save(exporter);
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, DeliciasItems.OLIVE_BOOKSHELF)
                .pattern("###").pattern("BBB").pattern("###")
                .define('#', DeliciasItems.OLIVE_PLANKS)
                .define('B', Items.BOOK)
                .unlockedBy(getHasName(DeliciasItems.OLIVE_PLANKS), has(DeliciasItems.OLIVE_PLANKS))
                .save(exporter);
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, DeliciasItems.OLIVE_CABINET)
                .pattern("###").pattern("# #").pattern("###")
                .define('#', DeliciasItems.OLIVE_PLANKS)
                .unlockedBy(getHasName(DeliciasItems.OLIVE_PLANKS), has(DeliciasItems.OLIVE_PLANKS))
                .save(exporter);

        // Trellis: the primary way to farm grapes
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, DeliciasItems.TRELLIS, 2)
                .pattern("# #").pattern("###").pattern("# #")
                .define('#', ItemTags.PLANKS)
                .unlockedBy("has_planks", has(ItemTags.PLANKS))
                .save(exporter);
    }

    private static void nineByOne(ItemLike item, ItemLike block, RecipeOutput exporter) {
        String blockName = BuiltInRegistries.ITEM.getKey(block.asItem()).getPath();
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, block, 1)
                .requires(item, 9)
                .unlockedBy(getHasName(item), has(item))
                .save(exporter, DeliciasFD.id(blockName + "_from_item"));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, item, 9)
                .requires(block)
                .unlockedBy(getHasName(block), has(block))
                .save(exporter, DeliciasFD.id(blockName + "_from_block"));
    }
}

//?}