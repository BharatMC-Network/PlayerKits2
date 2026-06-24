/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.client.methods;

import com.jakub.jpremium.library.org.apache.http.conn.ClientConnectionRequest;
import com.jakub.jpremium.library.org.apache.http.conn.ConnectionReleaseTrigger;

@Deprecated
public interface AbortableHttpRequest {
    public void setConnectionRequest(ClientConnectionRequest var1);

    public void setReleaseTrigger(ConnectionReleaseTrigger var1);

    public void abort();
}

