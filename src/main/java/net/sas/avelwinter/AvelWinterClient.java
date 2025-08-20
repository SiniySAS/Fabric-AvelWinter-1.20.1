package net.sas.avelwinter;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.render.RenderLayer;
import net.sas.avelwinter.entity.ModEntities;
import net.sas.avelwinter.entity.client.*;
import net.sas.avelwinter.entity.client.BlueFerret.BlueFerretRenderer;
import net.sas.avelwinter.entity.client.BlueWolf.BlueWolfModel;
import net.sas.avelwinter.entity.client.BlueWolf.BlueWolfRenderer;

import static net.sas.avelwinter.block.ModBlocks.*;

public class AvelWinterClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        BlockRenderLayerMap.INSTANCE.putBlocks(RenderLayer.getCutout(),COLD_CRYSTAL_BUD,SNOW_GRASS,SNOW_VINES,SNOW_VINES_PLANT,ICICLE,IVA_VINE,REDMAPLE_GRASS, REDMAPLE_PETALS, REDMAPLE_FLOWER, POTTED_REDMAPLE_FLOWER, REDMAPLE_FLOWER_LONG);


        EntityRendererRegistry.register(ModEntities.BLUEWOLF, BlueWolfRenderer::new);
        EntityRendererRegistry.register(ModEntities.BLUEFERRET, BlueFerretRenderer::new);
        EntityModelLayerRegistry.registerModelLayer(ModModelLayers.BLUEWOLF, BlueWolfModel::getTexturedModelData);
    }
}
