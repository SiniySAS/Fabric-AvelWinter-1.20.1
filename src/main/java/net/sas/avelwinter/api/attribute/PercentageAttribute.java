package net.sas.avelwinter.api.attribute;

import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributeInstance;

public class PercentageAttribute {
    private final EntityAttribute attribute;
    private final double minValue;
    private final double maxValue;

    public PercentageAttribute(EntityAttribute attribute, double minValue, double maxValue) {
        this.attribute = attribute;
        this.minValue = minValue;
        this.maxValue = maxValue;
    }

    public double getAsPercentage(EntityAttributeInstance instance) {
        double baseValue = instance.getBaseValue();
        // Нормализуем в диапазоне min-max
        return (baseValue - minValue) / (maxValue - minValue);
    }

    public void setFromPercentage(EntityAttributeInstance instance, double percentage) {
        double value = minValue + percentage * (maxValue - minValue);
        instance.setBaseValue(value);
    }

    // Дополнительные утилиты
}