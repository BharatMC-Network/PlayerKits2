/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.auth;

import com.jakub.jpremium.library.org.apache.http.HttpRequest;
import com.jakub.jpremium.library.org.apache.http.annotation.Contract;
import com.jakub.jpremium.library.org.apache.http.annotation.ThreadingBehavior;
import com.jakub.jpremium.library.org.apache.http.auth.AuthScheme;
import com.jakub.jpremium.library.org.apache.http.auth.AuthSchemeFactory;
import com.jakub.jpremium.library.org.apache.http.auth.AuthSchemeProvider;
import com.jakub.jpremium.library.org.apache.http.config.Lookup;
import com.jakub.jpremium.library.org.apache.http.params.HttpParams;
import com.jakub.jpremium.library.org.apache.http.protocol.HttpContext;
import com.jakub.jpremium.library.org.apache.http.util.Args;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Deprecated
@Contract(threading=ThreadingBehavior.SAFE)
public final class AuthSchemeRegistry
implements Lookup<AuthSchemeProvider> {
    private final ConcurrentHashMap<String, AuthSchemeFactory> registeredSchemes = new ConcurrentHashMap();

    public void register(String string, AuthSchemeFactory authSchemeFactory) {
        Args.notNull(string, "Name");
        Args.notNull(authSchemeFactory, "Authentication scheme factory");
        this.registeredSchemes.put(string.toLowerCase(Locale.ENGLISH), authSchemeFactory);
    }

    public void unregister(String string) {
        Args.notNull(string, "Name");
        this.registeredSchemes.remove(string.toLowerCase(Locale.ENGLISH));
    }

    public AuthScheme getAuthScheme(String string, HttpParams httpParams) {
        Args.notNull(string, "Name");
        AuthSchemeFactory authSchemeFactory = this.registeredSchemes.get(string.toLowerCase(Locale.ENGLISH));
        if (authSchemeFactory != null) {
            return authSchemeFactory.newInstance(httpParams);
        }
        throw new IllegalStateException("Unsupported authentication scheme: " + string);
    }

    public List<String> getSchemeNames() {
        return new ArrayList<String>(this.registeredSchemes.keySet());
    }

    public void setItems(Map<String, AuthSchemeFactory> map) {
        if (map == null) {
            return;
        }
        this.registeredSchemes.clear();
        this.registeredSchemes.putAll(map);
    }

    @Override
    public AuthSchemeProvider lookup(final String string) {
        return new AuthSchemeProvider(){

            @Override
            public AuthScheme create(HttpContext httpContext) {
                HttpRequest httpRequest = (HttpRequest)httpContext.getAttribute("http.request");
                return AuthSchemeRegistry.this.getAuthScheme(string, httpRequest.getParams());
            }
        };
    }
}

