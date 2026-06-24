/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.cookie;

import com.jakub.jpremium.library.org.apache.http.cookie.CookieSpec;
import com.jakub.jpremium.library.org.apache.http.protocol.HttpContext;

public interface CookieSpecProvider {
    public CookieSpec create(HttpContext var1);
}

