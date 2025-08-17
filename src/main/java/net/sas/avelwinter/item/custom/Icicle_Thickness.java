package net.sas.avelwinter.item.custom;

import net.minecraft.util.StringIdentifiable;

public enum Icicle_Thickness implements StringIdentifiable {
    ICILE_TIP_MERGE("icile_tip_merge"),
    ICILE_TIP("icile_tip"),
    ICILE_FRUSTUM("icile_frustum"),
    ICILE_MIDDLE("icile_middle"),
    ICILE_BASE("icile_base");

    private final String name;

    private Icicle_Thickness(String name) {
        this.name = name;
    }

    public String toString() {
        return this.name;
    }

    @Override
    public String asString() {
        return this.name;
    }
}
