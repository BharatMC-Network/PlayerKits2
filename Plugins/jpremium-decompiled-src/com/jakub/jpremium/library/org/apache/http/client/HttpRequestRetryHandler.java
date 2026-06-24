/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.client;

import com.jakub.jpremium.library.org.apache.http.protocol.HttpContext;
import java.io.IOException;

public interface HttpRequestRetryHandler {
    public boolean retryRequest(IOException var1, int var2, HttpContext var3);
}

