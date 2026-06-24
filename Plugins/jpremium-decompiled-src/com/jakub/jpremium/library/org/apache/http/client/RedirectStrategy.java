/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.client;

import com.jakub.jpremium.library.org.apache.http.HttpRequest;
import com.jakub.jpremium.library.org.apache.http.HttpResponse;
import com.jakub.jpremium.library.org.apache.http.client.methods.HttpUriRequest;
import com.jakub.jpremium.library.org.apache.http.protocol.HttpContext;

public interface RedirectStrategy {
    public boolean isRedirected(HttpRequest var1, HttpResponse var2, HttpContext var3);

    public HttpUriRequest getRedirect(HttpRequest var1, HttpResponse var2, HttpContext var3);
}

