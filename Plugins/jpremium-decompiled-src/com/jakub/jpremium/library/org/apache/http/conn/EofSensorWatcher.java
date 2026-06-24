/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.conn;

import java.io.InputStream;

public interface EofSensorWatcher {
    public boolean eofDetected(InputStream var1);

    public boolean streamClosed(InputStream var1);

    public boolean streamAbort(InputStream var1);
}

