/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.client;

import com.jakub.jpremium.library.org.apache.http.auth.AuthScope;
import com.jakub.jpremium.library.org.apache.http.auth.Credentials;

public interface CredentialsProvider {
    public void setCredentials(AuthScope var1, Credentials var2);

    public Credentials getCredentials(AuthScope var1);

    public void clear();
}

