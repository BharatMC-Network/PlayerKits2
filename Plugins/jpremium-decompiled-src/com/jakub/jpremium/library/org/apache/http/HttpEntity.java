/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http;

import com.jakub.jpremium.library.org.apache.http.Header;
import java.io.InputStream;
import java.io.OutputStream;

public interface HttpEntity {
    public boolean isRepeatable();

    public boolean isChunked();

    public long getContentLength();

    public Header getContentType();

    public Header getContentEncoding();

    public InputStream getContent();

    public void writeTo(OutputStream var1);

    public boolean isStreaming();

    @Deprecated
    public void consumeContent();
}

