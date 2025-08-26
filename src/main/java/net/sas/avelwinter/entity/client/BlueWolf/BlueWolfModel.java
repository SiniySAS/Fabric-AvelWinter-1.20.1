package net.sas.avelwinter.entity.client.BlueWolf;

import net.minecraft.util.Identifier;
import net.sas.avelwinter.AvelWinter;
import net.sas.avelwinter.entity.custom.BlueWolfEntity;
import software.bernie.geckolib.model.GeoModel;

public class BlueWolfModel extends GeoModel<BlueWolfEntity> {
    @Override
    public Identifier getModelResource(BlueWolfEntity blueWolfEntity) {
        return new Identifier(AvelWinter.MOD_ID,"geo/bluewolf.geo.json");
    }

    @Override
    public Identifier getTextureResource(BlueWolfEntity blueWolfEntity) {
        return new Identifier(AvelWinter.MOD_ID,"textures/entity/bluewolf.png");
    }

    @Override
    public Identifier getAnimationResource(BlueWolfEntity blueWolfEntity) {
        return new Identifier(AvelWinter.MOD_ID,"animations/bluewolf.animation.json");
    }

}
