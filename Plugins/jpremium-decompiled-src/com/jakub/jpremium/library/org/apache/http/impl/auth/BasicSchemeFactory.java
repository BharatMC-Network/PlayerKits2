/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.impl.auth;

import com.jakub.jpremium.library.org.apache.http.annotation.Contract;
import com.jakub.jpremium.library.org.apache.http.annotation.ThreadingBehavior;
import com.jakub.jpremium.library.org.apache.http.auth.AuthScheme;
import com.jakub.jpremium.library.org.apache.http.auth.AuthSchemeFactory;
import com.jakub.jpremium.library.org.apache.http.auth.AuthSchemeProvider;
import com.jakub.jpremium.library.org.apache.http.impl.auth.BasicScheme;
import com.jakub.jpremium.library.org.apache.http.params.HttpParams;
import com.jakub.jpremium.library.org.apache.http.protocol.HttpContext;
import java.nio.charset.Charset;

@Contract(threading=ThreadingBehavior.IMMUTABLE)
public class BasicSchemeFactory
implements AuthSchemeFactory,
AuthSchemeProvider {
    private final Charset charset;

    public BasicSchemeFactory(Charset charset) {
        this.charset = charset;
    }

    public BasicSchemeFactory() {
        this(null);
    }

    @Override
    public AuthScheme newInstance(HttpParams httpParams) {
        return new BasicScheme();
    }

    @Override
    public AuthScheme create(HttpContext httpContext) {
        return new BasicScheme(this.charset);
    }
}

