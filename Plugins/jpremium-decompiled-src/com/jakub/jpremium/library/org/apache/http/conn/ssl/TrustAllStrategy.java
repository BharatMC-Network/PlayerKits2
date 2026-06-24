/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.conn.ssl;

import com.jakub.jpremium.library.org.apache.http.conn.ssl.TrustStrategy;
import java.security.cert.X509Certificate;

public class TrustAllStrategy
implements TrustStrategy {
    public static final TrustAllStrategy INSTANCE = new TrustAllStrategy();

    @Override
    public boolean isTrusted(X509Certificate[] x509CertificateArray, String string) {
        return true;
    }
}

