package net.sas.avelwinter.block;

import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.kyrptonaught.customportalapi.CustomPortalBlock;
import net.minecraft.block.*;
import net.minecraft.block.enums.Instrument;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import net.sas.avelwinter.AvelWinter;
import net.sas.avelwinter.block.custom.*;
import net.sas.avelwinter.item.custom.Icicle;
import net.sas.avelwinter.item.custom.Snow_Vines;
import net.sas.avelwinter.item.custom.Snow_Vines_Plant;



public class ModBlocks {



    public static final Block ICICLE = registerBlock("icicle",
            new Icicle(AbstractBlock.Settings.copy(Blocks.POINTED_DRIPSTONE).instrument(Instrument.BASEDRUM)
                    .nonOpaque()
                    .sounds(BlockSoundGroup.GLASS)
                    .ticksRandomly()
                    .strength(1.5F, 3.0F)
                    .dynamicBounds()
                    .offset(AbstractBlock.OffsetType.XZ)
                    .pistonBehavior(PistonBehavior.DESTROY)
                    .solidBlock(Blocks::never)));

    public static final Block REDMAPLE_PLANKS_SLAB = registerBlock("redmaple_planks_slab",
            new SlabBlock(FabricBlockSettings.copyOf(Blocks.OAK_SLAB)));
    public static final Block REDMAPLE_PLANKS_BUTTON = registerBlock("redmaple_planks_button",
            new ButtonBlock(FabricBlockSettings.copyOf(Blocks.OAK_BUTTON), BlockSetType.IRON, 10, true));
    public static final Block REDMAPLE_PLANKS_PRESSURE_PLATE = registerBlock("redmaple_planks_pressure_plate",
            new PressurePlateBlock(PressurePlateBlock.ActivationRule.EVERYTHING,FabricBlockSettings.copyOf(Blocks.OAK_PRESSURE_PLATE), BlockSetType.IRON));

    public static final Block MAPLE_COFFEE_TABLE = registerBlock("maple_coffee_table",
            new MapleCoffeeTableClass(AbstractBlock.Settings.create().nonOpaque()));
    public static final Block SAKE_SET = registerBlock("sake_set",
            new SakeSetBlock(AbstractBlock.Settings.create().nonOpaque()));
    public static final Block NEFRIT_BANNER = registerBlock("nefrit_banner",
            new NefritBanner(AbstractBlock.Settings.create().nonOpaque()));
    public static final Block BAMBUK_WIND = registerBlock("bambuk_wind",
            new BambukWind(AbstractBlock.Settings.create().nonOpaque()));
    public static final Block BOX_VANCE = registerBlock("box_vance",
            new BoxVance(AbstractBlock.Settings.create().nonOpaque()));
    public static final Block BAMBOO_CHAIR = registerBlock("bamboo_chair",
            new BambooChair(AbstractBlock.Settings.create()));
    public static final Block PENIS_BOLSHOY = registerBlock("penis_bolshoy",
            new BambukWind(AbstractBlock.Settings.create().nonOpaque()));

    public static final Block REDMAPLE_FLOWER_LONG = registerBlock("redmaple_flower_long",
            new TallFlowerBlock(FabricBlockSettings.copyOf(Blocks.ALLIUM)));
    public static final Block DESERT_FLOWER_1 = registerBlock("desert_flower_1",
            new DesertPlantsTall(FabricBlockSettings.copyOf(Blocks.DEAD_BUSH)));
    public static final Block DESERT_FLOWER_2 = registerBlock("desert_flower_2",
            new DesertPlantsTall(FabricBlockSettings.copyOf(Blocks.DEAD_BUSH)));
    public static final Block DESERT_FLOWER_3 = registerBlock("desert_flower_3",
            new DesertPlantsTall(FabricBlockSettings.copyOf(Blocks.DEAD_BUSH)));
    public static final Block DESERT_FLOWER_4 = registerBlock("desert_flower_4",
            new DesertPlantsTall(FabricBlockSettings.copyOf(Blocks.DEAD_BUSH)));

