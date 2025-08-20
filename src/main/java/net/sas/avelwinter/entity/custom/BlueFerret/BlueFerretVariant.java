package net.sas.avelwinter.entity.custom.BlueFerret;

import java.util.Arrays;
import java.util.Comparator;

public enum BlueFerretVariant {
    DEFAULT(0),
    VARIANT_1(1),
    VARIANT_2(2);

    private static final BlueFerretVariant[] BY_ID = Arrays.stream(values()).sorted(Comparator.
            comparingInt(BlueFerretVariant::getId)).toArray(BlueFerretVariant[]::new);
    private final int id;

    BlueFerretVariant(int id) {
        this.id = id;
    }

    public int getId() {
        return this.id;
    }

    public static BlueFerretVariant byId(int id) {
        return BY_ID[id % BY_ID.length];
    }
}
