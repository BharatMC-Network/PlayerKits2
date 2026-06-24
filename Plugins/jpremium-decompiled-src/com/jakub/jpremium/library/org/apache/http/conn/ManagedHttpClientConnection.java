/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.conn;

import com.jakub.jpremium.library.org.apache.http.HttpClientConnection;
import com.jakub.jpremium.library.org.apache.http.HttpInetConnection;
import java.net.Socket;
import javax.net.ssl.SSLSession;

public interface ManagedHttpClientConnection
extends HttpClientConnection,
HttpInetConnection {
    public String getId();

    public void bind(Socket var1);

    public Socket getSocket();

    public SSLSession getSSLSession();
}

