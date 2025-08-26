package net.sas.avelwinter.entity.client.CactusDog;

import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.util.Identifier;
import net.sas.avelwinter.AvelWinter;
import net.sas.avelwinter.entity.custom.CactusDog.CactusDogEntity;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class CactusDogRenderer extends GeoEntityRenderer<CactusDogEntity> {
    public CactusDogRenderer(EntityRendererFactory.Context renderManager) {
        super(renderManager, new CactusDogModel());
    }
    public Identifier getTextureLocation(CactusDogEntity cactusDogEntity) {
        return new Identifier(AvelWinter.MOD_ID,"textures/entity/cactus_dog.png");
    }
    protected float getDeathMaxRotation(CactusDogEntity cactusDogEntity) {
        return 0.0F;
    }

}
