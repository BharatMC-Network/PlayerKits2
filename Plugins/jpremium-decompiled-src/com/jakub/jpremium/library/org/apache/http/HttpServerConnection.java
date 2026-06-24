/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http;

import com.jakub.jpremium.library.org.apache.http.HttpConnection;
import com.jakub.jpremium.library.org.apache.http.HttpEntityEnclosingRequest;
import com.jakub.jpremium.library.org.apache.http.HttpRequest;
import com.jakub.jpremium.library.org.apache.http.HttpResponse;

public interface HttpServerConnection
extends HttpConnection {
    public HttpRequest receiveRequestHeader();

    public void receiveRequestEntity(HttpEntityEnclosingRequest var1);

    public void sendResponseHeader(HttpResponse var1);

    public void sendResponseEntity(HttpResponse var1);

    public void flush();
}

