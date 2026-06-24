/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.util;

import com.jakub.jpremium.library.org.apache.http.Consts;
import com.jakub.jpremium.library.org.apache.http.util.Args;
import java.io.UnsupportedEncodingException;

public final class EncodingUtils {
    public static String getString(byte[] byArray, int n2, int n3, String string) {
        Args.notNull(byArray, "Input");
        Args.notEmpty(string, "Charset");
        try {
            return new String(byArray, n2, n3, string);
        }
        catch (UnsupportedEncodingException unsupportedEncodingException) {
            return new String(byArray, n2, n3);
        }
    }

    public static String getString(byte[] byArray, String string) {
        Args.notNull(byArray, "Input");
        return EncodingUtils.getString(byArray, 0, byArray.length, string);
    }

    public static byte[] getBytes(String string, String string2) {
        Args.notNull(string, "Input");
        Args.notEmpty(string2, "Charset");
        try {
            return string.getBytes(string2);
        }
        catch (UnsupportedEncodingException unsupportedEncodingException) {
            return string.getBytes();
        }
    }

    public static byte[] getAsciiBytes(String string) {
        Args.notNull(string, "Input");
        return string.getBytes(Consts.ASCII);
    }

    public static String getAsciiString(byte[] byArray, int n2, int n3) {
        Args.notNull(byArray, "Input");
        return new String(byArray, n2, n3, Consts.ASCII);
    }

    public static String getAsciiString(byte[] byArray) {
        Args.notNull(byArray, "Input");
        return EncodingUtils.getAsciiString(byArray, 0, byArray.length);
    }

    private EncodingUtils() {
    }
}

