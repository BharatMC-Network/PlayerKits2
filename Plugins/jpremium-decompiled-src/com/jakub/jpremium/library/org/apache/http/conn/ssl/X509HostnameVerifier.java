/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.conn.ssl;

import java.security.cert.X509Certificate;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocket;

@Deprecated
public interface X509HostnameVerifier
extends HostnameVerifier {
    public void verify(String var1, SSLSocket var2);

    public void verify(String var1, X509Certificate var2);

    public void verify(String var1, String[] var2, String[] var3);
}

