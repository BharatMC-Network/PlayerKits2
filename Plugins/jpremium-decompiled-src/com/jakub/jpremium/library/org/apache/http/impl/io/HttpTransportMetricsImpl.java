/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.impl.io;

import com.jakub.jpremium.library.org.apache.http.io.HttpTransportMetrics;

public class HttpTransportMetricsImpl
implements HttpTransportMetrics {
    private long bytesTransferred = 0L;

    @Override
    public long getBytesTransferred() {
        return this.bytesTransferred;
    }

    public void setBytesTransferred(long l2) {
        this.bytesTransferred = l2;
    }

    public void incrementBytesTransferred(long l2) {
        this.bytesTransferred += l2;
    }

    @Override
    public void reset() {
        this.bytesTransferred = 0L;
    }
}

