/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.client;

import com.jakub.jpremium.library.org.apache.http.HttpHost;
import com.jakub.jpremium.library.org.apache.http.HttpRequest;
import com.jakub.jpremium.library.org.apache.http.HttpResponse;
import com.jakub.jpremium.library.org.apache.http.client.ResponseHandler;
import com.jakub.jpremium.library.org.apache.http.client.methods.HttpUriRequest;
import com.jakub.jpremium.library.org.apache.http.conn.ClientConnectionManager;
import com.jakub.jpremium.library.org.apache.http.params.HttpParams;
import com.jakub.jpremium.library.org.apache.http.protocol.HttpContext;

public interface HttpClient {
    @Deprecated
    public HttpParams getParams();

    @Deprecated
    public ClientConnectionManager getConnectionManager();

    public HttpResponse execute(HttpUriRequest var1);

    public HttpResponse execute(HttpUriRequest var1, HttpContext var2);

    public HttpResponse execute(HttpHost var1, HttpRequest var2);

    public HttpResponse execute(HttpHost var1, HttpRequest var2, HttpContext var3);

    public <T> T execute(HttpUriRequest var1, ResponseHandler<? extends T> var2);

    public <T> T execute(HttpUriRequest var1, ResponseHandler<? extends T> var2, HttpContext var3);

    public <T> T execute(HttpHost var1, HttpRequest var2, ResponseHandler<? extends T> var3);

    public <T> T execute(HttpHost var1, HttpRequest var2, ResponseHandler<? extends T> var3, HttpContext var4);
}

