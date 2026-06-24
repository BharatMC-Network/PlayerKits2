/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.client.utils;

import com.jakub.jpremium.library.org.apache.http.annotation.Contract;
import com.jakub.jpremium.library.org.apache.http.annotation.ThreadingBehavior;
import com.jakub.jpremium.library.org.apache.http.client.utils.Idn;
import com.jakub.jpremium.library.org.apache.http.client.utils.JdkIdn;
import com.jakub.jpremium.library.org.apache.http.client.utils.Rfc3492Idn;

@Deprecated
@Contract(threading=ThreadingBehavior.IMMUTABLE)
public class Punycode {
    private static final Idn impl;

    public static String toUnicode(String string) {
        return impl.toUnicode(string);
    }

    static {
        Idn idn;
        try {
            idn = new JdkIdn();
        }
        catch (Exception exception) {
            idn = new Rfc3492Idn();
        }
        impl = idn;
    }
}

