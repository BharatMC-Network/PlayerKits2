/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.conn.ssl;

import com.jakub.jpremium.library.org.apache.http.conn.ssl.PrivateKeyDetails;
import java.net.Socket;
import java.util.Map;

@Deprecated
public interface PrivateKeyStrategy {
    public String chooseAlias(Map<String, PrivateKeyDetails> var1, Socket var2);
}

