/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.conn.scheme;

import com.jakub.jpremium.library.org.apache.http.conn.scheme.LayeredSocketFactory;
import com.jakub.jpremium.library.org.apache.http.conn.scheme.SchemeLayeredSocketFactory;
import com.jakub.jpremium.library.org.apache.http.conn.scheme.SchemeSocketFactoryAdaptor;
import com.jakub.jpremium.library.org.apache.http.params.HttpParams;
import java.net.Socket;

@Deprecated
class SchemeLayeredSocketFactoryAdaptor
extends SchemeSocketFactoryAdaptor
implements SchemeLayeredSocketFactory {
    private final LayeredSocketFactory factory;

    SchemeLayeredSocketFactoryAdaptor(LayeredSocketFactory layeredSocketFactory) {
        super(layeredSocketFactory);
        this.factory = layeredSocketFactory;
    }

    @Override
    public Socket createLayeredSocket(Socket socket, String string, int n2, HttpParams httpParams) {
        return this.factory.createSocket(socket, string, n2, true);
    }
}

