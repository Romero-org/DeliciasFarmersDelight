package org.romero.delicias.fabric.datagen.provider;

//? fabric {

import com.mojang.datafixers.util.Pair;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.models.BlockModelGenerators;
import net.minecraft.data.models.ItemModelGenerators;
import net.minecraft.data.models.blockstates.*;
import net.minecraft.data.models.model.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import org.romero.delicias.DeliciasFD;
import org.romero.delicias.common.block.GrapeVineBlock;
import org.romero.delicias.common.reg.DeliciasBlocks;
import org.romero.delicias.common.reg.DeliciasItems;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;

import static net.minecraft.data.models.BlockModelGenerators.createSimpleBlock;

public final class DeliciasBlockStateProvider extends FabricModelProvider {

    public DeliciasBlockStateProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockStateModelGenerator) {
        blockStateModelGenerator.createCrossBlockWithDefaultItem(DeliciasBlocks.WILD_GARLIC, BlockModelGenerators.TintState.NOT_TINTED);
        blockStateModelGenerator.createCrossBlockWithDefaultItem(DeliciasBlocks.ROSEMARY, BlockModelGenerators.TintState.NOT_TINTED);
        generateLonelyFlowerPot(blockStateModelGenerator, DeliciasBlocks.POTTED_ROSEMARY, DeliciasFD.id("block/rosemary_flower_pot"));
        blockStateModelGenerator.createPlant(DeliciasBlocks.ROSE, DeliciasBlocks.POTTED_ROSE, BlockModelGenerators.TintState.NOT_TINTED);
        blockStateModelGenerator.createCropBlock(DeliciasBlocks.GARLIC, BlockStateProperties.AGE_7, 0, 0, 1, 1, 2, 2, 2, 3);
        generateGrapeVine(blockStateModelGenerator, DeliciasBlocks.RED_GRAPE_VINE, new TextureMapping()
                        .put(TextureSlot.WALL, DeliciasFD.id("block/grape_vine"))
                        .put(TextureSlot.PLANT, DeliciasFD.id("block/grape_vine_branch")),
                new TextureMapping()
                        .put(TextureSlot.WALL, DeliciasFD.id("block/grape_vine_red"))
                        .put(TextureSlot.PLANT, DeliciasFD.id("block/grape_vine_branch_red")));
        generateGrapeVine(blockStateModelGenerator, DeliciasBlocks.WHITE_GRAPE_VINE, new TextureMapping()
                        .put(TextureSlot.WALL, DeliciasFD.id("block/grape_vine"))
                        .put(TextureSlot.PLANT, DeliciasFD.id("block/grape_vine_branch")),
                new TextureMapping()
                        .put(TextureSlot.WALL, DeliciasFD.id("block/grape_vine_white"))
                        .put(TextureSlot.PLANT, DeliciasFD.id("block/grape_vine_branch_white")));
    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerator) {
        itemModelGenerator.generateFlatItem(DeliciasItems.OLIVES, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(DeliciasItems.OIL_BOTTLE, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(DeliciasItems.BLOOD_BOTTLE, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(DeliciasItems.CALAMARI, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(DeliciasItems.RAISINS, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(DeliciasItems.RAISIN_BREAD, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(DeliciasItems.GARLIC_BREAD, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(DeliciasItems.ALIOLI, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(DeliciasItems.CHORIZO, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(DeliciasItems.MORCILLA, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(DeliciasItems.CROQUETTE, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(DeliciasItems.POTATO_TORTILLA, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(DeliciasItems.POTATO_TORTILLA_SLICE, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(DeliciasItems.CHORIZO_TORTILLA, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(DeliciasItems.CHORIZO_TORTILLA_SLICE, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(DeliciasItems.CHIPIRONES, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(DeliciasItems.FIDEUA, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(DeliciasItems.BLACK_RICE, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(DeliciasItems.GAZPACHO, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(DeliciasItems.PAELLA, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(DeliciasItems.BRAVA_POTATOES, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(DeliciasItems.GRAPE_JUICE, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(DeliciasItems.SANGRIA, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(DeliciasItems.GRAPE_JAM, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(DeliciasItems.RED_GRAPES, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(DeliciasItems.WHITE_GRAPES, ModelTemplates.FLAT_ITEM);
    }

    private static final ModelTemplate GRAPE_VINE = new ModelTemplate(
            Optional.of(DeliciasFD.id("block/template_grape_vine")),
            Optional.empty(),
            TextureSlot.WALL, TextureSlot.PLANT);

    private static void generateLonelyFlowerPot(BlockModelGenerators blockStateModelGenerator, Block block, ResourceLocation textureId) {
        TextureMapping textureMapping = TextureMapping.plant(textureId);
        ResourceLocation resourceLocation = BlockModelGenerators.TintState.NOT_TINTED.getCrossPot().create(block, textureMapping, blockStateModelGenerator.modelOutput);
        blockStateModelGenerator.blockStateOutput.accept(createSimpleBlock(block, resourceLocation));
    }

    private static void generateGrapeVine(BlockModelGenerators g, Block block, TextureMapping tmSmall, TextureMapping tmGrown) {
        ResourceLocation notGrownId = GRAPE_VINE.createWithSuffix(block, "_no_fruit", tmSmall, g.modelOutput);
        ResourceLocation grownId = GRAPE_VINE.create(block, tmGrown, g.modelOutput);

        MultiPartGenerator multiPart = MultiPartGenerator.multiPart(block);

        for (Pair<BooleanProperty, Function<ResourceLocation, Variant>> pair : BlockModelGenerators.MULTIFACE_GENERATOR) {
            BooleanProperty face = pair.getFirst();
            Function<ResourceLocation, Variant> variantFn = pair.getSecond();

            if (block.defaultBlockState().hasProperty(face)) {
                multiPart.with(
                        Condition.condition().term(face, true).term(GrapeVineBlock.AGE, 0),
                        variantFn.apply(notGrownId)
                );
                multiPart.with(
                        Condition.condition().term(face, true).term(GrapeVineBlock.AGE, 1),
                        variantFn.apply(grownId)
                );
            }
        }

        g.blockStateOutput.accept(multiPart);
    }
}
//?}