/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.util;

public final class LangUtils {
    public static final int HASH_SEED = 17;
    public static final int HASH_OFFSET = 37;

    private LangUtils() {
    }

    public static int hashCode(int n2, int n3) {
        return n2 * 37 + n3;
    }

    public static int hashCode(int n2, boolean bl2) {
        return LangUtils.hashCode(n2, bl2 ? 1 : 0);
    }

    public static int hashCode(int n2, Object object) {
        return LangUtils.hashCode(n2, object != null ? object.hashCode() : 0);
    }

    public static boolean equals(Object object, Object object2) {
        return object == null ? object2 == null : object.equals(object2);
    }

    public static boolean equals(Object[] objectArray, Object[] objectArray2) {
        if (objectArray == null) {
            return objectArray2 == null;
        }
        if (objectArray2 != null && objectArray.length == objectArray2.length) {
            for (int i2 = 0; i2 < objectArray.length; ++i2) {
                if (LangUtils.equals(objectArray[i2], objectArray2[i2])) continue;
                return false;
            }
            return true;
        }
        return false;
    }
}

