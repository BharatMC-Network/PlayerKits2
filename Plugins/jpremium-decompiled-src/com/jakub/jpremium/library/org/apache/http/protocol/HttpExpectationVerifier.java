/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.protocol;

import com.jakub.jpremium.library.org.apache.http.HttpRequest;
import com.jakub.jpremium.library.org.apache.http.HttpResponse;
import com.jakub.jpremium.library.org.apache.http.protocol.HttpContext;

public interface HttpExpectationVerifier {
    public void verify(HttpRequest var1, HttpResponse var2, HttpContext var3);
}

