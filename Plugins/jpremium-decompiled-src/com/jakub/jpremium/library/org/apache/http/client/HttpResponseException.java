/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.client;

import com.jakub.jpremium.library.org.apache.http.client.ClientProtocolException;
import com.jakub.jpremium.library.org.apache.http.util.TextUtils;

public class HttpResponseException
extends ClientProtocolException {
    private static final long serialVersionUID = -7186627969477257933L;
    private final int statusCode;
    private final String reasonPhrase;

    public HttpResponseException(int n2, String string) {
        super(String.format("status code: %d" + (TextUtils.isBlank(string) ? "" : ", reason phrase: %s"), n2, string));
        this.statusCode = n2;
        this.reasonPhrase = string;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public String getReasonPhrase() {
        return this.reasonPhrase;
    }
}

