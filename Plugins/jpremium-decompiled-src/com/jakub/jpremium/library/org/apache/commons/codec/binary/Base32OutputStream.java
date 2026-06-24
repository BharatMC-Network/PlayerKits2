/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.commons.codec.binary;

import com.jakub.jpremium.library.org.apache.commons.codec.binary.Base32;
import com.jakub.jpremium.library.org.apache.commons.codec.binary.BaseNCodecOutputStream;
import java.io.OutputStream;

public class Base32OutputStream
extends BaseNCodecOutputStream {
    public Base32OutputStream(OutputStream outputStream) {
        this(outputStream, true);
    }

    public Base32OutputStream(OutputStream outputStream, boolean bl2) {
        super(outputStream, new Base32(false), bl2);
    }

    public Base32OutputStream(OutputStream outputStream, boolean bl2, int n2, byte[] byArray) {
        super(outputStream, new Base32(n2, byArray), bl2);
    }
}

