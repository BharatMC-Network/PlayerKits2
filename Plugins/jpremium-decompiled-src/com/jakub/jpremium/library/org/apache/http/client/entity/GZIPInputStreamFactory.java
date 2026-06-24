/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.client.entity;

import com.jakub.jpremium.library.org.apache.http.annotation.Contract;
import com.jakub.jpremium.library.org.apache.http.annotation.ThreadingBehavior;
import com.jakub.jpremium.library.org.apache.http.client.entity.InputStreamFactory;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;

@Contract(threading=ThreadingBehavior.IMMUTABLE)
public class GZIPInputStreamFactory
implements InputStreamFactory {
    private static final GZIPInputStreamFactory INSTANCE = new GZIPInputStreamFactory();

    public static GZIPInputStreamFactory getInstance() {
        return INSTANCE;
    }

    @Override
    public InputStream create(InputStream inputStream) {
        return new GZIPInputStream(inputStream);
    }
}