    public static final Block REDMAPLE_FENSE = registerBlock("redmaple_fense",
            new FenceBlock(FabricBlockSettings.copyOf(Blocks.OAK_FENCE)));
    public static final Block REDMAPLE_FENSE_GATE = registerBlock("redmaple_fense_gate",
            new FenceGateBlock(FabricBlockSettings.copyOf(Blocks.OAK_FENCE_GATE), WoodType.ACACIA));
    public static final Block REDMAPLE_FLOWER = registerBlock("redmaple_flower",
            new FlowerBlock(StatusEffects.HEALTH_BOOST, 10, FabricBlockSettings.copyOf(Blocks.ALLIUM)));
    public static final Block POTTED_REDMAPLE_FLOWER = registerBlock("potted_redmaple_flower",
            new FlowerPotBlock(REDMAPLE_FLOWER, FabricBlockSettings.copyOf(Blocks.POTTED_ALLIUM).nonOpaque()));

    public static final Block CACTUS_FLOWER_1 = registerBlock("cactus_flower_1",
            new DesertPlants(StatusEffects.INSTANT_DAMAGE, 1,FabricBlockSettings.copyOf(Blocks.OXEYE_DAISY)));
    public static final Block POTTED_CACTUS_FLOWER_1 = registerBlock("potted_cactus_flower_1",
            new FlowerPotBlock(CACTUS_FLOWER_1, FabricBlockSettings.copyOf(Blocks.POTTED_OXEYE_DAISY).nonOpaque()));
    public static final Block CACTUS_FLOWER_2 = registerBlock("cactus_flower_2",
            new DesertPlants(StatusEffects.INSTANT_DAMAGE, 1,FabricBlockSettings.copyOf(Blocks.OXEYE_DAISY)));
    public static final Block POTTED_CACTUS_FLOWER_2 = registerBlock("potted_cactus_flower_2",
            new FlowerPotBlock(CACTUS_FLOWER_2, FabricBlockSettings.copyOf(Blocks.POTTED_OXEYE_DAISY).nonOpaque()));
    public static final Block CACTUS_FLOWER_3 = registerBlock("cactus_flower_3",
            new DesertPlants(StatusEffects.INSTANT_DAMAGE, 1,FabricBlockSettings.copyOf(Blocks.OXEYE_DAISY)));
    public static final Block POTTED_CACTUS_FLOWER_3 = registerBlock("potted_cactus_flower_3",
            new FlowerPotBlock(CACTUS_FLOWER_3, FabricBlockSettings.copyOf(Blocks.POTTED_OXEYE_DAISY).nonOpaque()));
    public static final Block CACTUS_FLOWER_4 = registerBlock("cactus_flower_4",
            new DesertPlants(StatusEffects.INSTANT_DAMAGE, 1,FabricBlockSettings.copyOf(Blocks.OXEYE_DAISY)));
    public static final Block POTTED_CACTUS_FLOWER_4 = registerBlock("potted_cactus_flower_4",
            new FlowerPotBlock(CACTUS_FLOWER_4, FabricBlockSettings.copyOf(Blocks.POTTED_OXEYE_DAISY).nonOpaque()));

    public static final Block GINKGO_FLOWER = registerBlock("ginkgo_flower",
            new FlowerBlock(StatusEffects.LUCK, 10, FabricBlockSettings.copyOf(Blocks.ALLIUM)));
    public static final Block POTTED_GINKGO_FLOWER = registerBlock("potted_ginkgo_flower",
            new FlowerPotBlock(GINKGO_FLOWER, FabricBlockSettings.copyOf(Blocks.POTTED_ALLIUM)));

