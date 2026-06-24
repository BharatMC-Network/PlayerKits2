/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.conn.scheme;

import com.jakub.jpremium.library.org.apache.http.conn.scheme.SchemeSocketFactory;
import com.jakub.jpremium.library.org.apache.http.params.HttpParams;
import java.net.Socket;

@Deprecated
public interface SchemeLayeredSocketFactory
extends SchemeSocketFactory {
    public Socket createLayeredSocket(Socket var1, String var2, int var3, HttpParams var4);
}

