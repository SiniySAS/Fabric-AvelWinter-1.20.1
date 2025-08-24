package net.sas.avelwinter.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.sas.avelwinter.block.ModBlocks;



public class ModLootTableProvider extends FabricBlockLootTableProvider {
    public ModLootTableProvider(FabricDataOutput dataOutput) {
        super(dataOutput);
    }

    @Override
    public void generate() {
        addDrop(ModBlocks.WILDHAZEL_WOOD, ModBlocks.WILDHAZEL_LOG);
        addDrop(ModBlocks.REDMAPLE_FLOWER);
        addPottedPlantDrops(ModBlocks.POTTED_REDMAPLE_FLOWER);
        addDrop(ModBlocks.CACTUS_FLOWER_1);
        addPottedPlantDrops(ModBlocks.POTTED_CACTUS_FLOWER_1);
        addDrop(ModBlocks.CACTUS_FLOWER_2);
        addPottedPlantDrops(ModBlocks.POTTED_CACTUS_FLOWER_2);
        addDrop(ModBlocks.CACTUS_FLOWER_3);
        addPottedPlantDrops(ModBlocks.POTTED_CACTUS_FLOWER_3);
        addDrop(ModBlocks.CACTUS_FLOWER_4);
        addPottedPlantDrops(ModBlocks.POTTED_CACTUS_FLOWER_4);
        addDrop(ModBlocks.REDMAPLE_FLOWER_LONG, ModBlocks.REDMAPLE_FLOWER);
        addDrop(ModBlocks.DESERT_FLOWER_1, ModBlocks.DESERT_FLOWER_1);
        addDrop(ModBlocks.DESERT_FLOWER_2, ModBlocks.DESERT_FLOWER_2);
        addDrop(ModBlocks.DESERT_FLOWER_3, ModBlocks.DESERT_FLOWER_3);
        addDrop(ModBlocks.DESERT_FLOWER_4, ModBlocks.DESERT_FLOWER_4);
        addDrop(ModBlocks.REDMAPLE_PLANKS);
        addDrop(ModBlocks.REDMAPLE_PLANKS_TWO);
        addDrop(ModBlocks.REDMAPLE_PLANKS_BUTTON);
        addDrop(ModBlocks.REDMAPLE_PLANKS_PRESSURE_PLATE);
        addDrop(ModBlocks.REDMAPLE_STAIRS);
        addDrop(ModBlocks.REDMAPLE_PLANKS_SLAB, slabDrops(ModBlocks.REDMAPLE_PLANKS_SLAB));
        addDrop(ModBlocks.REDMAPLE_FENSE);
        addDrop(ModBlocks.REDMAPLE_FENSE_GATE);
        addDrop(ModBlocks.REDMAPLE_PLANKS_SLAB_TWO, slabDrops(ModBlocks.REDMAPLE_PLANKS_SLAB_TWO));
        addDrop(ModBlocks.REDMAPLE_STAIRS_TWO);
        addDrop(ModBlocks.WILDHAZEL_FENSE);
        addDrop(ModBlocks.WILDHAZEL_FENSE_GATE);
        addDrop(ModBlocks.WILDHAZEL_BUTTON);
        addDrop(ModBlocks.WILDHAZEL_PRESSURE_PLATE);
        addDrop(ModBlocks.WILDHAZEL_STAIRS);
        addDrop(ModBlocks.WILDHAZEL_SLAB, slabDrops(ModBlocks.WILDHAZEL_SLAB));

    }
}
