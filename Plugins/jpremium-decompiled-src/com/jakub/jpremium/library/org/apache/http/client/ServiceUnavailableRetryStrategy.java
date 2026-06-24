/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.client;

import com.jakub.jpremium.library.org.apache.http.HttpResponse;
import com.jakub.jpremium.library.org.apache.http.protocol.HttpContext;

public interface ServiceUnavailableRetryStrategy {
    public boolean retryRequest(HttpResponse var1, int var2, HttpContext var3);

    public long getRetryInterval();
}

