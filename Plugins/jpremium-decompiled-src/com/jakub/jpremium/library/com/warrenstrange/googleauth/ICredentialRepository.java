/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.com.warrenstrange.googleauth;

import java.util.List;

public interface ICredentialRepository {
    public String getSecretKey(String var1);

    public void saveUserCredentials(String var1, String var2, int var3, List<Integer> var4);
}

