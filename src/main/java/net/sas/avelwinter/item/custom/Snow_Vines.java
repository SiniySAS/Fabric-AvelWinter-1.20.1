package net.sas.avelwinter.item.custom;

import net.minecraft.block.WeepingVinesBlock;
import net.minecraft.block.WeepingVinesPlantBlock;
import net.sas.avelwinter.block.ModBlocks;

public class Snow_Vines extends WeepingVinesBlock {
    public Snow_Vines(Settings settings) {
        super(settings);
    }

    @Override
    protected WeepingVinesPlantBlock getPlant() {
        return (WeepingVinesPlantBlock) ModBlocks.SNOW_VINES_PLANT;
    }
}
