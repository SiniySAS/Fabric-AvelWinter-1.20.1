package net.sas.avelwinter.entity.client.BlueFerret;

import com.google.common.collect.Maps;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.sas.avelwinter.AvelWinter;
import net.sas.avelwinter.entity.custom.BlueFerret.BlueFerretEntity;
import net.sas.avelwinter.entity.custom.BlueFerret.BlueFerretVariant;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

import java.util.Map;

public class BlueFerretRenderer extends GeoEntityRenderer<BlueFerretEntity> {

    public static final Map<BlueFerretVariant, Identifier> LOCATION_BY_VARIANT =
            Util.make(Maps.newEnumMap(BlueFerretVariant.class), (map) -> {
                map.put(BlueFerretVariant.DEFAULT,
                        new Identifier(AvelWinter.MOD_ID, "textures/entity/blueferret.png"));
                map.put(BlueFerretVariant.VARIANT_1,
                        new Identifier(AvelWinter.MOD_ID, "textures/entity/blueferret_v2.png"));
                map.put(BlueFerretVariant.VARIANT_2,
                        new Identifier(AvelWinter.MOD_ID, "textures/entity/blueferret_v3.png"));
            });

    public BlueFerretRenderer(EntityRendererFactory.Context renderManager) {
        super(renderManager, new BlueFerretModel());
    }

    @Override
    public Identifier getTextureLocation(BlueFerretEntity animatable) {
        return LOCATION_BY_VARIANT.get(animatable.getVariant());
    }

    @Override
    public void render(BlueFerretEntity entity, float entityYaw, float partialTick, MatrixStack poseStack,
                       VertexConsumerProvider bufferSource, int packedLight) {
        if(entity.isBaby()){
            poseStack.scale(0.4f,0.4f,0.4f);
        }
        super.render(entity, entityYaw, partialTick, poseStack, bufferSource, packedLight);
    }
}
