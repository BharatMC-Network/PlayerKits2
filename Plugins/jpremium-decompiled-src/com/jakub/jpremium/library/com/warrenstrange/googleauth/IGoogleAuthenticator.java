/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.com.warrenstrange.googleauth;

import com.jakub.jpremium.library.com.warrenstrange.googleauth.GoogleAuthenticatorKey;
import com.jakub.jpremium.library.com.warrenstrange.googleauth.ICredentialRepository;

public interface IGoogleAuthenticator {
    public GoogleAuthenticatorKey createCredentials();

    public GoogleAuthenticatorKey createCredentials(String var1);

    public int getTotpPassword(String var1);

    public int getTotpPassword(String var1, long var2);

    public int getTotpPasswordOfUser(String var1);

    public int getTotpPasswordOfUser(String var1, long var2);

    public boolean authorize(String var1, int var2);

    public boolean authorize(String var1, int var2, long var3);

    public boolean authorizeUser(String var1, int var2);

    public boolean authorizeUser(String var1, int var2, long var3);

    public ICredentialRepository getCredentialRepository();

    public void setCredentialRepository(ICredentialRepository var1);
}

