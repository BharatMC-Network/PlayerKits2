/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.config;

import com.jakub.jpremium.library.org.apache.http.config.Registry;
import com.jakub.jpremium.library.org.apache.http.util.Args;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public final class RegistryBuilder<I> {
    private final Map<String, I> items = new HashMap<String, I>();

    public static <I> RegistryBuilder<I> create() {
        return new RegistryBuilder<I>();
    }

    RegistryBuilder() {
    }

    public RegistryBuilder<I> register(String string, I i2) {
        Args.notEmpty(string, "ID");
        Args.notNull(i2, "Item");
        this.items.put(string.toLowerCase(Locale.ROOT), i2);
        return this;
    }

    public Registry<I> build() {
        return new Registry<I>(this.items);
    }

    public String toString() {
        return this.items.toString();
    }
}

