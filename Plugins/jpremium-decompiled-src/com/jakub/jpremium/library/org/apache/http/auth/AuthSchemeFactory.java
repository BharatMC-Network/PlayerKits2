/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.auth;

import com.jakub.jpremium.library.org.apache.http.auth.AuthScheme;
import com.jakub.jpremium.library.org.apache.http.params.HttpParams;

@Deprecated
public interface AuthSchemeFactory {
    public AuthScheme newInstance(HttpParams var1);
}

