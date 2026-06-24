/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.impl.auth;

import com.jakub.jpremium.library.org.apache.http.annotation.Contract;
import com.jakub.jpremium.library.org.apache.http.annotation.ThreadingBehavior;
import com.jakub.jpremium.library.org.apache.http.auth.AuthScheme;
import com.jakub.jpremium.library.org.apache.http.auth.AuthSchemeFactory;
import com.jakub.jpremium.library.org.apache.http.auth.AuthSchemeProvider;
import com.jakub.jpremium.library.org.apache.http.impl.auth.KerberosScheme;
import com.jakub.jpremium.library.org.apache.http.params.HttpParams;
import com.jakub.jpremium.library.org.apache.http.protocol.HttpContext;

@Contract(threading=ThreadingBehavior.IMMUTABLE)
public class KerberosSchemeFactory
implements AuthSchemeFactory,
AuthSchemeProvider {
    private final boolean stripPort;
    private final boolean useCanonicalHostname;

    public KerberosSchemeFactory(boolean bl2, boolean bl3) {
        this.stripPort = bl2;
        this.useCanonicalHostname = bl3;
    }

    public KerberosSchemeFactory(boolean bl2) {
        this.stripPort = bl2;
        this.useCanonicalHostname = true;
    }

    public KerberosSchemeFactory() {
        this(true, true);
    }

    public boolean isStripPort() {
        return this.stripPort;
    }

    public boolean isUseCanonicalHostname() {
        return this.useCanonicalHostname;
    }

    @Override
    public AuthScheme newInstance(HttpParams httpParams) {
        return new KerberosScheme(this.stripPort, this.useCanonicalHostname);
    }

    @Override
    public AuthScheme create(HttpContext httpContext) {
        return new KerberosScheme(this.stripPort, this.useCanonicalHostname);
    }
}

