package net.sas.avelwinter.entity.client.DragonDecoration;

import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.sas.avelwinter.AvelWinter;
import net.sas.avelwinter.entity.custom.DragonDecorationEntity.DragonDecorationEntity;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class DragonDecorationRenderer extends GeoEntityRenderer<DragonDecorationEntity> {
    public DragonDecorationRenderer(EntityRendererFactory.Context renderManager) {
        super(renderManager, new DragonDecorationModel());
    }

    public Identifier getTextureLocation(DragonDecorationEntity dragonDecorationEntity) {
        return new Identifier(AvelWinter.MOD_ID,"textures/entity/dragondecoration.png");
    }

    @Override
    public void render(DragonDecorationEntity entity, float entityYaw, float partialTick, MatrixStack poseStack,
                       VertexConsumerProvider bufferSource, int packedLight) {
        super.render(entity, entityYaw, partialTick, poseStack, bufferSource, packedLight);
    }
}
