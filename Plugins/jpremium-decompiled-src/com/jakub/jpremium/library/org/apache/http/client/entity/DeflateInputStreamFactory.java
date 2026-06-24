/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.client.entity;

import com.jakub.jpremium.library.org.apache.http.annotation.Contract;
import com.jakub.jpremium.library.org.apache.http.annotation.ThreadingBehavior;
import com.jakub.jpremium.library.org.apache.http.client.entity.DeflateInputStream;
import com.jakub.jpremium.library.org.apache.http.client.entity.InputStreamFactory;
import java.io.InputStream;

@Contract(threading=ThreadingBehavior.IMMUTABLE)
public class DeflateInputStreamFactory
implements InputStreamFactory {
    private static final DeflateInputStreamFactory INSTANCE = new DeflateInputStreamFactory();

    public static DeflateInputStreamFactory getInstance() {
        return INSTANCE;
    }

    @Override
    public InputStream create(InputStream inputStream) {
        return new DeflateInputStream(inputStream);
    }
}

