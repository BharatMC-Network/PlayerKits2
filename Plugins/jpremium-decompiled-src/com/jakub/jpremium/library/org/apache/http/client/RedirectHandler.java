/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.client;

import com.jakub.jpremium.library.org.apache.http.HttpResponse;
import com.jakub.jpremium.library.org.apache.http.protocol.HttpContext;
import java.net.URI;

@Deprecated
public interface RedirectHandler {
    public boolean isRedirectRequested(HttpResponse var1, HttpContext var2);

    public URI getLocationURI(HttpResponse var1, HttpContext var2);
}

