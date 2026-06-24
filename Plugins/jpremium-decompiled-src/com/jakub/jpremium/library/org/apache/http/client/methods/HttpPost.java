/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.client.methods;

import com.jakub.jpremium.library.org.apache.http.client.methods.HttpEntityEnclosingRequestBase;
import java.net.URI;

public class HttpPost
extends HttpEntityEnclosingRequestBase {
    public static final String METHOD_NAME = "POST";

    public HttpPost() {
    }

    public HttpPost(URI uRI) {
        this.setURI(uRI);
    }

    public HttpPost(String string) {
        this.setURI(URI.create(string));
    }

    @Override
    public String getMethod() {
        return METHOD_NAME;
    }
}

