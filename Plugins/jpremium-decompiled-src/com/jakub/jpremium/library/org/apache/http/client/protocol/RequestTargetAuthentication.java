/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.client.protocol;

import com.jakub.jpremium.library.org.apache.http.HttpRequest;
import com.jakub.jpremium.library.org.apache.http.annotation.Contract;
import com.jakub.jpremium.library.org.apache.http.annotation.ThreadingBehavior;
import com.jakub.jpremium.library.org.apache.http.auth.AuthState;
import com.jakub.jpremium.library.org.apache.http.client.protocol.RequestAuthenticationBase;
import com.jakub.jpremium.library.org.apache.http.protocol.HttpContext;
import com.jakub.jpremium.library.org.apache.http.util.Args;

@Deprecated
@Contract(threading=ThreadingBehavior.IMMUTABLE)
public class RequestTargetAuthentication
extends RequestAuthenticationBase {
    @Override
    public void process(HttpRequest httpRequest, HttpContext httpContext) {
        Args.notNull(httpRequest, "HTTP request");
        Args.notNull(httpContext, "HTTP context");
        String string = httpRequest.getRequestLine().getMethod();
        if (string.equalsIgnoreCase("CONNECT")) {
            return;
        }
        if (httpRequest.containsHeader("Authorization")) {
            return;
        }
        AuthState authState = (AuthState)httpContext.getAttribute("http.auth.target-scope");
        if (authState == null) {
            this.log.debug("Target auth state not set in the context");
            return;
        }
        if (this.log.isDebugEnabled()) {
            this.log.debug("Target auth state: " + (Object)((Object)authState.getState()));
        }
        this.process(authState, httpRequest, httpContext);
    }
}

