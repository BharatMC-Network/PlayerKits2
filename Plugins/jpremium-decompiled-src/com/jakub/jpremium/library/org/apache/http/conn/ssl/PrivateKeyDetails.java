/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.conn.ssl;

import com.jakub.jpremium.library.org.apache.http.util.Args;
import java.security.cert.X509Certificate;
import java.util.Arrays;

@Deprecated
public final class PrivateKeyDetails {
    private final String type;
    private final X509Certificate[] certChain;

    public PrivateKeyDetails(String string, X509Certificate[] x509CertificateArray) {
        this.type = Args.notNull(string, "Private key type");
        this.certChain = x509CertificateArray;
    }

    public String getType() {
        return this.type;
    }

    public X509Certificate[] getCertChain() {
        return this.certChain;
    }

    public String toString() {
        return this.type + ':' + Arrays.toString(this.certChain);
    }
}

