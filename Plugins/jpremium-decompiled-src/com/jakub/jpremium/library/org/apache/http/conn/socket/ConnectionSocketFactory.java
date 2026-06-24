/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.conn.socket;

import com.jakub.jpremium.library.org.apache.http.HttpHost;
import com.jakub.jpremium.library.org.apache.http.protocol.HttpContext;
import java.net.InetSocketAddress;
import java.net.Socket;

public interface ConnectionSocketFactory {
    public Socket createSocket(HttpContext var1);

    public Socket connectSocket(int var1, Socket var2, HttpHost var3, InetSocketAddress var4, InetSocketAddress var5, HttpContext var6);
}

