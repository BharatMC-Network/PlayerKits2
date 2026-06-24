/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.impl.conn;

import com.jakub.jpremium.library.org.apache.http.Consts;
import com.jakub.jpremium.library.org.apache.http.annotation.Contract;
import com.jakub.jpremium.library.org.apache.http.annotation.ThreadingBehavior;
import com.jakub.jpremium.library.org.apache.http.impl.conn.Wire;
import com.jakub.jpremium.library.org.apache.http.io.HttpTransportMetrics;
import com.jakub.jpremium.library.org.apache.http.io.SessionOutputBuffer;
import com.jakub.jpremium.library.org.apache.http.util.CharArrayBuffer;

@Deprecated
@Contract(threading=ThreadingBehavior.IMMUTABLE)
public class LoggingSessionOutputBuffer
implements SessionOutputBuffer {
    private final SessionOutputBuffer out;
    private final Wire wire;
    private final String charset;

    public LoggingSessionOutputBuffer(SessionOutputBuffer sessionOutputBuffer, Wire wire, String string) {
        this.out = sessionOutputBuffer;
        this.wire = wire;
        this.charset = string != null ? string : Consts.ASCII.name();
    }

    public LoggingSessionOutputBuffer(SessionOutputBuffer sessionOutputBuffer, Wire wire) {
        this(sessionOutputBuffer, wire, null);
    }

    @Override
    public void write(byte[] byArray, int n2, int n3) {
        this.out.write(byArray, n2, n3);
        if (this.wire.enabled()) {
            this.wire.output(byArray, n2, n3);
        }
    }

    @Override
    public void write(int n2) {
        this.out.write(n2);
        if (this.wire.enabled()) {
            this.wire.output(n2);
        }
    }

    @Override
    public void write(byte[] byArray) {
        this.out.write(byArray);
        if (this.wire.enabled()) {
            this.wire.output(byArray);
        }
    }

    @Override
    public void flush() {
        this.out.flush();
    }

    @Override
    public void writeLine(CharArrayBuffer charArrayBuffer) {
        this.out.writeLine(charArrayBuffer);
        if (this.wire.enabled()) {
            String string = new String(charArrayBuffer.buffer(), 0, charArrayBuffer.length());
            String string2 = string + "\r\n";
            this.wire.output(string2.getBytes(this.charset));
        }
    }

    @Override
    public void writeLine(String string) {
        this.out.writeLine(string);
        if (this.wire.enabled()) {
            String string2 = string + "\r\n";
            this.wire.output(string2.getBytes(this.charset));
        }
    }

    @Override
    public HttpTransportMetrics getMetrics() {
        return this.out.getMetrics();
    }
}

