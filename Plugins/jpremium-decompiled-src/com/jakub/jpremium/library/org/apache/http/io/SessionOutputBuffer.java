/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.io;

import com.jakub.jpremium.library.org.apache.http.io.HttpTransportMetrics;
import com.jakub.jpremium.library.org.apache.http.util.CharArrayBuffer;

public interface SessionOutputBuffer {
    public void write(byte[] var1, int var2, int var3);

    public void write(byte[] var1);

    public void write(int var1);

    public void writeLine(String var1);

    public void writeLine(CharArrayBuffer var1);

    public void flush();

    public HttpTransportMetrics getMetrics();
}

