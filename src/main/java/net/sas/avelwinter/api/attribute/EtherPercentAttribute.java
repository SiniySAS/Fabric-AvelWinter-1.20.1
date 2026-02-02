package net.sas.avelwinter.api.attribute;

import net.minecraft.entity.attribute.EntityAttribute;

public class EtherPercentAttribute extends PercentageAttribute implements EtherAttribute{
    public EtherPercentAttribute(EntityAttribute attribute, double minValue, double maxValue) {
        super(attribute, minValue, maxValue);
    }
}
