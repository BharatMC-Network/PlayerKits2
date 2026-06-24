/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium;

public final class ay
extends Enum<ay> {
    public static final /* enum */ ay FIXED = new ay();
    public static final /* enum */ ay REAL = new ay();
    public static final /* enum */ ay OFFLINE = new ay();
    private static final /* synthetic */ ay[] $VALUES;

    public static ay[] values() {
        return (ay[])$VALUES.clone();
    }

    public static ay valueOf(String string) {
        return Enum.valueOf(ay.class, string);
    }

    public boolean a() {
        return this == FIXED || this == REAL;
    }

    public boolean b() {
        return this == FIXED || this == OFFLINE;
    }

    private static /* synthetic */ ay[] c() {
        return new ay[]{FIXED, REAL, OFFLINE};
    }

    static {
        $VALUES = ay.c();
    }
}

