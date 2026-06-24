/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.protocol;

import com.jakub.jpremium.library.org.apache.http.HttpResponseInterceptor;
import java.util.List;

@Deprecated
public interface HttpResponseInterceptorList {
    public void addResponseInterceptor(HttpResponseInterceptor var1);

    public void addResponseInterceptor(HttpResponseInterceptor var1, int var2);

    public int getResponseInterceptorCount();

    public HttpResponseInterceptor getResponseInterceptor(int var1);

    public void clearResponseInterceptors();

    public void removeResponseInterceptorByClass(Class<? extends HttpResponseInterceptor> var1);

    public void setInterceptors(List<?> var1);
}

