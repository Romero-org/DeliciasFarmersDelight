package org.romero.delicias.common.reg;

import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import org.romero.delicias.DeliciasFD;

public final class DeliciasItemTags {

    public static final TagKey<Item> GRAPES = create("grapes");

    private DeliciasItemTags() {}

    private static TagKey<Item> create(String name) {
        return TagKey.create(Registries.ITEM, DeliciasFD.id(name));
    }
}
