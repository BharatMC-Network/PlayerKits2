/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http;

import com.jakub.jpremium.library.org.apache.http.HttpRequest;
import com.jakub.jpremium.library.org.apache.http.protocol.HttpContext;

public interface HttpRequestInterceptor {
    public void process(HttpRequest var1, HttpContext var2);
}

