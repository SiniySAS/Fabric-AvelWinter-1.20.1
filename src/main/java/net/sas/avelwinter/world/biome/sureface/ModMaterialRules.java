package net.sas.avelwinter.world.biome.sureface;


import net.minecraft.block.Block;
import net.minecraft.world.gen.surfacebuilder.MaterialRules;
import net.sas.avelwinter.block.ModBlocks;
import net.sas.avelwinter.world.biome.ModBiomes;



public class ModMaterialRules {
    private static final MaterialRules.MaterialRule GRASS_MAPLE = makeStateRule(ModBlocks.GRASS_BLOCK_MAPLEBIOM);
    private static final MaterialRules.MaterialRule DIRT_MAPLE = makeStateRule(ModBlocks.GRASS_BLOCK_BOT_MAPLEBIOM);
    private static final MaterialRules.MaterialRule GRASS_GINKGO = makeStateRule(ModBlocks.GRASS_BLOCK_GINKGOBIOM);
    private static final MaterialRules.MaterialRule DIRT_GINKGO = makeStateRule(ModBlocks.GRASS_BLOCK_BOT_GINKGOBIOM);

    public static MaterialRules.MaterialRule makeRules() {
        MaterialRules.MaterialCondition isAtOrAboveWaterLevel = MaterialRules.water(-1, 0);
        MaterialRules.MaterialRule grassSurface1 = MaterialRules.sequence(MaterialRules.condition(MaterialRules.biome(ModBiomes.MAPLE_FOREST),
                MaterialRules.condition(isAtOrAboveWaterLevel, GRASS_MAPLE)),DIRT_MAPLE);
        MaterialRules.MaterialRule grassSurface2 = MaterialRules.sequence(MaterialRules.condition(MaterialRules.biome(ModBiomes.GINKGO_FOREST),
                MaterialRules.condition(isAtOrAboveWaterLevel, GRASS_GINKGO)),DIRT_GINKGO);
        return MaterialRules.sequence(
                MaterialRules.condition(MaterialRules.biome(ModBiomes.MAPLE_FOREST), MaterialRules.sequence(MaterialRules.condition(MaterialRules.STONE_DEPTH_FLOOR, grassSurface1),DIRT_MAPLE)),
                MaterialRules.condition(MaterialRules.biome(ModBiomes.GINKGO_FOREST), MaterialRules.sequence(MaterialRules.condition(MaterialRules.STONE_DEPTH_FLOOR, grassSurface2),DIRT_GINKGO))
        );
    }

    private static MaterialRules.MaterialRule makeStateRule(Block block) {
        return MaterialRules.block(block.getDefaultState());
    }
}