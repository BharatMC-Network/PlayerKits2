/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.conn.scheme;

import com.jakub.jpremium.library.org.apache.http.annotation.Contract;
import com.jakub.jpremium.library.org.apache.http.annotation.ThreadingBehavior;
import com.jakub.jpremium.library.org.apache.http.conn.ConnectTimeoutException;
import com.jakub.jpremium.library.org.apache.http.conn.scheme.HostNameResolver;
import com.jakub.jpremium.library.org.apache.http.conn.scheme.SchemeSocketFactory;
import com.jakub.jpremium.library.org.apache.http.conn.scheme.SocketFactory;
import com.jakub.jpremium.library.org.apache.http.params.HttpConnectionParams;
import com.jakub.jpremium.library.org.apache.http.params.HttpParams;
import com.jakub.jpremium.library.org.apache.http.util.Args;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketTimeoutException;

@Deprecated
@Contract(threading=ThreadingBehavior.IMMUTABLE)
public class PlainSocketFactory
implements SchemeSocketFactory,
SocketFactory {
    private final HostNameResolver nameResolver;

    public static PlainSocketFactory getSocketFactory() {
        return new PlainSocketFactory();
    }

    @Deprecated
    public PlainSocketFactory(HostNameResolver hostNameResolver) {
        this.nameResolver = hostNameResolver;
    }

    public PlainSocketFactory() {
        this.nameResolver = null;
    }

    @Override
    public Socket createSocket(HttpParams httpParams) {
        return new Socket();
    }

    @Override
    public Socket createSocket() {
        return new Socket();
    }

    @Override
    public Socket connectSocket(Socket socket, InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, HttpParams httpParams) {
        Args.notNull(inetSocketAddress, "Remote address");
        Args.notNull(httpParams, "HTTP parameters");
        Socket socket2 = socket;
        if (socket2 == null) {
            socket2 = this.createSocket();
        }
        if (inetSocketAddress2 != null) {
            socket2.setReuseAddress(HttpConnectionParams.getSoReuseaddr(httpParams));
            socket2.bind(inetSocketAddress2);
        }
        int n2 = HttpConnectionParams.getConnectionTimeout(httpParams);
        int n3 = HttpConnectionParams.getSoTimeout(httpParams);
        try {
            socket2.setSoTimeout(n3);
            socket2.connect(inetSocketAddress, n2);
        }
        catch (SocketTimeoutException socketTimeoutException) {
            throw new ConnectTimeoutException("Connect to " + inetSocketAddress + " timed out");
        }
        return socket2;
    }

    @Override
    public final boolean isSecure(Socket socket) {
        return false;
    }

    @Override
    @Deprecated
    public Socket connectSocket(Socket socket, String string, int n2, InetAddress inetAddress, int n3, HttpParams httpParams) {
        InetSocketAddress inetSocketAddress = null;
        if (inetAddress != null || n3 > 0) {
            inetSocketAddress = new InetSocketAddress(inetAddress, n3 > 0 ? n3 : 0);
        }
        InetAddress inetAddress2 = this.nameResolver != null ? this.nameResolver.resolve(string) : InetAddress.getByName(string);
        InetSocketAddress inetSocketAddress2 = new InetSocketAddress(inetAddress2, n2);
        return this.connectSocket(socket, inetSocketAddress2, inetSocketAddress, httpParams);
    }
}

