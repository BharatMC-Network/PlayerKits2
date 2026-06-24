/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.conn;

import com.jakub.jpremium.library.org.apache.http.HttpClientConnection;
import com.jakub.jpremium.library.org.apache.http.HttpHost;
import com.jakub.jpremium.library.org.apache.http.HttpInetConnection;
import com.jakub.jpremium.library.org.apache.http.params.HttpParams;
import java.net.Socket;

@Deprecated
public interface OperatedClientConnection
extends HttpClientConnection,
HttpInetConnection {
    public HttpHost getTargetHost();

    public boolean isSecure();

    public Socket getSocket();

    public void opening(Socket var1, HttpHost var2);

    public void openCompleted(boolean var1, HttpParams var2);

    public void update(Socket var1, HttpHost var2, boolean var3, HttpParams var4);
}

