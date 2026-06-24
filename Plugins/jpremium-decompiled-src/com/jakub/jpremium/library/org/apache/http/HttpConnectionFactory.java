/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http;

import com.jakub.jpremium.library.org.apache.http.HttpConnection;
import java.net.Socket;

public interface HttpConnectionFactory<T extends HttpConnection> {
    public T createConnection(Socket var1);
}

