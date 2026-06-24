/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.com.warrenstrange.googleauth;

import com.jakub.jpremium.library.com.warrenstrange.googleauth.GoogleAuthenticatorException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SecureRandom;
import java.util.concurrent.atomic.AtomicInteger;

class ReseedingSecureRandom {
    private static final int MAX_OPERATIONS = 1000000;
    private final String provider;
    private final String algorithm;
    private final AtomicInteger count = new AtomicInteger(0);
    private volatile SecureRandom secureRandom;

    ReseedingSecureRandom() {
        this.algorithm = null;
        this.provider = null;
        this.buildSecureRandom();
    }

    ReseedingSecureRandom(String string) {
        if (string == null) {
            throw new IllegalArgumentException("Algorithm cannot be null.");
        }
        this.algorithm = string;
        this.provider = null;
        this.buildSecureRandom();
    }

    ReseedingSecureRandom(String string, String string2) {
        if (string == null) {
            throw new IllegalArgumentException("Algorithm cannot be null.");
        }
        if (string2 == null) {
            throw new IllegalArgumentException("Provider cannot be null.");
        }
        this.algorithm = string;
        this.provider = string2;
        this.buildSecureRandom();
    }

    private void buildSecureRandom() {
        try {
            this.secureRandom = this.algorithm == null && this.provider == null ? new SecureRandom() : (this.provider == null ? SecureRandom.getInstance(this.algorithm) : SecureRandom.getInstance(this.algorithm, this.provider));
        }
        catch (NoSuchAlgorithmException noSuchAlgorithmException) {
            throw new GoogleAuthenticatorException(String.format("Could not initialise SecureRandom with the specified algorithm: %s. Another provider can be chosen setting the %s system property.", this.algorithm, "com.jakub.jpremium.library.com.warrenstrange.googleauth.rng.algorithm"), noSuchAlgorithmException);
        }
        catch (NoSuchProviderException noSuchProviderException) {
            throw new GoogleAuthenticatorException(String.format("Could not initialise SecureRandom with the specified provider: %s. Another provider can be chosen setting the %s system property.", this.provider, "com.jakub.jpremium.library.com.warrenstrange.googleauth.rng.algorithmProvider"), noSuchProviderException);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    void nextBytes(byte[] byArray) {
        if (this.count.incrementAndGet() > 1000000) {
            ReseedingSecureRandom reseedingSecureRandom = this;
            synchronized (reseedingSecureRandom) {
                if (this.count.get() > 1000000) {
                    this.buildSecureRandom();
                    this.count.set(0);
                }
            }
        }
        this.secureRandom.nextBytes(byArray);
    }
}

