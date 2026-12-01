package org.romero.delicias.common.recipe;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.ShapelessRecipe;
import org.romero.delicias.common.reg.DeliciasRecipeSerializers;

import java.util.List;

public class KeepShapelessRecipe extends ShapelessRecipe {

    private final ItemStack resultStack;
    private final List<Ingredient> keep;

    public KeepShapelessRecipe(String group, CraftingBookCategory category, ItemStack result, List<Ingredient> ingredients, List<Ingredient> keep) {
        super(group, category, result, NonNullList.of(Ingredient.EMPTY, ingredients.toArray(Ingredient[]::new)));
        this.resultStack = result;
        this.keep = keep;
    }

    @Override
    public ItemStack getResultItem(HolderLookup.Provider registries) {
        return resultStack;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return DeliciasRecipeSerializers.KEEP_SHAPELESS;
    }

    @Override
    public NonNullList<ItemStack> getRemainingItems(CraftingInput input) {
        NonNullList<ItemStack> remaining = NonNullList.withSize(input.size(), ItemStack.EMPTY);
        for (int i = 0; i < input.size(); i++) {
            ItemStack stack = input.getItem(i);
            if (stack.isEmpty()) {
                continue;
            }
            boolean keepStack = false;
            for (Ingredient kept : keep) {
                if (kept.test(stack)) {
                    keepStack = true;
                    break;
                }
            }
            remaining.set(i, keepStack ? stack.copy() : stack.getRecipeRemainder());
        }
        return remaining;
    }

    public static class Serializer implements RecipeSerializer<KeepShapelessRecipe> {
        private static final StreamCodec<RegistryFriendlyByteBuf, List<Ingredient>> INGREDIENT_LIST_STREAM_CODEC =
                Ingredient.CONTENTS_STREAM_CODEC.apply(ByteBufCodecs.list());

        public static final MapCodec<KeepShapelessRecipe> CODEC = RecordCodecBuilder.mapCodec(inst -> inst.group(
                Codec.STRING.optionalFieldOf("group", "").forGetter(KeepShapelessRecipe::getGroup),
                CraftingBookCategory.CODEC.optionalFieldOf("category", CraftingBookCategory.MISC).forGetter(KeepShapelessRecipe::category),
                ItemStack.CODEC.fieldOf("result").forGetter(r -> r.resultStack),
                Ingredient.CODEC_NONEMPTY.listOf().fieldOf("ingredients").forGetter(r -> List.copyOf(r.getIngredients())),
                Ingredient.CODEC_NONEMPTY.listOf().fieldOf("keep").forGetter(r -> r.keep)
        ).apply(inst, KeepShapelessRecipe::new));

        public static final StreamCodec<RegistryFriendlyByteBuf, KeepShapelessRecipe> STREAM_CODEC = StreamCodec.of(
                (buf, recipe) -> {
                    buf.writeUtf(recipe.getGroup());
                    buf.writeEnum(recipe.category());
                    ItemStack.STREAM_CODEC.encode(buf, recipe.resultStack);
                    INGREDIENT_LIST_STREAM_CODEC.encode(buf, recipe.getIngredients());
                    INGREDIENT_LIST_STREAM_CODEC.encode(buf, recipe.keep);
                },
                buf -> new KeepShapelessRecipe(
                        buf.readUtf(),
                        buf.readEnum(CraftingBookCategory.class),
                        ItemStack.STREAM_CODEC.decode(buf),
                        INGREDIENT_LIST_STREAM_CODEC.decode(buf),
                        INGREDIENT_LIST_STREAM_CODEC.decode(buf))
        );

        @Override
        public MapCodec<KeepShapelessRecipe> codec() {
            return CODEC;
        }

        @Override
        public StreamCodec<RegistryFriendlyByteBuf, KeepShapelessRecipe> streamCodec() {
            return STREAM_CODEC;
        }
    }
}
