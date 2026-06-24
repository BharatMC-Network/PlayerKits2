/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.conn;

import com.jakub.jpremium.library.org.apache.http.HttpClientConnection;
import com.jakub.jpremium.library.org.apache.http.concurrent.Cancellable;
import java.util.concurrent.TimeUnit;

public interface ConnectionRequest
extends Cancellable {
    public HttpClientConnection get(long var1, TimeUnit var3);
}

