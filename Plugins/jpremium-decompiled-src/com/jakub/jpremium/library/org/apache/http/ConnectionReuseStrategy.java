/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http;

import com.jakub.jpremium.library.org.apache.http.HttpResponse;
import com.jakub.jpremium.library.org.apache.http.protocol.HttpContext;

public interface ConnectionReuseStrategy {
    public boolean keepAlive(HttpResponse var1, HttpContext var2);
}

