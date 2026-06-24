/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.commons.codec.digest;

import com.jakub.jpremium.library.org.apache.commons.codec.digest.Md5Crypt;
import com.jakub.jpremium.library.org.apache.commons.codec.digest.Sha2Crypt;
import com.jakub.jpremium.library.org.apache.commons.codec.digest.UnixCrypt;
import java.nio.charset.StandardCharsets;

public class Crypt {
    public static String crypt(byte[] byArray) {
        return Crypt.crypt(byArray, null);
    }

    public static String crypt(byte[] byArray, String string) {
        if (string == null) {
            return Sha2Crypt.sha512Crypt(byArray);
        }
        if (string.startsWith("$6$")) {
            return Sha2Crypt.sha512Crypt(byArray, string);
        }
        if (string.startsWith("$5$")) {
            return Sha2Crypt.sha256Crypt(byArray, string);
        }
        if (string.startsWith("$1$")) {
            return Md5Crypt.md5Crypt(byArray, string);
        }
        return UnixCrypt.crypt(byArray, string);
    }

    public static String crypt(String string) {
        return Crypt.crypt(string, null);
    }

    public static String crypt(String string, String string2) {
        return Crypt.crypt(string.getBytes(StandardCharsets.UTF_8), string2);
    }
}

