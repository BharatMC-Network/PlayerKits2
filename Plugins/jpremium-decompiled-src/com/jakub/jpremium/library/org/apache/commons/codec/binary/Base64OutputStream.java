/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.commons.codec.binary;

import com.jakub.jpremium.library.org.apache.commons.codec.binary.Base64;
import com.jakub.jpremium.library.org.apache.commons.codec.binary.BaseNCodecOutputStream;
import java.io.OutputStream;

public class Base64OutputStream
extends BaseNCodecOutputStream {
    public Base64OutputStream(OutputStream outputStream) {
        this(outputStream, true);
    }

    public Base64OutputStream(OutputStream outputStream, boolean bl2) {
        super(outputStream, new Base64(false), bl2);
    }

    public Base64OutputStream(OutputStream outputStream, boolean bl2, int n2, byte[] byArray) {
        super(outputStream, new Base64(n2, byArray), bl2);
    }
}

