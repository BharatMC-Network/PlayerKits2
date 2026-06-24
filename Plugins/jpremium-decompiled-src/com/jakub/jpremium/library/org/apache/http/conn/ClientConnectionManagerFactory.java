/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.conn;

import com.jakub.jpremium.library.org.apache.http.conn.ClientConnectionManager;
import com.jakub.jpremium.library.org.apache.http.conn.scheme.SchemeRegistry;
import com.jakub.jpremium.library.org.apache.http.params.HttpParams;

@Deprecated
public interface ClientConnectionManagerFactory {
    public ClientConnectionManager newInstance(HttpParams var1, SchemeRegistry var2);
}

