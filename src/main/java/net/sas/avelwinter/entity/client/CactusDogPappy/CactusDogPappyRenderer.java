package net.sas.avelwinter.entity.client.CactusDogPappy;

import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.util.Identifier;
import net.sas.avelwinter.AvelWinter;
import net.sas.avelwinter.entity.custom.CactusDogPappyEntity;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class CactusDogPappyRenderer extends GeoEntityRenderer<CactusDogPappyEntity> {
    public CactusDogPappyRenderer(EntityRendererFactory.Context renderManager) {
        super(renderManager, new CactusDogPappyModel());
    }
    public Identifier getTextureLocation(CactusDogPappyEntity cactusDogPappyEntity) {
        return new Identifier(AvelWinter.MOD_ID,"textures/entity/cactus_dog_pappy.png");
    }
    protected float getDeathMaxRotation(CactusDogPappyEntity cactusDogPappyEntity) {
        return 0.0F;
    }
}
