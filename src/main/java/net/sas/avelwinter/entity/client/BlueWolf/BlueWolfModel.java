package net.sas.avelwinter.entity.client.BlueWolf;

import net.minecraft.util.Identifier;
import net.minecraft.util.math.MathHelper;
import net.sas.avelwinter.AvelWinter;
import net.sas.avelwinter.entity.custom.BlueWolfEntity;
import software.bernie.geckolib.constant.DataTickets;
import software.bernie.geckolib.core.animatable.model.CoreGeoBone;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.model.GeoModel;
import software.bernie.geckolib.model.data.EntityModelData;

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

    @Override
    public void setCustomAnimations(BlueWolfEntity animatable, long instanceId, AnimationState<BlueWolfEntity> animationState) {
        CoreGeoBone head = getAnimationProcessor().getBone("head");

        if (head != null) {
            EntityModelData entityData = animationState.getData(DataTickets.ENTITY_MODEL_DATA);
            head.setRotX(entityData.headPitch() * MathHelper.RADIANS_PER_DEGREE);
            head.setRotY(entityData.netHeadYaw() * MathHelper.RADIANS_PER_DEGREE);
        }
    }
}
