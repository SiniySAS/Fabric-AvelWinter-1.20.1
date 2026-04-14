package net.sas.avelwinter.datagen;

import com.eliotlash.mclib.math.functions.classic.Mod;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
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
        blockStateModelGenerator.registerTintableCross(ModBlocks.WILDE_RICE, BlockStateModelGenerator.TintType.NOT_TINTED);
        blockStateModelGenerator.registerFlowerPotPlant(ModBlocks.REDMAPLE_FLOWER, ModBlocks.POTTED_REDMAPLE_FLOWER, BlockStateModelGenerator.TintType.NOT_TINTED);
        blockStateModelGenerator.registerFlowerPotPlant(ModBlocks.CACTUS_FLOWER_1, ModBlocks.POTTED_CACTUS_FLOWER_1, BlockStateModelGenerator.TintType.NOT_TINTED);
        blockStateModelGenerator.registerFlowerPotPlant(ModBlocks.CACTUS_FLOWER_2, ModBlocks.POTTED_CACTUS_FLOWER_2, BlockStateModelGenerator.TintType.NOT_TINTED);
        blockStateModelGenerator.registerFlowerPotPlant(ModBlocks.CACTUS_FLOWER_3, ModBlocks.POTTED_CACTUS_FLOWER_3, BlockStateModelGenerator.TintType.NOT_TINTED);
        blockStateModelGenerator.registerFlowerPotPlant(ModBlocks.CACTUS_FLOWER_4, ModBlocks.POTTED_CACTUS_FLOWER_4, BlockStateModelGenerator.TintType.NOT_TINTED);
        blockStateModelGenerator.registerFlowerPotPlant(ModBlocks.GINKGO_FLOWER, ModBlocks.POTTED_GINKGO_FLOWER, BlockStateModelGenerator.TintType.NOT_TINTED);
        blockStateModelGenerator.registerLog(ModBlocks.REDMAPLE_LOG).log(ModBlocks.REDMAPLE_LOG).wood(ModBlocks.REDMAPLE_WOOD);
        blockStateModelGenerator.registerLog(ModBlocks.WILDHAZEL_LOG).wood(ModBlocks.WILDHAZEL_WOOD);
        blockStateModelGenerator.registerNorthDefaultHorizontalRotation(ModBlocks.MAPLE_COFFEE_TABLE);
        blockStateModelGenerator.registerNorthDefaultHorizontalRotation(ModBlocks.SAKE_SET);
        blockStateModelGenerator.registerNorthDefaultHorizontalRotation(ModBlocks.NEFRIT_BANNER);
        blockStateModelGenerator.registerNorthDefaultHorizontalRotation(ModBlocks.BAMBUK_WIND);
        blockStateModelGenerator.registerNorthDefaultHorizontalRotation(ModBlocks.PENIS_BOLSHOY);
        blockStateModelGenerator.registerNorthDefaultHorizontalRotation(ModBlocks.BOX_VANCE);
        blockStateModelGenerator.registerNorthDefaultHorizontalRotation(ModBlocks.BAMBOO_CHAIR);
        blockStateModelGenerator.registerNorthDefaultHorizontalRotation(ModBlocks.CHABUDAI);
        blockStateModelGenerator.registerNorthDefaultHorizontalRotation(ModBlocks.TEBURU);
        blockStateModelGenerator.registerNorthDefaultHorizontalRotation(ModBlocks.ZABUTON_RED);
        blockStateModelGenerator.registerNorthDefaultHorizontalRotation(ModBlocks.ZABUTON_GREEN);
        blockStateModelGenerator.registerNorthDefaultHorizontalRotation(ModBlocks.TATAMI);
        blockStateModelGenerator.registerNorthDefaultHorizontalRotation(ModBlocks.KANBAN_GU_RED);
        blockStateModelGenerator.registerNorthDefaultHorizontalRotation(ModBlocks.KANBAN_RI_RED);
        blockStateModelGenerator.registerNorthDefaultHorizontalRotation(ModBlocks.KANBAN_SO_RED);
        blockStateModelGenerator.registerNorthDefaultHorizontalRotation(ModBlocks.KANBAN_RED);
        blockStateModelGenerator.registerNorthDefaultHorizontalRotation(ModBlocks.KANBAN_GU_WHITE);
        blockStateModelGenerator.registerNorthDefaultHorizontalRotation(ModBlocks.KANBAN_WHITE);
        blockStateModelGenerator.registerNorthDefaultHorizontalRotation(ModBlocks.KANBAN_RI_WHITE);
        blockStateModelGenerator.registerNorthDefaultHorizontalRotation(ModBlocks.KANBAN_SO_WHITE);
        blockStateModelGenerator.registerNorthDefaultHorizontalRotation(ModBlocks.SCROLL_STACK);
        blockStateModelGenerator.registerNorthDefaultHorizontalRotation(ModBlocks.FENCE_SUGI);
        blockStateModelGenerator.registerNorthDefaultHorizontalRotation(ModBlocks.FENCE_SUGI_CORNER);
        blockStateModelGenerator.registerNorthDefaultHorizontalRotation(ModBlocks.PODZOR_SUGI);
        blockStateModelGenerator.registerNorthDefaultHorizontalRotation(ModBlocks.WALL_CIRCLE_LAMP_AKAI);
        blockStateModelGenerator.registerNorthDefaultHorizontalRotation(ModBlocks.WALL_LONG_LAMP_AKAI);
        blockStateModelGenerator.registerNorthDefaultHorizontalRotation(ModBlocks.VANCE_TEA);
        blockStateModelGenerator.registerNorthDefaultHorizontalRotation(ModBlocks.CHABUDAI_TEA);
        blockStateModelGenerator.registerNorthDefaultHorizontalRotation(ModBlocks.VAZE_LOTOS);
        blockStateModelGenerator.registerNorthDefaultHorizontalRotation(ModBlocks.VACE_WHITE_DIKIY_LOTOS);
        blockStateModelGenerator.registerNorthDefaultHorizontalRotation(ModBlocks.VACE_RED_DIKIY_LOTOS);
        blockStateModelGenerator.registerNorthDefaultHorizontalRotation(ModBlocks.LUSHI_TORY_LANTER);
        blockStateModelGenerator.registerNorthDefaultHorizontalRotation(ModBlocks.TORY_LANTER);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.HAPPY_BLOCK);

        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.SUGI_PANEL);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.CHAOTIC_ZONE_PORTAL_BLOCK);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.GINKGO_GREEN_LEAVES);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.GINKGO_YELLOW_LEAVES);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.GRASS_BLOCK_BOT_GINKGOBIOM);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.GRASS_BLOCK_FULL_GINKGOBIOM);
        blockStateModelGenerator.registerLog(ModBlocks.GINKGO_LOG).log(ModBlocks.GINKGO_LOG).wood(ModBlocks.GINKGO_WOOD);
        blockStateModelGenerator.registerLog(ModBlocks.HEWN_GINKGO_LOG).log(ModBlocks.HEWN_GINKGO_LOG).wood(ModBlocks.HEWN_GINKGO_WOOD);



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
        itemModelGenerator.register(ModItems.PIVO_DAVIDA_SPAWN_EGG,
                new Model(Optional.of(new Identifier("item/template_spawn_egg")),Optional.empty()));
        itemModelGenerator.register(ModItems.DRAGON_DECORATION_SPAWN_EGG,
                new Model(Optional.of(new Identifier("item/template_spawn_egg")),Optional.empty()));

    }

}
