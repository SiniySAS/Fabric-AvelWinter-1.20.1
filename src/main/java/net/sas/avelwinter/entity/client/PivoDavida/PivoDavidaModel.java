package net.sas.avelwinter.entity.client.PivoDavida;

import net.minecraft.util.Identifier;
import net.sas.avelwinter.AvelWinter;
import net.sas.avelwinter.entity.custom.PivoDavidaEntity;
import software.bernie.geckolib.model.GeoModel;

public class PivoDavidaModel extends GeoModel<PivoDavidaEntity> {
    @Override
    public Identifier getModelResource(PivoDavidaEntity pivoDavidaEntity) {
        return new Identifier(AvelWinter.MOD_ID,"geo/pivo_davida.geo.json");
    }

    @Override
    public Identifier getTextureResource(PivoDavidaEntity pivoDavidaEntity) {
        return new Identifier(AvelWinter.MOD_ID,"textures/entity/pivo_davida.png");
    }

    @Override
    public Identifier getAnimationResource(PivoDavidaEntity pivoDavidaEntity) {
        return new Identifier(AvelWinter.MOD_ID,"animations/pivo_davida.animation.json");
    }
}
