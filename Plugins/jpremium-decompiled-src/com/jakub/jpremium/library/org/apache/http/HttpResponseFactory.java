/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http;

import com.jakub.jpremium.library.org.apache.http.HttpResponse;
import com.jakub.jpremium.library.org.apache.http.ProtocolVersion;
import com.jakub.jpremium.library.org.apache.http.StatusLine;
import com.jakub.jpremium.library.org.apache.http.protocol.HttpContext;

public interface HttpResponseFactory {
    public HttpResponse newHttpResponse(ProtocolVersion var1, int var2, HttpContext var3);

    public HttpResponse newHttpResponse(StatusLine var1, HttpContext var2);
}

