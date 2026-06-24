/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.impl.auth;

public interface NTLMEngine {
    public String generateType1Msg(String var1, String var2);

    public String generateType3Msg(String var1, String var2, String var3, String var4, String var5);
}

