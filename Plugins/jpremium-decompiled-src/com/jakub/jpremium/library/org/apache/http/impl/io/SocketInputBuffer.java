/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.impl.io;

import com.jakub.jpremium.library.org.apache.http.impl.io.AbstractSessionInputBuffer;
import com.jakub.jpremium.library.org.apache.http.io.EofSensor;
import com.jakub.jpremium.library.org.apache.http.params.HttpParams;
import com.jakub.jpremium.library.org.apache.http.util.Args;
import java.net.Socket;

@Deprecated
public class SocketInputBuffer
extends AbstractSessionInputBuffer
implements EofSensor {
    private final Socket socket;
    private boolean eof;

    public SocketInputBuffer(Socket socket, int n2, HttpParams httpParams) {
        Args.notNull(socket, "Socket");
        this.socket = socket;
        this.eof = false;
        int n3 = n2;
        if (n3 < 0) {
            n3 = socket.getReceiveBufferSize();
        }
        if (n3 < 1024) {
            n3 = 1024;
        }
        this.init(socket.getInputStream(), n3, httpParams);
    }

    @Override
    protected int fillBuffer() {
        int n2 = super.fillBuffer();
        this.eof = n2 == -1;
        return n2;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public boolean isDataAvailable(int n2) {
        boolean bl2 = this.hasBufferedData();
        if (!bl2) {
            int n3 = this.socket.getSoTimeout();
            try {
                this.socket.setSoTimeout(n2);
                this.fillBuffer();
                bl2 = this.hasBufferedData();
            }
            finally {
                this.socket.setSoTimeout(n3);
            }
        }
        return bl2;
    }

    @Override
    public boolean isEof() {
        return this.eof;
    }
}

