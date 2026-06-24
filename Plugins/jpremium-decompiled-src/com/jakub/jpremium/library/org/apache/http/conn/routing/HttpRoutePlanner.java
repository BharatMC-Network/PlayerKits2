/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.conn.routing;

import com.jakub.jpremium.library.org.apache.http.HttpHost;
import com.jakub.jpremium.library.org.apache.http.HttpRequest;
import com.jakub.jpremium.library.org.apache.http.conn.routing.HttpRoute;
import com.jakub.jpremium.library.org.apache.http.protocol.HttpContext;

public interface HttpRoutePlanner {
    public HttpRoute determineRoute(HttpHost var1, HttpRequest var2, HttpContext var3);
}

