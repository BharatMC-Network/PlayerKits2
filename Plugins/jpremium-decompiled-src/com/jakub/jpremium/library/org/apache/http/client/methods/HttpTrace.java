/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.client.methods;

import com.jakub.jpremium.library.org.apache.http.client.methods.HttpRequestBase;
import java.net.URI;

public class HttpTrace
extends HttpRequestBase {
    public static final String METHOD_NAME = "TRACE";

    public HttpTrace() {
    }

    public HttpTrace(URI uRI) {
        this.setURI(uRI);
    }

    public HttpTrace(String string) {
        this.setURI(URI.create(string));
    }

    @Override
    public String getMethod() {
        return METHOD_NAME;
    }
}

