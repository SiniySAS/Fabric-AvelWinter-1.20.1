package net.sas.avelwinter.world.dimension;

import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.intprovider.UniformIntProvider;
import net.minecraft.world.World;
import net.minecraft.world.dimension.DimensionOptions;
import net.minecraft.world.dimension.DimensionType;
import net.minecraft.world.dimension.DimensionTypes;
import net.sas.avelwinter.AvelWinter;

import java.util.OptionalLong;

public class ModDimensions {
    public static final RegistryKey<DimensionOptions> CHAOTIC_ZONE_KEY = RegistryKey.of(RegistryKeys.DIMENSION,
            new Identifier(AvelWinter.MOD_ID, "chaotic_zone"));
    public static final RegistryKey<World> CHAOTIC_ZONE_EVEL_KEY = RegistryKey.of(RegistryKeys.WORLD,
            new Identifier(AvelWinter.MOD_ID, "chaotic_zone"));
    public static final RegistryKey<DimensionType> CHAOTIC_ZONE_DIM_TYPE = RegistryKey.of(RegistryKeys.DIMENSION_TYPE,
            new Identifier(AvelWinter.MOD_ID, "chaotic_zone_type"));
}
