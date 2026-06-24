/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http;

import com.jakub.jpremium.library.org.apache.http.HttpRequest;
import com.jakub.jpremium.library.org.apache.http.RequestLine;

public interface HttpRequestFactory {
    public HttpRequest newHttpRequest(RequestLine var1);

    public HttpRequest newHttpRequest(String var1, String var2);
}

