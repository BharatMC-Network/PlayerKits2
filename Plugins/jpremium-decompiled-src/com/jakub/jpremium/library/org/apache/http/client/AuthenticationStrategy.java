/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.client;

import com.jakub.jpremium.library.org.apache.http.Header;
import com.jakub.jpremium.library.org.apache.http.HttpHost;
import com.jakub.jpremium.library.org.apache.http.HttpResponse;
import com.jakub.jpremium.library.org.apache.http.auth.AuthOption;
import com.jakub.jpremium.library.org.apache.http.auth.AuthScheme;
import com.jakub.jpremium.library.org.apache.http.protocol.HttpContext;
import java.util.Map;
import java.util.Queue;

public interface AuthenticationStrategy {
    public boolean isAuthenticationRequested(HttpHost var1, HttpResponse var2, HttpContext var3);

    public Map<String, Header> getChallenges(HttpHost var1, HttpResponse var2, HttpContext var3);

    public Queue<AuthOption> select(Map<String, Header> var1, HttpHost var2, HttpResponse var3, HttpContext var4);

    public void authSucceeded(HttpHost var1, AuthScheme var2, HttpContext var3);

    public void authFailed(HttpHost var1, AuthScheme var2, HttpContext var3);
}

