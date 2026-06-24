/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.impl.pool;

import com.jakub.jpremium.library.org.apache.http.HttpClientConnection;
import com.jakub.jpremium.library.org.apache.http.HttpHost;
import com.jakub.jpremium.library.org.apache.http.annotation.Contract;
import com.jakub.jpremium.library.org.apache.http.annotation.ThreadingBehavior;
import com.jakub.jpremium.library.org.apache.http.pool.PoolEntry;
import java.io.IOException;

@Contract(threading=ThreadingBehavior.SAFE_CONDITIONAL)
public class BasicPoolEntry
extends PoolEntry<HttpHost, HttpClientConnection> {
    public BasicPoolEntry(String string, HttpHost httpHost, HttpClientConnection httpClientConnection) {
        super(string, httpHost, httpClientConnection);
    }

    @Override
    public void close() {
        try {
            HttpClientConnection httpClientConnection = (HttpClientConnection)this.getConnection();
            try {
                int n2 = httpClientConnection.getSocketTimeout();
                if (n2 <= 0 || n2 > 1000) {
                    httpClientConnection.setSocketTimeout(1000);
                }
                httpClientConnection.close();
            }
            catch (IOException iOException) {
                httpClientConnection.shutdown();
            }
        }
        catch (IOException iOException) {
            // empty catch block
        }
    }

    @Override
    public boolean isClosed() {
        return !((HttpClientConnection)this.getConnection()).isOpen();
    }
}

