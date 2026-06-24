/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.auth;

import com.jakub.jpremium.library.org.apache.http.Header;
import com.jakub.jpremium.library.org.apache.http.HttpRequest;
import com.jakub.jpremium.library.org.apache.http.auth.Credentials;

public interface AuthScheme {
    public void processChallenge(Header var1);

    public String getSchemeName();

    public String getParameter(String var1);

    public String getRealm();

    public boolean isConnectionBased();

    public boolean isComplete();

    @Deprecated
    public Header authenticate(Credentials var1, HttpRequest var2);
}

