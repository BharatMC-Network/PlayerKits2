/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.impl.io;

import com.jakub.jpremium.library.org.apache.http.impl.io.AbstractSessionOutputBuffer;
import com.jakub.jpremium.library.org.apache.http.params.HttpParams;
import com.jakub.jpremium.library.org.apache.http.util.Args;
import java.net.Socket;

@Deprecated
public class SocketOutputBuffer
extends AbstractSessionOutputBuffer {
    public SocketOutputBuffer(Socket socket, int n2, HttpParams httpParams) {
        Args.notNull(socket, "Socket");
        int n3 = n2;
        if (n3 < 0) {
            n3 = socket.getSendBufferSize();
        }
        if (n3 < 1024) {
            n3 = 1024;
        }
        this.init(socket.getOutputStream(), n3, httpParams);
    }
}