    public static final Block REDMAPLE_PETALS = registerBlock("redmaple_petals",
            new FlowerbedBlock(FabricBlockSettings.copyOf(Blocks.PINK_PETALS)));
    public static final Block REDMAPLE_GRASS = registerBlock("redmaple_grass",
            new FernBlock(FabricBlockSettings.copyOf(Blocks.GRASS)));
    public static final Block REDMAPLE_PLANKS_TWO = registerBlock("redmaple_planks_two",
            new Block(FabricBlockSettings.copyOf(Blocks.OAK_PLANKS)));
    public static final Block REDMAPLE_STAIRS_TWO = registerBlock("redmaple_stairs_two",
            new StairsBlock(ModBlocks.REDMAPLE_PLANKS_TWO.getDefaultState(),FabricBlockSettings.copyOf(Blocks.OAK_STAIRS)));
    public static final Block REDMAPLE_PLANKS_SLAB_TWO = registerBlock("redmaple_planks_slab_two",
            new SlabBlock(FabricBlockSettings.copyOf(Blocks.OAK_SLAB)));
    public static final Block REDMAPLE_PLANKS = registerBlock("redmaple_planks",
            new Block(FabricBlockSettings.copyOf(Blocks.OAK_PLANKS)));
    public static final Block REDMAPLE_STAIRS = registerBlock("redmaple_stairs",
            new StairsBlock(ModBlocks.REDMAPLE_PLANKS.getDefaultState(),FabricBlockSettings.copyOf(Blocks.OAK_STAIRS)));
    public static final Block HEWN_REDMAPLE_LOG = registerBlock("hewn_redmaple_log",
            new PillarBlock(FabricBlockSettings.copyOf(Blocks.STRIPPED_OAK_LOG)));
    public static final Block REDMAPLE_WOOD = registerBlock("redmaple_wood",
            new PillarBlock(FabricBlockSettings.copyOf(Blocks.OAK_WOOD)));
    public static final Block REDMAPLE_LOG = registerBlock("redmaple_log",
            new PillarBlock(FabricBlockSettings.copyOf(Blocks.OAK_LOG)));
    public static final Block REDMAPLE_LISTVA = registerBlock("redmaple_listva",
            new LeavesBlock(FabricBlockSettings.copyOf(Blocks.OAK_LEAVES)));
    public static final Block GRASS_BLOCK_BOT_MAPLEBIOM = registerBlock("grass_block_bot_maplebiom",
            new Block(FabricBlockSettings.copyOf(Blocks.DIRT)));
    public static final Block GRASS_BLOCK_MAPLEBIOM = registerBlock("grass_block_maplebiom",
            new Grass_Block_Maplebiom(FabricBlockSettings.copyOf(Blocks.GRASS_BLOCK)));
    public static final Block WILDHAZEL_LOG = registerBlock("wildhazel_log",
            new PillarBlock(FabricBlockSettings.copyOf(Blocks.OAK_LOG)));
    public static final Block WILDHAZEL_PLANKS = registerBlock("wildhazel_planks",
            new Block(FabricBlockSettings.copyOf(Blocks.OAK_PLANKS)));
    public static final Block WILDHAZEL_STAIRS = registerBlock("wildhazel_stairs",
            new StairsBlock(ModBlocks.WILDHAZEL_PLANKS.getDefaultState(),FabricBlockSettings.copyOf(Blocks.OAK_STAIRS)));
    public static final Block WILDHAZEL_SLAB = registerBlock("wildhazel_slab",
            new SlabBlock(FabricBlockSettings.copyOf(Blocks.OAK_SLAB)));
    public static final Block WILDHAZEL_BUTTON = registerBlock("wildhazel_button",
            new ButtonBlock(FabricBlockSettings.copyOf(Blocks.OAK_BUTTON), BlockSetType.IRON, 10, true));
    public static final Block WILDHAZEL_PRESSURE_PLATE = registerBlock("wildhazel_pressure_plate",
            new PressurePlateBlock(PressurePlateBlock.ActivationRule.EVERYTHING,FabricBlockSettings.copyOf(Blocks.OAK_PRESSURE_PLATE), BlockSetType.IRON));
    public static final Block WILDHAZEL_FENSE = registerBlock("wildhazel_fense",
            new FenceBlock(FabricBlockSettings.copyOf(Blocks.OAK_FENCE)));
    public static final Block WILDHAZEL_FENSE_GATE = registerBlock("wildhazel_fense_gate",
            new FenceGateBlock(FabricBlockSettings.copyOf(Blocks.OAK_FENCE_GATE), WoodType.ACACIA));
    public static final Block THETIN_WHITE = registerBlock("thetin_white",
            new ThetinWhite(FabricBlockSettings.create().luminance(state -> 15).sounds(BlockSoundGroup.BAMBOO).nonOpaque()));
    public static final Block THETIN_RED = registerBlock("thetin_red",
            new ThetinWhite(FabricBlockSettings.create().luminance(state -> 15).sounds(BlockSoundGroup.BAMBOO).nonOpaque()));
    public static final Block WALL_CIRCLE_LAMP_AKAI = registerBlock("wall_circle_lamp_akai",
            new WallCircleLampAkai(FabricBlockSettings.create().luminance(state -> 15)));
    public static final Block WALL_LONG_LAMP_AKAI = registerBlock("wall_long_lamp_akai",
            new WallLongLampAkai(FabricBlockSettings.create().luminance(state -> 15)));
    public static final Block TORY_LANTER = registerBlock("tory_lanter",
            new ToryLanter(FabricBlockSettings.create().luminance(state->15)));
    public static final Block LUSHI_TORY_LANTER = registerBlock("lushi_tory_lanter",
            new ToryLanter(FabricBlockSettings.create().luminance(state->15)));

