package net.sas.avelwinter.entity.client;

import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.util.Identifier;
import net.sas.avelwinter.AvelWinter;

public class ModModelLayers {
    public static final EntityModelLayer BLUEWOLF =
            new EntityModelLayer(new Identifier(AvelWinter.MOD_ID,"bluewolf"), "main");
    public static final EntityModelLayer BLUEFERRET =
            new EntityModelLayer(new Identifier(AvelWinter.MOD_ID, "blueferret"),"main");
    public static final EntityModelLayer WALKING_CACTUS =
            new EntityModelLayer(new Identifier(AvelWinter.MOD_ID, "walkig_cactus"),"main");

}
