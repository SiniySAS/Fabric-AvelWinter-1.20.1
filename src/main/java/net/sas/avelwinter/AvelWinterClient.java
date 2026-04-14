package net.sas.avelwinter;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.render.RenderLayer;
import net.sas.avelwinter.block.ModBlocks;
import net.sas.avelwinter.entity.ModEntities;
import net.sas.avelwinter.entity.client.BlueFerret.BlueFerretRenderer;
import net.sas.avelwinter.entity.client.BlueWolf.BlueWolfRenderer;
import net.sas.avelwinter.entity.client.Cactus.WalkingCactusRenderer;
import net.sas.avelwinter.entity.client.CactusDog.CactusDogRenderer;
import net.sas.avelwinter.entity.client.CactusDogPappy.CactusDogPappyRenderer;
import net.sas.avelwinter.entity.client.DragonDecoration.DragonDecorationRenderer;
import net.sas.avelwinter.entity.client.PivoDavida.PivoDavidaRenderer;
import net.sas.avelwinter.entity.client.SittableFurnitureRenderer;


import static net.sas.avelwinter.block.ModBlocks.*;

public class AvelWinterClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        BlockRenderLayerMap.INSTANCE.putBlocks(RenderLayer.getCutout(),COLD_CRYSTAL_BUD,SNOW_GRASS,SNOW_VINES,SNOW_VINES_PLANT,ICICLE,IVA_VINE,REDMAPLE_GRASS,
                REDMAPLE_PETALS, REDMAPLE_FLOWER, POTTED_REDMAPLE_FLOWER, REDMAPLE_FLOWER_LONG, CACTUS_FLOWER_1, POTTED_CACTUS_FLOWER_1,
                CACTUS_FLOWER_2, POTTED_CACTUS_FLOWER_2, CACTUS_FLOWER_3, POTTED_CACTUS_FLOWER_3, CACTUS_FLOWER_4, POTTED_CACTUS_FLOWER_4,
                DESERT_FLOWER_1, DESERT_FLOWER_2,DESERT_FLOWER_3,DESERT_FLOWER_4, BAMBUK_WIND, WILDE_RICE, POTTED_GINKGO_FLOWER, GINKGO_FLOWER,
                PENIS_BOLSHOY,BOX_VANCE,BAMBOO_CHAIR,CHABUDAI, ANDON,TEBURU,KANBAN_RED,KANBAN_GU_RED,KANBAN_SO_RED,KANBAN_RI_RED,
                KANBAN_WHITE,KANBAN_GU_WHITE,KANBAN_RI_WHITE,KANBAN_SO_WHITE,SCROLL_STACK,FENCE_SUGI,FENCE_SUGI_CORNER,PODZOR_SUGI,
                WALL_CIRCLE_LAMP_AKAI, WALL_LONG_LAMP_AKAI,VANCE_TEA,CHABUDAI_TEA,WATER_LOTUS_WHITE, WATER_LOTUS_RED,LITLE_LILY_PAD,VACE_WHITE_DIKIY_LOTOS,VACE_RED_DIKIY_LOTOS,BIG_LILY_PAD,TORY_LANTER,LUSHI_TORY_LANTER);
        BlockRenderLayerMap.INSTANCE.putBlocks(RenderLayer.getTranslucent(),SHOJI);




        EntityRendererRegistry.register(ModEntities.CACTUS_PAPPY_DOG, CactusDogPappyRenderer::new);
        EntityRendererRegistry.register(ModEntities.CACTUS_DOG, CactusDogRenderer::new);
        EntityRendererRegistry.register(ModEntities.BLUEFERRET, BlueFerretRenderer::new);
        EntityRendererRegistry.register(ModEntities.BLUEWOLF, BlueWolfRenderer::new);
        EntityRendererRegistry.register(ModEntities.WALKING_CACTUS, WalkingCactusRenderer::new);
        EntityRendererRegistry.register(ModEntities.PIVO_DAVIDA, PivoDavidaRenderer::new);

        EntityRendererRegistry.register(ModEntities.ZABUTON, SittableFurnitureRenderer::new);
        EntityRendererRegistry.register(ModEntities.DRAGONDECORATION, DragonDecorationRenderer::new);


    }
}
