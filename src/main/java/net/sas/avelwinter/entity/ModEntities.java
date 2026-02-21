package net.sas.avelwinter.entity;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.sas.avelwinter.AvelWinter;
import net.sas.avelwinter.entity.custom.BlueFerret.BlueFerretEntity;
import net.sas.avelwinter.entity.custom.BlueWolfEntity;
import net.sas.avelwinter.entity.custom.CactusDog.CactusDogEntity;
import net.sas.avelwinter.entity.custom.CactusDogPappyEntity;
import net.sas.avelwinter.entity.custom.DragonDecorationEntity.DragonDecorationEntity;
import net.sas.avelwinter.entity.custom.PivoDavidaEntity;
import net.sas.avelwinter.entity.custom.SittableFurniture;
import net.sas.avelwinter.entity.custom.WalkingCactus.WalkingCactusEntity;


public class ModEntities {

    public static final EntityType<BlueFerretEntity> BLUEFERRET = Registry.register(Registries.ENTITY_TYPE,
            new Identifier(AvelWinter.MOD_ID, "blueferret"),
            FabricEntityTypeBuilder.create(SpawnGroup.CREATURE, BlueFerretEntity::new)
                    .dimensions(EntityDimensions.fixed(0.8f,1.15f)).build());
    public static final EntityType<BlueWolfEntity> BLUEWOLF = Registry.register(Registries.ENTITY_TYPE,
            new Identifier(AvelWinter.MOD_ID, "bluewolf"),
            FabricEntityTypeBuilder.create(SpawnGroup.CREATURE, BlueWolfEntity::new)
                    .dimensions(EntityDimensions.fixed(1.2f, 1.5f)).build());
    public static final EntityType<WalkingCactusEntity> WALKING_CACTUS = Registry.register(Registries.ENTITY_TYPE,
            new Identifier(AvelWinter.MOD_ID, "walking_cactus"),
            FabricEntityTypeBuilder.create(SpawnGroup.CREATURE, WalkingCactusEntity::new)
                    .dimensions(EntityDimensions.fixed(1.0f,1.5f)).build());
    public static final EntityType<CactusDogEntity> CACTUS_DOG = Registry.register(Registries.ENTITY_TYPE,
            new Identifier(AvelWinter.MOD_ID, "cactus_dog"),
            FabricEntityTypeBuilder.create(SpawnGroup.CREATURE, CactusDogEntity::new)
                    .dimensions(EntityDimensions.fixed(0.8f,1.15f)).build());
    public static final EntityType<CactusDogPappyEntity> CACTUS_PAPPY_DOG = Registry.register(Registries.ENTITY_TYPE,
            new Identifier(AvelWinter.MOD_ID, "cactus_dog_pappy"),
            FabricEntityTypeBuilder.create(SpawnGroup.CREATURE, CactusDogPappyEntity::new)
                    .dimensions(EntityDimensions.fixed(0.8f,1.15f)).build());
    public static final EntityType<PivoDavidaEntity> PIVO_DAVIDA = Registry.register(Registries.ENTITY_TYPE,
            new Identifier(AvelWinter.MOD_ID, "pivo_davida"),
            FabricEntityTypeBuilder.create(SpawnGroup.CREATURE, PivoDavidaEntity::new)
                    .dimensions(EntityDimensions.fixed(0.8f,1.15f)).build());

    public static final EntityType<SittableFurniture> ZABUTON = Registry.register(Registries.ENTITY_TYPE,
            new Identifier(AvelWinter.MOD_ID, "zabuton_entity"),
            FabricEntityTypeBuilder.create(SpawnGroup.MISC, SittableFurniture::new)
                    .dimensions(EntityDimensions.fixed(0.0f,0.0f)).build());

    public static final EntityType<DragonDecorationEntity> DRAGONDECORATION = Registry.register(Registries.ENTITY_TYPE,
            new Identifier(AvelWinter.MOD_ID,"dragondecoration"),
            FabricEntityTypeBuilder.create(SpawnGroup.CREATURE, DragonDecorationEntity::new)
                    .dimensions(EntityDimensions.fixed(1.2f, 1.5f)).build());
}
