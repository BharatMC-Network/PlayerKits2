/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.impl.client;

import com.jakub.jpremium.library.org.apache.commons.logging.Log;
import com.jakub.jpremium.library.org.apache.commons.logging.LogFactory;
import com.jakub.jpremium.library.org.apache.http.Header;
import com.jakub.jpremium.library.org.apache.http.HttpHost;
import com.jakub.jpremium.library.org.apache.http.HttpResponse;
import com.jakub.jpremium.library.org.apache.http.annotation.Contract;
import com.jakub.jpremium.library.org.apache.http.annotation.ThreadingBehavior;
import com.jakub.jpremium.library.org.apache.http.auth.AuthOption;
import com.jakub.jpremium.library.org.apache.http.auth.AuthScheme;
import com.jakub.jpremium.library.org.apache.http.auth.AuthScope;
import com.jakub.jpremium.library.org.apache.http.auth.AuthenticationException;
import com.jakub.jpremium.library.org.apache.http.auth.Credentials;
import com.jakub.jpremium.library.org.apache.http.client.AuthCache;
import com.jakub.jpremium.library.org.apache.http.client.AuthenticationHandler;
import com.jakub.jpremium.library.org.apache.http.client.AuthenticationStrategy;
import com.jakub.jpremium.library.org.apache.http.client.CredentialsProvider;
import com.jakub.jpremium.library.org.apache.http.impl.client.BasicAuthCache;
import com.jakub.jpremium.library.org.apache.http.protocol.HttpContext;
import com.jakub.jpremium.library.org.apache.http.util.Args;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;
import java.util.Queue;

@Deprecated
@Contract(threading=ThreadingBehavior.IMMUTABLE)
class AuthenticationStrategyAdaptor
implements AuthenticationStrategy {
    private final Log log = LogFactory.getLog(this.getClass());
    private final AuthenticationHandler handler;

    public AuthenticationStrategyAdaptor(AuthenticationHandler authenticationHandler) {
        this.handler = authenticationHandler;
    }

    @Override
    public boolean isAuthenticationRequested(HttpHost httpHost, HttpResponse httpResponse, HttpContext httpContext) {
        return this.handler.isAuthenticationRequested(httpResponse, httpContext);
    }

    @Override
    public Map<String, Header> getChallenges(HttpHost httpHost, HttpResponse httpResponse, HttpContext httpContext) {
        return this.handler.getChallenges(httpResponse, httpContext);
    }

    @Override
    public Queue<AuthOption> select(Map<String, Header> map, HttpHost httpHost, HttpResponse httpResponse, HttpContext httpContext) {
        AuthScheme authScheme;
        Args.notNull(map, "Map of auth challenges");
        Args.notNull(httpHost, "Host");
        Args.notNull(httpResponse, "HTTP response");
        Args.notNull(httpContext, "HTTP context");
        LinkedList<AuthOption> linkedList = new LinkedList<AuthOption>();
        CredentialsProvider credentialsProvider = (CredentialsProvider)httpContext.getAttribute("http.auth.credentials-provider");
        if (credentialsProvider == null) {
            this.log.debug("Credentials provider not set in the context");
            return linkedList;
        }
        try {
            authScheme = this.handler.selectScheme(map, httpResponse, httpContext);
        }
        catch (AuthenticationException authenticationException) {
            if (this.log.isWarnEnabled()) {
                this.log.warn(authenticationException.getMessage(), authenticationException);
            }
            return linkedList;
        }
        String string = authScheme.getSchemeName();
        Header header = map.get(string.toLowerCase(Locale.ROOT));
        authScheme.processChallenge(header);
        AuthScope authScope = new AuthScope(httpHost.getHostName(), httpHost.getPort(), authScheme.getRealm(), authScheme.getSchemeName());
        Credentials credentials = credentialsProvider.getCredentials(authScope);
        if (credentials != null) {
            linkedList.add(new AuthOption(authScheme, credentials));
        }
        return linkedList;
    }

    @Override
    public void authSucceeded(HttpHost httpHost, AuthScheme authScheme, HttpContext httpContext) {
        AuthCache authCache = (AuthCache)httpContext.getAttribute("http.auth.auth-cache");
        if (this.isCachable(authScheme)) {
            if (authCache == null) {
                authCache = new BasicAuthCache();
                httpContext.setAttribute("http.auth.auth-cache", authCache);
            }
            if (this.log.isDebugEnabled()) {
                this.log.debug("Caching '" + authScheme.getSchemeName() + "' auth scheme for " + httpHost);
            }
            authCache.put(httpHost, authScheme);
        }
    }

    @Override
    public void authFailed(HttpHost httpHost, AuthScheme authScheme, HttpContext httpContext) {
        AuthCache authCache = (AuthCache)httpContext.getAttribute("http.auth.auth-cache");
        if (authCache == null) {
            return;
        }
        if (this.log.isDebugEnabled()) {
            this.log.debug("Removing from cache '" + authScheme.getSchemeName() + "' auth scheme for " + httpHost);
        }
        authCache.remove(httpHost);
    }

    private boolean isCachable(AuthScheme authScheme) {
        if (authScheme == null || !authScheme.isComplete()) {
            return false;
        }
        String string = authScheme.getSchemeName();
        return string.equalsIgnoreCase("Basic");
    }

    public AuthenticationHandler getHandler() {
        return this.handler;
    }
}

