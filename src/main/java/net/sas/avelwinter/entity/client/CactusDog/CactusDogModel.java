package net.sas.avelwinter.entity.client.CactusDog;

import net.minecraft.util.Identifier;
import net.sas.avelwinter.AvelWinter;
import net.sas.avelwinter.entity.custom.CactusDog.CactusDogEntity;
import software.bernie.geckolib.model.GeoModel;

public class CactusDogModel extends GeoModel<CactusDogEntity> {
    @Override
    public Identifier getModelResource(CactusDogEntity cactusDogEntity) {
        return new Identifier(AvelWinter.MOD_ID,"geo/cactus_dog.geo.json");
    }

    @Override
    public Identifier getTextureResource(CactusDogEntity cactusDogEntity) {
        return new Identifier(AvelWinter.MOD_ID,"textures/entity/cactus_dog.png");
    }

    @Override
    public Identifier getAnimationResource(CactusDogEntity cactusDogEntity) {
        return new Identifier(AvelWinter.MOD_ID,"animations/cactus_dog.animation.json");
    }
}
