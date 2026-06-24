/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.cache.Cache
 *  com.google.common.cache.CacheBuilder
 */
package com.jakub.jpremium;

import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

public class as {
    private static Cache<UUID, String> a;
    private static Cache<String, Integer> b;

    public static void a(long l2, long l3) {
        a = CacheBuilder.newBuilder().expireAfterWrite(Math.max(l2, 1L), TimeUnit.MINUTES).build();
        b = CacheBuilder.newBuilder().expireAfterWrite(Math.max(l3, 1L), TimeUnit.MINUTES).build();
    }

    public static String a(UUID uUID) {
        return (String)a.getIfPresent((Object)uUID);
    }

    public static void a(UUID uUID, String string) {
        a.put((Object)uUID, (Object)string);
    }

    public static void b(UUID uUID) {
        a.invalidate((Object)uUID);
    }

    public static int a(String string) {
        Integer n2 = (Integer)b.getIfPresent((Object)string);
        return n2 != null ? n2 : 0;
    }

    public static void b(String string) {
        Integer n2 = (Integer)b.getIfPresent((Object)string);
        if (n2 == null) {
            n2 = 0;
        }
        n2 = n2 + 1;
        b.put((Object)string, (Object)n2);
    }
}

