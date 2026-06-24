/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.proxy.api.resolver;

import com.jakub.jpremium.proxy.api.resolver.Profile;
import java.util.Optional;

public interface Resolver {
    public Optional<Profile> fetchProfile(String var1);
}

