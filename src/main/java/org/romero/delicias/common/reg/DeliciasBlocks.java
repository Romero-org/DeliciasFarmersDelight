package org.romero.delicias.common.reg;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import org.romero.delicias.common.block.*;
import org.romero.delicias.common.reg.ids.DeliciasBlockIds;
import org.romero.delicias.common.reg.ids.DeliciasBlockItemIds;
import org.romero.delicias.common.util.BlockItemId;
import vectorwing.farmersdelight.common.block.WildCropBlock;

import java.util.Optional;
import java.util.function.Function;

public final class DeliciasBlocks {

    public static final BlockSetType OLIVE_BLOCK_SET_TYPE = new BlockSetType("olive");

    public static final Block RED_GRAPE_VINE = register(DeliciasBlockItemIds.RED_GRAPES,
            (props) -> new GrapeVineBlock(props, DeliciasBlockItemIds.RED_GRAPES.item()), BlockBehaviour.Properties.ofFullCopy(Blocks.VINE));

    public static final Block WHITE_GRAPE_VINE = register(DeliciasBlockItemIds.WHITE_GRAPES,
            (props) -> new GrapeVineBlock(props, DeliciasBlockItemIds.WHITE_GRAPES.item()), BlockBehaviour.Properties.ofFullCopy(Blocks.VINE));

    public static final Block WILD_GARLIC = register(DeliciasBlockItemIds.WILD_GARLIC,
            (props) -> new WildCropBlock(MobEffects.SLOW_FALLING, 30, props), BlockBehaviour.Properties.ofFullCopy(Blocks.TALL_GRASS));

    public static final Block GARLIC = register(
            DeliciasBlockItemIds.GARLIC_CROP,
            GarlicBlock::new,
            BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noCollission().randomTicks().instabreak().sound(SoundType.CROP).pushReaction(PushReaction.DESTROY)
    );

