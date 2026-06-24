/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.commons.codec.digest;

import com.jakub.jpremium.library.org.apache.commons.codec.binary.Hex;
import com.jakub.jpremium.library.org.apache.commons.codec.binary.StringUtils;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class DigestUtils {
    private static final int STREAM_BUFFER_LENGTH = 1024;
    private final MessageDigest messageDigest;

    public static byte[] digest(MessageDigest messageDigest, byte[] byArray) {
        return messageDigest.digest(byArray);
    }

    public static byte[] digest(MessageDigest messageDigest, ByteBuffer byteBuffer) {
        messageDigest.update(byteBuffer);
        return messageDigest.digest();
    }

    public static byte[] digest(MessageDigest messageDigest, File file) {
        return DigestUtils.updateDigest(messageDigest, file).digest();
    }

    public static byte[] digest(MessageDigest messageDigest, InputStream inputStream) {
        return DigestUtils.updateDigest(messageDigest, inputStream).digest();
    }

    public static byte[] digest(MessageDigest messageDigest, Path path, OpenOption ... openOptionArray) {
        return DigestUtils.updateDigest(messageDigest, path, openOptionArray).digest();
    }

    public static byte[] digest(MessageDigest messageDigest, RandomAccessFile randomAccessFile) {
        return DigestUtils.updateDigest(messageDigest, randomAccessFile).digest();
    }

    public static MessageDigest getDigest(String string) {
        try {
            return MessageDigest.getInstance(string);
        }
        catch (NoSuchAlgorithmException noSuchAlgorithmException) {
            throw new IllegalArgumentException(noSuchAlgorithmException);
        }
    }

    public static MessageDigest getDigest(String string, MessageDigest messageDigest) {
        try {
            return MessageDigest.getInstance(string);
        }
        catch (Exception exception) {
            return messageDigest;
        }
    }

    public static MessageDigest getMd2Digest() {
        return DigestUtils.getDigest("MD2");
    }

    public static MessageDigest getMd5Digest() {
        return DigestUtils.getDigest("MD5");
    }

    public static MessageDigest getSha1Digest() {
        return DigestUtils.getDigest("SHA-1");
    }

    public static MessageDigest getSha256Digest() {
        return DigestUtils.getDigest("SHA-256");
    }

    public static MessageDigest getSha3_224Digest() {
        return DigestUtils.getDigest("SHA3-224");
    }

    public static MessageDigest getSha3_256Digest() {
        return DigestUtils.getDigest("SHA3-256");
    }

    public static MessageDigest getSha3_384Digest() {
        return DigestUtils.getDigest("SHA3-384");
    }

    public static MessageDigest getSha3_512Digest() {
        return DigestUtils.getDigest("SHA3-512");
    }

    public static MessageDigest getSha384Digest() {
        return DigestUtils.getDigest("SHA-384");
    }

    public static MessageDigest getSha512_224Digest() {
        return DigestUtils.getDigest("SHA-512/224");
    }

    public static MessageDigest getSha512_256Digest() {
        return DigestUtils.getDigest("SHA-512/256");
    }

    public static MessageDigest getSha512Digest() {
        return DigestUtils.getDigest("SHA-512");
    }

    @Deprecated
    public static MessageDigest getShaDigest() {
        return DigestUtils.getSha1Digest();
    }

    public static boolean isAvailable(String string) {
        return DigestUtils.getDigest(string, null) != null;
    }

    public static byte[] md2(byte[] byArray) {
        return DigestUtils.getMd2Digest().digest(byArray);
    }

    public static byte[] md2(InputStream inputStream) {
        return DigestUtils.digest(DigestUtils.getMd2Digest(), inputStream);
    }

    public static byte[] md2(String string) {
        return DigestUtils.md2(StringUtils.getBytesUtf8(string));
    }

    public static String md2Hex(byte[] byArray) {
        return Hex.encodeHexString(DigestUtils.md2(byArray));
    }

    public static String md2Hex(InputStream inputStream) {
        return Hex.encodeHexString(DigestUtils.md2(inputStream));
    }

    public static String md2Hex(String string) {
        return Hex.encodeHexString(DigestUtils.md2(string));
    }

    public static byte[] md5(byte[] byArray) {
        return DigestUtils.getMd5Digest().digest(byArray);
    }

    public static byte[] md5(InputStream inputStream) {
        return DigestUtils.digest(DigestUtils.getMd5Digest(), inputStream);
    }

    public static byte[] md5(String string) {
        return DigestUtils.md5(StringUtils.getBytesUtf8(string));
    }

    public static String md5Hex(byte[] byArray) {
        return Hex.encodeHexString(DigestUtils.md5(byArray));
    }

    public static String md5Hex(InputStream inputStream) {
        return Hex.encodeHexString(DigestUtils.md5(inputStream));
    }

    public static String md5Hex(String string) {
        return Hex.encodeHexString(DigestUtils.md5(string));
    }

    @Deprecated
    public static byte[] sha(byte[] byArray) {
        return DigestUtils.sha1(byArray);
    }

    @Deprecated
    public static byte[] sha(InputStream inputStream) {
        return DigestUtils.sha1(inputStream);
    }

    @Deprecated
    public static byte[] sha(String string) {
        return DigestUtils.sha1(string);
    }

    public static byte[] sha1(byte[] byArray) {
        return DigestUtils.getSha1Digest().digest(byArray);
    }

    public static byte[] sha1(InputStream inputStream) {
        return DigestUtils.digest(DigestUtils.getSha1Digest(), inputStream);
    }

    public static byte[] sha1(String string) {
        return DigestUtils.sha1(StringUtils.getBytesUtf8(string));
    }

    public static String sha1Hex(byte[] byArray) {
        return Hex.encodeHexString(DigestUtils.sha1(byArray));
    }

    public static String sha1Hex(InputStream inputStream) {
        return Hex.encodeHexString(DigestUtils.sha1(inputStream));
    }

    public static String sha1Hex(String string) {
        return Hex.encodeHexString(DigestUtils.sha1(string));
    }

    public static byte[] sha256(byte[] byArray) {
        return DigestUtils.getSha256Digest().digest(byArray);
    }

    public static byte[] sha256(InputStream inputStream) {
        return DigestUtils.digest(DigestUtils.getSha256Digest(), inputStream);
    }

    public static byte[] sha256(String string) {
        return DigestUtils.sha256(StringUtils.getBytesUtf8(string));
    }

    public static String sha256Hex(byte[] byArray) {
        return Hex.encodeHexString(DigestUtils.sha256(byArray));
    }

    public static String sha256Hex(InputStream inputStream) {
        return Hex.encodeHexString(DigestUtils.sha256(inputStream));
    }

    public static String sha256Hex(String string) {
        return Hex.encodeHexString(DigestUtils.sha256(string));
    }

    public static byte[] sha3_224(byte[] byArray) {
        return DigestUtils.getSha3_224Digest().digest(byArray);
    }

    public static byte[] sha3_224(InputStream inputStream) {
        return DigestUtils.digest(DigestUtils.getSha3_224Digest(), inputStream);
    }

    public static byte[] sha3_224(String string) {
        return DigestUtils.sha3_224(StringUtils.getBytesUtf8(string));
    }

    public static String sha3_224Hex(byte[] byArray) {
        return Hex.encodeHexString(DigestUtils.sha3_224(byArray));
    }

    public static String sha3_224Hex(InputStream inputStream) {
        return Hex.encodeHexString(DigestUtils.sha3_224(inputStream));
    }

    public static String sha3_224Hex(String string) {
        return Hex.encodeHexString(DigestUtils.sha3_224(string));
    }

    public static byte[] sha3_256(byte[] byArray) {
        return DigestUtils.getSha3_256Digest().digest(byArray);
    }

    public static byte[] sha3_256(InputStream inputStream) {
        return DigestUtils.digest(DigestUtils.getSha3_256Digest(), inputStream);
    }

    public static byte[] sha3_256(String string) {
        return DigestUtils.sha3_256(StringUtils.getBytesUtf8(string));
    }

    public static String sha3_256Hex(byte[] byArray) {
        return Hex.encodeHexString(DigestUtils.sha3_256(byArray));
    }

    public static String sha3_256Hex(InputStream inputStream) {
        return Hex.encodeHexString(DigestUtils.sha3_256(inputStream));
    }

    public static String sha3_256Hex(String string) {
        return Hex.encodeHexString(DigestUtils.sha3_256(string));
    }

    public static byte[] sha3_384(byte[] byArray) {
        return DigestUtils.getSha3_384Digest().digest(byArray);
    }

    public static byte[] sha3_384(InputStream inputStream) {
        return DigestUtils.digest(DigestUtils.getSha3_384Digest(), inputStream);
    }

    public static byte[] sha3_384(String string) {
        return DigestUtils.sha3_384(StringUtils.getBytesUtf8(string));
    }

    public static String sha3_384Hex(byte[] byArray) {
        return Hex.encodeHexString(DigestUtils.sha3_384(byArray));
    }

    public static String sha3_384Hex(InputStream inputStream) {
        return Hex.encodeHexString(DigestUtils.sha3_384(inputStream));
    }

    public static String sha3_384Hex(String string) {
        return Hex.encodeHexString(DigestUtils.sha3_384(string));
    }

    public static byte[] sha3_512(byte[] byArray) {
        return DigestUtils.getSha3_512Digest().digest(byArray);
    }

    public static byte[] sha3_512(InputStream inputStream) {
        return DigestUtils.digest(DigestUtils.getSha3_512Digest(), inputStream);
    }

    public static byte[] sha3_512(String string) {
        return DigestUtils.sha3_512(StringUtils.getBytesUtf8(string));
    }

    public static String sha3_512Hex(byte[] byArray) {
        return Hex.encodeHexString(DigestUtils.sha3_512(byArray));
    }

    public static String sha3_512Hex(InputStream inputStream) {
        return Hex.encodeHexString(DigestUtils.sha3_512(inputStream));
    }

    public static String sha3_512Hex(String string) {
        return Hex.encodeHexString(DigestUtils.sha3_512(string));
    }

    public static byte[] sha384(byte[] byArray) {
        return DigestUtils.getSha384Digest().digest(byArray);
    }

    public static byte[] sha384(InputStream inputStream) {
        return DigestUtils.digest(DigestUtils.getSha384Digest(), inputStream);
    }

    public static byte[] sha384(String string) {
        return DigestUtils.sha384(StringUtils.getBytesUtf8(string));
    }

    public static String sha384Hex(byte[] byArray) {
        return Hex.encodeHexString(DigestUtils.sha384(byArray));
    }

    public static String sha384Hex(InputStream inputStream) {
        return Hex.encodeHexString(DigestUtils.sha384(inputStream));
    }

    public static String sha384Hex(String string) {
        return Hex.encodeHexString(DigestUtils.sha384(string));
    }

    public static byte[] sha512(byte[] byArray) {
        return DigestUtils.getSha512Digest().digest(byArray);
    }

    public static byte[] sha512(InputStream inputStream) {
        return DigestUtils.digest(DigestUtils.getSha512Digest(), inputStream);
    }

    public static byte[] sha512(String string) {
        return DigestUtils.sha512(StringUtils.getBytesUtf8(string));
    }

    public static byte[] sha512_224(byte[] byArray) {
        return DigestUtils.getSha512_224Digest().digest(byArray);
    }

    public static byte[] sha512_224(InputStream inputStream) {
        return DigestUtils.digest(DigestUtils.getSha512_224Digest(), inputStream);
    }

    public static byte[] sha512_224(String string) {
        return DigestUtils.sha512_224(StringUtils.getBytesUtf8(string));
    }

    public static String sha512_224Hex(byte[] byArray) {
        return Hex.encodeHexString(DigestUtils.sha512_224(byArray));
    }

    public static String sha512_224Hex(InputStream inputStream) {
        return Hex.encodeHexString(DigestUtils.sha512_224(inputStream));
    }

    public static String sha512_224Hex(String string) {
        return Hex.encodeHexString(DigestUtils.sha512_224(string));
    }

    public static byte[] sha512_256(byte[] byArray) {
        return DigestUtils.getSha512_256Digest().digest(byArray);
    }

    public static byte[] sha512_256(InputStream inputStream) {
        return DigestUtils.digest(DigestUtils.getSha512_256Digest(), inputStream);
    }

    public static byte[] sha512_256(String string) {
        return DigestUtils.sha512_256(StringUtils.getBytesUtf8(string));
    }

    public static String sha512_256Hex(byte[] byArray) {
        return Hex.encodeHexString(DigestUtils.sha512_256(byArray));
    }

    public static String sha512_256Hex(InputStream inputStream) {
        return Hex.encodeHexString(DigestUtils.sha512_256(inputStream));
    }

    public static String sha512_256Hex(String string) {
        return Hex.encodeHexString(DigestUtils.sha512_256(string));
    }

    public static String sha512Hex(byte[] byArray) {
        return Hex.encodeHexString(DigestUtils.sha512(byArray));
    }

    public static String sha512Hex(InputStream inputStream) {
        return Hex.encodeHexString(DigestUtils.sha512(inputStream));
    }

    public static String sha512Hex(String string) {
        return Hex.encodeHexString(DigestUtils.sha512(string));
    }

    @Deprecated
    public static String shaHex(byte[] byArray) {
        return DigestUtils.sha1Hex(byArray);
    }

    @Deprecated
    public static String shaHex(InputStream inputStream) {
        return DigestUtils.sha1Hex(inputStream);
    }

    @Deprecated
    public static String shaHex(String string) {
        return DigestUtils.sha1Hex(string);
    }

    public static MessageDigest updateDigest(MessageDigest messageDigest, byte[] byArray) {
        messageDigest.update(byArray);
        return messageDigest;
    }

    public static MessageDigest updateDigest(MessageDigest messageDigest, ByteBuffer byteBuffer) {
        messageDigest.update(byteBuffer);
        return messageDigest;
    }

    public static MessageDigest updateDigest(MessageDigest messageDigest, File file) {
        try (BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));){
            MessageDigest messageDigest2 = DigestUtils.updateDigest(messageDigest, bufferedInputStream);
            return messageDigest2;
        }
    }

    private static MessageDigest updateDigest(MessageDigest messageDigest, FileChannel fileChannel) {
        ByteBuffer byteBuffer = ByteBuffer.allocate(1024);
        while (fileChannel.read(byteBuffer) > 0) {
            byteBuffer.flip();
            messageDigest.update(byteBuffer);
            byteBuffer.clear();
        }
        return messageDigest;
    }

    public static MessageDigest updateDigest(MessageDigest messageDigest, InputStream inputStream) {
        byte[] byArray = new byte[1024];
        int n2 = inputStream.read(byArray, 0, 1024);
        while (n2 > -1) {
            messageDigest.update(byArray, 0, n2);
            n2 = inputStream.read(byArray, 0, 1024);
        }
        return messageDigest;
    }

    public static MessageDigest updateDigest(MessageDigest messageDigest, Path path, OpenOption ... openOptionArray) {
        try (BufferedInputStream bufferedInputStream = new BufferedInputStream(Files.newInputStream(path, openOptionArray));){
            MessageDigest messageDigest2 = DigestUtils.updateDigest(messageDigest, bufferedInputStream);
            return messageDigest2;
        }
    }

    public static MessageDigest updateDigest(MessageDigest messageDigest, RandomAccessFile randomAccessFile) {
        return DigestUtils.updateDigest(messageDigest, randomAccessFile.getChannel());
    }

    public static MessageDigest updateDigest(MessageDigest messageDigest, String string) {
        messageDigest.update(StringUtils.getBytesUtf8(string));
        return messageDigest;
    }

    @Deprecated
    public DigestUtils() {
        this.messageDigest = null;
    }

    public DigestUtils(MessageDigest messageDigest) {
        this.messageDigest = messageDigest;
    }

    public DigestUtils(String string) {
        this(DigestUtils.getDigest(string));
    }

    public byte[] digest(byte[] byArray) {
        return DigestUtils.updateDigest(this.messageDigest, byArray).digest();
    }

    public byte[] digest(ByteBuffer byteBuffer) {
        return DigestUtils.updateDigest(this.messageDigest, byteBuffer).digest();
    }

    public byte[] digest(File file) {
        return DigestUtils.updateDigest(this.messageDigest, file).digest();
    }

    public byte[] digest(InputStream inputStream) {
        return DigestUtils.updateDigest(this.messageDigest, inputStream).digest();
    }

    public byte[] digest(Path path, OpenOption ... openOptionArray) {
        return DigestUtils.updateDigest(this.messageDigest, path, openOptionArray).digest();
    }

    public byte[] digest(String string) {
        return DigestUtils.updateDigest(this.messageDigest, string).digest();
    }

    public String digestAsHex(byte[] byArray) {
        return Hex.encodeHexString(this.digest(byArray));
    }

    public String digestAsHex(ByteBuffer byteBuffer) {
        return Hex.encodeHexString(this.digest(byteBuffer));
    }

    public String digestAsHex(File file) {
        return Hex.encodeHexString(this.digest(file));
    }

    public String digestAsHex(InputStream inputStream) {
        return Hex.encodeHexString(this.digest(inputStream));
    }

    public String digestAsHex(Path path, OpenOption ... openOptionArray) {
        return Hex.encodeHexString(this.digest(path, openOptionArray));
    }

    public String digestAsHex(String string) {
        return Hex.encodeHexString(this.digest(string));
    }

    public MessageDigest getMessageDigest() {
        return this.messageDigest;
    }
}

