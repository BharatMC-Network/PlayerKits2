/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium;

public final class ax
extends Enum<ax> {
    public static final /* enum */ ax SQLITE = new ax();
    public static final /* enum */ ax MYSQL = new ax();
    public static final /* enum */ ax MARIADB = new ax();
    public static final /* enum */ ax POSTGRESQL = new ax();
    private static final /* synthetic */ ax[] $VALUES;

    public static ax[] values() {
        return (ax[])$VALUES.clone();
    }

    public static ax valueOf(String string) {
        return Enum.valueOf(ax.class, string);
    }

    private static /* synthetic */ ax[] a() {
        return new ax[]{SQLITE, MYSQL, MARIADB, POSTGRESQL};
    }

    static {
        $VALUES = ax.a();
    }
}

