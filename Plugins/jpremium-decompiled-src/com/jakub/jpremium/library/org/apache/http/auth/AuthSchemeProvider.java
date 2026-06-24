/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.auth;

import com.jakub.jpremium.library.org.apache.http.auth.AuthScheme;
import com.jakub.jpremium.library.org.apache.http.protocol.HttpContext;

public interface AuthSchemeProvider {
    public AuthScheme create(HttpContext var1);
}

