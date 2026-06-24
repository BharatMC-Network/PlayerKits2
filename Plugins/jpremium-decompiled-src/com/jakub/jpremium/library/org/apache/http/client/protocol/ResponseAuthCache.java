/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.client.protocol;

import com.jakub.jpremium.library.org.apache.commons.logging.Log;
import com.jakub.jpremium.library.org.apache.commons.logging.LogFactory;
import com.jakub.jpremium.library.org.apache.http.HttpHost;
import com.jakub.jpremium.library.org.apache.http.HttpResponse;
import com.jakub.jpremium.library.org.apache.http.HttpResponseInterceptor;
import com.jakub.jpremium.library.org.apache.http.annotation.Contract;
import com.jakub.jpremium.library.org.apache.http.annotation.ThreadingBehavior;
import com.jakub.jpremium.library.org.apache.http.auth.AuthScheme;
import com.jakub.jpremium.library.org.apache.http.auth.AuthState;
import com.jakub.jpremium.library.org.apache.http.client.AuthCache;
import com.jakub.jpremium.library.org.apache.http.conn.scheme.Scheme;
import com.jakub.jpremium.library.org.apache.http.conn.scheme.SchemeRegistry;
import com.jakub.jpremium.library.org.apache.http.impl.client.BasicAuthCache;
import com.jakub.jpremium.library.org.apache.http.protocol.HttpContext;
import com.jakub.jpremium.library.org.apache.http.util.Args;

@Deprecated
@Contract(threading=ThreadingBehavior.IMMUTABLE)
public class ResponseAuthCache
implements HttpResponseInterceptor {
    private final Log log = LogFactory.getLog(this.getClass());

    @Override
    public void process(HttpResponse httpResponse, HttpContext httpContext) {
        Object object;
        Object object2;
        Args.notNull(httpResponse, "HTTP request");
        Args.notNull(httpContext, "HTTP context");
        AuthCache authCache = (AuthCache)httpContext.getAttribute("http.auth.auth-cache");
        HttpHost httpHost = (HttpHost)httpContext.getAttribute("http.target_host");
        AuthState authState = (AuthState)httpContext.getAttribute("http.auth.target-scope");
        if (httpHost != null && authState != null) {
            if (this.log.isDebugEnabled()) {
                this.log.debug("Target auth state: " + (Object)((Object)authState.getState()));
            }
            if (this.isCachable(authState)) {
                object2 = (SchemeRegistry)httpContext.getAttribute("http.scheme-registry");
                if (httpHost.getPort() < 0) {
                    object = ((SchemeRegistry)object2).getScheme(httpHost);
                    httpHost = new HttpHost(httpHost.getHostName(), ((Scheme)object).resolvePort(httpHost.getPort()), httpHost.getSchemeName());
                }
                if (authCache == null) {
                    authCache = new BasicAuthCache();
                    httpContext.setAttribute("http.auth.auth-cache", authCache);
                }
                switch (authState.getState()) {
                    case CHALLENGED: {
                        this.cache(authCache, httpHost, authState.getAuthScheme());
                        break;
                    }
                    case FAILURE: {
                        this.uncache(authCache, httpHost, authState.getAuthScheme());
                    }
                }
            }
        }
        object2 = (HttpHost)httpContext.getAttribute("http.proxy_host");
        object = (AuthState)httpContext.getAttribute("http.auth.proxy-scope");
        if (object2 != null && object != null) {
            if (this.log.isDebugEnabled()) {
                this.log.debug("Proxy auth state: " + (Object)((Object)((AuthState)object).getState()));
            }
            if (this.isCachable((AuthState)object)) {
                if (authCache == null) {
                    authCache = new BasicAuthCache();
                    httpContext.setAttribute("http.auth.auth-cache", authCache);
                }
                switch (((AuthState)object).getState()) {
                    case CHALLENGED: {
                        this.cache(authCache, (HttpHost)object2, ((AuthState)object).getAuthScheme());
                        break;
                    }
                    case FAILURE: {
                        this.uncache(authCache, (HttpHost)object2, ((AuthState)object).getAuthScheme());
                    }
                }
            }
        }
    }

    private boolean isCachable(AuthState authState) {
        AuthScheme authScheme = authState.getAuthScheme();
        if (authScheme == null || !authScheme.isComplete()) {
            return false;
        }
        String string = authScheme.getSchemeName();
        return string.equalsIgnoreCase("Basic") || string.equalsIgnoreCase("Digest");
    }

    private void cache(AuthCache authCache, HttpHost httpHost, AuthScheme authScheme) {
        if (this.log.isDebugEnabled()) {
            this.log.debug("Caching '" + authScheme.getSchemeName() + "' auth scheme for " + httpHost);
        }
        authCache.put(httpHost, authScheme);
    }

    private void uncache(AuthCache authCache, HttpHost httpHost, AuthScheme authScheme) {
        if (this.log.isDebugEnabled()) {
            this.log.debug("Removing from cache '" + authScheme.getSchemeName() + "' auth scheme for " + httpHost);
        }
        authCache.remove(httpHost);
    }
}

