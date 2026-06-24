/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.impl.io;

import com.jakub.jpremium.library.org.apache.http.io.BufferInfo;
import com.jakub.jpremium.library.org.apache.http.io.SessionInputBuffer;
import com.jakub.jpremium.library.org.apache.http.util.Args;
import java.io.InputStream;

public class IdentityInputStream
extends InputStream {
    private final SessionInputBuffer in;
    private boolean closed = false;

    public IdentityInputStream(SessionInputBuffer sessionInputBuffer) {
        this.in = Args.notNull(sessionInputBuffer, "Session input buffer");
    }

    @Override
    public int available() {
        if (this.in instanceof BufferInfo) {
            return ((BufferInfo)((Object)this.in)).length();
        }
        return 0;
    }

    @Override
    public void close() {
        this.closed = true;
    }

    @Override
    public int read() {
        return this.closed ? -1 : this.in.read();
    }

    @Override
    public int read(byte[] byArray, int n2, int n3) {
        return this.closed ? -1 : this.in.read(byArray, n2, n3);
    }
}

