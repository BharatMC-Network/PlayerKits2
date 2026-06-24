/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.commons.codec.binary;

import com.jakub.jpremium.library.org.apache.commons.codec.binary.Base64;
import com.jakub.jpremium.library.org.apache.commons.codec.binary.BaseNCodecInputStream;
import java.io.InputStream;

public class Base64InputStream
extends BaseNCodecInputStream {
    public Base64InputStream(InputStream inputStream) {
        this(inputStream, false);
    }

    public Base64InputStream(InputStream inputStream, boolean bl2) {
        super(inputStream, new Base64(false), bl2);
    }

    public Base64InputStream(InputStream inputStream, boolean bl2, int n2, byte[] byArray) {
        super(inputStream, new Base64(n2, byArray), bl2);
    }
}

