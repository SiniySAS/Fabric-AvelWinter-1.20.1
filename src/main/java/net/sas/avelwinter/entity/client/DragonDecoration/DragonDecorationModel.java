package net.sas.avelwinter.entity.client.DragonDecoration;

import net.minecraft.util.Identifier;
import net.sas.avelwinter.AvelWinter;
import net.sas.avelwinter.entity.custom.DragonDecorationEntity.DragonDecorationEntity;
import software.bernie.geckolib.model.GeoModel;

public class DragonDecorationModel extends GeoModel<DragonDecorationEntity> {
    @Override
    public Identifier getModelResource(DragonDecorationEntity dragonDecorationEntity) {
        return new Identifier(AvelWinter.MOD_ID,"geo/dragondecoration.geo.json");
    }

    @Override
    public Identifier getTextureResource(DragonDecorationEntity dragonDecorationEntity) {
        return new Identifier(AvelWinter.MOD_ID,"textures/entity/dragondecoration.png");
    }

    @Override
    public Identifier getAnimationResource(DragonDecorationEntity dragonDecorationEntity) {
        return null;
    }
}
