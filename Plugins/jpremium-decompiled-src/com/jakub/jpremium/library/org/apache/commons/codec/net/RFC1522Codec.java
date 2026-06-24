/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.commons.codec.net;

import com.jakub.jpremium.library.org.apache.commons.codec.DecoderException;
import com.jakub.jpremium.library.org.apache.commons.codec.binary.StringUtils;
import java.nio.charset.Charset;

abstract class RFC1522Codec {
    protected static final char SEP = '?';
    protected static final String POSTFIX = "?=";
    protected static final String PREFIX = "=?";

    RFC1522Codec() {
    }

    protected String encodeText(String string, Charset charset) {
        if (string == null) {
            return null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(PREFIX);
        stringBuilder.append(charset);
        stringBuilder.append('?');
        stringBuilder.append(this.getEncoding());
        stringBuilder.append('?');
        byte[] byArray = this.doEncoding(string.getBytes(charset));
        stringBuilder.append(StringUtils.newStringUsAscii(byArray));
        stringBuilder.append(POSTFIX);
        return stringBuilder.toString();
    }

    protected String encodeText(String string, String string2) {
        if (string == null) {
            return null;
        }
        return this.encodeText(string, Charset.forName(string2));
    }

    protected String decodeText(String string) {
        if (string == null) {
            return null;
        }
        if (!string.startsWith(PREFIX) || !string.endsWith(POSTFIX)) {
            throw new DecoderException("RFC 1522 violation: malformed encoded content");
        }
        int n2 = string.length() - 2;
        int n3 = 2;
        int n4 = string.indexOf(63, n3);
        if (n4 == n2) {
            throw new DecoderException("RFC 1522 violation: charset token not found");
        }
        String string2 = string.substring(n3, n4);
        if (string2.equals("")) {
            throw new DecoderException("RFC 1522 violation: charset not specified");
        }
        n3 = n4 + 1;
        if ((n4 = string.indexOf(63, n3)) == n2) {
            throw new DecoderException("RFC 1522 violation: encoding token not found");
        }
        String string3 = string.substring(n3, n4);
        if (!this.getEncoding().equalsIgnoreCase(string3)) {
            throw new DecoderException("This codec cannot decode " + string3 + " encoded content");
        }
        n3 = n4 + 1;
        n4 = string.indexOf(63, n3);
        byte[] byArray = StringUtils.getBytesUsAscii(string.substring(n3, n4));
        byArray = this.doDecoding(byArray);
        return new String(byArray, string2);
    }

    protected abstract String getEncoding();

    protected abstract byte[] doEncoding(byte[] var1);

    protected abstract byte[] doDecoding(byte[] var1);
}

