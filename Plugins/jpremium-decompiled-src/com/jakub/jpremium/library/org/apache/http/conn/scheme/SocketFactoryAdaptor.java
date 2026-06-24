/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.conn.scheme;

import com.jakub.jpremium.library.org.apache.http.conn.scheme.SchemeSocketFactory;
import com.jakub.jpremium.library.org.apache.http.conn.scheme.SocketFactory;
import com.jakub.jpremium.library.org.apache.http.params.BasicHttpParams;
import com.jakub.jpremium.library.org.apache.http.params.HttpParams;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;

@Deprecated
class SocketFactoryAdaptor
implements SocketFactory {
    private final SchemeSocketFactory factory;

    SocketFactoryAdaptor(SchemeSocketFactory schemeSocketFactory) {
        this.factory = schemeSocketFactory;
    }

    @Override
    public Socket createSocket() {
        BasicHttpParams basicHttpParams = new BasicHttpParams();
        return this.factory.createSocket(basicHttpParams);
    }

    @Override
    public Socket connectSocket(Socket socket, String string, int n2, InetAddress inetAddress, int n3, HttpParams httpParams) {
        InetSocketAddress inetSocketAddress = null;
        if (inetAddress != null || n3 > 0) {
            inetSocketAddress = new InetSocketAddress(inetAddress, n3 > 0 ? n3 : 0);
        }
        InetAddress inetAddress2 = InetAddress.getByName(string);
        InetSocketAddress inetSocketAddress2 = new InetSocketAddress(inetAddress2, n2);
        return this.factory.connectSocket(socket, inetSocketAddress2, inetSocketAddress, httpParams);
    }

    @Override
    public boolean isSecure(Socket socket) {
        return this.factory.isSecure(socket);
    }

    public SchemeSocketFactory getFactory() {
        return this.factory;
    }

    public boolean equals(Object object) {
        if (object == null) {
            return false;
        }
        if (this == object) {
            return true;
        }
        return object instanceof SocketFactoryAdaptor ? this.factory.equals(((SocketFactoryAdaptor)object).factory) : this.factory.equals(object);
    }

    public int hashCode() {
        return this.factory.hashCode();
    }
}

