/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.conn;

import com.jakub.jpremium.library.org.apache.http.HttpInetConnection;
import com.jakub.jpremium.library.org.apache.http.conn.routing.HttpRoute;
import javax.net.ssl.SSLSession;

@Deprecated
public interface HttpRoutedConnection
extends HttpInetConnection {
    public boolean isSecure();

    public HttpRoute getRoute();

    public SSLSession getSSLSession();
}