    public static final Block CHABUDAI = registerBlock("chabudai",
            new ChabudaiTable(FabricBlockSettings.create()));
    public static final Block ANDON = registerBlock("andon",
            new AndonLanter(FabricBlockSettings.create().luminance(state -> 10).sounds(BlockSoundGroup.BAMBOO).nonOpaque()));
    public static final Block TEBURU = registerBlock("teburu",
            new TeburuTable(AbstractBlock.Settings.create().nonOpaque()));
    public static final Block ZABUTON_RED = registerBlock("zabuton_red",
            new Zabuton(AbstractBlock.Settings.create().nonOpaque()));
    public static final Block ZABUTON_GREEN = registerBlock("zabuton_green",
            new Zabuton(AbstractBlock.Settings.create().nonOpaque()));
    public static final Block TATAMI = registerBlock("tatami",
            new TatamiBlock(FabricBlockSettings.copyOf(Blocks.WHITE_WOOL)));
    public static final Block SHOJI = registerBlock("shoji",
            new PillarBlock(AbstractBlock.Settings.copy(Blocks.GLASS)));
    public static final Block SUGI_PANEL = registerBlock("sugi_panel",
            new Block(FabricBlockSettings.copyOf(Blocks.OAK_PLANKS)));
    public static final Block SCROLL_STACK = registerBlock("scroll_stack",
            new ScrollStackBlock(FabricBlockSettings.create()));
    public static final Block FENCE_SUGI = registerBlock("fence_sugi",
            new FenceSugiBlock(FabricBlockSettings.create()));
    public static final Block FENCE_SUGI_CORNER = registerBlock("fence_sugi_corner",
            new FenceSugiCornerBlock(FabricBlockSettings.create()));
    public static final Block PODZOR_SUGI = registerBlock("podzor_sugi",
            new PodzorSugi(FabricBlockSettings.create()));

    public static final Block KANBAN_RED = registerBlock("kanban_red",
            new KanbanBlock(FabricBlockSettings.create()));
    public static final Block KANBAN_WHITE = registerBlock("kanban_white",
            new KanbanBlock(FabricBlockSettings.create()));
    public static final Block KANBAN_GU_RED = registerBlock("kanban_gu_red",
            new KanbanBlock(FabricBlockSettings.create()));
    public static final Block KANBAN_GU_WHITE = registerBlock("kanban_gu_white",
            new KanbanBlock(FabricBlockSettings.create()));
    public static final Block KANBAN_RI_RED = registerBlock("kanban_ri_red",
            new KanbanBlock(FabricBlockSettings.create()));
    public static final Block KANBAN_RI_WHITE = registerBlock("kanban_ri_white",
            new KanbanBlock(FabricBlockSettings.create()));
    public static final Block KANBAN_SO_RED = registerBlock("kanban_so_red",
            new KanbanBlock(FabricBlockSettings.create()));
    public static final Block KANBAN_SO_WHITE = registerBlock("kanban_so_white",
            new KanbanBlock(FabricBlockSettings.create()));
    public static final Block VANCE_TEA = registerBlock("vance_tea",
            new VanceTea(FabricBlockSettings.create()));
    public static final Block CHABUDAI_TEA = registerBlock("chabudai_tea",
            new ChabudaiTea(FabricBlockSettings.create()));
    public static final Block VAZE_LOTOS = registerBlock("vaze_lotos",
            new VaseBigBig(FabricBlockSettings.create()));
    public static final Block VACE_WHITE_DIKIY_LOTOS = registerBlock("vace_white_dikiy_lotos",
            new BambukWind(FabricBlockSettings.create()));
    public static final Block VACE_RED_DIKIY_LOTOS = registerBlock("vace_red_dikiy_lotos",
            new BambukWind(FabricBlockSettings.create()));
    public static final Block BIG_LILY_PAD = registerBlock("big_lily_pad",
            new VaceDikiyLotos(AbstractBlock.Settings.copy(Blocks.LILY_PAD)));
    public static final Block LITLE_LILY_PAD = registerBlock("litle_lily_pad",
            new VaceDikiyLotos(AbstractBlock.Settings.copy(Blocks.LILY_PAD)));
    public static final Block WATER_LOTUS_WHITE = registerBlock("water_lotus_white",
            new VaceDikiyLotos(AbstractBlock.Settings.copy(Blocks.LILY_PAD)));
    public static final Block WATER_LOTUS_RED = registerBlock("water_lotus_red",
            new VaceDikiyLotos(AbstractBlock.Settings.copy(Blocks.LILY_PAD)));

