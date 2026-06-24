/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.commons.codec;

import java.io.InputStream;

public class Resources {
    public static InputStream getInputStream(String string) {
        InputStream inputStream = Resources.class.getClassLoader().getResourceAsStream(string);
        if (inputStream == null) {
            throw new IllegalArgumentException("Unable to resolve required resource: " + string);
        }
        return inputStream;
    }
}

