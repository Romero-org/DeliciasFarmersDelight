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

    private DeliciasBlockItemIds() {}

    private static BlockItemId create(String blockName, String itemName) {
        return BlockItemId.create(DeliciasFD.id(blockName), DeliciasFD.id(itemName));
    }

    private static BlockItemId create(String name) {
        return BlockItemId.create(DeliciasFD.id(name), DeliciasFD.id(name));
    }
}
