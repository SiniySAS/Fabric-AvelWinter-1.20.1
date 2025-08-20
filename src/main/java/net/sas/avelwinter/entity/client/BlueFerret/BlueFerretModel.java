package net.sas.avelwinter.entity.client.BlueFerret;

import net.minecraft.util.Identifier;
import net.sas.avelwinter.AvelWinter;
import net.sas.avelwinter.entity.custom.BlueFerret.BlueFerretEntity;
import software.bernie.geckolib.model.GeoModel;

public class BlueFerretModel extends GeoModel<BlueFerretEntity> {
    @Override
    public Identifier getModelResource(BlueFerretEntity blueFerretEntity) {
        return new Identifier(AvelWinter.MOD_ID, "geo/blueferret.geo.json");
    }

    @Override
    public Identifier getTextureResource(BlueFerretEntity blueFerretEntity) {
        return BlueFerretRenderer.LOCATION_BY_VARIANT.get(blueFerretEntity.getVariant());
    }

    @Override
    public Identifier getAnimationResource(BlueFerretEntity blueFerretEntity) {
        return new Identifier(AvelWinter.MOD_ID, "animations/blueferret.animation.json");
    }

}
