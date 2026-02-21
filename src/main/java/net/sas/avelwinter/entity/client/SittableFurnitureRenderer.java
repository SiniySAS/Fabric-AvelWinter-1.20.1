package net.sas.avelwinter.entity.client;

import net.minecraft.client.render.Frustum;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.util.Identifier;
import net.sas.avelwinter.entity.custom.SittableFurniture;

public class SittableFurnitureRenderer extends EntityRenderer<SittableFurniture> {
    public SittableFurnitureRenderer(EntityRendererFactory.Context ctx) {
        super(ctx);
    }

    @Override
    public Identifier getTexture(SittableFurniture entity) {
        return null;
    }

    @Override
    public boolean shouldRender(SittableFurniture entity, Frustum frustum, double x, double y, double z) {
        return true;
    }
}
