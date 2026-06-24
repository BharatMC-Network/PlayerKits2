/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.com.warrenstrange.googleauth;

import com.jakub.jpremium.library.com.warrenstrange.googleauth.GoogleAuthenticatorConfig;
import com.jakub.jpremium.library.com.warrenstrange.googleauth.GoogleAuthenticatorException;
import com.jakub.jpremium.library.com.warrenstrange.googleauth.GoogleAuthenticatorKey;
import com.jakub.jpremium.library.com.warrenstrange.googleauth.ICredentialRepository;
import com.jakub.jpremium.library.com.warrenstrange.googleauth.IGoogleAuthenticator;
import com.jakub.jpremium.library.com.warrenstrange.googleauth.ReseedingSecureRandom;
import com.jakub.jpremium.library.org.apache.commons.codec.binary.Base32;
import com.jakub.jpremium.library.org.apache.commons.codec.binary.Base64;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

public final class GoogleAuthenticator
implements IGoogleAuthenticator {
    public static final String RNG_ALGORITHM = "com.jakub.jpremium.library.com.warrenstrange.googleauth.rng.algorithm";
    public static final String RNG_ALGORITHM_PROVIDER = "com.jakub.jpremium.library.com.warrenstrange.googleauth.rng.algorithmProvider";
    private static final Logger LOGGER = Logger.getLogger(GoogleAuthenticator.class.getName());
    private static final int SCRATCH_CODE_LENGTH = 8;
    public static final int SCRATCH_CODE_MODULUS = (int)Math.pow(10.0, 8.0);
    private static final int SCRATCH_CODE_INVALID = -1;
    private static final int BYTES_PER_SCRATCH_CODE = 4;
    private static final String DEFAULT_RANDOM_NUMBER_ALGORITHM = "SHA1PRNG";
    private static final String DEFAULT_RANDOM_NUMBER_ALGORITHM_PROVIDER = "SUN";
    private final GoogleAuthenticatorConfig config;
    private ReseedingSecureRandom secureRandom = new ReseedingSecureRandom(this.getRandomNumberAlgorithm(), this.getRandomNumberAlgorithmProvider());
    private ICredentialRepository credentialRepository;
    private boolean credentialRepositorySearched;

    public GoogleAuthenticator() {
        this.config = new GoogleAuthenticatorConfig();
    }

    public GoogleAuthenticator(GoogleAuthenticatorConfig googleAuthenticatorConfig) {
        if (googleAuthenticatorConfig == null) {
            throw new IllegalArgumentException("Configuration cannot be null.");
        }
        this.config = googleAuthenticatorConfig;
    }

    private String getRandomNumberAlgorithm() {
        return System.getProperty(RNG_ALGORITHM, DEFAULT_RANDOM_NUMBER_ALGORITHM);
    }

    private String getRandomNumberAlgorithmProvider() {
        return System.getProperty(RNG_ALGORITHM_PROVIDER, DEFAULT_RANDOM_NUMBER_ALGORITHM_PROVIDER);
    }

    int calculateCode(byte[] byArray, long l2) {
        byte[] byArray2 = new byte[8];
        long l3 = l2;
        int n2 = 8;
        while (n2-- > 0) {
            byArray2[n2] = (byte)l3;
            l3 >>>= 8;
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(byArray, this.config.getHmacHashFunction().toString());
        try {
            Mac mac = Mac.getInstance(this.config.getHmacHashFunction().toString());
            mac.init(secretKeySpec);
            byte[] byArray3 = mac.doFinal(byArray2);
            int n3 = byArray3[byArray3.length - 1] & 0xF;
            long l4 = 0L;
            for (int i2 = 0; i2 < 4; ++i2) {
                l4 <<= 8;
                l4 |= (long)(byArray3[n3 + i2] & 0xFF);
            }
            l4 &= Integer.MAX_VALUE;
            return (int)(l4 %= (long)this.config.getKeyModulus());
        }
        catch (InvalidKeyException | NoSuchAlgorithmException generalSecurityException) {
            LOGGER.log(Level.SEVERE, generalSecurityException.getMessage(), generalSecurityException);
            throw new GoogleAuthenticatorException("The operation cannot be performed now.");
        }
    }

    private long getTimeWindowFromTime(long l2) {
        return l2 / this.config.getTimeStepSizeInMillis();
    }

    private boolean checkCode(String string, long l2, long l3, int n2) {
        byte[] byArray = this.decodeSecret(string);
        long l4 = this.getTimeWindowFromTime(l3);
        for (int i2 = -((n2 - 1) / 2); i2 <= n2 / 2; ++i2) {
            long l5 = this.calculateCode(byArray, l4 + (long)i2);
            if (l5 != l2) continue;
            return true;
        }
        return false;
    }

    private byte[] decodeSecret(String string) {
        switch (this.config.getKeyRepresentation()) {
            case BASE32: {
                Base32 base32 = new Base32();
                return base32.decode(string.toUpperCase());
            }
            case BASE64: {
                Base64 base64 = new Base64();
                return base64.decode(string);
            }
        }
        throw new IllegalArgumentException("Unknown key representation type.");
    }

    @Override
    public GoogleAuthenticatorKey createCredentials() {
        int n2 = this.config.getSecretBits() / 8;
        byte[] byArray = new byte[n2];
        this.secureRandom.nextBytes(byArray);
        byte[] byArray2 = Arrays.copyOf(byArray, n2);
        String string = this.calculateSecretKey(byArray2);
        int n3 = this.calculateValidationCode(byArray2);
        List<Integer> list = this.calculateScratchCodes();
        return new GoogleAuthenticatorKey.Builder(string).setConfig(this.config).setVerificationCode(n3).setScratchCodes(list).build();
    }

    @Override
    public GoogleAuthenticatorKey createCredentials(String string) {
        if (string == null) {
            throw new IllegalArgumentException("User name cannot be null.");
        }
        GoogleAuthenticatorKey googleAuthenticatorKey = this.createCredentials();
        ICredentialRepository iCredentialRepository = this.getValidCredentialRepository();
        iCredentialRepository.saveUserCredentials(string, googleAuthenticatorKey.getKey(), googleAuthenticatorKey.getVerificationCode(), googleAuthenticatorKey.getScratchCodes());
        return googleAuthenticatorKey;
    }

    private List<Integer> calculateScratchCodes() {
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        for (int i2 = 0; i2 < this.config.getNumberOfScratchCodes(); ++i2) {
            arrayList.add(this.generateScratchCode());
        }
        return arrayList;
    }

    private int calculateScratchCode(byte[] byArray) {
        if (byArray.length < 4) {
            throw new IllegalArgumentException(String.format("The provided random byte buffer is too small: %d.", byArray.length));
        }
        int n2 = 0;
        for (int i2 = 0; i2 < 4; ++i2) {
            n2 = (n2 << 8) + (byArray[i2] & 0xFF);
        }
        if (this.validateScratchCode(n2 = (n2 & Integer.MAX_VALUE) % SCRATCH_CODE_MODULUS)) {
            return n2;
        }
        return -1;
    }

    boolean validateScratchCode(int n2) {
        return n2 >= SCRATCH_CODE_MODULUS / 10;
    }

    private int generateScratchCode() {
        byte[] byArray;
        int n2;
        do {
            byArray = new byte[4];
            this.secureRandom.nextBytes(byArray);
        } while ((n2 = this.calculateScratchCode(byArray)) == -1);
        return n2;
    }

    private int calculateValidationCode(byte[] byArray) {
        return this.calculateCode(byArray, 0L);
    }

    @Override
    public int getTotpPassword(String string) {
        return this.getTotpPassword(string, new Date().getTime());
    }

    @Override
    public int getTotpPassword(String string, long l2) {
        return this.calculateCode(this.decodeSecret(string), this.getTimeWindowFromTime(l2));
    }

    @Override
    public int getTotpPasswordOfUser(String string) {
        return this.getTotpPasswordOfUser(string, new Date().getTime());
    }

    @Override
    public int getTotpPasswordOfUser(String string, long l2) {
        ICredentialRepository iCredentialRepository = this.getValidCredentialRepository();
        return this.calculateCode(this.decodeSecret(iCredentialRepository.getSecretKey(string)), this.getTimeWindowFromTime(l2));
    }

    private String calculateSecretKey(byte[] byArray) {
        switch (this.config.getKeyRepresentation()) {
            case BASE32: {
                return new Base32().encodeToString(byArray);
            }
            case BASE64: {
                return new Base64().encodeToString(byArray);
            }
        }
        throw new IllegalArgumentException("Unknown key representation type.");
    }

    @Override
    public boolean authorize(String string, int n2) {
        return this.authorize(string, n2, new Date().getTime());
    }

    @Override
    public boolean authorize(String string, int n2, long l2) {
        if (string == null) {
            throw new IllegalArgumentException("Secret cannot be null.");
        }
        if (n2 <= 0 || n2 >= this.config.getKeyModulus()) {
            return false;
        }
        return this.checkCode(string, n2, l2, this.config.getWindowSize());
    }

    @Override
    public boolean authorizeUser(String string, int n2) {
        return this.authorizeUser(string, n2, new Date().getTime());
    }

    @Override
    public boolean authorizeUser(String string, int n2, long l2) {
        ICredentialRepository iCredentialRepository = this.getValidCredentialRepository();
        return this.authorize(iCredentialRepository.getSecretKey(string), n2, l2);
    }

    private ICredentialRepository getValidCredentialRepository() {
        ICredentialRepository iCredentialRepository = this.getCredentialRepository();
        if (iCredentialRepository == null) {
            throw new UnsupportedOperationException(String.format("An instance of the %s service must be configured in order to use this feature.", ICredentialRepository.class.getName()));
        }
        return iCredentialRepository;
    }

    @Override
    public ICredentialRepository getCredentialRepository() {
        block1: {
            ICredentialRepository iCredentialRepository;
            if (this.credentialRepositorySearched) {
                return this.credentialRepository;
            }
            this.credentialRepositorySearched = true;
            ServiceLoader<ICredentialRepository> serviceLoader = ServiceLoader.load(ICredentialRepository.class);
            Iterator<ICredentialRepository> iterator = serviceLoader.iterator();
            if (!iterator.hasNext()) break block1;
            this.credentialRepository = iCredentialRepository = iterator.next();
        }
        return this.credentialRepository;
    }

    @Override
    public void setCredentialRepository(ICredentialRepository iCredentialRepository) {
        this.credentialRepository = iCredentialRepository;
        this.credentialRepositorySearched = true;
    }
}

