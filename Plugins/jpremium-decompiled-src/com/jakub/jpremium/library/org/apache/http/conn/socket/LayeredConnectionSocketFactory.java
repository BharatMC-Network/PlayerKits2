/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.conn.socket;

import com.jakub.jpremium.library.org.apache.http.conn.socket.ConnectionSocketFactory;
import com.jakub.jpremium.library.org.apache.http.protocol.HttpContext;
import java.net.Socket;

public interface LayeredConnectionSocketFactory
extends ConnectionSocketFactory {
    public Socket createLayeredSocket(Socket var1, String var2, int var3, HttpContext var4);
}

