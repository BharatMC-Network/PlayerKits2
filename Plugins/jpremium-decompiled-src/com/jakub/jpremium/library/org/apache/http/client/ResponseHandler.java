/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.client;

import com.jakub.jpremium.library.org.apache.http.HttpResponse;

public interface ResponseHandler<T> {
    public T handleResponse(HttpResponse var1);
}

