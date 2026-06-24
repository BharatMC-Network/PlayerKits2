/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.commons.codec.digest;

import java.security.SecureRandom;
import java.util.Random;

class B64 {
    static final String B64T_STRING = "./0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
    static final char[] B64T_ARRAY = "./0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz".toCharArray();

    B64() {
    }

    static void b64from24bit(byte by2, byte by3, byte by4, int n2, StringBuilder stringBuilder) {
        int n3 = by2 << 16 & 0xFFFFFF | by3 << 8 & 0xFFFF | by4 & 0xFF;
        int n4 = n2;
        while (n4-- > 0) {
            stringBuilder.append(B64T_ARRAY[n3 & 0x3F]);
            n3 >>= 6;
        }
    }

    static String getRandomSalt(int n2) {
        return B64.getRandomSalt(n2, new SecureRandom());
    }

    static String getRandomSalt(int n2, Random random) {
        StringBuilder stringBuilder = new StringBuilder(n2);
        for (int i2 = 1; i2 <= n2; ++i2) {
            stringBuilder.append(B64T_STRING.charAt(random.nextInt(B64T_STRING.length())));
        }
        return stringBuilder.toString();
    }
}

