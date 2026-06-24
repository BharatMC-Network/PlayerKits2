/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.com.warrenstrange.googleauth;

import com.jakub.jpremium.library.com.warrenstrange.googleauth.GoogleAuthenticatorConfig;
import com.jakub.jpremium.library.com.warrenstrange.googleauth.GoogleAuthenticatorKey;
import com.jakub.jpremium.library.com.warrenstrange.googleauth.HmacHashFunction;
import com.jakub.jpremium.library.org.apache.http.client.utils.URIBuilder;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

public final class GoogleAuthenticatorQRGenerator {
    private static final String TOTP_URI_FORMAT = "https://api.qrserver.com/v1/create-qr-code/?data=%s&size=200x200&ecc=M&margin=0";

    private static String internalURLEncode(String string) {
        try {
            return URLEncoder.encode(string, "UTF-8");
        }
        catch (UnsupportedEncodingException unsupportedEncodingException) {
            throw new IllegalArgumentException("UTF-8 encoding is not supported by URLEncoder.", unsupportedEncodingException);
        }
    }

    private static String formatLabel(String string, String string2) {
        if (string2 == null || string2.trim().length() == 0) {
            throw new IllegalArgumentException("Account name must not be empty.");
        }
        StringBuilder stringBuilder = new StringBuilder();
        if (string != null) {
            if (string.contains(":")) {
                throw new IllegalArgumentException("Issuer cannot contain the ':' character.");
            }
            stringBuilder.append(string);
            stringBuilder.append(":");
        }
        stringBuilder.append(string2);
        return stringBuilder.toString();
    }

    public static String getOtpAuthURL(String string, String string2, GoogleAuthenticatorKey googleAuthenticatorKey) {
        return String.format(TOTP_URI_FORMAT, GoogleAuthenticatorQRGenerator.internalURLEncode(GoogleAuthenticatorQRGenerator.getOtpAuthTotpURL(string, string2, googleAuthenticatorKey)));
    }

    public static String getOtpAuthTotpURL(String string, String string2, GoogleAuthenticatorKey googleAuthenticatorKey) {
        URIBuilder uRIBuilder = new URIBuilder().setScheme("otpauth").setHost("totp").setPath("/" + GoogleAuthenticatorQRGenerator.formatLabel(string, string2)).setParameter("secret", googleAuthenticatorKey.getKey());
        if (string != null) {
            if (string.contains(":")) {
                throw new IllegalArgumentException("Issuer cannot contain the ':' character.");
            }
            uRIBuilder.setParameter("issuer", string);
        }
        GoogleAuthenticatorConfig googleAuthenticatorConfig = googleAuthenticatorKey.getConfig();
        uRIBuilder.setParameter("algorithm", GoogleAuthenticatorQRGenerator.getAlgorithmName(googleAuthenticatorConfig.getHmacHashFunction()));
        uRIBuilder.setParameter("digits", String.valueOf(googleAuthenticatorConfig.getCodeDigits()));
        uRIBuilder.setParameter("period", String.valueOf((int)(googleAuthenticatorConfig.getTimeStepSizeInMillis() / 1000L)));
        return uRIBuilder.toString();
    }

    private static String getAlgorithmName(HmacHashFunction hmacHashFunction) {
        switch (hmacHashFunction) {
            case HmacSHA1: {
                return "SHA1";
            }
            case HmacSHA256: {
                return "SHA256";
            }
            case HmacSHA512: {
                return "SHA512";
            }
        }
        throw new IllegalArgumentException(String.format("Unknown algorithm %s", new Object[]{hmacHashFunction}));
    }
}

