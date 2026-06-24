/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http;

import com.jakub.jpremium.library.org.apache.http.HttpException;
import java.io.IOException;

public class ConnectionClosedException
extends IOException {
    private static final long serialVersionUID = 617550366255636674L;

    public ConnectionClosedException() {
        super("Connection is closed");
    }

    public ConnectionClosedException(String string) {
        super(HttpException.clean(string));
    }

    public ConnectionClosedException(String string, Object ... objectArray) {
        super(HttpException.clean(String.format(string, objectArray)));
    }
}

