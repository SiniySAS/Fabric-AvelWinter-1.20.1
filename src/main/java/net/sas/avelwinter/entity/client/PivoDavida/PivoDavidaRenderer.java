package net.sas.avelwinter.entity.client.PivoDavida;

import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.util.Identifier;
import net.sas.avelwinter.AvelWinter;
import net.sas.avelwinter.entity.custom.PivoDavidaEntity;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class PivoDavidaRenderer extends GeoEntityRenderer<PivoDavidaEntity> {
    public PivoDavidaRenderer(EntityRendererFactory.Context renderManager) {
        super(renderManager, new PivoDavidaModel());
    }
    public Identifier getTextureLocation(PivoDavidaEntity pivoDavidaEntity) {
        return new Identifier(AvelWinter.MOD_ID,"textures/entity/pivo_davida.png");
    }
    protected float getDeathMaxRotation(PivoDavidaEntity pivoDavidaEntity) {
        return 0.0F;
    }
}
