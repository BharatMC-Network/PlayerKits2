/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium;

public class ab
extends Exception {
    private final String a;
    private final String b;
    private final Boolean c;

    public String a() {
        return this.a;
    }

    public String b() {
        return this.b;
    }

    public Boolean c() {
        return this.c;
    }

    public ab(String string) {
        this(string, "", false);
    }

    public ab(String string, String string2) {
        this(string, string2, false);
    }

    public ab(String string, Boolean bl2) {
        this(string, "", bl2);
    }

    public ab(String string, String string2, Boolean bl2) {
        this.a = string;
        this.b = string2;
        this.c = bl2;
    }
}

