/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.util;

import com.jakub.jpremium.library.org.apache.http.util.TextUtils;

public class Asserts {
    public static void check(boolean bl2, String string) {
        if (!bl2) {
            throw new IllegalStateException(string);
        }
    }

    public static void check(boolean bl2, String string, Object ... objectArray) {
        if (!bl2) {
            throw new IllegalStateException(String.format(string, objectArray));
        }
    }

    public static void check(boolean bl2, String string, Object object) {
        if (!bl2) {
            throw new IllegalStateException(String.format(string, object));
        }
    }

    public static void notNull(Object object, String string) {
        if (object == null) {
            throw new IllegalStateException(string + " is null");
        }
    }

    public static void notEmpty(CharSequence charSequence, String string) {
        if (TextUtils.isEmpty(charSequence)) {
            throw new IllegalStateException(string + " is empty");
        }
    }

    public static void notBlank(CharSequence charSequence, String string) {
        if (TextUtils.isBlank(charSequence)) {
            throw new IllegalStateException(string + " is blank");
        }
    }
}

