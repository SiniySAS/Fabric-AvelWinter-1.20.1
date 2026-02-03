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
    public static final RegistryKey<DimensionOptions> VANSE_MINE_KEY = RegistryKey.of(RegistryKeys.DIMENSION,
            new Identifier(AvelWinter.MOD_ID, "vanse_mine"));
    public static final RegistryKey<World> VANSE_MINE_LEVEL_KEY = RegistryKey.of(RegistryKeys.WORLD,
            new Identifier(AvelWinter.MOD_ID, "vanse_mine"));
    public static final RegistryKey<DimensionType> VANSE_MINE_DIM_TYPE = RegistryKey.of(RegistryKeys.DIMENSION_TYPE,
            new Identifier(AvelWinter.MOD_ID, "vance_mine_type"));

    public static void bootstrapType(Registerable<DimensionType> context) {
        context.register(VANSE_MINE_DIM_TYPE, new DimensionType(
                OptionalLong.of(12000), // fixedTime
                false, // hasSkylight
                false, // hasCeiling
                false, // ultraWarm
                true, // natural
                1.0, // coordinateScale
                true, // bedWorks
                false, // respawnAnchorWorks
                -64, // minY
                256, // height
                256, // logicalHeight
                BlockTags.INFINIBURN_OVERWORLD, // infiniburn
                DimensionTypes.OVERWORLD_ID, // effectsLocation
                1.0f, // ambientLight
                new DimensionType.MonsterSettings(false, false, UniformIntProvider.create(0, 0), 0)));
    }
}
