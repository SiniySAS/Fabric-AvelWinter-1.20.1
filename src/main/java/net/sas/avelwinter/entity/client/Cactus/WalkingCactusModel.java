package net.sas.avelwinter.entity.client.Cactus;

import net.minecraft.util.Identifier;
import net.sas.avelwinter.AvelWinter;
import net.sas.avelwinter.entity.custom.WalkingCactus.WalkingCactusEntity;
import software.bernie.geckolib.model.GeoModel;

public class WalkingCactusModel extends GeoModel<WalkingCactusEntity> {
    @Override
    public Identifier getModelResource(WalkingCactusEntity walkingCactusEntity) {
        return new Identifier(AvelWinter.MOD_ID,"geo/walkingcactus.geo.json");
    }

    @Override
    public Identifier getTextureResource(WalkingCactusEntity walkingCactusEntity) {
        return new Identifier(AvelWinter.MOD_ID,"textures/entity/walkingcactus.png");
    }

    @Override
    public Identifier getAnimationResource(WalkingCactusEntity walkingCactusEntity) {
        return new Identifier(AvelWinter.MOD_ID,"animations/walkingcactus.animation.json");
    }
}
