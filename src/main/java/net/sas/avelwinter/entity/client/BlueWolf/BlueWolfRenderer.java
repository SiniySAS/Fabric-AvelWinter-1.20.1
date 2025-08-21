package net.sas.avelwinter.entity.client.BlueWolf;

import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.sas.avelwinter.AvelWinter;
import net.sas.avelwinter.entity.custom.BlueWolfEntity;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class BlueWolfRenderer extends GeoEntityRenderer<BlueWolfEntity> {
    public BlueWolfRenderer(EntityRendererFactory.Context renderManager) {
        super(renderManager, new BlueWolfModel());
    }

    public Identifier getTextureLocation(BlueWolfEntity blueWolfEntity) {
        return new Identifier(AvelWinter.MOD_ID,"textures/entity/bluewolf.png");
    }

    @Override
    public void render(BlueWolfEntity entity, float entityYaw, float partialTick, MatrixStack poseStack,
                       VertexConsumerProvider bufferSource, int packedLight) {
        if(entity.isBaby()){
            poseStack.scale(1.0f,1.0f,1.0f);
        }
        super.render(entity, entityYaw, partialTick, poseStack, bufferSource, packedLight);
    }
}
