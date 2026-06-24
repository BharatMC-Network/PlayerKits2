/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.impl.conn.tsccm;

import com.jakub.jpremium.library.org.apache.http.conn.ClientConnectionManager;
import com.jakub.jpremium.library.org.apache.http.impl.conn.AbstractPoolEntry;
import com.jakub.jpremium.library.org.apache.http.impl.conn.AbstractPooledConnAdapter;
import com.jakub.jpremium.library.org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager;

@Deprecated
public class BasicPooledConnAdapter
extends AbstractPooledConnAdapter {
    protected BasicPooledConnAdapter(ThreadSafeClientConnManager threadSafeClientConnManager, AbstractPoolEntry abstractPoolEntry) {
        super((ClientConnectionManager)threadSafeClientConnManager, abstractPoolEntry);
        this.markReusable();
    }

    @Override
    protected ClientConnectionManager getManager() {
        return super.getManager();
    }

    @Override
    protected AbstractPoolEntry getPoolEntry() {
        return super.getPoolEntry();
    }

    @Override
    protected void detach() {
        super.detach();
    }
}

