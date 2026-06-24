/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.commons.codec.net;

import com.jakub.jpremium.library.org.apache.commons.codec.DecoderException;

class Utils {
    private static final int RADIX = 16;

    Utils() {
    }

    static int digit16(byte by2) {
        int n2 = Character.digit((char)by2, 16);
        if (n2 == -1) {
            throw new DecoderException("Invalid URL encoding: not a valid digit (radix 16): " + by2);
        }
        return n2;
    }

    static char hexDigit(int n2) {
        return Character.toUpperCase(Character.forDigit(n2 & 0xF, 16));
    }
}

