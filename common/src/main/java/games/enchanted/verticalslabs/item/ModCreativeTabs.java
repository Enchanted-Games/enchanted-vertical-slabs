package games.enchanted.verticalslabs.item;

import games.enchanted.verticalslabs.registry.VerticalSlabBlocks;
import games.enchanted.verticalslabs.item.ModCreativeTab.ModCreativeTabEntry;
import games.enchanted.verticalslabs.item.ModCreativeTab.DummyCreativeTabData;
import games.enchanted.verticalslabs.mixin.CreativeModeTabsAccessor;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;

public class ModCreativeTabs {
	private static final ResourceKey<CreativeModeTab> buildingBlocksTab = CreativeModeTabsAccessor.getBuildingBlocksTab();
	private static final ResourceKey<CreativeModeTab> coloredBlocksTab = CreativeModeTabsAccessor.getColoredBlocksTab();

    private static final DummyCreativeTabData VERTICAL_SLABS_TAB = new DummyCreativeTabData(
        VerticalSlabBlocks.VERTICAL_OAK_SLAB.blockItem(),
        "vertical_slabs",
        new ModCreativeTabEntry[] {
            new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_OAK_SLAB.blockItem(), buildingBlocksTab, Items.OAK_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_SPRUCE_SLAB.blockItem(), buildingBlocksTab, Items.SPRUCE_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_BIRCH_SLAB.blockItem(), buildingBlocksTab, Items.BIRCH_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_JUNGLE_SLAB.blockItem(), buildingBlocksTab, Items.JUNGLE_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_ACACIA_SLAB.blockItem(), buildingBlocksTab, Items.ACACIA_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_DARK_OAK_SLAB.blockItem(), buildingBlocksTab, Items.DARK_OAK_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_MANGROVE_SLAB.blockItem(), buildingBlocksTab, Items.MANGROVE_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_CHERRY_SLAB.blockItem(), buildingBlocksTab, Items.CHERRY_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_PALE_OAK_SLAB.blockItem(), buildingBlocksTab, Items.PALE_OAK_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_POPLAR_SLAB.blockItem(), buildingBlocksTab, Items.POPLAR_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_BAMBOO_SLAB.blockItem(), buildingBlocksTab, Items.BAMBOO_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_BAMBOO_MOSAIC_SLAB.blockItem(), buildingBlocksTab, Items.BAMBOO_MOSAIC_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_CRIMSON_SLAB.blockItem(), buildingBlocksTab, Items.CRIMSON_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_WARPED_SLAB.blockItem(), buildingBlocksTab, Items.WARPED_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_STONE_SLAB.blockItem(), buildingBlocksTab, Items.STONE_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_COBBLESTONE_SLAB.blockItem(), buildingBlocksTab, Items.COBBLESTONE_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_MOSSY_COBBLESTONE_SLAB.blockItem(), buildingBlocksTab, Items.MOSSY_COBBLESTONE_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_SMOOTH_STONE_SLAB.blockItem(), buildingBlocksTab, Items.SMOOTH_STONE_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_STONE_BRICK_SLAB.blockItem(), buildingBlocksTab, Items.STONE_BRICK_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_MOSSY_STONE_BRICK_SLAB.blockItem(), buildingBlocksTab, Items.MOSSY_STONE_BRICK_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_GRANITE_SLAB.blockItem(), buildingBlocksTab, Items.GRANITE_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_POLISHED_GRANITE_SLAB.blockItem(), buildingBlocksTab, Items.POLISHED_GRANITE_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_DIORITE_SLAB.blockItem(), buildingBlocksTab, Items.DIORITE_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_POLISHED_DIORITE_SLAB.blockItem(), buildingBlocksTab, Items.POLISHED_DIORITE_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_ANDESITE_SLAB.blockItem(), buildingBlocksTab, Items.ANDESITE_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_POLISHED_ANDESITE_SLAB.blockItem(), buildingBlocksTab, Items.POLISHED_ANDESITE_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_COBBLED_DEEPSLATE_SLAB.blockItem(), buildingBlocksTab, Items.COBBLED_DEEPSLATE_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_POLISHED_DEEPSLATE_SLAB.blockItem(), buildingBlocksTab, Items.POLISHED_DEEPSLATE_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_DEEPSLATE_BRICK_SLAB.blockItem(), buildingBlocksTab, Items.DEEPSLATE_BRICK_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_DEEPSLATE_TILE_SLAB.blockItem(), buildingBlocksTab, Items.DEEPSLATE_TILE_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_TUFF_SLAB.blockItem(), buildingBlocksTab, Items.TUFF_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_POLISHED_TUFF_SLAB.blockItem(), buildingBlocksTab, Items.POLISHED_TUFF_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_TUFF_BRICK_SLAB.blockItem(), buildingBlocksTab, Items.TUFF_BRICK_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_BRICK_SLAB.blockItem(), buildingBlocksTab, Items.BRICK_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_MUD_BRICK_SLAB.blockItem(), buildingBlocksTab, Items.MUD_BRICK_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_RESIN_BRICK_SLAB.blockItem(), buildingBlocksTab, Items.RESIN_BRICK_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_SANDSTONE_SLAB.blockItem(), buildingBlocksTab, Items.SANDSTONE_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_SMOOTH_SANDSTONE_SLAB.blockItem(), buildingBlocksTab, Items.SMOOTH_SANDSTONE_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_CUT_SANDSTONE_SLAB.blockItem(), buildingBlocksTab, Items.CUT_STANDSTONE_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_RED_SANDSTONE_SLAB.blockItem(), buildingBlocksTab, Items.RED_SANDSTONE_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_SMOOTH_RED_SANDSTONE_SLAB.blockItem(), buildingBlocksTab, Items.SMOOTH_RED_SANDSTONE_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_CUT_RED_SANDSTONE_SLAB.blockItem(), buildingBlocksTab, Items.CUT_RED_SANDSTONE_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_PRISMARINE_SLAB.blockItem(), buildingBlocksTab, Items.PRISMARINE_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_PRISMARINE_BRICK_SLAB.blockItem(), buildingBlocksTab, Items.PRISMARINE_BRICK_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_DARK_PRISMARINE_SLAB.blockItem(), buildingBlocksTab, Items.DARK_PRISMARINE_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_NETHER_BRICK_SLAB.blockItem(), buildingBlocksTab, Items.NETHER_BRICK_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_RED_NETHER_BRICK_SLAB.blockItem(), buildingBlocksTab, Items.RED_NETHER_BRICK_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_BLACKSTONE_SLAB.blockItem(), buildingBlocksTab, Items.BLACKSTONE_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_POLISHED_BLACKSTONE_SLAB.blockItem(), buildingBlocksTab, Items.POLISHED_BLACKSTONE_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_POLISHED_BLACKSTONE_BRICK_SLAB.blockItem(), buildingBlocksTab, Items.POLISHED_BLACKSTONE_BRICK_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_END_STONE_BRICK_SLAB.blockItem(), buildingBlocksTab, Items.END_STONE_BRICK_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_PURPUR_SLAB.blockItem(), buildingBlocksTab, Items.PURPUR_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_QUARTZ_SLAB.blockItem(), buildingBlocksTab, Items.QUARTZ_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_SMOOTH_QUARTZ_SLAB.blockItem(), buildingBlocksTab, Items.SMOOTH_QUARTZ_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_CUT_COPPER_SLAB.blockItem(), buildingBlocksTab, Items.CUT_COPPER_SLAB.weathering().unaffected(), ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_EXPOSED_CUT_COPPER_SLAB.blockItem(), buildingBlocksTab, Items.CUT_COPPER_SLAB.weathering().exposed(), ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_WEATHERED_CUT_COPPER_SLAB.blockItem(), buildingBlocksTab, Items.CUT_COPPER_SLAB.weathering().weathered(), ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_OXIDIZED_CUT_COPPER_SLAB.blockItem(), buildingBlocksTab, Items.CUT_COPPER_SLAB.weathering().oxidized(), ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_WAXED_CUT_COPPER_SLAB.blockItem(), buildingBlocksTab, Items.CUT_COPPER_SLAB.waxed().unaffected(), ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_WAXED_EXPOSED_CUT_COPPER_SLAB.blockItem(), buildingBlocksTab, Items.CUT_COPPER_SLAB.waxed().exposed(), ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_WAXED_WEATHERED_CUT_COPPER_SLAB.blockItem(), buildingBlocksTab, Items.CUT_COPPER_SLAB.waxed().weathered(), ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_WAXED_OXIDIZED_CUT_COPPER_SLAB.blockItem(), buildingBlocksTab, Items.CUT_COPPER_SLAB.waxed().oxidized(), ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_CINNABAR_SLAB.blockItem(), buildingBlocksTab, Items.CINNABAR_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_POLISHED_CINNABAR_SLAB.blockItem(), buildingBlocksTab, Items.POLISHED_CINNABAR_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_CINNABAR_BRICK_SLAB.blockItem(), buildingBlocksTab, Items.CINNABAR_BRICK_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_SULFUR_SLAB.blockItem(), buildingBlocksTab, Items.SULFUR_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_POLISHED_SULFUR_SLAB.blockItem(), buildingBlocksTab, Items.POLISHED_SULFUR_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_SULFUR_BRICK_SLAB.blockItem(), buildingBlocksTab, Items.SULFUR_BRICK_SLAB, ModCreativeTab.INSERT_AFTER_RELATED),

			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_WHITE_WOOL_SLAB.blockItem(), coloredBlocksTab, Blocks.WOOL_SLAB.pick(DyeColor.WHITE).asItem(), ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_LIGHT_GRAY_WOOL_SLAB.blockItem(), coloredBlocksTab, Blocks.WOOL_SLAB.pick(DyeColor.LIGHT_GRAY).asItem(), ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_GRAY_WOOL_SLAB.blockItem(), coloredBlocksTab, Blocks.WOOL_SLAB.pick(DyeColor.GRAY).asItem(), ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_BLACK_WOOL_SLAB.blockItem(), coloredBlocksTab, Blocks.WOOL_SLAB.pick(DyeColor.BLACK).asItem(), ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_BROWN_WOOL_SLAB.blockItem(), coloredBlocksTab, Blocks.WOOL_SLAB.pick(DyeColor.BROWN).asItem(), ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_RED_WOOL_SLAB.blockItem(), coloredBlocksTab, Blocks.WOOL_SLAB.pick(DyeColor.RED).asItem(), ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_ORANGE_WOOL_SLAB.blockItem(), coloredBlocksTab, Blocks.WOOL_SLAB.pick(DyeColor.ORANGE).asItem(), ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_YELLOW_WOOL_SLAB.blockItem(), coloredBlocksTab, Blocks.WOOL_SLAB.pick(DyeColor.YELLOW).asItem(), ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_LIME_WOOL_SLAB.blockItem(), coloredBlocksTab, Blocks.WOOL_SLAB.pick(DyeColor.LIME).asItem(), ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_GREEN_WOOL_SLAB.blockItem(), coloredBlocksTab, Blocks.WOOL_SLAB.pick(DyeColor.GREEN).asItem(), ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_CYAN_WOOL_SLAB.blockItem(), coloredBlocksTab, Blocks.WOOL_SLAB.pick(DyeColor.CYAN).asItem(), ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_LIGHT_BLUE_WOOL_SLAB.blockItem(), coloredBlocksTab, Blocks.WOOL_SLAB.pick(DyeColor.LIGHT_BLUE).asItem(), ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_BLUE_WOOL_SLAB.blockItem(), coloredBlocksTab, Blocks.WOOL_SLAB.pick(DyeColor.BLUE).asItem(), ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_PURPLE_WOOL_SLAB.blockItem(), coloredBlocksTab, Blocks.WOOL_SLAB.pick(DyeColor.PURPLE).asItem(), ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_MAGENTA_WOOL_SLAB.blockItem(), coloredBlocksTab, Blocks.WOOL_SLAB.pick(DyeColor.MAGENTA).asItem(), ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_PINK_WOOL_SLAB.blockItem(), coloredBlocksTab, Blocks.WOOL_SLAB.pick(DyeColor.PINK).asItem(), ModCreativeTab.INSERT_AFTER_RELATED),

			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_WHITE_CONCRETE_SLAB.blockItem(), coloredBlocksTab, Blocks.CONCRETE_SLAB.pick(DyeColor.WHITE).asItem(), ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_LIGHT_GRAY_CONCRETE_SLAB.blockItem(), coloredBlocksTab, Blocks.CONCRETE_SLAB.pick(DyeColor.LIGHT_GRAY).asItem(), ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_GRAY_CONCRETE_SLAB.blockItem(), coloredBlocksTab, Blocks.CONCRETE_SLAB.pick(DyeColor.GRAY).asItem(), ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_BLACK_CONCRETE_SLAB.blockItem(), coloredBlocksTab, Blocks.CONCRETE_SLAB.pick(DyeColor.BLACK).asItem(), ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_BROWN_CONCRETE_SLAB.blockItem(), coloredBlocksTab, Blocks.CONCRETE_SLAB.pick(DyeColor.BROWN).asItem(), ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_RED_CONCRETE_SLAB.blockItem(), coloredBlocksTab, Blocks.CONCRETE_SLAB.pick(DyeColor.RED).asItem(), ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_ORANGE_CONCRETE_SLAB.blockItem(), coloredBlocksTab, Blocks.CONCRETE_SLAB.pick(DyeColor.ORANGE).asItem(), ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_YELLOW_CONCRETE_SLAB.blockItem(), coloredBlocksTab, Blocks.CONCRETE_SLAB.pick(DyeColor.YELLOW).asItem(), ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_LIME_CONCRETE_SLAB.blockItem(), coloredBlocksTab, Blocks.CONCRETE_SLAB.pick(DyeColor.LIME).asItem(), ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_GREEN_CONCRETE_SLAB.blockItem(), coloredBlocksTab, Blocks.CONCRETE_SLAB.pick(DyeColor.GREEN).asItem(), ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_CYAN_CONCRETE_SLAB.blockItem(), coloredBlocksTab, Blocks.CONCRETE_SLAB.pick(DyeColor.CYAN).asItem(), ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_LIGHT_BLUE_CONCRETE_SLAB.blockItem(), coloredBlocksTab, Blocks.CONCRETE_SLAB.pick(DyeColor.LIGHT_BLUE).asItem(), ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_BLUE_CONCRETE_SLAB.blockItem(), coloredBlocksTab, Blocks.CONCRETE_SLAB.pick(DyeColor.BLUE).asItem(), ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_PURPLE_CONCRETE_SLAB.blockItem(), coloredBlocksTab, Blocks.CONCRETE_SLAB.pick(DyeColor.PURPLE).asItem(), ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_MAGENTA_CONCRETE_SLAB.blockItem(), coloredBlocksTab, Blocks.CONCRETE_SLAB.pick(DyeColor.MAGENTA).asItem(), ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_PINK_CONCRETE_SLAB.blockItem(), coloredBlocksTab, Blocks.CONCRETE_SLAB.pick(DyeColor.PINK).asItem(), ModCreativeTab.INSERT_AFTER_RELATED),

			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_PACKED_ICE_BRICK_SLAB.blockItem(), buildingBlocksTab, Blocks.PACKED_ICE_BRICK_SLAB.asItem(), ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_SNOW_BRICK_SLAB.blockItem(), buildingBlocksTab, Blocks.SNOW_BRICK_SLAB.asItem(), ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_CALCITE_SLAB.blockItem(), buildingBlocksTab, Blocks.CALCITE_SLAB.asItem(), ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_POLISHED_CALCITE_SLAB.blockItem(), buildingBlocksTab, Blocks.POLISHED_CALCITE_SLAB.asItem(), ModCreativeTab.INSERT_AFTER_RELATED),
			new ModCreativeTabEntry(VerticalSlabBlocks.VERTICAL_POLISHED_CALCITE_BRICK_SLAB.blockItem(), buildingBlocksTab, Blocks.POLISHED_CALCITE_BRICK_SLAB.asItem(), ModCreativeTab.INSERT_AFTER_RELATED),
        }
    );

    /**
     * DummyCreativeTabData to be registered by either Fabric or NeoForge
     */
    public static DummyCreativeTabData[] modCreativeTabs = {VERTICAL_SLABS_TAB};
}
