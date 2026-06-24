/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.impl.io;

import java.io.InputStream;

public final class EmptyInputStream
extends InputStream {
    public static final EmptyInputStream INSTANCE = new EmptyInputStream();

    private EmptyInputStream() {
    }

    @Override
    public int available() {
        return 0;
    }

    @Override
    public void close() {
    }

    @Override
    public void mark(int n2) {
    }

    @Override
    public boolean markSupported() {
        return true;
    }

    @Override
    public int read() {
        return -1;
    }

    @Override
    public int read(byte[] byArray) {
        return -1;
    }

    @Override
    public int read(byte[] byArray, int n2, int n3) {
        return -1;
    }

    @Override
    public void reset() {
    }

    @Override
    public long skip(long l2) {
        return 0L;
    }
}