    public static final Block ROSEMARY = register(DeliciasBlockItemIds.ROSEMARY,
            TallGrassBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.FERN).offsetType(BlockBehaviour.OffsetType.XZ));

    public static final Block POTTED_ROSEMARY = register(DeliciasBlockIds.POTTED_ROSEMARY,
            (props) -> new FlowerPotBlock(ROSEMARY, props), flowerPotProperties());

    public static final Block ROSE = register(DeliciasBlockItemIds.ROSE,
            (props) -> new FlowerBlock(MobEffects.DAMAGE_BOOST, 30, props), BlockBehaviour.Properties.ofFullCopy(Blocks.FERN).offsetType(BlockBehaviour.OffsetType.XZ));

    public static final Block POTTED_ROSE = register(DeliciasBlockIds.POTTED_ROSE,
            (props) -> new FlowerPotBlock(ROSE, props), flowerPotProperties());

    // Jamón
    public static final Block HAM_STAND = register(DeliciasBlockItemIds.HAM_STAND,
            HamStandBlock::new,
            BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).strength(2.0F).sound(SoundType.WOOD).noOcclusion());

    // Decorations
    public static final Block TRELLIS = register(DeliciasBlockItemIds.TRELLIS,
            (props) -> new TrellisBlock(OLIVE_BLOCK_SET_TYPE, props),
            BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).strength(2.5F).sound(SoundType.WOOD).noOcclusion().pushReaction(PushReaction.DESTROY));

    public static final Block WINE_RACK = register(DeliciasBlockItemIds.WINE_RACK,
            WineRackBlock::new,
            BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).strength(2.5F).sound(SoundType.WOOD).noOcclusion());

    public static final Block GLASS_CUP = register(DeliciasBlockItemIds.GLASS_CUP,
            GlassCupBlock::new,
            BlockBehaviour.Properties.of().mapColor(MapColor.NONE).strength(0.3F).sound(SoundType.GLASS).noOcclusion().pushReaction(PushReaction.DESTROY));

    // Grape must / juice cauldrons (no block items)
    public static final Block RED_GRAPE_JUICE_CAULDRON = register(DeliciasBlockIds.RED_GRAPE_JUICE_CAULDRON,
            GrapeJuiceCauldronBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.CAULDRON));
    public static final Block WHITE_GRAPE_JUICE_CAULDRON = register(DeliciasBlockIds.WHITE_GRAPE_JUICE_CAULDRON,
            GrapeJuiceCauldronBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.CAULDRON));
    public static final Block RED_GRAPE_MUST_CAULDRON = register(DeliciasBlockIds.RED_GRAPE_MUST_CAULDRON,
            RedGrapeMustCauldronBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.WATER_CAULDRON));
    public static final Block WHITE_GRAPE_MUST_CAULDRON = register(DeliciasBlockIds.WHITE_GRAPE_MUST_CAULDRON,
            WhiteGrapeMustCauldronBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.WATER_CAULDRON));

    // Compacted storage
    public static final Block OLIVE_SACK = register(DeliciasBlockItemIds.OLIVE_SACK, Block::new,
            BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BROWN).strength(0.8F).sound(SoundType.GRASS));
    public static final Block GARLIC_CRATE = register(DeliciasBlockItemIds.GARLIC_CRATE, Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.BARREL));
    public static final Block RED_GRAPE_CRATE = register(DeliciasBlockItemIds.RED_GRAPE_CRATE, Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.BARREL));
    public static final Block WHITE_GRAPE_CRATE = register(DeliciasBlockItemIds.WHITE_GRAPE_CRATE, Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.BARREL));

    // Olive wood set
    public static final Block OLIVE_LOG = register(DeliciasBlockItemIds.OLIVE_LOG, RotatedPillarBlock::new,
            BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).strength(2.0F).sound(SoundType.WOOD).ignitedByLava());
    public static final Block STRIPPED_OLIVE_LOG = register(DeliciasBlockItemIds.STRIPPED_OLIVE_LOG, RotatedPillarBlock::new,
            BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).strength(2.0F).sound(SoundType.WOOD).ignitedByLava());
    public static final Block OLIVE_WOOD = register(DeliciasBlockItemIds.OLIVE_WOOD, RotatedPillarBlock::new,
            BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).strength(2.0F).sound(SoundType.WOOD).ignitedByLava());
    public static final Block STRIPPED_OLIVE_WOOD = register(DeliciasBlockItemIds.STRIPPED_OLIVE_WOOD, RotatedPillarBlock::new,
            BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).strength(2.0F).sound(SoundType.WOOD).ignitedByLava());
    public static final Block OLIVE_PLANKS = register(DeliciasBlockItemIds.OLIVE_PLANKS, Block::new,
            BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).strength(2.0F, 3.0F).sound(SoundType.WOOD).ignitedByLava());
    public static final Block OLIVE_DOOR = register(DeliciasBlockItemIds.OLIVE_DOOR,
            (props) -> new DoorBlock(OLIVE_BLOCK_SET_TYPE, props), BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).strength(3.0F).sound(SoundType.WOOD).noOcclusion().ignitedByLava().pushReaction(PushReaction.DESTROY));
    public static final Block OLIVE_TRAPDOOR = register(DeliciasBlockItemIds.OLIVE_TRAPDOOR,
            (props) -> new TrapDoorBlock(OLIVE_BLOCK_SET_TYPE, props), BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).strength(3.0F).sound(SoundType.WOOD).noOcclusion().ignitedByLava().isValidSpawn(Blocks::never).pushReaction(PushReaction.DESTROY));
    public static final Block OLIVE_BOOKSHELF = register(DeliciasBlockItemIds.OLIVE_BOOKSHELF, Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.BOOKSHELF));
    public static final Block OLIVE_CABINET = register(DeliciasBlockItemIds.OLIVE_CABINET, Block::new, BlockBehaviour.Properties.ofFullCopy(Blocks.BARREL));
    public static final Block OLIVE_LEAVES = register(DeliciasBlockItemIds.OLIVE_LEAVES, LeavesBlock::new, BlockBehaviour.Properties.ofFullCopy(Blocks.OAK_LEAVES));
    public static final Block OLIVE_SAPLING = register(DeliciasBlockItemIds.OLIVE_SAPLING,
            (props) -> new SaplingBlock(new TreeGrower("olive", Optional.empty(), Optional.of(DeliciasWorldgen.OLIVE_TREE), Optional.empty()), props),
            BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noCollission().randomTicks().instabreak().sound(SoundType.GRASS).offsetType(BlockBehaviour.OffsetType.XZ).pushReaction(PushReaction.DESTROY));

    private DeliciasBlocks() {}

    private static BlockBehaviour.Properties flowerPotProperties() {
        return BlockBehaviour.Properties.of().instabreak().noOcclusion().pushReaction(PushReaction.DESTROY);
    }

    private static Block register(final BlockItemId id, final Function<BlockBehaviour.Properties, Block> factory, final BlockBehaviour.Properties properties) {
        return register(id.block(), factory, properties);
    }

    private static Block register(final ResourceKey<Block> id, final Function<BlockBehaviour.Properties, Block> factory, final BlockBehaviour.Properties properties) {
        Block block = factory.apply(properties);
        return Registry.register(BuiltInRegistries.BLOCK, id, block);
    }

    public static void init() {
    }
}
