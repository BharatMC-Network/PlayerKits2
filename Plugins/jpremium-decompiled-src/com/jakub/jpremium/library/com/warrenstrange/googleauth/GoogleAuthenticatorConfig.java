/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.com.warrenstrange.googleauth;

import com.jakub.jpremium.library.com.warrenstrange.googleauth.HmacHashFunction;
import com.jakub.jpremium.library.com.warrenstrange.googleauth.KeyRepresentation;
import java.util.concurrent.TimeUnit;

public class GoogleAuthenticatorConfig {
    private long timeStepSizeInMillis = TimeUnit.SECONDS.toMillis(30L);
    private int windowSize = 3;
    private int codeDigits = 6;
    private int numberOfScratchCodes = 5;
    private int keyModulus = (int)Math.pow(10.0, this.codeDigits);
    private int secretBits = 160;
    private KeyRepresentation keyRepresentation = KeyRepresentation.BASE32;
    private HmacHashFunction hmacHashFunction = HmacHashFunction.HmacSHA1;

    public int getKeyModulus() {
        return this.keyModulus;
    }

    public KeyRepresentation getKeyRepresentation() {
        return this.keyRepresentation;
    }

    public int getCodeDigits() {
        return this.codeDigits;
    }

    public int getNumberOfScratchCodes() {
        return this.numberOfScratchCodes;
    }

    public long getTimeStepSizeInMillis() {
        return this.timeStepSizeInMillis;
    }

    public int getWindowSize() {
        return this.windowSize;
    }

    public int getSecretBits() {
        return this.secretBits;
    }

    public HmacHashFunction getHmacHashFunction() {
        return this.hmacHashFunction;
    }

    public static class GoogleAuthenticatorConfigBuilder {
        private GoogleAuthenticatorConfig config = new GoogleAuthenticatorConfig();

        public GoogleAuthenticatorConfig build() {
            return this.config;
        }

        public GoogleAuthenticatorConfigBuilder setCodeDigits(int n2) {
            if (n2 <= 0) {
                throw new IllegalArgumentException("Code digits must be positive.");
            }
            if (n2 < 6) {
                throw new IllegalArgumentException("The minimum number of digits is 6.");
            }
            if (n2 > 8) {
                throw new IllegalArgumentException("The maximum number of digits is 8.");
            }
            this.config.codeDigits = n2;
            this.config.keyModulus = (int)Math.pow(10.0, n2);
            return this;
        }

        public GoogleAuthenticatorConfigBuilder setNumberOfScratchCodes(int n2) {
            if (n2 < 0) {
                throw new IllegalArgumentException("The number of scratch codes must not be negative");
            }
            if (n2 > 1000) {
                throw new IllegalArgumentException("The maximum number of scratch codes is 1000");
            }
            this.config.numberOfScratchCodes = n2;
            return this;
        }

        public GoogleAuthenticatorConfigBuilder setTimeStepSizeInMillis(long l2) {
            if (l2 <= 0L) {
                throw new IllegalArgumentException("Time step size must be positive.");
            }
            this.config.timeStepSizeInMillis = l2;
            return this;
        }

        public GoogleAuthenticatorConfigBuilder setWindowSize(int n2) {
            if (n2 <= 0) {
                throw new IllegalArgumentException("Window number must be positive.");
            }
            this.config.windowSize = n2;
            return this;
        }

        public GoogleAuthenticatorConfigBuilder setSecretBits(int n2) {
            if (n2 < 128) {
                throw new IllegalArgumentException("Secret bits must be greater than or equal to 128.");
            }
            if (n2 % 8 != 0) {
                throw new IllegalArgumentException("Secret bits must be a multiple of 8.");
            }
            this.config.secretBits = n2;
            return this;
        }

        public GoogleAuthenticatorConfigBuilder setKeyRepresentation(KeyRepresentation keyRepresentation) {
            if (keyRepresentation == null) {
                throw new IllegalArgumentException("Key representation cannot be null.");
            }
            this.config.keyRepresentation = keyRepresentation;
            return this;
        }

        public GoogleAuthenticatorConfigBuilder setHmacHashFunction(HmacHashFunction hmacHashFunction) {
            if (hmacHashFunction == null) {
                throw new IllegalArgumentException("HMAC Hash Function cannot be null.");
            }
            this.config.hmacHashFunction = hmacHashFunction;
            return this;
        }
    }
}

