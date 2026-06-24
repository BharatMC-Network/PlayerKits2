/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.impl.conn;

import com.jakub.jpremium.library.org.apache.http.Consts;
import com.jakub.jpremium.library.org.apache.http.annotation.Contract;
import com.jakub.jpremium.library.org.apache.http.annotation.ThreadingBehavior;
import com.jakub.jpremium.library.org.apache.http.impl.conn.Wire;
import com.jakub.jpremium.library.org.apache.http.io.EofSensor;
import com.jakub.jpremium.library.org.apache.http.io.HttpTransportMetrics;
import com.jakub.jpremium.library.org.apache.http.io.SessionInputBuffer;
import com.jakub.jpremium.library.org.apache.http.util.CharArrayBuffer;

@Deprecated
@Contract(threading=ThreadingBehavior.IMMUTABLE)
public class LoggingSessionInputBuffer
implements EofSensor,
SessionInputBuffer {
    private final SessionInputBuffer in;
    private final EofSensor eofSensor;
    private final Wire wire;
    private final String charset;

    public LoggingSessionInputBuffer(SessionInputBuffer sessionInputBuffer, Wire wire, String string) {
        this.in = sessionInputBuffer;
        this.eofSensor = sessionInputBuffer instanceof EofSensor ? (EofSensor)((Object)sessionInputBuffer) : null;
        this.wire = wire;
        this.charset = string != null ? string : Consts.ASCII.name();
    }

    public LoggingSessionInputBuffer(SessionInputBuffer sessionInputBuffer, Wire wire) {
        this(sessionInputBuffer, wire, null);
    }

    @Override
    public boolean isDataAvailable(int n2) {
        return this.in.isDataAvailable(n2);
    }

    @Override
    public int read(byte[] byArray, int n2, int n3) {
        int n4 = this.in.read(byArray, n2, n3);
        if (this.wire.enabled() && n4 > 0) {
            this.wire.input(byArray, n2, n4);
        }
        return n4;
    }

    @Override
    public int read() {
        int n2 = this.in.read();
        if (this.wire.enabled() && n2 != -1) {
            this.wire.input(n2);
        }
        return n2;
    }

    @Override
    public int read(byte[] byArray) {
        int n2 = this.in.read(byArray);
        if (this.wire.enabled() && n2 > 0) {
            this.wire.input(byArray, 0, n2);
        }
        return n2;
    }

    @Override
    public String readLine() {
        String string = this.in.readLine();
        if (this.wire.enabled() && string != null) {
            String string2 = string + "\r\n";
            this.wire.input(string2.getBytes(this.charset));
        }
        return string;
    }

    @Override
    public int readLine(CharArrayBuffer charArrayBuffer) {
        int n2 = this.in.readLine(charArrayBuffer);
        if (this.wire.enabled() && n2 >= 0) {
            int n3 = charArrayBuffer.length() - n2;
            String string = new String(charArrayBuffer.buffer(), n3, n2);
            String string2 = string + "\r\n";
            this.wire.input(string2.getBytes(this.charset));
        }
        return n2;
    }

    @Override
    public HttpTransportMetrics getMetrics() {
        return this.in.getMetrics();
    }

    @Override
    public boolean isEof() {
        if (this.eofSensor != null) {
            return this.eofSensor.isEof();
        }
        return false;
    }
}

