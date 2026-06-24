/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.conn;

import com.jakub.jpremium.library.org.apache.http.conn.ManagedClientConnection;
import java.util.concurrent.TimeUnit;

@Deprecated
public interface ClientConnectionRequest {
    public ManagedClientConnection getConnection(long var1, TimeUnit var3);

    public void abortRequest();
}

