/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http;

public class HttpException
extends Exception {
    private static final int FIRST_VALID_CHAR = 32;
    private static final long serialVersionUID = -5437299376222011036L;

    static String clean(String string) {
        int n2;
        char[] cArray = string.toCharArray();
        for (n2 = 0; n2 < cArray.length && cArray[n2] >= ' '; ++n2) {
        }
        if (n2 == cArray.length) {
            return string;
        }
        StringBuilder stringBuilder = new StringBuilder(cArray.length * 2);
        for (n2 = 0; n2 < cArray.length; ++n2) {
            char c2 = cArray[n2];
            if (c2 < ' ') {
                stringBuilder.append("[0x");
                String string2 = Integer.toHexString(n2);
                if (string2.length() == 1) {
                    stringBuilder.append("0");
                }
                stringBuilder.append(string2);
                stringBuilder.append("]");
                continue;
            }
            stringBuilder.append(c2);
        }
        return stringBuilder.toString();
    }

    public HttpException() {
    }

    public HttpException(String string) {
        super(HttpException.clean(string));
    }

    public HttpException(String string, Throwable throwable) {
        super(HttpException.clean(string));
        this.initCause(throwable);
    }
}

