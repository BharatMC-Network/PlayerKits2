/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.impl.client;

import com.jakub.jpremium.library.org.apache.http.HttpException;
import com.jakub.jpremium.library.org.apache.http.HttpResponse;

@Deprecated
public class TunnelRefusedException
extends HttpException {
    private static final long serialVersionUID = -8646722842745617323L;
    private final HttpResponse response;

    public TunnelRefusedException(String string, HttpResponse httpResponse) {
        super(string);
        this.response = httpResponse;
    }

    public HttpResponse getResponse() {
        return this.response;
    }
}

