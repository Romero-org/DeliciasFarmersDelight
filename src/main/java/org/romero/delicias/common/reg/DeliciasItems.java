package org.romero.delicias.common.reg;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import org.romero.delicias.common.reg.ids.DeliciasBlockItemIds;
import org.romero.delicias.common.reg.ids.DeliciasItemIds;
import org.romero.delicias.common.util.BlockItemId;
import vectorwing.farmersdelight.common.item.ConsumableItem;
import vectorwing.farmersdelight.common.item.DrinkableItem;
import vectorwing.farmersdelight.common.registry.ModItems;

import java.util.function.BiFunction;
import java.util.function.Function;
import java.util.function.UnaryOperator;

public final class DeliciasItems {
    
    public static final Item RED_GRAPES = registerItem(DeliciasBlockItemIds.RED_GRAPES, createBlockItemWithCustomItemName(DeliciasBlocks.RED_GRAPE_VINE), ModItems.foodItem(DeliciasFoodProperties.GRAPES));

    public static final Item WHITE_GRAPES = registerItem(DeliciasBlockItemIds.WHITE_GRAPES, createBlockItemWithCustomItemName(DeliciasBlocks.WHITE_GRAPE_VINE), ModItems.foodItem(DeliciasFoodProperties.GRAPES));

    public static final Item WILD_GARLIC = registerBlock(DeliciasBlockItemIds.WILD_GARLIC, DeliciasBlocks.WILD_GARLIC);

    public static final Item GARLIC = registerItem(DeliciasBlockItemIds.GARLIC_CROP, createBlockItemWithCustomItemName(DeliciasBlocks.GARLIC), ModItems.foodItem(DeliciasFoodProperties.GARLIC));

    public static final Item OLIVES = registerItem(DeliciasItemIds.OLIVES, ModItems.foodItem(DeliciasFoodProperties.OLIVES));

    public static final Item OIL_BOTTLE = registerItem(DeliciasItemIds.OIL_BOTTLE, (props) -> new DrinkableItem(props, true, false), ModItems.drinkItem().food(DeliciasFoodProperties.OIL_BOTTLE));

    public static final Item BLOOD_BOTTLE = registerItem(DeliciasItemIds.BLOOD_BOTTLE, (props) -> new DrinkableItem(props, true, false), ModItems.drinkItem().food(DeliciasFoodProperties.BLOOD_BOTTLE));

    public static final Item CALAMARI = registerItem(DeliciasItemIds.CALAMARI, ModItems.foodItem(DeliciasFoodProperties.CALAMARI));

    public static final Item RAISINS = registerItem(DeliciasItemIds.RAISINS, ModItems.foodItem(DeliciasFoodProperties.RAISINS));

    public static final Item RAISIN_BREAD = registerItem(DeliciasItemIds.RAISIN_BREAD, ModItems.foodItem(DeliciasFoodProperties.RAISIN_BREAD));

    public static final Item GARLIC_BREAD = registerItem(DeliciasItemIds.GARLIC_BREAD, ModItems.foodItem(DeliciasFoodProperties.GARLIC_BREAD));

    public static final Item ALIOLI = registerItem(DeliciasItemIds.ALIOLI, DrinkableItem::new, ModItems.bowlFoodItem(DeliciasFoodProperties.ALIOLI));

    public static final Item CHORIZO = registerItem(DeliciasItemIds.CHORIZO, ModItems.foodItem(DeliciasFoodProperties.CHORIZO));

    public static final Item MORCILLA = registerItem(DeliciasItemIds.MORCILLA, ModItems.foodItem(DeliciasFoodProperties.MORCILLA));

    public static final Item CROQUETTE = registerItem(DeliciasItemIds.CROQUETTE, ModItems.foodItem(DeliciasFoodProperties.CROQUETTES));

    //Placeable
    public static final Item POTATO_TORTILLA = registerItem(DeliciasItemIds.POTATO_TORTILLA);

    public static final Item POTATO_TORTILLA_SLICE = registerItem(DeliciasItemIds.POTATO_TORTILLA_SLICE, ModItems.foodItem(DeliciasFoodProperties.POTATO_TORTILLA_SLICE));

    //Placeable
    public static final Item CHORIZO_TORTILLA = registerItem(DeliciasItemIds.CHORIZO_TORTILLA);

    public static final Item CHORIZO_TORTILLA_SLICE = registerItem(DeliciasItemIds.CHORIZO_TORTILLA_SLICE, ModItems.foodItem(DeliciasFoodProperties.CHORIZO_TORTILLA_SLICE));

    public static final Item CHIPIRONES = registerItem(DeliciasItemIds.CHIPIRONES, ConsumableItem::new, ModItems.bowlFoodItem(DeliciasFoodProperties.CHIPIRONES));

