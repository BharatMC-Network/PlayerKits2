/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.commons.codec.binary;

import com.jakub.jpremium.library.org.apache.commons.codec.BinaryDecoder;
import com.jakub.jpremium.library.org.apache.commons.codec.BinaryEncoder;
import com.jakub.jpremium.library.org.apache.commons.codec.DecoderException;
import com.jakub.jpremium.library.org.apache.commons.codec.EncoderException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

public class Hex
implements BinaryDecoder,
BinaryEncoder {
    public static final Charset DEFAULT_CHARSET = StandardCharsets.UTF_8;
    public static final String DEFAULT_CHARSET_NAME = "UTF-8";
    private static final char[] DIGITS_LOWER = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    private static final char[] DIGITS_UPPER = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    private final Charset charset;

    public static byte[] decodeHex(String string) {
        return Hex.decodeHex(string.toCharArray());
    }

    public static byte[] decodeHex(char[] cArray) {
        int n2 = cArray.length;
        if ((n2 & 1) != 0) {
            throw new DecoderException("Odd number of characters.");
        }
        byte[] byArray = new byte[n2 >> 1];
        int n3 = 0;
        int n4 = 0;
        while (n4 < n2) {
            int n5 = Hex.toDigit(cArray[n4], n4) << 4;
            n5 |= Hex.toDigit(cArray[++n4], n4);
            ++n4;
            byArray[n3] = (byte)(n5 & 0xFF);
            ++n3;
        }
        return byArray;
    }

    public static char[] encodeHex(byte[] byArray) {
        return Hex.encodeHex(byArray, true);
    }

    public static char[] encodeHex(ByteBuffer byteBuffer) {
        return Hex.encodeHex(byteBuffer, true);
    }

    public static char[] encodeHex(byte[] byArray, boolean bl2) {
        return Hex.encodeHex(byArray, bl2 ? DIGITS_LOWER : DIGITS_UPPER);
    }

    public static char[] encodeHex(ByteBuffer byteBuffer, boolean bl2) {
        return Hex.encodeHex(byteBuffer, bl2 ? DIGITS_LOWER : DIGITS_UPPER);
    }

    protected static char[] encodeHex(byte[] byArray, char[] cArray) {
        int n2 = byArray.length;
        char[] cArray2 = new char[n2 << 1];
        int n3 = 0;
        for (int i2 = 0; i2 < n2; ++i2) {
            cArray2[n3++] = cArray[(0xF0 & byArray[i2]) >>> 4];
            cArray2[n3++] = cArray[0xF & byArray[i2]];
        }
        return cArray2;
    }

    protected static char[] encodeHex(ByteBuffer byteBuffer, char[] cArray) {
        return Hex.encodeHex(Hex.toByteArray(byteBuffer), cArray);
    }

    public static String encodeHexString(byte[] byArray) {
        return new String(Hex.encodeHex(byArray));
    }

    public static String encodeHexString(byte[] byArray, boolean bl2) {
        return new String(Hex.encodeHex(byArray, bl2));
    }

    public static String encodeHexString(ByteBuffer byteBuffer) {
        return new String(Hex.encodeHex(byteBuffer));
    }

    public static String encodeHexString(ByteBuffer byteBuffer, boolean bl2) {
        return new String(Hex.encodeHex(byteBuffer, bl2));
    }

    private static byte[] toByteArray(ByteBuffer byteBuffer) {
        byte[] byArray;
        int n2 = byteBuffer.remaining();
        if (byteBuffer.hasArray() && n2 == (byArray = byteBuffer.array()).length) {
            byteBuffer.position(n2);
            return byArray;
        }
        byArray = new byte[n2];
        byteBuffer.get(byArray);
        return byArray;
    }

    protected static int toDigit(char c2, int n2) {
        int n3 = Character.digit(c2, 16);
        if (n3 == -1) {
            throw new DecoderException("Illegal hexadecimal character " + c2 + " at index " + n2);
        }
        return n3;
    }

    public Hex() {
        this.charset = DEFAULT_CHARSET;
    }

    public Hex(Charset charset) {
        this.charset = charset;
    }

    public Hex(String string) {
        this(Charset.forName(string));
    }

    @Override
    public byte[] decode(byte[] byArray) {
        return Hex.decodeHex(new String(byArray, this.getCharset()).toCharArray());
    }

    public byte[] decode(ByteBuffer byteBuffer) {
        return Hex.decodeHex(new String(Hex.toByteArray(byteBuffer), this.getCharset()).toCharArray());
    }

    @Override
    public Object decode(Object object) {
        if (object instanceof String) {
            return this.decode(((String)object).toCharArray());
        }
        if (object instanceof byte[]) {
            return this.decode((byte[])object);
        }
        if (object instanceof ByteBuffer) {
            return this.decode((ByteBuffer)object);
        }
        try {
            return Hex.decodeHex((char[])object);
        }
        catch (ClassCastException classCastException) {
            throw new DecoderException(classCastException.getMessage(), classCastException);
        }
    }

    @Override
    public byte[] encode(byte[] byArray) {
        return Hex.encodeHexString(byArray).getBytes(this.getCharset());
    }

    public byte[] encode(ByteBuffer byteBuffer) {
        return Hex.encodeHexString(byteBuffer).getBytes(this.getCharset());
    }

    @Override
    public Object encode(Object object) {
        byte[] byArray;
        if (object instanceof String) {
            byArray = ((String)object).getBytes(this.getCharset());
        } else if (object instanceof ByteBuffer) {
            byArray = Hex.toByteArray((ByteBuffer)object);
        } else {
            try {
                byArray = (byte[])object;
            }
            catch (ClassCastException classCastException) {
                throw new EncoderException(classCastException.getMessage(), classCastException);
            }
        }
        return Hex.encodeHex(byArray);
    }

    public Charset getCharset() {
        return this.charset;
    }

    public String getCharsetName() {
        return this.charset.name();
    }

    public String toString() {
        return super.toString() + "[charsetName=" + this.charset + "]";
    }
}

