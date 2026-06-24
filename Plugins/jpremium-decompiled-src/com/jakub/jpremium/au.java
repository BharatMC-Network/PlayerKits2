/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.UUID;

public class au {
    private au() {
        throw new AssertionError();
    }

    public static String a(String string) {
        return Base64.getEncoder().encodeToString(string.getBytes(StandardCharsets.UTF_8));
    }

    public static UUID b(String string) {
        return UUID.fromString(string.replaceAll("(\\w{8})(\\w{4})(\\w{4})(\\w{4})(\\w{12})", "$1-$2-$3-$4-$5"));
    }

    public static boolean c(String string) {
        try {
            Class.forName(string);
            return true;
        }
        catch (ClassNotFoundException classNotFoundException) {
            return false;
        }
    }
}

