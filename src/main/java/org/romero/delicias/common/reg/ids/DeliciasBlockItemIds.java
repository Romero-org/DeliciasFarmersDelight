package org.romero.delicias.common.reg.ids;

import org.romero.delicias.DeliciasFD;
import org.romero.delicias.common.util.BlockItemId;

public final class DeliciasBlockItemIds {

    public static final BlockItemId WILD_GARLIC = create("wild_garlic");
    public static final BlockItemId GARLIC_CROP = create("garlics", "garlic");
    public static final BlockItemId ROSEMARY = create("rosemary");
    public static final BlockItemId ROSE = create("rose");
    public static final BlockItemId RED_GRAPES = create("red_grape_vine", "red_grapes");
    public static final BlockItemId WHITE_GRAPES = create("white_grape_vine", "white_grapes");

    public static final BlockItemId HAM_STAND = create("ham_stand");
    public static final BlockItemId TRELLIS = create("trellis");
    public static final BlockItemId WINE_RACK = create("wine_rack");
    public static final BlockItemId GLASS_CUP = create("glass_cup");

    public static final BlockItemId OLIVE_SACK = create("olive_sack");
    public static final BlockItemId GARLIC_CRATE = create("garlic_crate");
    public static final BlockItemId RED_GRAPE_CRATE = create("red_grape_crate");
    public static final BlockItemId WHITE_GRAPE_CRATE = create("white_grape_crate");

    public static final BlockItemId OLIVE_LOG = create("olive_log");
    public static final BlockItemId STRIPPED_OLIVE_LOG = create("stripped_olive_log");
    public static final BlockItemId OLIVE_WOOD = create("olive_wood");
    public static final BlockItemId STRIPPED_OLIVE_WOOD = create("stripped_olive_wood");
    public static final BlockItemId OLIVE_PLANKS = create("olive_planks");
    public static final BlockItemId OLIVE_DOOR = create("olive_door");
    public static final BlockItemId OLIVE_TRAPDOOR = create("olive_trapdoor");
    public static final BlockItemId OLIVE_BOOKSHELF = create("olive_bookshelf");
    public static final BlockItemId OLIVE_CABINET = create("olive_cabinet");
    public static final BlockItemId OLIVE_LEAVES = create("olive_leaves");
    public static final BlockItemId OLIVE_SAPLING = create("olive_sapling");

    private DeliciasBlockItemIds() {}

    private static BlockItemId create(String blockName, String itemName) {
        return BlockItemId.create(DeliciasFD.id(blockName), DeliciasFD.id(itemName));
    }

    private static BlockItemId create(String name) {
        return BlockItemId.create(DeliciasFD.id(name), DeliciasFD.id(name));
    }
}
