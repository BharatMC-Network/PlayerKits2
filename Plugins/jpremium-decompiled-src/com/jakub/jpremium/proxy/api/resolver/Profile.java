/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.proxy.api.resolver;

import com.jakub.jpremium.az;
import java.util.Objects;
import java.util.UUID;

public record Profile(UUID id, String name) {
    public Profile {
        Objects.requireNonNull(uUID);
        Objects.requireNonNull(string);
    }

    public static Profile of(String string, String string2) {
        return new Profile(az.c(string), string2);
    }
}

