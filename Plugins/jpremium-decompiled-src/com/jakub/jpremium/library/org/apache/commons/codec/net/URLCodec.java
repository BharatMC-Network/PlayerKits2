/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.commons.codec.net;

import com.jakub.jpremium.library.org.apache.commons.codec.BinaryDecoder;
import com.jakub.jpremium.library.org.apache.commons.codec.BinaryEncoder;
import com.jakub.jpremium.library.org.apache.commons.codec.DecoderException;
import com.jakub.jpremium.library.org.apache.commons.codec.EncoderException;
import com.jakub.jpremium.library.org.apache.commons.codec.StringDecoder;
import com.jakub.jpremium.library.org.apache.commons.codec.StringEncoder;
import com.jakub.jpremium.library.org.apache.commons.codec.binary.StringUtils;
import com.jakub.jpremium.library.org.apache.commons.codec.net.Utils;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.util.BitSet;

public class URLCodec
implements BinaryDecoder,
BinaryEncoder,
StringDecoder,
StringEncoder {
    @Deprecated
    protected volatile String charset;
    protected static final byte ESCAPE_CHAR = 37;
    @Deprecated
    protected static final BitSet WWW_FORM_URL;
    private static final BitSet WWW_FORM_URL_SAFE;

    public URLCodec() {
        this("UTF-8");
    }

    public URLCodec(String string) {
        this.charset = string;
    }

    public static final byte[] encodeUrl(BitSet bitSet, byte[] byArray) {
        if (byArray == null) {
            return null;
        }
        if (bitSet == null) {
            bitSet = WWW_FORM_URL_SAFE;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int n2 : byArray) {
            int n3 = n2;
            if (n3 < 0) {
                n3 = 256 + n3;
            }
            if (bitSet.get(n3)) {
                if (n3 == 32) {
                    n3 = 43;
                }
                byteArrayOutputStream.write(n3);
                continue;
            }
            byteArrayOutputStream.write(37);
            char c2 = Utils.hexDigit(n3 >> 4);
            char c3 = Utils.hexDigit(n3);
            byteArrayOutputStream.write(c2);
            byteArrayOutputStream.write(c3);
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static final byte[] decodeUrl(byte[] byArray) {
        if (byArray == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int i2 = 0; i2 < byArray.length; ++i2) {
            byte by2 = byArray[i2];
            if (by2 == 43) {
                byteArrayOutputStream.write(32);
                continue;
            }
            if (by2 == 37) {
                try {
                    int n2 = Utils.digit16(byArray[++i2]);
                    int n3 = Utils.digit16(byArray[++i2]);
                    byteArrayOutputStream.write((char)((n2 << 4) + n3));
                    continue;
                }
                catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                    throw new DecoderException("Invalid URL encoding: ", arrayIndexOutOfBoundsException);
                }
            }
            byteArrayOutputStream.write(by2);
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override
    public byte[] encode(byte[] byArray) {
        return URLCodec.encodeUrl(WWW_FORM_URL_SAFE, byArray);
    }

    @Override
    public byte[] decode(byte[] byArray) {
        return URLCodec.decodeUrl(byArray);
    }

    public String encode(String string, String string2) {
        if (string == null) {
            return null;
        }
        return StringUtils.newStringUsAscii(this.encode(string.getBytes(string2)));
    }

    @Override
    public String encode(String string) {
        if (string == null) {
            return null;
        }
        try {
            return this.encode(string, this.getDefaultCharset());
        }
        catch (UnsupportedEncodingException unsupportedEncodingException) {
            throw new EncoderException(unsupportedEncodingException.getMessage(), unsupportedEncodingException);
        }
    }

    public String decode(String string, String string2) {
        if (string == null) {
            return null;
        }
        return new String(this.decode(StringUtils.getBytesUsAscii(string)), string2);
    }

    @Override
    public String decode(String string) {
        if (string == null) {
            return null;
        }
        try {
            return this.decode(string, this.getDefaultCharset());
        }
        catch (UnsupportedEncodingException unsupportedEncodingException) {
            throw new DecoderException(unsupportedEncodingException.getMessage(), unsupportedEncodingException);
        }
    }

    @Override
    public Object encode(Object object) {
        if (object == null) {
            return null;
        }
        if (object instanceof byte[]) {
            return this.encode((byte[])object);
        }
        if (object instanceof String) {
            return this.encode((String)object);
        }
        throw new EncoderException("Objects of type " + object.getClass().getName() + " cannot be URL encoded");
    }

    @Override
    public Object decode(Object object) {
        if (object == null) {
            return null;
        }
        if (object instanceof byte[]) {
            return this.decode((byte[])object);
        }
        if (object instanceof String) {
            return this.decode((String)object);
        }
        throw new DecoderException("Objects of type " + object.getClass().getName() + " cannot be URL decoded");
    }

    public String getDefaultCharset() {
        return this.charset;
    }

    @Deprecated
    public String getEncoding() {
        return this.charset;
    }

    static {
        int n2;
        WWW_FORM_URL_SAFE = new BitSet(256);
        for (n2 = 97; n2 <= 122; ++n2) {
            WWW_FORM_URL_SAFE.set(n2);
        }
        for (n2 = 65; n2 <= 90; ++n2) {
            WWW_FORM_URL_SAFE.set(n2);
        }
        for (n2 = 48; n2 <= 57; ++n2) {
            WWW_FORM_URL_SAFE.set(n2);
        }
        WWW_FORM_URL_SAFE.set(45);
        WWW_FORM_URL_SAFE.set(95);
        WWW_FORM_URL_SAFE.set(46);
        WWW_FORM_URL_SAFE.set(42);
        WWW_FORM_URL_SAFE.set(32);
        WWW_FORM_URL = (BitSet)WWW_FORM_URL_SAFE.clone();
    }
}

