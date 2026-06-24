/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.conn.scheme;

import com.jakub.jpremium.library.org.apache.http.conn.scheme.LayeredSchemeSocketFactory;
import com.jakub.jpremium.library.org.apache.http.conn.scheme.SchemeLayeredSocketFactory;
import com.jakub.jpremium.library.org.apache.http.params.HttpParams;
import java.net.InetSocketAddress;
import java.net.Socket;

@Deprecated
class SchemeLayeredSocketFactoryAdaptor2
implements SchemeLayeredSocketFactory {
    private final LayeredSchemeSocketFactory factory;

    SchemeLayeredSocketFactoryAdaptor2(LayeredSchemeSocketFactory layeredSchemeSocketFactory) {
        this.factory = layeredSchemeSocketFactory;
    }

    @Override
    public Socket createSocket(HttpParams httpParams) {
        return this.factory.createSocket(httpParams);
    }

    @Override
    public Socket connectSocket(Socket socket, InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, HttpParams httpParams) {
        return this.factory.connectSocket(socket, inetSocketAddress, inetSocketAddress2, httpParams);
    }

    @Override
    public boolean isSecure(Socket socket) {
        return this.factory.isSecure(socket);
    }

    @Override
    public Socket createLayeredSocket(Socket socket, String string, int n2, HttpParams httpParams) {
        return this.factory.createLayeredSocket(socket, string, n2, true);
    }
}

