/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.conn.scheme;

import com.jakub.jpremium.library.org.apache.http.conn.scheme.SocketFactory;
import java.net.Socket;

@Deprecated
public interface LayeredSocketFactory
extends SocketFactory {
    public Socket createSocket(Socket var1, String var2, int var3, boolean var4);
}

