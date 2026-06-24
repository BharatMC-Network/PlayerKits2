/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.conn.scheme;

import com.jakub.jpremium.library.org.apache.http.conn.scheme.SchemeSocketFactory;
import com.jakub.jpremium.library.org.apache.http.conn.scheme.SocketFactory;
import com.jakub.jpremium.library.org.apache.http.params.HttpParams;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;

@Deprecated
class SchemeSocketFactoryAdaptor
implements SchemeSocketFactory {
    private final SocketFactory factory;

    SchemeSocketFactoryAdaptor(SocketFactory socketFactory) {
        this.factory = socketFactory;
    }

    @Override
    public Socket connectSocket(Socket socket, InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, HttpParams httpParams) {
        String string = inetSocketAddress.getHostName();
        int n2 = inetSocketAddress.getPort();
        InetAddress inetAddress = null;
        int n3 = 0;
        if (inetSocketAddress2 != null) {
            inetAddress = inetSocketAddress2.getAddress();
            n3 = inetSocketAddress2.getPort();
        }
        return this.factory.connectSocket(socket, string, n2, inetAddress, n3, httpParams);
    }

    @Override
    public Socket createSocket(HttpParams httpParams) {
        return this.factory.createSocket();
    }

    @Override
    public boolean isSecure(Socket socket) {
        return this.factory.isSecure(socket);
    }

    public SocketFactory getFactory() {
        return this.factory;
    }

    public boolean equals(Object object) {
        if (object == null) {
            return false;
        }
        if (this == object) {
            return true;
        }
        return object instanceof SchemeSocketFactoryAdaptor ? this.factory.equals(((SchemeSocketFactoryAdaptor)object).factory) : this.factory.equals(object);
    }

    public int hashCode() {
        return this.factory.hashCode();
    }
}

