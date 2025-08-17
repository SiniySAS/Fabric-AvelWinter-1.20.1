package net.sas.avelwinter.item.custom;

import net.minecraft.block.WeepingVinesBlock;
import net.minecraft.block.WeepingVinesPlantBlock;
import net.sas.avelwinter.block.ModBlocks;

public class Snow_Vines_Plant extends WeepingVinesPlantBlock {
    public Snow_Vines_Plant(Settings settings) {
        super(settings);
    }
    @Override
    protected WeepingVinesBlock getStem() {
        return (WeepingVinesBlock) ModBlocks.SNOW_VINES;
    }
}
