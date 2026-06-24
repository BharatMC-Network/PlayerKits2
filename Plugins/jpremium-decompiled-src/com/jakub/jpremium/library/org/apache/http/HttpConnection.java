/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http;

import com.jakub.jpremium.library.org.apache.http.HttpConnectionMetrics;
import java.io.Closeable;

public interface HttpConnection
extends Closeable {
    @Override
    public void close();

    public boolean isOpen();

    public boolean isStale();

    public void setSocketTimeout(int var1);

    public int getSocketTimeout();

    public void shutdown();

    public HttpConnectionMetrics getMetrics();
}

