package net.sas.avelwinter.entity.client.CactusDogPappy;

import net.minecraft.util.Identifier;
import net.sas.avelwinter.AvelWinter;
import net.sas.avelwinter.entity.custom.CactusDogPappyEntity;
import software.bernie.geckolib.model.GeoModel;

public class CactusDogPappyModel extends GeoModel<CactusDogPappyEntity> {
    @Override
    public Identifier getModelResource(CactusDogPappyEntity cactusDogPappyEntity) {
        return new Identifier(AvelWinter.MOD_ID,"geo/cactus_dog_pappy.geo.json");
    }

    @Override
    public Identifier getTextureResource(CactusDogPappyEntity cactusDogPappyEntity) {
        return new Identifier(AvelWinter.MOD_ID,"textures/entity/cactus_dog_pappy.png");
    }

    @Override
    public Identifier getAnimationResource(CactusDogPappyEntity cactusDogPappyEntity) {
        return new Identifier(AvelWinter.MOD_ID,"animations/cactus_dog_pappy.animation.json");
    }
}
