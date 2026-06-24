/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.io;

import com.jakub.jpremium.library.org.apache.http.io.HttpTransportMetrics;
import com.jakub.jpremium.library.org.apache.http.util.CharArrayBuffer;

public interface SessionInputBuffer {
    public int read(byte[] var1, int var2, int var3);

    public int read(byte[] var1);

    public int read();

    public int readLine(CharArrayBuffer var1);

    public String readLine();

    @Deprecated
    public boolean isDataAvailable(int var1);

    public HttpTransportMetrics getMetrics();
}

