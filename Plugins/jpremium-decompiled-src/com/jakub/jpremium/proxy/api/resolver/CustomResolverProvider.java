/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.proxy.api.resolver;

import com.jakub.jpremium.proxy.api.resolver.Resolver;
import java.util.Optional;

public class CustomResolverProvider {
    private static Resolver resolver;

    public static Optional<Resolver> getResolver() {
        return Optional.ofNullable(resolver);
    }

    public static void setResolver(Resolver resolver) {
        CustomResolverProvider.resolver = resolver;
    }
}

