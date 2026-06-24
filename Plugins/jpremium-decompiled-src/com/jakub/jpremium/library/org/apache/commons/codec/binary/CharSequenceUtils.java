/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.commons.codec.binary;

public class CharSequenceUtils {
    static boolean regionMatches(CharSequence charSequence, boolean bl2, int n2, CharSequence charSequence2, int n3, int n4) {
        if (charSequence instanceof String && charSequence2 instanceof String) {
            return ((String)charSequence).regionMatches(bl2, n2, (String)charSequence2, n3, n4);
        }
        int n5 = n2;
        int n6 = n3;
        int n7 = n4;
        while (n7-- > 0) {
            char c2;
            char c3;
            if ((c3 = charSequence.charAt(n5++)) == (c2 = charSequence2.charAt(n6++))) continue;
            if (!bl2) {
                return false;
            }
            if (Character.toUpperCase(c3) == Character.toUpperCase(c2) || Character.toLowerCase(c3) == Character.toLowerCase(c2)) continue;
            return false;
        }
        return true;
    }
}

