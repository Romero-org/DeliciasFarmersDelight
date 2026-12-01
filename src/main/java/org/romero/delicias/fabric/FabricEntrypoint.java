package org.romero.delicias.fabric;

//? fabric {
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.fabricmc.fabric.api.registry.CompostingChanceRegistry;
import net.minecraft.advancements.critereon.EntityEquipmentPredicate;
import net.minecraft.advancements.critereon.EntityFlagsPredicate;
import net.minecraft.advancements.critereon.EntityPredicate;
import net.minecraft.advancements.critereon.ItemPredicate;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.predicates.LootItemEntityPropertyCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceWithEnchantedBonusCondition;
import org.romero.delicias.common.reg.DeliciasItems;
import org.romero.delicias.common.reg.DeliciasWorldgen;
import vectorwing.farmersdelight.common.tag.ModTags;

public class FabricEntrypoint implements ModInitializer {

    private static final ResourceKey<LootTable> SQUID_LOOT_TABLE_ID = vanillaLootKey("entities/squid");
    private static final ResourceKey<LootTable> GLOW_SQUID_LOOT_TABLE_ID = vanillaLootKey("entities/glow_squid");

    private static ResourceKey<LootTable> vanillaLootKey(String path) {
        return ResourceKey.create(Registries.LOOT_TABLE, ResourceLocation.withDefaultNamespace(path));
    }

    @Override
    public void onInitialize() {
        // https://github.com/MehVahdJukaar/FarmersDelightRefabricated/blob/f2ebb75a078264b9b3d90e6fbcb2c5f637759604/src/main/java/vectorwing/farmersdelight/refabricated/LootModificationEvents.java#L158
        LootTableEvents.MODIFY.register((key, tableBuilder, source, registries) -> {
            if (source.isBuiltin()) {
                if (SQUID_LOOT_TABLE_ID == key || GLOW_SQUID_LOOT_TABLE_ID == key) {
                    tableBuilder.withPool(LootPool.lootPool().add(LootItem.lootTableItem(DeliciasItems.CALAMARI)
                            .when(LootItemEntityPropertyCondition.hasProperties(LootContext.EntityTarget.ATTACKER, EntityPredicate.Builder.entity().equipment(
                                            EntityEquipmentPredicate.Builder.equipment().mainhand(ItemPredicate.Builder.item().of(ModTags.Items.KNIVES))
                                    )).and(LootItemEntityPropertyCondition.hasProperties(LootContext.EntityTarget.THIS, EntityPredicate.Builder.entity().flags(EntityFlagsPredicate.Builder.flags().setOnFire(false))))
                                    .and(LootItemRandomChanceWithEnchantedBonusCondition.randomChanceAndLootingBoost(registries, 0.5F, 0.1F)))));
                }
            }
        });

        registerCompostables();
        registerBiomeModifications();
    }

    private static void registerCompostables() {
        CompostingChanceRegistry.INSTANCE.add(DeliciasItems.RED_GRAPES, 0.5F);
        CompostingChanceRegistry.INSTANCE.add(DeliciasItems.WHITE_GRAPES, 0.5F);
        CompostingChanceRegistry.INSTANCE.add(DeliciasItems.WILD_GARLIC, 0.65F);
        CompostingChanceRegistry.INSTANCE.add(DeliciasItems.GARLIC, 0.65F);
        CompostingChanceRegistry.INSTANCE.add(DeliciasItems.OLIVES, 0.65F);
        CompostingChanceRegistry.INSTANCE.add(DeliciasItems.RAISINS, 0.5F);
        CompostingChanceRegistry.INSTANCE.add(DeliciasItems.ROSEMARY, 0.3F);
        CompostingChanceRegistry.INSTANCE.add(DeliciasItems.ROSE, 0.65F);
        CompostingChanceRegistry.INSTANCE.add(DeliciasItems.OLIVE_SAPLING, 0.3F);
    }

    private static void registerBiomeModifications() {
        // Wild garlic in meadows
        BiomeModifications.addFeature(BiomeSelectors.includeByKey(Biomes.MEADOW),
                GenerationStep.Decoration.VEGETAL_DECORATION, DeliciasWorldgen.PATCH_WILD_GARLIC_PLACED);

        // Wild grapes: red in forests and rivers, white in jungles and rivers
        BiomeModifications.addFeature(BiomeSelectors.tag(BiomeTags.IS_FOREST).or(BiomeSelectors.tag(BiomeTags.IS_RIVER)),
                GenerationStep.Decoration.VEGETAL_DECORATION, DeliciasWorldgen.WILD_RED_GRAPES_PLACED);
        BiomeModifications.addFeature(BiomeSelectors.tag(BiomeTags.IS_JUNGLE).or(BiomeSelectors.tag(BiomeTags.IS_RIVER)),
                GenerationStep.Decoration.VEGETAL_DECORATION, DeliciasWorldgen.WILD_WHITE_GRAPES_PLACED);

        // Olive trees in warm biomes
        BiomeModifications.addFeature(BiomeSelectors.tag(BiomeTags.IS_SAVANNA)
                        .or(BiomeSelectors.tag(BiomeTags.IS_JUNGLE))
                        .or(BiomeSelectors.tag(BiomeTags.IS_BADLANDS))
                        .or(BiomeSelectors.includeByKey(Biomes.DESERT)),
                GenerationStep.Decoration.VEGETAL_DECORATION, DeliciasWorldgen.OLIVE_TREE_PLACED);
    }
}
//?}