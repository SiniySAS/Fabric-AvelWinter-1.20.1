package net.sas.avelwinter.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.block.BlockState;
import net.minecraft.data.client.*;
import net.minecraft.util.Identifier;
import net.sas.avelwinter.block.ModBlocks;
import net.sas.avelwinter.item.ModItems;

import java.util.Optional;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {
        blockStateModelGenerator.registerFlowerPotPlant(ModBlocks.REDMAPLE_FLOWER, ModBlocks.POTTED_REDMAPLE_FLOWER, BlockStateModelGenerator.TintType.NOT_TINTED);
        blockStateModelGenerator.registerFlowerPotPlant(ModBlocks.CACTUS_FLOWER_1, ModBlocks.POTTED_CACTUS_FLOWER_1, BlockStateModelGenerator.TintType.NOT_TINTED);
        blockStateModelGenerator.registerFlowerPotPlant(ModBlocks.CACTUS_FLOWER_2, ModBlocks.POTTED_CACTUS_FLOWER_2, BlockStateModelGenerator.TintType.NOT_TINTED);
        blockStateModelGenerator.registerFlowerPotPlant(ModBlocks.CACTUS_FLOWER_3, ModBlocks.POTTED_CACTUS_FLOWER_3, BlockStateModelGenerator.TintType.NOT_TINTED);
        blockStateModelGenerator.registerFlowerPotPlant(ModBlocks.CACTUS_FLOWER_4, ModBlocks.POTTED_CACTUS_FLOWER_4, BlockStateModelGenerator.TintType.NOT_TINTED);
        blockStateModelGenerator.registerLog(ModBlocks.REDMAPLE_LOG).log(ModBlocks.REDMAPLE_LOG).wood(ModBlocks.REDMAPLE_WOOD);
        blockStateModelGenerator.registerLog(ModBlocks.WILDHAZEL_LOG).wood(ModBlocks.WILDHAZEL_WOOD);

        BlockStateModelGenerator.BlockTexturePool wildhazel = blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.WILDHAZEL_PLANKS);
        wildhazel.slab(ModBlocks.WILDHAZEL_SLAB);
        wildhazel.stairs(ModBlocks.WILDHAZEL_STAIRS);
        wildhazel.button(ModBlocks.WILDHAZEL_BUTTON);
        wildhazel.fence(ModBlocks.WILDHAZEL_FENSE);
        wildhazel.fenceGate(ModBlocks.WILDHAZEL_FENSE_GATE);
        wildhazel.pressurePlate(ModBlocks.WILDHAZEL_PRESSURE_PLATE);

        BlockStateModelGenerator.BlockTexturePool redmaplePlanksPoolTwo = blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.REDMAPLE_PLANKS_TWO);
        redmaplePlanksPoolTwo.slab(ModBlocks.REDMAPLE_PLANKS_SLAB_TWO);
        redmaplePlanksPoolTwo.stairs(ModBlocks.REDMAPLE_STAIRS_TWO);


        BlockStateModelGenerator.BlockTexturePool redmaplePlanksPool = blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.REDMAPLE_PLANKS);
        redmaplePlanksPool.slab(ModBlocks.REDMAPLE_PLANKS_SLAB);
        redmaplePlanksPool.stairs(ModBlocks.REDMAPLE_STAIRS);
        redmaplePlanksPool.button(ModBlocks.REDMAPLE_PLANKS_BUTTON);
        redmaplePlanksPool.pressurePlate(ModBlocks.REDMAPLE_PLANKS_PRESSURE_PLATE);
        redmaplePlanksPool.fence(ModBlocks.REDMAPLE_FENSE);
        redmaplePlanksPool.fenceGate(ModBlocks.REDMAPLE_FENSE_GATE);
    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {
        itemModelGenerator.register(ModItems.CACTUS_LEATHER, Models.GENERATED);
        itemModelGenerator.register(ModItems.BLUE_FERRET_SPAWN_EGG,
                new Model(Optional.of(new Identifier("item/template_spawn_egg")),Optional.empty()));
        itemModelGenerator.register(ModItems.BLUE_WOLF_SPAWN_EGG,
                new Model(Optional.of(new Identifier("item/template_spawn_egg")),Optional.empty()));
        itemModelGenerator.register(ModItems.WALKING_CACTUS_SPAWN_EGG,
                new Model(Optional.of(new Identifier("item/template_spawn_egg")),Optional.empty()));
        itemModelGenerator.register(ModItems.CACTUS_DOG_SPAWN_EGG,
                new Model(Optional.of(new Identifier("item/template_spawn_egg")),Optional.empty()));
    }

}
