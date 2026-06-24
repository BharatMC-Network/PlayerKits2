/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.conn;

import com.jakub.jpremium.library.org.apache.http.conn.ConnectTimeoutException;

public class ConnectionPoolTimeoutException
extends ConnectTimeoutException {
    private static final long serialVersionUID = -7898874842020245128L;

    public ConnectionPoolTimeoutException() {
    }

    public ConnectionPoolTimeoutException(String string) {
        super(string);
    }
}

