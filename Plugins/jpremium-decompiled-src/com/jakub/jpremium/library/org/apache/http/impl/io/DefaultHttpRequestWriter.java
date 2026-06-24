/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.impl.io;

import com.jakub.jpremium.library.org.apache.http.HttpRequest;
import com.jakub.jpremium.library.org.apache.http.impl.io.AbstractMessageWriter;
import com.jakub.jpremium.library.org.apache.http.io.SessionOutputBuffer;
import com.jakub.jpremium.library.org.apache.http.message.LineFormatter;

public class DefaultHttpRequestWriter
extends AbstractMessageWriter<HttpRequest> {
    public DefaultHttpRequestWriter(SessionOutputBuffer sessionOutputBuffer, LineFormatter lineFormatter) {
        super(sessionOutputBuffer, lineFormatter);
    }

    public DefaultHttpRequestWriter(SessionOutputBuffer sessionOutputBuffer) {
        this(sessionOutputBuffer, null);
    }

    @Override
    protected void writeHeadLine(HttpRequest httpRequest) {
        this.lineFormatter.formatRequestLine(this.lineBuf, httpRequest.getRequestLine());
        this.sessionBuffer.writeLine(this.lineBuf);
    }
}

