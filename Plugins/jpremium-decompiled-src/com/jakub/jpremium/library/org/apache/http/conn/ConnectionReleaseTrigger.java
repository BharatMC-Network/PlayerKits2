/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.conn;

public interface ConnectionReleaseTrigger {
    public void releaseConnection();

    public void abortConnection();
}

