/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.conn;

import com.jakub.jpremium.library.org.apache.http.HttpClientConnection;
import com.jakub.jpremium.library.org.apache.http.conn.ConnectionRequest;
import com.jakub.jpremium.library.org.apache.http.conn.routing.HttpRoute;
import com.jakub.jpremium.library.org.apache.http.protocol.HttpContext;
import java.util.concurrent.TimeUnit;

public interface HttpClientConnectionManager {
    public ConnectionRequest requestConnection(HttpRoute var1, Object var2);

    public void releaseConnection(HttpClientConnection var1, Object var2, long var3, TimeUnit var5);

    public void connect(HttpClientConnection var1, HttpRoute var2, int var3, HttpContext var4);

    public void upgrade(HttpClientConnection var1, HttpRoute var2, HttpContext var3);

    public void routeComplete(HttpClientConnection var1, HttpRoute var2, HttpContext var3);

    public void closeIdleConnections(long var1, TimeUnit var3);

    public void closeExpiredConnections();

    public void shutdown();
}

