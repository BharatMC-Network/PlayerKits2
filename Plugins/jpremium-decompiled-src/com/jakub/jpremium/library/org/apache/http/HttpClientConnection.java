/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http;

import com.jakub.jpremium.library.org.apache.http.HttpConnection;
import com.jakub.jpremium.library.org.apache.http.HttpEntityEnclosingRequest;
import com.jakub.jpremium.library.org.apache.http.HttpRequest;
import com.jakub.jpremium.library.org.apache.http.HttpResponse;

public interface HttpClientConnection
extends HttpConnection {
    public boolean isResponseAvailable(int var1);

    public void sendRequestHeader(HttpRequest var1);

    public void sendRequestEntity(HttpEntityEnclosingRequest var1);

    public HttpResponse receiveResponseHeader();

    public void receiveResponseEntity(HttpResponse var1);

    public void flush();
}

