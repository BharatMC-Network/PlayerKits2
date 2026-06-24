/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.impl.auth;

import com.jakub.jpremium.library.org.apache.commons.codec.binary.Base64;
import com.jakub.jpremium.library.org.apache.http.Consts;
import com.jakub.jpremium.library.org.apache.http.impl.auth.NTLMEngine;
import com.jakub.jpremium.library.org.apache.http.impl.auth.NTLMEngineException;
import java.nio.charset.Charset;
import java.security.Key;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.util.Arrays;
import java.util.Locale;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

final class NTLMEngineImpl
implements NTLMEngine {
    private static final Charset UNICODE_LITTLE_UNMARKED = Charset.forName("UnicodeLittleUnmarked");
    private static final Charset DEFAULT_CHARSET = Consts.ASCII;
    static final int FLAG_REQUEST_UNICODE_ENCODING = 1;
    static final int FLAG_REQUEST_OEM_ENCODING = 2;
    static final int FLAG_REQUEST_TARGET = 4;
    static final int FLAG_REQUEST_SIGN = 16;
    static final int FLAG_REQUEST_SEAL = 32;
    static final int FLAG_REQUEST_LAN_MANAGER_KEY = 128;
    static final int FLAG_REQUEST_NTLMv1 = 512;
    static final int FLAG_DOMAIN_PRESENT = 4096;
    static final int FLAG_WORKSTATION_PRESENT = 8192;
    static final int FLAG_REQUEST_ALWAYS_SIGN = 32768;
    static final int FLAG_REQUEST_NTLM2_SESSION = 524288;
    static final int FLAG_REQUEST_VERSION = 0x2000000;
    static final int FLAG_TARGETINFO_PRESENT = 0x800000;
    static final int FLAG_REQUEST_128BIT_KEY_EXCH = 0x20000000;
    static final int FLAG_REQUEST_EXPLICIT_KEY_EXCH = 0x40000000;
    static final int FLAG_REQUEST_56BIT_ENCRYPTION = Integer.MIN_VALUE;
    static final int MSV_AV_EOL = 0;
    static final int MSV_AV_NB_COMPUTER_NAME = 1;
    static final int MSV_AV_NB_DOMAIN_NAME = 2;
    static final int MSV_AV_DNS_COMPUTER_NAME = 3;
    static final int MSV_AV_DNS_DOMAIN_NAME = 4;
    static final int MSV_AV_DNS_TREE_NAME = 5;
    static final int MSV_AV_FLAGS = 6;
    static final int MSV_AV_TIMESTAMP = 7;
    static final int MSV_AV_SINGLE_HOST = 8;
    static final int MSV_AV_TARGET_NAME = 9;
    static final int MSV_AV_CHANNEL_BINDINGS = 10;
    static final int MSV_AV_FLAGS_ACCOUNT_AUTH_CONSTAINED = 1;
    static final int MSV_AV_FLAGS_MIC = 2;
    static final int MSV_AV_FLAGS_UNTRUSTED_TARGET_SPN = 4;
    private static final SecureRandom RND_GEN;
    private static final byte[] SIGNATURE;
    private static final byte[] SIGN_MAGIC_SERVER;
    private static final byte[] SIGN_MAGIC_CLIENT;
    private static final byte[] SEAL_MAGIC_SERVER;
    private static final byte[] SEAL_MAGIC_CLIENT;
    private static final byte[] MAGIC_TLS_SERVER_ENDPOINT;
    private static final String TYPE_1_MESSAGE;

    private static byte[] getNullTerminatedAsciiString(String string) {
        byte[] byArray = string.getBytes(Consts.ASCII);
        byte[] byArray2 = new byte[byArray.length + 1];
        System.arraycopy(byArray, 0, byArray2, 0, byArray.length);
        byArray2[byArray.length] = 0;
        return byArray2;
    }

    NTLMEngineImpl() {
    }

    static String getType1Message(String string, String string2) {
        return TYPE_1_MESSAGE;
    }

    static String getType3Message(String string, String string2, String string3, String string4, byte[] byArray, int n2, String string5, byte[] byArray2) {
        return new Type3Message(string4, string3, string, string2, byArray, n2, string5, byArray2).getResponse();
    }

    static String getType3Message(String string, String string2, String string3, String string4, byte[] byArray, int n2, String string5, byte[] byArray2, Certificate certificate, byte[] byArray3, byte[] byArray4) {
        return new Type3Message(string4, string3, string, string2, byArray, n2, string5, byArray2, certificate, byArray3, byArray4).getResponse();
    }

    private static int readULong(byte[] byArray, int n2) {
        if (byArray.length < n2 + 4) {
            return 0;
        }
        return byArray[n2] & 0xFF | (byArray[n2 + 1] & 0xFF) << 8 | (byArray[n2 + 2] & 0xFF) << 16 | (byArray[n2 + 3] & 0xFF) << 24;
    }

    private static int readUShort(byte[] byArray, int n2) {
        if (byArray.length < n2 + 2) {
            return 0;
        }
        return byArray[n2] & 0xFF | (byArray[n2 + 1] & 0xFF) << 8;
    }

    private static byte[] readSecurityBuffer(byte[] byArray, int n2) {
        int n3 = NTLMEngineImpl.readUShort(byArray, n2);
        int n4 = NTLMEngineImpl.readULong(byArray, n2 + 4);
        if (byArray.length < n4 + n3) {
            return new byte[n3];
        }
        byte[] byArray2 = new byte[n3];
        System.arraycopy(byArray, n4, byArray2, 0, n3);
        return byArray2;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static byte[] makeRandomChallenge(Random random) {
        byte[] byArray = new byte[8];
        Random random2 = random;
        synchronized (random2) {
            random.nextBytes(byArray);
        }
        return byArray;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static byte[] makeSecondaryKey(Random random) {
        byte[] byArray = new byte[16];
        Random random2 = random;
        synchronized (random2) {
            random.nextBytes(byArray);
        }
        return byArray;
    }

    static byte[] hmacMD5(byte[] byArray, byte[] byArray2) {
        HMACMD5 hMACMD5 = new HMACMD5(byArray2);
        hMACMD5.update(byArray);
        return hMACMD5.getOutput();
    }

    static byte[] RC4(byte[] byArray, byte[] byArray2) {
        try {
            Cipher cipher = Cipher.getInstance("RC4");
            cipher.init(1, new SecretKeySpec(byArray2, "RC4"));
            return cipher.doFinal(byArray);
        }
        catch (Exception exception) {
            throw new NTLMEngineException(exception.getMessage(), exception);
        }
    }

    static byte[] ntlm2SessionResponse(byte[] byArray, byte[] byArray2, byte[] byArray3) {
        try {
            MessageDigest messageDigest = NTLMEngineImpl.getMD5();
            messageDigest.update(byArray2);
            messageDigest.update(byArray3);
            byte[] byArray4 = messageDigest.digest();
            byte[] byArray5 = new byte[8];
            System.arraycopy(byArray4, 0, byArray5, 0, 8);
            return NTLMEngineImpl.lmResponse(byArray, byArray5);
        }
        catch (Exception exception) {
            if (exception instanceof NTLMEngineException) {
                throw (NTLMEngineException)exception;
            }
            throw new NTLMEngineException(exception.getMessage(), exception);
        }
    }

    private static byte[] lmHash(String string) {
        try {
            byte[] byArray = string.toUpperCase(Locale.ROOT).getBytes(Consts.ASCII);
            int n2 = Math.min(byArray.length, 14);
            byte[] byArray2 = new byte[14];
            System.arraycopy(byArray, 0, byArray2, 0, n2);
            Key key = NTLMEngineImpl.createDESKey(byArray2, 0);
            Key key2 = NTLMEngineImpl.createDESKey(byArray2, 7);
            byte[] byArray3 = "KGS!@#$%".getBytes(Consts.ASCII);
            Cipher cipher = Cipher.getInstance("DES/ECB/NoPadding");
            cipher.init(1, key);
            byte[] byArray4 = cipher.doFinal(byArray3);
            cipher.init(1, key2);
            byte[] byArray5 = cipher.doFinal(byArray3);
            byte[] byArray6 = new byte[16];
            System.arraycopy(byArray4, 0, byArray6, 0, 8);
            System.arraycopy(byArray5, 0, byArray6, 8, 8);
            return byArray6;
        }
        catch (Exception exception) {
            throw new NTLMEngineException(exception.getMessage(), exception);
        }
    }

    private static byte[] ntlmHash(String string) {
        if (UNICODE_LITTLE_UNMARKED == null) {
            throw new NTLMEngineException("Unicode not supported");
        }
        byte[] byArray = string.getBytes(UNICODE_LITTLE_UNMARKED);
        MD4 mD4 = new MD4();
        mD4.update(byArray);
        return mD4.getOutput();
    }

    private static byte[] lmv2Hash(String string, String string2, byte[] byArray) {
        if (UNICODE_LITTLE_UNMARKED == null) {
            throw new NTLMEngineException("Unicode not supported");
        }
        HMACMD5 hMACMD5 = new HMACMD5(byArray);
        hMACMD5.update(string2.toUpperCase(Locale.ROOT).getBytes(UNICODE_LITTLE_UNMARKED));
        if (string != null) {
            hMACMD5.update(string.toUpperCase(Locale.ROOT).getBytes(UNICODE_LITTLE_UNMARKED));
        }
        return hMACMD5.getOutput();
    }

    private static byte[] ntlmv2Hash(String string, String string2, byte[] byArray) {
        if (UNICODE_LITTLE_UNMARKED == null) {
            throw new NTLMEngineException("Unicode not supported");
        }
        HMACMD5 hMACMD5 = new HMACMD5(byArray);
        hMACMD5.update(string2.toUpperCase(Locale.ROOT).getBytes(UNICODE_LITTLE_UNMARKED));
        if (string != null) {
            hMACMD5.update(string.getBytes(UNICODE_LITTLE_UNMARKED));
        }
        return hMACMD5.getOutput();
    }

    private static byte[] lmResponse(byte[] byArray, byte[] byArray2) {
        try {
            byte[] byArray3 = new byte[21];
            System.arraycopy(byArray, 0, byArray3, 0, 16);
            Key key = NTLMEngineImpl.createDESKey(byArray3, 0);
            Key key2 = NTLMEngineImpl.createDESKey(byArray3, 7);
            Key key3 = NTLMEngineImpl.createDESKey(byArray3, 14);
            Cipher cipher = Cipher.getInstance("DES/ECB/NoPadding");
            cipher.init(1, key);
            byte[] byArray4 = cipher.doFinal(byArray2);
            cipher.init(1, key2);
            byte[] byArray5 = cipher.doFinal(byArray2);
            cipher.init(1, key3);
            byte[] byArray6 = cipher.doFinal(byArray2);
            byte[] byArray7 = new byte[24];
            System.arraycopy(byArray4, 0, byArray7, 0, 8);
            System.arraycopy(byArray5, 0, byArray7, 8, 8);
            System.arraycopy(byArray6, 0, byArray7, 16, 8);
            return byArray7;
        }
        catch (Exception exception) {
            throw new NTLMEngineException(exception.getMessage(), exception);
        }
    }

    private static byte[] lmv2Response(byte[] byArray, byte[] byArray2, byte[] byArray3) {
        HMACMD5 hMACMD5 = new HMACMD5(byArray);
        hMACMD5.update(byArray2);
        hMACMD5.update(byArray3);
        byte[] byArray4 = hMACMD5.getOutput();
        byte[] byArray5 = new byte[byArray4.length + byArray3.length];
        System.arraycopy(byArray4, 0, byArray5, 0, byArray4.length);
        System.arraycopy(byArray3, 0, byArray5, byArray4.length, byArray3.length);
        return byArray5;
    }

    private static byte[] encodeLong(int n2) {
        byte[] byArray = new byte[4];
        NTLMEngineImpl.encodeLong(byArray, 0, n2);
        return byArray;
    }

    private static void encodeLong(byte[] byArray, int n2, int n3) {
        byArray[n2 + 0] = (byte)(n3 & 0xFF);
        byArray[n2 + 1] = (byte)(n3 >> 8 & 0xFF);
        byArray[n2 + 2] = (byte)(n3 >> 16 & 0xFF);
        byArray[n2 + 3] = (byte)(n3 >> 24 & 0xFF);
    }

    private static byte[] createBlob(byte[] byArray, byte[] byArray2, byte[] byArray3) {
        byte[] byArray4 = new byte[]{1, 1, 0, 0};
        byte[] byArray5 = new byte[]{0, 0, 0, 0};
        byte[] byArray6 = new byte[]{0, 0, 0, 0};
        byte[] byArray7 = new byte[]{0, 0, 0, 0};
        byte[] byArray8 = new byte[byArray4.length + byArray5.length + byArray3.length + 8 + byArray6.length + byArray2.length + byArray7.length];
        int n2 = 0;
        System.arraycopy(byArray4, 0, byArray8, n2, byArray4.length);
        System.arraycopy(byArray5, 0, byArray8, n2 += byArray4.length, byArray5.length);
        System.arraycopy(byArray3, 0, byArray8, n2 += byArray5.length, byArray3.length);
        System.arraycopy(byArray, 0, byArray8, n2 += byArray3.length, 8);
        System.arraycopy(byArray6, 0, byArray8, n2 += 8, byArray6.length);
        System.arraycopy(byArray2, 0, byArray8, n2 += byArray6.length, byArray2.length);
        System.arraycopy(byArray7, 0, byArray8, n2 += byArray2.length, byArray7.length);
        n2 += byArray7.length;
        return byArray8;
    }

    private static Key createDESKey(byte[] byArray, int n2) {
        byte[] byArray2 = new byte[7];
        System.arraycopy(byArray, n2, byArray2, 0, 7);
        byte[] byArray3 = new byte[]{byArray2[0], (byte)(byArray2[0] << 7 | (byArray2[1] & 0xFF) >>> 1), (byte)(byArray2[1] << 6 | (byArray2[2] & 0xFF) >>> 2), (byte)(byArray2[2] << 5 | (byArray2[3] & 0xFF) >>> 3), (byte)(byArray2[3] << 4 | (byArray2[4] & 0xFF) >>> 4), (byte)(byArray2[4] << 3 | (byArray2[5] & 0xFF) >>> 5), (byte)(byArray2[5] << 2 | (byArray2[6] & 0xFF) >>> 6), (byte)(byArray2[6] << 1)};
        NTLMEngineImpl.oddParity(byArray3);
        return new SecretKeySpec(byArray3, "DES");
    }

    private static void oddParity(byte[] byArray) {
        for (int i2 = 0; i2 < byArray.length; ++i2) {
            boolean bl2;
            byte by2 = byArray[i2];
            boolean bl3 = bl2 = ((by2 >>> 7 ^ by2 >>> 6 ^ by2 >>> 5 ^ by2 >>> 4 ^ by2 >>> 3 ^ by2 >>> 2 ^ by2 >>> 1) & 1) == 0;
            if (bl2) {
                int n2 = i2;
                byArray[n2] = (byte)(byArray[n2] | 1);
                continue;
            }
            int n3 = i2;
            byArray[n3] = (byte)(byArray[n3] & 0xFFFFFFFE);
        }
    }

    private static Charset getCharset(int n2) {
        if ((n2 & 1) == 0) {
            return DEFAULT_CHARSET;
        }
        if (UNICODE_LITTLE_UNMARKED == null) {
            throw new NTLMEngineException("Unicode not supported");
        }
        return UNICODE_LITTLE_UNMARKED;
    }

    private static String stripDotSuffix(String string) {
        if (string == null) {
            return null;
        }
        int n2 = string.indexOf(46);
        if (n2 != -1) {
            return string.substring(0, n2);
        }
        return string;
    }

    private static String convertHost(String string) {
        return NTLMEngineImpl.stripDotSuffix(string);
    }

    private static String convertDomain(String string) {
        return NTLMEngineImpl.stripDotSuffix(string);
    }

    static void writeUShort(byte[] byArray, int n2, int n3) {
        byArray[n3] = (byte)(n2 & 0xFF);
        byArray[n3 + 1] = (byte)(n2 >> 8 & 0xFF);
    }

    static void writeULong(byte[] byArray, int n2, int n3) {
        byArray[n3] = (byte)(n2 & 0xFF);
        byArray[n3 + 1] = (byte)(n2 >> 8 & 0xFF);
        byArray[n3 + 2] = (byte)(n2 >> 16 & 0xFF);
        byArray[n3 + 3] = (byte)(n2 >> 24 & 0xFF);
    }

    static int F(int n2, int n3, int n4) {
        return n2 & n3 | ~n2 & n4;
    }

    static int G(int n2, int n3, int n4) {
        return n2 & n3 | n2 & n4 | n3 & n4;
    }

    static int H(int n2, int n3, int n4) {
        return n2 ^ n3 ^ n4;
    }

    static int rotintlft(int n2, int n3) {
        return n2 << n3 | n2 >>> 32 - n3;
    }

    static MessageDigest getMD5() {
        try {
            return MessageDigest.getInstance("MD5");
        }
        catch (NoSuchAlgorithmException noSuchAlgorithmException) {
            throw new RuntimeException("MD5 message digest doesn't seem to exist - fatal error: " + noSuchAlgorithmException.getMessage(), noSuchAlgorithmException);
        }
    }

    @Override
    public String generateType1Msg(String string, String string2) {
        return NTLMEngineImpl.getType1Message(string2, string);
    }

    @Override
    public String generateType3Msg(String string, String string2, String string3, String string4, String string5) {
        Type2Message type2Message = new Type2Message(string5);
        return NTLMEngineImpl.getType3Message(string, string2, string4, string3, type2Message.getChallenge(), type2Message.getFlags(), type2Message.getTarget(), type2Message.getTargetInfo());
    }

    static {
        SecureRandom secureRandom = null;
        try {
            secureRandom = SecureRandom.getInstance("SHA1PRNG");
        }
        catch (Exception exception) {
            // empty catch block
        }
        RND_GEN = secureRandom;
        SIGNATURE = NTLMEngineImpl.getNullTerminatedAsciiString("NTLMSSP");
        SIGN_MAGIC_SERVER = NTLMEngineImpl.getNullTerminatedAsciiString("session key to server-to-client signing key magic constant");
        SIGN_MAGIC_CLIENT = NTLMEngineImpl.getNullTerminatedAsciiString("session key to client-to-server signing key magic constant");
        SEAL_MAGIC_SERVER = NTLMEngineImpl.getNullTerminatedAsciiString("session key to server-to-client sealing key magic constant");
        SEAL_MAGIC_CLIENT = NTLMEngineImpl.getNullTerminatedAsciiString("session key to client-to-server sealing key magic constant");
        MAGIC_TLS_SERVER_ENDPOINT = "tls-server-end-point:".getBytes(Consts.ASCII);
        TYPE_1_MESSAGE = new Type1Message().getResponse();
    }

    static class HMACMD5 {
        protected final byte[] ipad;
        protected final byte[] opad;
        protected final MessageDigest md5;

        HMACMD5(byte[] byArray) {
            int n2;
            byte[] byArray2 = byArray;
            this.md5 = NTLMEngineImpl.getMD5();
            this.ipad = new byte[64];
            this.opad = new byte[64];
            int n3 = byArray2.length;
            if (n3 > 64) {
                this.md5.update(byArray2);
                byArray2 = this.md5.digest();
                n3 = byArray2.length;
            }
            for (n2 = 0; n2 < n3; ++n2) {
                this.ipad[n2] = (byte)(byArray2[n2] ^ 0x36);
                this.opad[n2] = (byte)(byArray2[n2] ^ 0x5C);
            }
            while (n2 < 64) {
                this.ipad[n2] = 54;
                this.opad[n2] = 92;
                ++n2;
            }
            this.md5.reset();
            this.md5.update(this.ipad);
        }

        byte[] getOutput() {
            byte[] byArray = this.md5.digest();
            this.md5.update(this.opad);
            return this.md5.digest(byArray);
        }

        void update(byte[] byArray) {
            this.md5.update(byArray);
        }

        void update(byte[] byArray, int n2, int n3) {
            this.md5.update(byArray, n2, n3);
        }
    }

    static class MD4 {
        protected int A = 1732584193;
        protected int B = -271733879;
        protected int C = -1732584194;
        protected int D = 271733878;
        protected long count = 0L;
        protected final byte[] dataBuffer = new byte[64];

        MD4() {
        }

        void update(byte[] byArray) {
            int n2;
            int n3 = (int)(this.count & 0x3FL);
            int n4 = 0;
            while (byArray.length - n4 + n3 >= this.dataBuffer.length) {
                n2 = this.dataBuffer.length - n3;
                System.arraycopy(byArray, n4, this.dataBuffer, n3, n2);
                this.count += (long)n2;
                n3 = 0;
                n4 += n2;
                this.processBuffer();
            }
            if (n4 < byArray.length) {
                n2 = byArray.length - n4;
                System.arraycopy(byArray, n4, this.dataBuffer, n3, n2);
                this.count += (long)n2;
                n3 += n2;
            }
        }

        byte[] getOutput() {
            int n2 = (int)(this.count & 0x3FL);
            int n3 = n2 < 56 ? 56 - n2 : 120 - n2;
            byte[] byArray = new byte[n3 + 8];
            byArray[0] = -128;
            for (int i2 = 0; i2 < 8; ++i2) {
                byArray[n3 + i2] = (byte)(this.count * 8L >>> 8 * i2);
            }
            this.update(byArray);
            byte[] byArray2 = new byte[16];
            NTLMEngineImpl.writeULong(byArray2, this.A, 0);
            NTLMEngineImpl.writeULong(byArray2, this.B, 4);
            NTLMEngineImpl.writeULong(byArray2, this.C, 8);
            NTLMEngineImpl.writeULong(byArray2, this.D, 12);
            return byArray2;
        }

        protected void processBuffer() {
            int n2;
            int[] nArray = new int[16];
            for (n2 = 0; n2 < 16; ++n2) {
                nArray[n2] = (this.dataBuffer[n2 * 4] & 0xFF) + ((this.dataBuffer[n2 * 4 + 1] & 0xFF) << 8) + ((this.dataBuffer[n2 * 4 + 2] & 0xFF) << 16) + ((this.dataBuffer[n2 * 4 + 3] & 0xFF) << 24);
            }
            n2 = this.A;
            int n3 = this.B;
            int n4 = this.C;
            int n5 = this.D;
            this.round1(nArray);
            this.round2(nArray);
            this.round3(nArray);
            this.A += n2;
            this.B += n3;
            this.C += n4;
            this.D += n5;
        }

        protected void round1(int[] nArray) {
            this.A = NTLMEngineImpl.rotintlft(this.A + NTLMEngineImpl.F(this.B, this.C, this.D) + nArray[0], 3);
            this.D = NTLMEngineImpl.rotintlft(this.D + NTLMEngineImpl.F(this.A, this.B, this.C) + nArray[1], 7);
            this.C = NTLMEngineImpl.rotintlft(this.C + NTLMEngineImpl.F(this.D, this.A, this.B) + nArray[2], 11);
            this.B = NTLMEngineImpl.rotintlft(this.B + NTLMEngineImpl.F(this.C, this.D, this.A) + nArray[3], 19);
            this.A = NTLMEngineImpl.rotintlft(this.A + NTLMEngineImpl.F(this.B, this.C, this.D) + nArray[4], 3);
            this.D = NTLMEngineImpl.rotintlft(this.D + NTLMEngineImpl.F(this.A, this.B, this.C) + nArray[5], 7);
            this.C = NTLMEngineImpl.rotintlft(this.C + NTLMEngineImpl.F(this.D, this.A, this.B) + nArray[6], 11);
            this.B = NTLMEngineImpl.rotintlft(this.B + NTLMEngineImpl.F(this.C, this.D, this.A) + nArray[7], 19);
            this.A = NTLMEngineImpl.rotintlft(this.A + NTLMEngineImpl.F(this.B, this.C, this.D) + nArray[8], 3);
            this.D = NTLMEngineImpl.rotintlft(this.D + NTLMEngineImpl.F(this.A, this.B, this.C) + nArray[9], 7);
            this.C = NTLMEngineImpl.rotintlft(this.C + NTLMEngineImpl.F(this.D, this.A, this.B) + nArray[10], 11);
            this.B = NTLMEngineImpl.rotintlft(this.B + NTLMEngineImpl.F(this.C, this.D, this.A) + nArray[11], 19);
            this.A = NTLMEngineImpl.rotintlft(this.A + NTLMEngineImpl.F(this.B, this.C, this.D) + nArray[12], 3);
            this.D = NTLMEngineImpl.rotintlft(this.D + NTLMEngineImpl.F(this.A, this.B, this.C) + nArray[13], 7);
            this.C = NTLMEngineImpl.rotintlft(this.C + NTLMEngineImpl.F(this.D, this.A, this.B) + nArray[14], 11);
            this.B = NTLMEngineImpl.rotintlft(this.B + NTLMEngineImpl.F(this.C, this.D, this.A) + nArray[15], 19);
        }

        protected void round2(int[] nArray) {
            this.A = NTLMEngineImpl.rotintlft(this.A + NTLMEngineImpl.G(this.B, this.C, this.D) + nArray[0] + 1518500249, 3);
            this.D = NTLMEngineImpl.rotintlft(this.D + NTLMEngineImpl.G(this.A, this.B, this.C) + nArray[4] + 1518500249, 5);
            this.C = NTLMEngineImpl.rotintlft(this.C + NTLMEngineImpl.G(this.D, this.A, this.B) + nArray[8] + 1518500249, 9);
            this.B = NTLMEngineImpl.rotintlft(this.B + NTLMEngineImpl.G(this.C, this.D, this.A) + nArray[12] + 1518500249, 13);
            this.A = NTLMEngineImpl.rotintlft(this.A + NTLMEngineImpl.G(this.B, this.C, this.D) + nArray[1] + 1518500249, 3);
            this.D = NTLMEngineImpl.rotintlft(this.D + NTLMEngineImpl.G(this.A, this.B, this.C) + nArray[5] + 1518500249, 5);
            this.C = NTLMEngineImpl.rotintlft(this.C + NTLMEngineImpl.G(this.D, this.A, this.B) + nArray[9] + 1518500249, 9);
            this.B = NTLMEngineImpl.rotintlft(this.B + NTLMEngineImpl.G(this.C, this.D, this.A) + nArray[13] + 1518500249, 13);
            this.A = NTLMEngineImpl.rotintlft(this.A + NTLMEngineImpl.G(this.B, this.C, this.D) + nArray[2] + 1518500249, 3);
            this.D = NTLMEngineImpl.rotintlft(this.D + NTLMEngineImpl.G(this.A, this.B, this.C) + nArray[6] + 1518500249, 5);
            this.C = NTLMEngineImpl.rotintlft(this.C + NTLMEngineImpl.G(this.D, this.A, this.B) + nArray[10] + 1518500249, 9);
            this.B = NTLMEngineImpl.rotintlft(this.B + NTLMEngineImpl.G(this.C, this.D, this.A) + nArray[14] + 1518500249, 13);
            this.A = NTLMEngineImpl.rotintlft(this.A + NTLMEngineImpl.G(this.B, this.C, this.D) + nArray[3] + 1518500249, 3);
            this.D = NTLMEngineImpl.rotintlft(this.D + NTLMEngineImpl.G(this.A, this.B, this.C) + nArray[7] + 1518500249, 5);
            this.C = NTLMEngineImpl.rotintlft(this.C + NTLMEngineImpl.G(this.D, this.A, this.B) + nArray[11] + 1518500249, 9);
            this.B = NTLMEngineImpl.rotintlft(this.B + NTLMEngineImpl.G(this.C, this.D, this.A) + nArray[15] + 1518500249, 13);
        }

        protected void round3(int[] nArray) {
            this.A = NTLMEngineImpl.rotintlft(this.A + NTLMEngineImpl.H(this.B, this.C, this.D) + nArray[0] + 1859775393, 3);
            this.D = NTLMEngineImpl.rotintlft(this.D + NTLMEngineImpl.H(this.A, this.B, this.C) + nArray[8] + 1859775393, 9);
            this.C = NTLMEngineImpl.rotintlft(this.C + NTLMEngineImpl.H(this.D, this.A, this.B) + nArray[4] + 1859775393, 11);
            this.B = NTLMEngineImpl.rotintlft(this.B + NTLMEngineImpl.H(this.C, this.D, this.A) + nArray[12] + 1859775393, 15);
            this.A = NTLMEngineImpl.rotintlft(this.A + NTLMEngineImpl.H(this.B, this.C, this.D) + nArray[2] + 1859775393, 3);
            this.D = NTLMEngineImpl.rotintlft(this.D + NTLMEngineImpl.H(this.A, this.B, this.C) + nArray[10] + 1859775393, 9);
            this.C = NTLMEngineImpl.rotintlft(this.C + NTLMEngineImpl.H(this.D, this.A, this.B) + nArray[6] + 1859775393, 11);
            this.B = NTLMEngineImpl.rotintlft(this.B + NTLMEngineImpl.H(this.C, this.D, this.A) + nArray[14] + 1859775393, 15);
            this.A = NTLMEngineImpl.rotintlft(this.A + NTLMEngineImpl.H(this.B, this.C, this.D) + nArray[1] + 1859775393, 3);
            this.D = NTLMEngineImpl.rotintlft(this.D + NTLMEngineImpl.H(this.A, this.B, this.C) + nArray[9] + 1859775393, 9);
            this.C = NTLMEngineImpl.rotintlft(this.C + NTLMEngineImpl.H(this.D, this.A, this.B) + nArray[5] + 1859775393, 11);
            this.B = NTLMEngineImpl.rotintlft(this.B + NTLMEngineImpl.H(this.C, this.D, this.A) + nArray[13] + 1859775393, 15);
            this.A = NTLMEngineImpl.rotintlft(this.A + NTLMEngineImpl.H(this.B, this.C, this.D) + nArray[3] + 1859775393, 3);
            this.D = NTLMEngineImpl.rotintlft(this.D + NTLMEngineImpl.H(this.A, this.B, this.C) + nArray[11] + 1859775393, 9);
            this.C = NTLMEngineImpl.rotintlft(this.C + NTLMEngineImpl.H(this.D, this.A, this.B) + nArray[7] + 1859775393, 11);
            this.B = NTLMEngineImpl.rotintlft(this.B + NTLMEngineImpl.H(this.C, this.D, this.A) + nArray[15] + 1859775393, 15);
        }
    }

    static class Type3Message
    extends NTLMMessage {
        protected final byte[] type1Message;
        protected final byte[] type2Message;
        protected final int type2Flags;
        protected final byte[] domainBytes;
        protected final byte[] hostBytes;
        protected final byte[] userBytes;
        protected byte[] lmResp;
        protected byte[] ntResp;
        protected final byte[] sessionKey;
        protected final byte[] exportedSessionKey;
        protected final boolean computeMic;

        Type3Message(String string, String string2, String string3, String string4, byte[] byArray, int n2, String string5, byte[] byArray2) {
            this(string, string2, string3, string4, byArray, n2, string5, byArray2, null, null, null);
        }

        Type3Message(Random random, long l2, String string, String string2, String string3, String string4, byte[] byArray, int n2, String string5, byte[] byArray2) {
            this(random, l2, string, string2, string3, string4, byArray, n2, string5, byArray2, null, null, null);
        }

        Type3Message(String string, String string2, String string3, String string4, byte[] byArray, int n2, String string5, byte[] byArray2, Certificate certificate, byte[] byArray3, byte[] byArray4) {
            this(RND_GEN, System.currentTimeMillis(), string, string2, string3, string4, byArray, n2, string5, byArray2, certificate, byArray3, byArray4);
        }

        Type3Message(Random random, long l2, String string, String string2, String string3, String string4, byte[] byArray, int n2, String string5, byte[] byArray2, Certificate certificate, byte[] byArray3, byte[] byArray4) {
            byte[] byArray5;
            if (random == null) {
                throw new NTLMEngineException("Random generator not available");
            }
            this.type2Flags = n2;
            this.type1Message = byArray3;
            this.type2Message = byArray4;
            String string6 = NTLMEngineImpl.convertHost(string2);
            String string7 = NTLMEngineImpl.convertDomain(string);
            byte[] byArray6 = byArray2;
            if (certificate != null) {
                byArray6 = this.addGssMicAvsToTargetInfo(byArray2, certificate);
                this.computeMic = true;
            } else {
                this.computeMic = false;
            }
            CipherGen cipherGen = new CipherGen(random, l2, string7, string3, string4, byArray, string5, byArray6);
            try {
                if ((n2 & 0x800000) != 0 && byArray2 != null && string5 != null) {
                    this.ntResp = cipherGen.getNTLMv2Response();
                    this.lmResp = cipherGen.getLMv2Response();
                    byArray5 = (n2 & 0x80) != 0 ? cipherGen.getLanManagerSessionKey() : cipherGen.getNTLMv2UserSessionKey();
                } else if ((n2 & 0x80000) != 0) {
                    this.ntResp = cipherGen.getNTLM2SessionResponse();
                    this.lmResp = cipherGen.getLM2SessionResponse();
                    byArray5 = (n2 & 0x80) != 0 ? cipherGen.getLanManagerSessionKey() : cipherGen.getNTLM2SessionResponseUserSessionKey();
                } else {
                    this.ntResp = cipherGen.getNTLMResponse();
                    this.lmResp = cipherGen.getLMResponse();
                    byArray5 = (n2 & 0x80) != 0 ? cipherGen.getLanManagerSessionKey() : cipherGen.getNTLMUserSessionKey();
                }
            }
            catch (NTLMEngineException nTLMEngineException) {
                this.ntResp = new byte[0];
                this.lmResp = cipherGen.getLMResponse();
                byArray5 = (n2 & 0x80) != 0 ? cipherGen.getLanManagerSessionKey() : cipherGen.getLMUserSessionKey();
            }
            if ((n2 & 0x10) != 0) {
                if ((n2 & 0x40000000) != 0) {
                    this.exportedSessionKey = cipherGen.getSecondaryKey();
                    this.sessionKey = NTLMEngineImpl.RC4(this.exportedSessionKey, byArray5);
                } else {
                    this.sessionKey = byArray5;
                    this.exportedSessionKey = this.sessionKey;
                }
            } else {
                if (this.computeMic) {
                    throw new NTLMEngineException("Cannot sign/seal: no exported session key");
                }
                this.sessionKey = null;
                this.exportedSessionKey = null;
            }
            Charset charset = NTLMEngineImpl.getCharset(n2);
            this.hostBytes = string6 != null ? string6.getBytes(charset) : null;
            this.domainBytes = string7 != null ? string7.toUpperCase(Locale.ROOT).getBytes(charset) : null;
            this.userBytes = string3.getBytes(charset);
        }

        public byte[] getEncryptedRandomSessionKey() {
            return this.sessionKey;
        }

        public byte[] getExportedSessionKey() {
            return this.exportedSessionKey;
        }

        @Override
        protected void buildMessage() {
            int n2 = this.ntResp.length;
            int n3 = this.lmResp.length;
            int n4 = this.domainBytes != null ? this.domainBytes.length : 0;
            int n5 = this.hostBytes != null ? this.hostBytes.length : 0;
            int n6 = this.userBytes.length;
            int n7 = this.sessionKey != null ? this.sessionKey.length : 0;
            int n8 = 72 + (this.computeMic ? 16 : 0);
            int n9 = n8 + n3;
            int n10 = n9 + n2;
            int n11 = n10 + n4;
            int n12 = n11 + n6;
            int n13 = n12 + n5;
            int n14 = n13 + n7;
            this.prepareResponse(n14, 3);
            this.addUShort(n3);
            this.addUShort(n3);
            this.addULong(n8);
            this.addUShort(n2);
            this.addUShort(n2);
            this.addULong(n9);
            this.addUShort(n4);
            this.addUShort(n4);
            this.addULong(n10);
            this.addUShort(n6);
            this.addUShort(n6);
            this.addULong(n11);
            this.addUShort(n5);
            this.addUShort(n5);
            this.addULong(n12);
            this.addUShort(n7);
            this.addUShort(n7);
            this.addULong(n13);
            this.addULong(this.type2Flags);
            this.addUShort(261);
            this.addULong(2600);
            this.addUShort(3840);
            int n15 = -1;
            if (this.computeMic) {
                n15 = this.currentOutputPosition;
                this.currentOutputPosition += 16;
            }
            this.addBytes(this.lmResp);
            this.addBytes(this.ntResp);
            this.addBytes(this.domainBytes);
            this.addBytes(this.userBytes);
            this.addBytes(this.hostBytes);
            if (this.sessionKey != null) {
                this.addBytes(this.sessionKey);
            }
            if (this.computeMic) {
                HMACMD5 hMACMD5 = new HMACMD5(this.exportedSessionKey);
                hMACMD5.update(this.type1Message);
                hMACMD5.update(this.type2Message);
                hMACMD5.update(this.messageContents);
                byte[] byArray = hMACMD5.getOutput();
                System.arraycopy(byArray, 0, this.messageContents, n15, byArray.length);
            }
        }

        private byte[] addGssMicAvsToTargetInfo(byte[] byArray, Certificate certificate) {
            byte[] byArray2;
            byte[] byArray3 = new byte[byArray.length + 8 + 20];
            int n2 = byArray.length - 4;
            System.arraycopy(byArray, 0, byArray3, 0, n2);
            NTLMEngineImpl.writeUShort(byArray3, 6, n2);
            NTLMEngineImpl.writeUShort(byArray3, 4, n2 + 2);
            NTLMEngineImpl.writeULong(byArray3, 2, n2 + 4);
            NTLMEngineImpl.writeUShort(byArray3, 10, n2 + 8);
            NTLMEngineImpl.writeUShort(byArray3, 16, n2 + 10);
            try {
                byte[] byArray4 = certificate.getEncoded();
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                byte[] byArray5 = messageDigest.digest(byArray4);
                byte[] byArray6 = new byte[20 + MAGIC_TLS_SERVER_ENDPOINT.length + byArray5.length];
                NTLMEngineImpl.writeULong(byArray6, 53, 16);
                System.arraycopy(MAGIC_TLS_SERVER_ENDPOINT, 0, byArray6, 20, MAGIC_TLS_SERVER_ENDPOINT.length);
                System.arraycopy(byArray5, 0, byArray6, 20 + MAGIC_TLS_SERVER_ENDPOINT.length, byArray5.length);
                MessageDigest messageDigest2 = NTLMEngineImpl.getMD5();
                byArray2 = messageDigest2.digest(byArray6);
            }
            catch (CertificateEncodingException certificateEncodingException) {
                throw new NTLMEngineException(certificateEncodingException.getMessage(), certificateEncodingException);
            }
            catch (NoSuchAlgorithmException noSuchAlgorithmException) {
                throw new NTLMEngineException(noSuchAlgorithmException.getMessage(), noSuchAlgorithmException);
            }
            System.arraycopy(byArray2, 0, byArray3, n2 + 12, 16);
            return byArray3;
        }
    }

    static class Type2Message
    extends NTLMMessage {
        protected final byte[] challenge = new byte[8];
        protected String target;
        protected byte[] targetInfo;
        protected final int flags;

        Type2Message(String string) {
            this(Base64.decodeBase64(string.getBytes(DEFAULT_CHARSET)));
        }

        Type2Message(byte[] byArray) {
            super(byArray, 2);
            byte[] byArray2;
            this.readBytes(this.challenge, 24);
            this.flags = this.readULong(20);
            this.target = null;
            if (this.getMessageLength() >= 20 && (byArray2 = this.readSecurityBuffer(12)).length != 0) {
                this.target = new String(byArray2, NTLMEngineImpl.getCharset(this.flags));
            }
            this.targetInfo = null;
            if (this.getMessageLength() >= 48 && (byArray2 = this.readSecurityBuffer(40)).length != 0) {
                this.targetInfo = byArray2;
            }
        }

        byte[] getChallenge() {
            return this.challenge;
        }

        String getTarget() {
            return this.target;
        }

        byte[] getTargetInfo() {
            return this.targetInfo;
        }

        int getFlags() {
            return this.flags;
        }
    }

    static class Type1Message
    extends NTLMMessage {
        private final byte[] hostBytes;
        private final byte[] domainBytes;
        private final int flags;

        Type1Message(String string, String string2) {
            this(string, string2, null);
        }

        Type1Message(String string, String string2, Integer n2) {
            this.flags = n2 == null ? this.getDefaultFlags() : n2.intValue();
            String string3 = NTLMEngineImpl.convertHost(string2);
            String string4 = NTLMEngineImpl.convertDomain(string);
            this.hostBytes = string3 != null ? string3.getBytes(UNICODE_LITTLE_UNMARKED) : null;
            this.domainBytes = string4 != null ? string4.toUpperCase(Locale.ROOT).getBytes(UNICODE_LITTLE_UNMARKED) : null;
        }

        Type1Message() {
            this.hostBytes = null;
            this.domainBytes = null;
            this.flags = this.getDefaultFlags();
        }

        private int getDefaultFlags() {
            return -1576500735;
        }

        @Override
        protected void buildMessage() {
            int n2 = 0;
            if (this.domainBytes != null) {
                n2 = this.domainBytes.length;
            }
            int n3 = 0;
            if (this.hostBytes != null) {
                n3 = this.hostBytes.length;
            }
            int n4 = 40 + n3 + n2;
            this.prepareResponse(n4, 1);
            this.addULong(this.flags);
            this.addUShort(n2);
            this.addUShort(n2);
            this.addULong(n3 + 32 + 8);
            this.addUShort(n3);
            this.addUShort(n3);
            this.addULong(40);
            this.addUShort(261);
            this.addULong(2600);
            this.addUShort(3840);
            if (this.hostBytes != null) {
                this.addBytes(this.hostBytes);
            }
            if (this.domainBytes != null) {
                this.addBytes(this.domainBytes);
            }
        }
    }

    static class NTLMMessage {
        protected byte[] messageContents = null;
        protected int currentOutputPosition = 0;

        NTLMMessage() {
        }

        NTLMMessage(String string, int n2) {
            this(Base64.decodeBase64(string.getBytes(DEFAULT_CHARSET)), n2);
        }

        NTLMMessage(byte[] byArray, int n2) {
            this.messageContents = byArray;
            if (this.messageContents.length < SIGNATURE.length) {
                throw new NTLMEngineException("NTLM message decoding error - packet too short");
            }
            for (int i2 = 0; i2 < SIGNATURE.length; ++i2) {
                if (this.messageContents[i2] == SIGNATURE[i2]) continue;
                throw new NTLMEngineException("NTLM message expected - instead got unrecognized bytes");
            }
            int n3 = this.readULong(SIGNATURE.length);
            if (n3 != n2) {
                throw new NTLMEngineException("NTLM type " + Integer.toString(n2) + " message expected - instead got type " + Integer.toString(n3));
            }
            this.currentOutputPosition = this.messageContents.length;
        }

        protected int getPreambleLength() {
            return SIGNATURE.length + 4;
        }

        protected int getMessageLength() {
            return this.currentOutputPosition;
        }

        protected byte readByte(int n2) {
            if (this.messageContents.length < n2 + 1) {
                throw new NTLMEngineException("NTLM: Message too short");
            }
            return this.messageContents[n2];
        }

        protected void readBytes(byte[] byArray, int n2) {
            if (this.messageContents.length < n2 + byArray.length) {
                throw new NTLMEngineException("NTLM: Message too short");
            }
            System.arraycopy(this.messageContents, n2, byArray, 0, byArray.length);
        }

        protected int readUShort(int n2) {
            return NTLMEngineImpl.readUShort(this.messageContents, n2);
        }

        protected int readULong(int n2) {
            return NTLMEngineImpl.readULong(this.messageContents, n2);
        }

        protected byte[] readSecurityBuffer(int n2) {
            return NTLMEngineImpl.readSecurityBuffer(this.messageContents, n2);
        }

        protected void prepareResponse(int n2, int n3) {
            this.messageContents = new byte[n2];
            this.currentOutputPosition = 0;
            this.addBytes(SIGNATURE);
            this.addULong(n3);
        }

        protected void addByte(byte by2) {
            this.messageContents[this.currentOutputPosition] = by2;
            ++this.currentOutputPosition;
        }

        protected void addBytes(byte[] byArray) {
            if (byArray == null) {
                return;
            }
            byte[] byArray2 = byArray;
            int n2 = byArray2.length;
            for (int i2 = 0; i2 < n2; ++i2) {
                byte by2;
                this.messageContents[this.currentOutputPosition] = by2 = byArray2[i2];
                ++this.currentOutputPosition;
            }
        }

        protected void addUShort(int n2) {
            this.addByte((byte)(n2 & 0xFF));
            this.addByte((byte)(n2 >> 8 & 0xFF));
        }

        protected void addULong(int n2) {
            this.addByte((byte)(n2 & 0xFF));
            this.addByte((byte)(n2 >> 8 & 0xFF));
            this.addByte((byte)(n2 >> 16 & 0xFF));
            this.addByte((byte)(n2 >> 24 & 0xFF));
        }

        public String getResponse() {
            return new String(Base64.encodeBase64(this.getBytes()), Consts.ASCII);
        }

        public byte[] getBytes() {
            if (this.messageContents == null) {
                this.buildMessage();
            }
            if (this.messageContents.length > this.currentOutputPosition) {
                byte[] byArray = new byte[this.currentOutputPosition];
                System.arraycopy(this.messageContents, 0, byArray, 0, this.currentOutputPosition);
                this.messageContents = byArray;
            }
            return this.messageContents;
        }

        protected void buildMessage() {
            throw new RuntimeException("Message builder not implemented for " + this.getClass().getName());
        }
    }

    static class Handle {
        private final byte[] exportedSessionKey;
        private byte[] signingKey;
        private byte[] sealingKey;
        private final Cipher rc4;
        final Mode mode;
        private final boolean isConnection;
        int sequenceNumber = 0;

        Handle(byte[] byArray, Mode mode, boolean bl2) {
            this.exportedSessionKey = byArray;
            this.isConnection = bl2;
            this.mode = mode;
            try {
                MessageDigest messageDigest = NTLMEngineImpl.getMD5();
                MessageDigest messageDigest2 = NTLMEngineImpl.getMD5();
                messageDigest.update(byArray);
                messageDigest2.update(byArray);
                if (mode == Mode.CLIENT) {
                    messageDigest.update(SIGN_MAGIC_CLIENT);
                    messageDigest2.update(SEAL_MAGIC_CLIENT);
                } else {
                    messageDigest.update(SIGN_MAGIC_SERVER);
                    messageDigest2.update(SEAL_MAGIC_SERVER);
                }
                this.signingKey = messageDigest.digest();
                this.sealingKey = messageDigest2.digest();
            }
            catch (Exception exception) {
                throw new NTLMEngineException(exception.getMessage(), exception);
            }
            this.rc4 = this.initCipher();
        }

        public byte[] getSigningKey() {
            return this.signingKey;
        }

        public byte[] getSealingKey() {
            return this.sealingKey;
        }

        private Cipher initCipher() {
            Cipher cipher;
            try {
                cipher = Cipher.getInstance("RC4");
                if (this.mode == Mode.CLIENT) {
                    cipher.init(1, new SecretKeySpec(this.sealingKey, "RC4"));
                } else {
                    cipher.init(2, new SecretKeySpec(this.sealingKey, "RC4"));
                }
            }
            catch (Exception exception) {
                throw new NTLMEngineException(exception.getMessage(), exception);
            }
            return cipher;
        }

        private void advanceMessageSequence() {
            if (!this.isConnection) {
                MessageDigest messageDigest = NTLMEngineImpl.getMD5();
                messageDigest.update(this.sealingKey);
                byte[] byArray = new byte[4];
                NTLMEngineImpl.writeULong(byArray, this.sequenceNumber, 0);
                messageDigest.update(byArray);
                this.sealingKey = messageDigest.digest();
                this.initCipher();
            }
            ++this.sequenceNumber;
        }

        private byte[] encrypt(byte[] byArray) {
            return this.rc4.update(byArray);
        }

        private byte[] decrypt(byte[] byArray) {
            return this.rc4.update(byArray);
        }

        private byte[] computeSignature(byte[] byArray) {
            byte[] byArray2 = new byte[16];
            byArray2[0] = 1;
            byArray2[1] = 0;
            byArray2[2] = 0;
            byArray2[3] = 0;
            HMACMD5 hMACMD5 = new HMACMD5(this.signingKey);
            hMACMD5.update(NTLMEngineImpl.encodeLong(this.sequenceNumber));
            hMACMD5.update(byArray);
            byte[] byArray3 = hMACMD5.getOutput();
            byte[] byArray4 = new byte[8];
            System.arraycopy(byArray3, 0, byArray4, 0, 8);
            byte[] byArray5 = this.encrypt(byArray4);
            System.arraycopy(byArray5, 0, byArray2, 4, 8);
            NTLMEngineImpl.encodeLong(byArray2, 12, this.sequenceNumber);
            return byArray2;
        }

        private boolean validateSignature(byte[] byArray, byte[] byArray2) {
            byte[] byArray3 = this.computeSignature(byArray2);
            return Arrays.equals(byArray, byArray3);
        }

        public byte[] signAndEncryptMessage(byte[] byArray) {
            byte[] byArray2 = this.encrypt(byArray);
            byte[] byArray3 = this.computeSignature(byArray);
            byte[] byArray4 = new byte[byArray3.length + byArray2.length];
            System.arraycopy(byArray3, 0, byArray4, 0, byArray3.length);
            System.arraycopy(byArray2, 0, byArray4, byArray3.length, byArray2.length);
            this.advanceMessageSequence();
            return byArray4;
        }

        public byte[] decryptAndVerifySignedMessage(byte[] byArray) {
            byte[] byArray2 = new byte[16];
            System.arraycopy(byArray, 0, byArray2, 0, byArray2.length);
            byte[] byArray3 = new byte[byArray.length - 16];
            System.arraycopy(byArray, 16, byArray3, 0, byArray3.length);
            byte[] byArray4 = this.decrypt(byArray3);
            if (!this.validateSignature(byArray2, byArray4)) {
                throw new NTLMEngineException("Wrong signature");
            }
            this.advanceMessageSequence();
            return byArray4;
        }
    }

    static enum Mode {
        CLIENT,
        SERVER;

    }

    protected static class CipherGen {
        protected final Random random;
        protected final long currentTime;
        protected final String domain;
        protected final String user;
        protected final String password;
        protected final byte[] challenge;
        protected final String target;
        protected final byte[] targetInformation;
        protected byte[] clientChallenge;
        protected byte[] clientChallenge2;
        protected byte[] secondaryKey;
        protected byte[] timestamp;
        protected byte[] lmHash = null;
        protected byte[] lmResponse = null;
        protected byte[] ntlmHash = null;
        protected byte[] ntlmResponse = null;
        protected byte[] ntlmv2Hash = null;
        protected byte[] lmv2Hash = null;
        protected byte[] lmv2Response = null;
        protected byte[] ntlmv2Blob = null;
        protected byte[] ntlmv2Response = null;
        protected byte[] ntlm2SessionResponse = null;
        protected byte[] lm2SessionResponse = null;
        protected byte[] lmUserSessionKey = null;
        protected byte[] ntlmUserSessionKey = null;
        protected byte[] ntlmv2UserSessionKey = null;
        protected byte[] ntlm2SessionResponseUserSessionKey = null;
        protected byte[] lanManagerSessionKey = null;

        @Deprecated
        public CipherGen(String string, String string2, String string3, byte[] byArray, String string4, byte[] byArray2, byte[] byArray3, byte[] byArray4, byte[] byArray5, byte[] byArray6) {
            this(RND_GEN, System.currentTimeMillis(), string, string2, string3, byArray, string4, byArray2, byArray3, byArray4, byArray5, byArray6);
        }

        public CipherGen(Random random, long l2, String string, String string2, String string3, byte[] byArray, String string4, byte[] byArray2, byte[] byArray3, byte[] byArray4, byte[] byArray5, byte[] byArray6) {
            this.random = random;
            this.currentTime = l2;
            this.domain = string;
            this.target = string4;
            this.user = string2;
            this.password = string3;
            this.challenge = byArray;
            this.targetInformation = byArray2;
            this.clientChallenge = byArray3;
            this.clientChallenge2 = byArray4;
            this.secondaryKey = byArray5;
            this.timestamp = byArray6;
        }

        @Deprecated
        public CipherGen(String string, String string2, String string3, byte[] byArray, String string4, byte[] byArray2) {
            this(RND_GEN, System.currentTimeMillis(), string, string2, string3, byArray, string4, byArray2);
        }

        public CipherGen(Random random, long l2, String string, String string2, String string3, byte[] byArray, String string4, byte[] byArray2) {
            this(random, l2, string, string2, string3, byArray, string4, byArray2, null, null, null, null);
        }

        public byte[] getClientChallenge() {
            if (this.clientChallenge == null) {
                this.clientChallenge = NTLMEngineImpl.makeRandomChallenge(this.random);
            }
            return this.clientChallenge;
        }

        public byte[] getClientChallenge2() {
            if (this.clientChallenge2 == null) {
                this.clientChallenge2 = NTLMEngineImpl.makeRandomChallenge(this.random);
            }
            return this.clientChallenge2;
        }

        public byte[] getSecondaryKey() {
            if (this.secondaryKey == null) {
                this.secondaryKey = NTLMEngineImpl.makeSecondaryKey(this.random);
            }
            return this.secondaryKey;
        }

        public byte[] getLMHash() {
            if (this.lmHash == null) {
                this.lmHash = NTLMEngineImpl.lmHash(this.password);
            }
            return this.lmHash;
        }

        public byte[] getLMResponse() {
            if (this.lmResponse == null) {
                this.lmResponse = NTLMEngineImpl.lmResponse(this.getLMHash(), this.challenge);
            }
            return this.lmResponse;
        }

        public byte[] getNTLMHash() {
            if (this.ntlmHash == null) {
                this.ntlmHash = NTLMEngineImpl.ntlmHash(this.password);
            }
            return this.ntlmHash;
        }

        public byte[] getNTLMResponse() {
            if (this.ntlmResponse == null) {
                this.ntlmResponse = NTLMEngineImpl.lmResponse(this.getNTLMHash(), this.challenge);
            }
            return this.ntlmResponse;
        }

        public byte[] getLMv2Hash() {
            if (this.lmv2Hash == null) {
                this.lmv2Hash = NTLMEngineImpl.lmv2Hash(this.domain, this.user, this.getNTLMHash());
            }
            return this.lmv2Hash;
        }

        public byte[] getNTLMv2Hash() {
            if (this.ntlmv2Hash == null) {
                this.ntlmv2Hash = NTLMEngineImpl.ntlmv2Hash(this.domain, this.user, this.getNTLMHash());
            }
            return this.ntlmv2Hash;
        }

        public byte[] getTimestamp() {
            if (this.timestamp == null) {
                long l2 = this.currentTime;
                l2 += 11644473600000L;
                l2 *= 10000L;
                this.timestamp = new byte[8];
                for (int i2 = 0; i2 < 8; ++i2) {
                    this.timestamp[i2] = (byte)l2;
                    l2 >>>= 8;
                }
            }
            return this.timestamp;
        }

        public byte[] getNTLMv2Blob() {
            if (this.ntlmv2Blob == null) {
                this.ntlmv2Blob = NTLMEngineImpl.createBlob(this.getClientChallenge2(), this.targetInformation, this.getTimestamp());
            }
            return this.ntlmv2Blob;
        }

        public byte[] getNTLMv2Response() {
            if (this.ntlmv2Response == null) {
                this.ntlmv2Response = NTLMEngineImpl.lmv2Response(this.getNTLMv2Hash(), this.challenge, this.getNTLMv2Blob());
            }
            return this.ntlmv2Response;
        }

        public byte[] getLMv2Response() {
            if (this.lmv2Response == null) {
                this.lmv2Response = NTLMEngineImpl.lmv2Response(this.getLMv2Hash(), this.challenge, this.getClientChallenge());
            }
            return this.lmv2Response;
        }

        public byte[] getNTLM2SessionResponse() {
            if (this.ntlm2SessionResponse == null) {
                this.ntlm2SessionResponse = NTLMEngineImpl.ntlm2SessionResponse(this.getNTLMHash(), this.challenge, this.getClientChallenge());
            }
            return this.ntlm2SessionResponse;
        }

        public byte[] getLM2SessionResponse() {
            if (this.lm2SessionResponse == null) {
                byte[] byArray = this.getClientChallenge();
                this.lm2SessionResponse = new byte[24];
                System.arraycopy(byArray, 0, this.lm2SessionResponse, 0, byArray.length);
                Arrays.fill(this.lm2SessionResponse, byArray.length, this.lm2SessionResponse.length, (byte)0);
            }
            return this.lm2SessionResponse;
        }

        public byte[] getLMUserSessionKey() {
            if (this.lmUserSessionKey == null) {
                this.lmUserSessionKey = new byte[16];
                System.arraycopy(this.getLMHash(), 0, this.lmUserSessionKey, 0, 8);
                Arrays.fill(this.lmUserSessionKey, 8, 16, (byte)0);
            }
            return this.lmUserSessionKey;
        }

        public byte[] getNTLMUserSessionKey() {
            if (this.ntlmUserSessionKey == null) {
                MD4 mD4 = new MD4();
                mD4.update(this.getNTLMHash());
                this.ntlmUserSessionKey = mD4.getOutput();
            }
            return this.ntlmUserSessionKey;
        }

        public byte[] getNTLMv2UserSessionKey() {
            if (this.ntlmv2UserSessionKey == null) {
                byte[] byArray = this.getNTLMv2Hash();
                byte[] byArray2 = new byte[16];
                System.arraycopy(this.getNTLMv2Response(), 0, byArray2, 0, 16);
                this.ntlmv2UserSessionKey = NTLMEngineImpl.hmacMD5(byArray2, byArray);
            }
            return this.ntlmv2UserSessionKey;
        }

        public byte[] getNTLM2SessionResponseUserSessionKey() {
            if (this.ntlm2SessionResponseUserSessionKey == null) {
                byte[] byArray = this.getLM2SessionResponse();
                byte[] byArray2 = new byte[this.challenge.length + byArray.length];
                System.arraycopy(this.challenge, 0, byArray2, 0, this.challenge.length);
                System.arraycopy(byArray, 0, byArray2, this.challenge.length, byArray.length);
                this.ntlm2SessionResponseUserSessionKey = NTLMEngineImpl.hmacMD5(byArray2, this.getNTLMUserSessionKey());
            }
            return this.ntlm2SessionResponseUserSessionKey;
        }

        public byte[] getLanManagerSessionKey() {
            if (this.lanManagerSessionKey == null) {
                try {
                    byte[] byArray = new byte[14];
                    System.arraycopy(this.getLMHash(), 0, byArray, 0, 8);
                    Arrays.fill(byArray, 8, byArray.length, (byte)-67);
                    Key key = NTLMEngineImpl.createDESKey(byArray, 0);
                    Key key2 = NTLMEngineImpl.createDESKey(byArray, 7);
                    byte[] byArray2 = new byte[8];
                    System.arraycopy(this.getLMResponse(), 0, byArray2, 0, byArray2.length);
                    Cipher cipher = Cipher.getInstance("DES/ECB/NoPadding");
                    cipher.init(1, key);
                    byte[] byArray3 = cipher.doFinal(byArray2);
                    cipher = Cipher.getInstance("DES/ECB/NoPadding");
                    cipher.init(1, key2);
                    byte[] byArray4 = cipher.doFinal(byArray2);
                    this.lanManagerSessionKey = new byte[16];
                    System.arraycopy(byArray3, 0, this.lanManagerSessionKey, 0, byArray3.length);
                    System.arraycopy(byArray4, 0, this.lanManagerSessionKey, byArray3.length, byArray4.length);
                }
                catch (Exception exception) {
                    throw new NTLMEngineException(exception.getMessage(), exception);
                }
            }
            return this.lanManagerSessionKey;
        }
    }
}

