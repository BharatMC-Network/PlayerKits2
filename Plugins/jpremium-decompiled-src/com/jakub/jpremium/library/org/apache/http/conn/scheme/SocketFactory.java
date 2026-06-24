/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.conn.scheme;

import com.jakub.jpremium.library.org.apache.http.params.HttpParams;
import java.net.InetAddress;
import java.net.Socket;

@Deprecated
public interface SocketFactory {
    public Socket createSocket();

    public Socket connectSocket(Socket var1, String var2, int var3, InetAddress var4, int var5, HttpParams var6);

    public boolean isSecure(Socket var1);
}

