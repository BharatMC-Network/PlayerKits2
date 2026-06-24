/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.client;

import com.jakub.jpremium.library.org.apache.http.Header;
import com.jakub.jpremium.library.org.apache.http.HttpResponse;
import com.jakub.jpremium.library.org.apache.http.auth.AuthScheme;
import com.jakub.jpremium.library.org.apache.http.protocol.HttpContext;
import java.util.Map;

@Deprecated
public interface AuthenticationHandler {
    public boolean isAuthenticationRequested(HttpResponse var1, HttpContext var2);

    public Map<String, Header> getChallenges(HttpResponse var1, HttpContext var2);

    public AuthScheme selectScheme(Map<String, Header> var1, HttpResponse var2, HttpContext var3);
}

