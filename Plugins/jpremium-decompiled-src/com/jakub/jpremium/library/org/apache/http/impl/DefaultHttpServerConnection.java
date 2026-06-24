/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.impl;

import com.jakub.jpremium.library.org.apache.http.impl.SocketHttpServerConnection;
import com.jakub.jpremium.library.org.apache.http.params.HttpParams;
import com.jakub.jpremium.library.org.apache.http.util.Args;
import java.net.Socket;

@Deprecated
public class DefaultHttpServerConnection
extends SocketHttpServerConnection {
    @Override
    public void bind(Socket socket, HttpParams httpParams) {
        Args.notNull(socket, "Socket");
        Args.notNull(httpParams, "HTTP parameters");
        this.assertNotOpen();
        socket.setTcpNoDelay(httpParams.getBooleanParameter("http.tcp.nodelay", true));
        socket.setSoTimeout(httpParams.getIntParameter("http.socket.timeout", 0));
        socket.setKeepAlive(httpParams.getBooleanParameter("http.socket.keepalive", false));
        int n2 = httpParams.getIntParameter("http.socket.linger", -1);
        if (n2 >= 0) {
            socket.setSoLinger(n2 > 0, n2);
        }
        if (n2 >= 0) {
            socket.setSoLinger(n2 > 0, n2);
        }
        super.bind(socket, httpParams);
    }
}

