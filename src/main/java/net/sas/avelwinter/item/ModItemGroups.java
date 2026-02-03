package net.sas.avelwinter.item;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.sas.avelwinter.AvelWinter;
import net.sas.avelwinter.block.ModBlocks;

public class ModItemGroups {
    public static final ItemGroup TEST = Registry.register(Registries.ITEM_GROUP, new Identifier(AvelWinter.MOD_ID, "test"),
            FabricItemGroup.builder().displayName(Text.translatable("itemgroup.test"))
                    .icon(() -> new ItemStack(ModItems.COLD_CRYSTAL_SHARD)).entries((displayContext, entries) -> {



                        entries.add(ModItems.CHAOSEMERALD);
                        entries.add(ModItems.CACTUS_LEATHER);
                        entries.add(ModItems.COLD_CRYSTAL_SHARD);

                        entries.add(ModBlocks.COLD_DIAMOND_ORE);
                        entries.add(ModBlocks.COLD_IRON_ORE);
                        entries.add(ModBlocks.COLD_GOLDEN_ORE);
                        entries.add(ModBlocks.COLD_COPPER_ORE);
                        entries.add(ModBlocks.COLD_EMERALD_ORE);
                        entries.add(ModBlocks.COLD_LAPPIS_ORE);
                        entries.add(ModBlocks.COLD_REDSTONE_ORE);
                        entries.add(ModBlocks.COLD_STONE);
                        entries.add(ModBlocks.COLD_COAL_ORE);
                        entries.add(ModBlocks.COLD_CRYSTAL_BLOCK);
                        entries.add(ModBlocks.COLD_CRYSTAL_BUD);
                        entries.add(ModBlocks.SNOW_GRASS);
                        entries.add(ModBlocks.SNOW_VINES);
                        entries.add(ModBlocks.ICICLE);
                        entries.add(ModBlocks.IVA_LOG);
                        entries.add(ModBlocks.IVA_WOOD);
                        entries.add(ModBlocks.IVA_LEAVES);
                        entries.add(ModBlocks.IVA_VINE);
                        entries.add(ModBlocks.WILDE_RICE);







                    }).build());

    public static final ItemGroup WOOD = Registry.register(Registries.ITEM_GROUP, new Identifier(AvelWinter.MOD_ID, "wood"),
            FabricItemGroup.builder().displayName(Text.translatable("itemgroup.wood"))
                    .icon(() -> new ItemStack(ModBlocks.WILDHAZEL_PLANKS)).entries((displayContext, entries) -> {

                        entries.add(ModBlocks.WILDHAZEL_WOOD);
                        entries.add(ModBlocks.WILDHAZEL_LOG);
                        entries.add(ModBlocks.WILDHAZEL_STAIRS);
                        entries.add(ModBlocks.WILDHAZEL_PLANKS);
                        entries.add(ModBlocks.WILDHAZEL_SLAB);
                        entries.add(ModBlocks.WILDHAZEL_BUTTON);
                        entries.add(ModBlocks.WILDHAZEL_PRESSURE_PLATE);
                        entries.add(ModBlocks.WILDHAZEL_FENSE);
                        entries.add(ModBlocks.WILDHAZEL_FENSE_GATE);
                        entries.add(ModBlocks.WILDHAZEL_LISTVA);
                        entries.add(ModBlocks.HEWN_WILDHAZEL_LOG);
                        entries.add(ModBlocks.GRASS_BLOCK_MAPLEBIOM);
                        entries.add(ModBlocks.GRASS_BLOCK_BOT_MAPLEBIOM);
                        entries.add(ModBlocks.REDMAPLE_LISTVA);
                        entries.add(ModBlocks.REDMAPLE_LOG);
                        entries.add(ModBlocks.REDMAPLE_WOOD);
                        entries.add(ModBlocks.HEWN_REDMAPLE_LOG);
                        entries.add(ModBlocks.REDMAPLE_PLANKS);
                        entries.add(ModBlocks.REDMAPLE_PLANKS_TWO);
                        entries.add(ModBlocks.REDMAPLE_GRASS);
                        entries.add(ModBlocks.REDMAPLE_PETALS);
                        entries.add(ModBlocks.REDMAPLE_FENSE);
                        entries.add(ModBlocks.REDMAPLE_PLANKS_BUTTON);
                        entries.add(ModBlocks.REDMAPLE_FENSE_GATE);
                        entries.add(ModBlocks.REDMAPLE_STAIRS);
                        entries.add(ModBlocks.REDMAPLE_PLANKS_SLAB);
                        entries.add(ModBlocks.REDMAPLE_PLANKS_PRESSURE_PLATE);
                        entries.add(ModBlocks.REDMAPLE_STAIRS_TWO);
                        entries.add(ModBlocks.REDMAPLE_PLANKS_SLAB_TWO);
                        entries.add(ModBlocks.REDMAPLE_FLOWER);
                        entries.add(ModBlocks.REDMAPLE_FLOWER_LONG);
                        entries.add(ModBlocks.GINKGO_FLOWER);
                        entries.add(ModBlocks.CACTUS_FLOWER_1);
                        entries.add(ModBlocks.CACTUS_FLOWER_2);
                        entries.add(ModBlocks.CACTUS_FLOWER_3);
                        entries.add(ModBlocks.CACTUS_FLOWER_4);
                        entries.add(ModBlocks.DESERT_FLOWER_1);
                        entries.add(ModBlocks.DESERT_FLOWER_2);
                        entries.add(ModBlocks.DESERT_FLOWER_3);
                        entries.add(ModBlocks.DESERT_FLOWER_4);
                        entries.add((ModBlocks.MAPLE_COFFEE_TABLE));
                        entries.add(ModBlocks.SAKE_SET);
                        entries.add(ModBlocks.NEFRIT_BANNER);
                        entries.add(ModBlocks.BAMBUK_WIND);
                        entries.add(ModBlocks.GINKGO_GREEN_LEAVES);
                        entries.add(ModBlocks.GINKGO_YELLOW_LEAVES);
                        entries.add(ModBlocks.GINKGO_WOOD);
                        entries.add(ModBlocks.GINKGO_LOG);
                        entries.add(ModBlocks.HEWN_GINKGO_WOOD);
                        entries.add(ModBlocks.HEWN_GINKGO_LOG);
                        entries.add(ModBlocks.GRASS_BLOCK_FULL_GINKGOBIOM);
                        entries.add(ModBlocks.GRASS_BLOCK_GINKGOBIOM);
                        entries.add(ModBlocks.GRASS_BLOCK_BOT_GINKGOBIOM);


                    }).build());
    public static final ItemGroup MOBS = Registry.register(Registries.ITEM_GROUP, new Identifier(AvelWinter.MOD_ID, "mobs"),
            FabricItemGroup.builder().displayName(Text.translatable("itemgroup.mobs"))
                    .icon(() -> new ItemStack(ModItems.BLUE_FERRET_SPAWN_EGG)).entries((displayContext, entries) -> {
                        entries.add(ModItems.BLUE_WOLF_SPAWN_EGG);
                        entries.add(ModItems.BLUE_FERRET_SPAWN_EGG);
                        entries.add(ModItems.WALKING_CACTUS_SPAWN_EGG);
                        entries.add(ModItems.CACTUS_DOG_SPAWN_EGG);
                        entries.add(ModItems.PIVO_DAVIDA_SPAWN_EGG);
                    }).build());

    public static void registerItemGroups() {
        AvelWinter.LOGGER.info("Register Item Groups for" + AvelWinter.MOD_ID);
    }



}

