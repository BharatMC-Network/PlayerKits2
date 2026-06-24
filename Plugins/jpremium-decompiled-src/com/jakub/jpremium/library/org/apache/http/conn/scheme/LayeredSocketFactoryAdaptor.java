/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.conn.scheme;

import com.jakub.jpremium.library.org.apache.http.conn.scheme.LayeredSchemeSocketFactory;
import com.jakub.jpremium.library.org.apache.http.conn.scheme.LayeredSocketFactory;
import com.jakub.jpremium.library.org.apache.http.conn.scheme.SocketFactoryAdaptor;
import java.net.Socket;

@Deprecated
class LayeredSocketFactoryAdaptor
extends SocketFactoryAdaptor
implements LayeredSocketFactory {
    private final LayeredSchemeSocketFactory factory;

    LayeredSocketFactoryAdaptor(LayeredSchemeSocketFactory layeredSchemeSocketFactory) {
        super(layeredSchemeSocketFactory);
        this.factory = layeredSchemeSocketFactory;
    }

    @Override
    public Socket createSocket(Socket socket, String string, int n2, boolean bl2) {
        return this.factory.createLayeredSocket(socket, string, n2, bl2);
    }
}

