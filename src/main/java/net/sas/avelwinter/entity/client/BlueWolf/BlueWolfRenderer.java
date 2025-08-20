package net.sas.avelwinter.entity.client.BlueWolf;

import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.sas.avelwinter.AvelWinter;
import net.sas.avelwinter.entity.client.ModModelLayers;
import net.sas.avelwinter.entity.custom.BlueWolfEntity;

public class BlueWolfRenderer extends MobEntityRenderer<BlueWolfEntity, BlueWolfModel<BlueWolfEntity>> {
    private static final Identifier TEXTURE = new Identifier(AvelWinter.MOD_ID, "textures/entity/bluewolf.png");

    public BlueWolfRenderer(EntityRendererFactory.Context context) {
        super(context, new BlueWolfModel<>(context.getPart(ModModelLayers.BLUEWOLF)), 1.2f);
    }

    @Override
    public Identifier getTexture(BlueWolfEntity entity) {
        return TEXTURE;
    }

    @Override
    public void render(BlueWolfEntity mobEntity, float f, float g, MatrixStack matrixStack,
                       VertexConsumerProvider vertexConsumerProvider, int i) {

        super.render(mobEntity, f, g, matrixStack, vertexConsumerProvider, i);
    }
}