    public static final Block HAPPY_BLOCK = registerBlock("happy_block",
            new HappyBlockClass(FabricBlockSettings.create()));


    public static final Block WILDHAZEL_LISTVA = registerBlock("wildhazel_listva",
            new LeavesBlock(FabricBlockSettings.copyOf(Blocks.OAK_LEAVES)));
    public static final Block HEWN_WILDHAZEL_LOG = registerBlock("hewn_wildhazel_log",
            new PillarBlock(FabricBlockSettings.copyOf(Blocks.STRIPPED_OAK_LOG)));
    public static final Block WILDHAZEL_WOOD = registerBlock("wildhazel_wood",
            new PillarBlock(FabricBlockSettings.copyOf(Blocks.OAK_WOOD)));
    public static final Block IVA_VINE = registerBlock("iva_vine",
            new VineBlock(FabricBlockSettings.copyOf(Blocks.VINE)));
    public static final Block IVA_LOG = registerBlock("iva_log",
            new PillarBlock(FabricBlockSettings.copyOf(Blocks.ACACIA_LOG).strength(4f)));
    public static final Block IVA_WOOD = registerBlock("iva_wood",
            new PillarBlock(FabricBlockSettings.copyOf(Blocks.ACACIA_WOOD).strength(4f)));
    public static final Block IVA_LEAVES = registerBlock("iva_leaves",
            new LeavesBlock(FabricBlockSettings.copyOf(Blocks.ACACIA_LEAVES).strength(4f).nonOpaque()));
    public static final Block SNOW_VINES_PLANT = registerBlock("snow_vines_plant",
            new Snow_Vines_Plant(AbstractBlock.Settings.copy(Blocks.WEEPING_VINES_PLANT).luminance(state -> 7)));
    public static final Block SNOW_VINES = registerBlock("snow_vines",
            new Snow_Vines(AbstractBlock.Settings.copy(Blocks.WEEPING_VINES).luminance(state -> 7)));
    public static final Block SNOW_GRASS = registerBlock("snow_grass",
            new FernBlock(FabricBlockSettings.copyOf(Blocks.GRASS).luminance(state -> 7)));
    public static final Block WILDE_RICE = registerBlock("wild_rice",
            new FernBlock(FabricBlockSettings.copyOf(Blocks.GRASS)));
    public static final Block COLD_CRYSTAL_BUD = registerBlock("cold_crystal_bud",
            new AmethystClusterBlock(7,3,FabricBlockSettings.copyOf(Blocks.AMETHYST_CLUSTER)));
    public static final Block COLD_CRYSTAL_BLOCK = registerBlock("cold_crystal_block",
            new Block(FabricBlockSettings.copyOf(Blocks.AMETHYST_BLOCK).strength(1.5F).sounds(BlockSoundGroup.AMETHYST_BLOCK).requiresTool()));
    public static final Block COLD_STONE = registerBlock("cold_stone",
            new Block(FabricBlockSettings.copyOf(Blocks.STONE)));
    public static final Block COLD_DIAMOND_ORE = registerBlock("cold_diamond_ore",
            new ExperienceDroppingBlock(FabricBlockSettings.copyOf(Blocks.DIAMOND_ORE).requiresTool().strength(3.0F, 3.0F),
                    UniformIntProvider.create(3, 7)));
    public static final Block COLD_IRON_ORE = registerBlock("cold_iron_ore",
            new Block(FabricBlockSettings.copyOf(Blocks.IRON_ORE).requiresTool()));
    public static final Block COLD_GOLDEN_ORE = registerBlock("cold_golden_ore",
            new Block(FabricBlockSettings.copyOf(Blocks.GOLD_ORE).requiresTool()));
    public static final Block COLD_COPPER_ORE = registerBlock("cold_copper_ore",
            new Block(FabricBlockSettings.copyOf(Blocks.COPPER_ORE).requiresTool()));
    public static final Block COLD_EMERALD_ORE = registerBlock("cold_emerald_ore",
            new ExperienceDroppingBlock(FabricBlockSettings.copyOf(Blocks.EMERALD_ORE).requiresTool().strength(3.0F, 3.0F),
                    UniformIntProvider.create(3, 7)));
    public static final Block COLD_LAPPIS_ORE = registerBlock("cold_lappis_ore",
            new ExperienceDroppingBlock(FabricBlockSettings.copyOf(Blocks.LAPIS_ORE).requiresTool().strength(3.0F, 3.0F),
                    UniformIntProvider.create(2, 5)));
    public static final Block COLD_REDSTONE_ORE = registerBlock("cold_redstone_ore",
            new ExperienceDroppingBlock(FabricBlockSettings.copyOf(Blocks.STONE).requiresTool().strength(3.0F, 3.0F),
                    UniformIntProvider.create(2, 5)));
    public static final Block COLD_COAL_ORE = registerBlock("cold_coal_ore",
            new ExperienceDroppingBlock(FabricBlockSettings.copyOf(Blocks.COAL_ORE).requiresTool().strength(3.0F, 3.0F),
                    UniformIntProvider.create(0, 2)));

