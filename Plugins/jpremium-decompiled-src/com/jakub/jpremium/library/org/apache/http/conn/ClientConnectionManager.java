/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.conn;

import com.jakub.jpremium.library.org.apache.http.conn.ClientConnectionRequest;
import com.jakub.jpremium.library.org.apache.http.conn.ManagedClientConnection;
import com.jakub.jpremium.library.org.apache.http.conn.routing.HttpRoute;
import com.jakub.jpremium.library.org.apache.http.conn.scheme.SchemeRegistry;
import java.util.concurrent.TimeUnit;

@Deprecated
public interface ClientConnectionManager {
    public SchemeRegistry getSchemeRegistry();

    public ClientConnectionRequest requestConnection(HttpRoute var1, Object var2);

    public void releaseConnection(ManagedClientConnection var1, long var2, TimeUnit var4);

    public void closeIdleConnections(long var1, TimeUnit var3);

    public void closeExpiredConnections();

    public void shutdown();
}

