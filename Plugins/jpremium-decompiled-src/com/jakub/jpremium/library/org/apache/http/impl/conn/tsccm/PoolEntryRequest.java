/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.impl.conn.tsccm;

import com.jakub.jpremium.library.org.apache.http.impl.conn.tsccm.BasicPoolEntry;
import java.util.concurrent.TimeUnit;

@Deprecated
public interface PoolEntryRequest {
    public BasicPoolEntry getPoolEntry(long var1, TimeUnit var3);

    public void abortRequest();
}

