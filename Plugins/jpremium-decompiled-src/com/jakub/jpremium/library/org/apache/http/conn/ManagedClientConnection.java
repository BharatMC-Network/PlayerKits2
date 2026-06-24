/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.conn;

import com.jakub.jpremium.library.org.apache.http.HttpHost;
import com.jakub.jpremium.library.org.apache.http.conn.ConnectionReleaseTrigger;
import com.jakub.jpremium.library.org.apache.http.conn.HttpRoutedConnection;
import com.jakub.jpremium.library.org.apache.http.conn.ManagedHttpClientConnection;
import com.jakub.jpremium.library.org.apache.http.conn.routing.HttpRoute;
import com.jakub.jpremium.library.org.apache.http.params.HttpParams;
import com.jakub.jpremium.library.org.apache.http.protocol.HttpContext;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLSession;

@Deprecated
public interface ManagedClientConnection
extends ConnectionReleaseTrigger,
HttpRoutedConnection,
ManagedHttpClientConnection {
    @Override
    public boolean isSecure();

    @Override
    public HttpRoute getRoute();

    @Override
    public SSLSession getSSLSession();

    public void open(HttpRoute var1, HttpContext var2, HttpParams var3);

    public void tunnelTarget(boolean var1, HttpParams var2);

    public void tunnelProxy(HttpHost var1, boolean var2, HttpParams var3);

    public void layerProtocol(HttpContext var1, HttpParams var2);

    public void markReusable();

    public void unmarkReusable();

    public boolean isMarkedReusable();

    public void setState(Object var1);

    public Object getState();

    public void setIdleDuration(long var1, TimeUnit var3);
}