    public static final Item FIDEUA = registerItem(DeliciasItemIds.FIDEUA, ConsumableItem::new, ModItems.bowlFoodItem(DeliciasFoodProperties.FIDEUA));

    public static final Item BLACK_RICE = registerItem(DeliciasItemIds.BLACK_RICE, ConsumableItem::new, ModItems.bowlFoodItem(DeliciasFoodProperties.BLACK_RICE));

    public static final Item GAZPACHO = registerItem(DeliciasItemIds.GAZPACHO, DrinkableItem::new, ModItems.bowlFoodItem(DeliciasFoodProperties.GAZPACHO));

    // there's big paella and small paella, need to separate them later
    public static final Item PAELLA = registerItem(DeliciasItemIds.PAELLA, ConsumableItem::new, ModItems.bowlFoodItem(DeliciasFoodProperties.PAELLA));

    // these should be placed and not like eaten with bowl
    public static final Item BRAVA_POTATOES = registerItem(DeliciasItemIds.BRAVA_POTATOES, ConsumableItem::new, ModItems.bowlFoodItem(DeliciasFoodProperties.BRAVA_POTATOES));

    public static final Item GRAPE_JUICE = registerItem(DeliciasItemIds.GRAPE_JUICE, (props) -> new DrinkableItem(props, true, false), ModItems.drinkItem().food(DeliciasFoodProperties.GRAPE_JUICE));

    public static final Item SANGRIA = registerItem(DeliciasItemIds.SANGRIA, (props) -> new DrinkableItem(props, true, false), ModItems.drinkItem().food(DeliciasFoodProperties.SANGRIA));

    public static final Item GRAPE_JAM = registerItem(DeliciasItemIds.GRAPE_JAM, DrinkableItem::new, ModItems.foodItem(DeliciasFoodProperties.GRAPE_JAM));

    public static final Item ROSEMARY = registerBlock(DeliciasBlockItemIds.ROSEMARY, DeliciasBlocks.ROSEMARY);

    public static final Item ROSE = registerBlock(DeliciasBlockItemIds.ROSE, DeliciasBlocks.ROSE);

    private DeliciasItems() {}
    
    private static Function<Item.Properties, Item> createBlockItemWithCustomItemName(final Block block) {
        return p -> new BlockItem(block, p);
    }

    private static Item registerBlock(final BlockItemId id, final Block block) {
        return registerBlock(id, block, BlockItem::new);
    }

    private static Item registerBlock(final BlockItemId id, final Block block, final Item.Properties properties) {
        return registerBlock(id, block, BlockItem::new, properties);
    }

    private static Item registerBlock(final BlockItemId id, final Block block, final UnaryOperator<Item.Properties> propertiesFunction) {
        return registerBlock(id, block, (b, p) -> new BlockItem(b, propertiesFunction.apply(p)));
    }

    private static Item registerBlock(final BlockItemId id, final Block block, final Block... alternatives) {
        Item item = registerBlock(id, block);

        for (Block alternative : alternatives) {
            Item.BY_BLOCK.put(alternative, item);
        }

        return item;
    }

    private static Item registerBlock(final BlockItemId id, final Block block, final BiFunction<Block, Item.Properties, Item> itemFactory) {
        return registerBlock(id, block, itemFactory, new Item.Properties());
    }

    private static Item registerBlock(final BlockItemId id, final Block block, final BiFunction<Block, Item.Properties, Item> itemFactory, final Item.Properties properties) {
        return registerItem(id.item(), p -> itemFactory.apply(block, p), properties);
    }

    private static Item registerItem(final ResourceKey<Item> id, final Item.Properties properties) {
        return registerItem(id, Item::new, properties);
    }

    private static Item registerItem(final ResourceKey<Item> id) {
        return registerItem(id, Item::new, new Item.Properties());
    }

    private static Item registerItem(final BlockItemId id, final Function<Item.Properties, Item> itemFactory) {
        return registerItem(id.item(), itemFactory);
    }

    private static Item registerItem(final ResourceKey<Item> id, final Function<Item.Properties, Item> itemFactory) {
        return registerItem(id, itemFactory, new Item.Properties());
    }

    private static Item registerItem(final BlockItemId id, final Function<Item.Properties, Item> itemFactory, final Item.Properties properties) {
        return registerItem(id.item(), itemFactory, properties);
    }

    private static Item registerItem(final ResourceKey<Item> id, final Function<Item.Properties, Item> itemFactory, final Item.Properties properties) {
        Item item = itemFactory.apply(properties);
        if (item instanceof BlockItem blockItem) {
            blockItem.registerBlocks(Item.BY_BLOCK, item);
        }

        return Registry.register(BuiltInRegistries.ITEM, id, item);
    }

    public static final void init() {
    }
}
