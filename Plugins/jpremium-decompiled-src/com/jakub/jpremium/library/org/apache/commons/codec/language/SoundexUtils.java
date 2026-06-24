/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.commons.codec.language;

import com.jakub.jpremium.library.org.apache.commons.codec.StringEncoder;
import java.util.Locale;

final class SoundexUtils {
    SoundexUtils() {
    }

    static String clean(String string) {
        if (string == null || string.length() == 0) {
            return string;
        }
        int n2 = string.length();
        char[] cArray = new char[n2];
        int n3 = 0;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!Character.isLetter(string.charAt(i2))) continue;
            cArray[n3++] = string.charAt(i2);
        }
        if (n3 == n2) {
            return string.toUpperCase(Locale.ENGLISH);
        }
        return new String(cArray, 0, n3).toUpperCase(Locale.ENGLISH);
    }

    static int difference(StringEncoder stringEncoder, String string, String string2) {
        return SoundexUtils.differenceEncoded(stringEncoder.encode(string), stringEncoder.encode(string2));
    }

    static int differenceEncoded(String string, String string2) {
        if (string == null || string2 == null) {
            return 0;
        }
        int n2 = Math.min(string.length(), string2.length());
        int n3 = 0;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (string.charAt(i2) != string2.charAt(i2)) continue;
            ++n3;
        }
        return n3;
    }
}

