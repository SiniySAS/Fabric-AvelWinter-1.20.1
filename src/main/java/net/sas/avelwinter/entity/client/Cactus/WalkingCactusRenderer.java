package net.sas.avelwinter.entity.client.Cactus;

import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.util.Identifier;
import net.sas.avelwinter.AvelWinter;
import net.sas.avelwinter.entity.custom.WalkingCactus.WalkingCactusEntity;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class WalkingCactusRenderer extends GeoEntityRenderer <WalkingCactusEntity> {
    public WalkingCactusRenderer(EntityRendererFactory.Context renderManager) {
        super(renderManager, new WalkingCactusModel());
    }
    public Identifier getTextureLocation(WalkingCactusEntity walkingCactusEntity) {
        return new Identifier(AvelWinter.MOD_ID,"textures/entity/walkingcactus.png");
    }
    protected float getDeathMaxRotation(WalkingCactusEntity walkingCactusEntity) {
        return 0.0F;
    }
}
