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
        addDrop(ModBlocks.REDMAPLE_FLOWER);
        addPottedPlantDrops(ModBlocks.POTTED_REDMAPLE_FLOWER);
        addDrop(ModBlocks.REDMAPLE_FLOWER_LONG, ModBlocks.REDMAPLE_FLOWER);
    }
}