    public static final Block GINKGO_GREEN_LEAVES = registerBlock("ginkgo_green_leaves",
            new LeavesBlock(FabricBlockSettings.copyOf(Blocks.OAK_LEAVES)));
    public static final Block GINKGO_YELLOW_LEAVES = registerBlock("ginkgo_yellow_leaves",
            new LeavesBlock(FabricBlockSettings.copyOf(Blocks.OAK_LEAVES)));
    public static final Block GINKGO_LOG = registerBlock("ginkgo_log",
            new PillarBlock(FabricBlockSettings.copyOf(Blocks.OAK_LOG)));
    public static final Block GINKGO_WOOD = registerBlock("ginkgo_wood",
            new PillarBlock(FabricBlockSettings.copyOf(Blocks.OAK_WOOD)));
    public static final Block HEWN_GINKGO_LOG = registerBlock("hewn_ginkgo_log",
            new PillarBlock(FabricBlockSettings.copyOf(Blocks.STRIPPED_OAK_LOG)));
    public static final Block HEWN_GINKGO_WOOD = registerBlock("hewn_ginkgo_wood",
            new PillarBlock(FabricBlockSettings.copyOf(Blocks.STRIPPED_OAK_WOOD)));
    public static final Block GRASS_BLOCK_BOT_GINKGOBIOM = registerBlock("grass_block_bot_ginkgobiom",
            new Block(FabricBlockSettings.copyOf(Blocks.STONE)));
    public static final Block GRASS_BLOCK_GINKGOBIOM = registerBlock("grass_block_ginkgobiom",
            new Grass_Block_Ginkgobiom(FabricBlockSettings.copyOf(Blocks.STONE)));
    public static final Block GRASS_BLOCK_FULL_GINKGOBIOM = registerBlock("grass_block_full_ginkgobiom",
            new Block(FabricBlockSettings.copyOf(Blocks.GRASS_BLOCK)));


    public static final Block MINE_PORTAL_BLOCK = registerBlock("mine_portal_block",
            new CustomPortalBlock(FabricBlockSettings.copyOf(Blocks.NETHER_PORTAL)));
    public static final Block CHAOTIC_ZONE_PORTAL_BLOCK = registerBlock("chaotic_zone_portal_block",
            new CustomPortalBlock(FabricBlockSettings.copyOf(Blocks.VERDANT_FROGLIGHT).mapColor(MapColor.LICHEN_GREEN).strength(1.0F).luminance(state -> 15)));





//    private static Block registerBlock(String name, Block block, String tooltipKey) {
//        registerBlockItem(name, block, tooltipKey);
//        return Registry.register(Registries.BLOCK, new Identifier(AvelWinter.MOD_ID, name), block);
//    }
//
//    private static Item registerBlockItem(String name, Block block, String tooltipKey) {
//        return Registry.register(Registries.ITEM, new Identifier(AvelWinter.MOD_ID, name),
//                new BlockItem(block, new FabricItemSettings()) {
//                    @Override
//                    public void appendTooltip(ItemStack stack, @Nullable World world, List<Text> tooltip, TooltipContext context) {
//                        tooltip.add(new TranslatableBuiltInExceptions(tooltipKey));
//                    }
//                });
//    }


    private static Block registerBlock(String name, Block block) {
        registerBlockItem(name, block);
        return Registry.register(Registries.BLOCK, new Identifier(AvelWinter.MOD_ID, name), block);
    }

    private static Item registerBlockItem(String name, Block block) {
        return Registry.register(Registries.ITEM, new Identifier(AvelWinter.MOD_ID, name),
                new BlockItem(block, new FabricItemSettings()));
    }

    public static void registerModBlock() {
        AvelWinter.LOGGER.info("Registering ModBlocks for " + AvelWinter.MOD_ID);
    }
}
