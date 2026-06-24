/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 */
package com.jakub.jpremium;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.jakub.jpremium.aa_0;
import java.security.SecureRandom;
import java.sql.Timestamp;
import java.time.Instant;
import java.util.Arrays;
import java.util.Optional;
import java.util.Random;
import java.util.UUID;
import java.util.regex.Pattern;

public class az {
    public static final Pattern a = Pattern.compile("[a-zA-Z0-9_]{2,16}");
    public static final Pattern b = Pattern.compile("[\\S]{2,32}@[\\S]{2,32}\\.[a-zA-Z]{2,16}");
    private static final Random d = new SecureRandom();
    private static final String e = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    private static final String f = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final String g = "0123456789";
    public static final Gson c = new GsonBuilder().excludeFieldsWithoutExposeAnnotation().registerTypeAdapter(Instant.class, (Object)new aa_0().nullSafe()).create();

    private az() {
        throw new AssertionError();
    }

    public static String a(int n2) {
        return az.a(e, n2);
    }

    public static String a() {
        return az.a(f, 6);
    }

    public static String b() {
        return az.a(g, 6);
    }

    private static String a(String string, int n2) {
        StringBuilder stringBuilder = new StringBuilder(n2);
        for (int i2 = 0; i2 < n2; ++i2) {
            int n3 = string.length();
            int n4 = d.nextInt(n3);
            char c2 = string.charAt(n4);
            stringBuilder.append(c2);
        }
        return stringBuilder.toString();
    }

    public static UUID a(String string) {
        String string2 = "OfflinePlayer:" + string;
        return UUID.nameUUIDFromBytes(string2.getBytes());
    }

    public static <T> T[] a(T[] TArray, T t2) {
        T[] TArray2 = Arrays.copyOf(TArray, TArray.length + 1);
        TArray2[0] = t2;
        System.arraycopy(TArray, 0, TArray2, 1, TArray.length);
        return TArray2;
    }

    public static <T> T[] a(T[] TArray) {
        T[] TArray2 = Arrays.copyOf(TArray, TArray.length - 1);
        System.arraycopy(TArray, 0, TArray2, 0, TArray.length - 1);
        return TArray2;
    }

    public static UUID b(String string) {
        return string == null || string.isEmpty() ? null : UUID.fromString(string.replaceAll("(\\w{8})(\\w{4})(\\w{4})(\\w{4})(\\w{12})", "$1-$2-$3-$4-$5"));
    }

    public static String a(UUID uUID) {
        return uUID == null ? null : uUID.toString().replace("-", "");
    }

    public static Instant a(Timestamp timestamp) {
        if (timestamp == null) {
            return null;
        }
        return timestamp.toInstant();
    }

    public static Timestamp a(Instant instant) {
        if (instant == null) {
            return null;
        }
        return Timestamp.from(instant);
    }

    public static String b(UUID uUID) {
        return az.a(uUID);
    }

    public static UUID c(String string) {
        return az.b(string);
    }

    public static Instant b(Timestamp timestamp) {
        return az.a(timestamp);
    }

    public static Timestamp b(Instant instant) {
        return az.a(instant);
    }

    public static Pattern d(String string) {
        if (string != null && !string.isBlank()) {
            return Pattern.compile(string);
        }
        return a;
    }

    public static Optional<UUID> e(String string) {
        try {
            if (string.length() == 32) {
                return Optional.of(UUID.fromString(string.replaceAll("(\\w{8})(\\w{4})(\\w{4})(\\w{4})(\\w{12})", "$1-$2-$3-$4-$5")));
            }
            if (string.length() == 36) {
                return Optional.of(UUID.fromString(string));
            }
        }
        catch (IllegalArgumentException illegalArgumentException) {
            // empty catch block
        }
        return Optional.empty();
    }
}

