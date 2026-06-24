/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.com.warrenstrange.googleauth;

import com.jakub.jpremium.library.com.warrenstrange.googleauth.GoogleAuthenticatorConfig;
import java.util.ArrayList;
import java.util.List;

public final class GoogleAuthenticatorKey {
    private final GoogleAuthenticatorConfig config;
    private final String key;
    private final int verificationCode;
    private final List<Integer> scratchCodes;

    private GoogleAuthenticatorKey(GoogleAuthenticatorConfig googleAuthenticatorConfig, String string, int n2, List<Integer> list) {
        if (string == null) {
            throw new IllegalArgumentException("Key cannot be null");
        }
        if (googleAuthenticatorConfig == null) {
            throw new IllegalArgumentException("Configuration cannot be null");
        }
        if (list == null) {
            throw new IllegalArgumentException("Scratch codes cannot be null");
        }
        this.config = googleAuthenticatorConfig;
        this.key = string;
        this.verificationCode = n2;
        this.scratchCodes = new ArrayList<Integer>(list);
    }

    public List<Integer> getScratchCodes() {
        return this.scratchCodes;
    }

    public GoogleAuthenticatorConfig getConfig() {
        return this.config;
    }

    public String getKey() {
        return this.key;
    }

    public int getVerificationCode() {
        return this.verificationCode;
    }

    public static class Builder {
        private GoogleAuthenticatorConfig config = new GoogleAuthenticatorConfig();
        private String key;
        private int verificationCode;
        private List<Integer> scratchCodes = new ArrayList<Integer>();

        public Builder(String string) {
            this.key = string;
        }

        public GoogleAuthenticatorKey build() {
            return new GoogleAuthenticatorKey(this.config, this.key, this.verificationCode, this.scratchCodes);
        }

        public Builder setConfig(GoogleAuthenticatorConfig googleAuthenticatorConfig) {
            this.config = googleAuthenticatorConfig;
            return this;
        }

        public Builder setKey(String string) {
            this.key = string;
            return this;
        }

        public Builder setVerificationCode(int n2) {
            this.verificationCode = n2;
            return this;
        }

        public Builder setScratchCodes(List<Integer> list) {
            this.scratchCodes = list;
            return this;
        }
    }
}

