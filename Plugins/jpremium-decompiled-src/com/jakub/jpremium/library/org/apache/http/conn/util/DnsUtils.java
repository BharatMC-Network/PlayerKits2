/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.conn.util;

public class DnsUtils {
    private DnsUtils() {
    }

    private static boolean isUpper(char c2) {
        return c2 >= 'A' && c2 <= 'Z';
    }

    public static String normalize(String string) {
        int n2;
        if (string == null) {
            return null;
        }
        int n3 = 0;
        for (n2 = string.length(); n2 > 0 && !DnsUtils.isUpper(string.charAt(n3)); --n2) {
            ++n3;
        }
        if (n2 > 0) {
            StringBuilder stringBuilder = new StringBuilder(string.length());
            stringBuilder.append(string, 0, n3);
            while (n2 > 0) {
                char c2 = string.charAt(n3);
                if (DnsUtils.isUpper(c2)) {
                    stringBuilder.append((char)(c2 + 32));
                } else {
                    stringBuilder.append(c2);
                }
                ++n3;
                --n2;
            }
            return stringBuilder.toString();
        }
        return string;
    }
}

