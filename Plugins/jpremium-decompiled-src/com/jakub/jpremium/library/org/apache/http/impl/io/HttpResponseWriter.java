/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.impl.io;

import com.jakub.jpremium.library.org.apache.http.HttpResponse;
import com.jakub.jpremium.library.org.apache.http.impl.io.AbstractMessageWriter;
import com.jakub.jpremium.library.org.apache.http.io.SessionOutputBuffer;
import com.jakub.jpremium.library.org.apache.http.message.LineFormatter;
import com.jakub.jpremium.library.org.apache.http.params.HttpParams;

@Deprecated
public class HttpResponseWriter
extends AbstractMessageWriter<HttpResponse> {
    public HttpResponseWriter(SessionOutputBuffer sessionOutputBuffer, LineFormatter lineFormatter, HttpParams httpParams) {
        super(sessionOutputBuffer, lineFormatter, httpParams);
    }

    @Override
    protected void writeHeadLine(HttpResponse httpResponse) {
        this.lineFormatter.formatStatusLine(this.lineBuf, httpResponse.getStatusLine());
        this.sessionBuffer.writeLine(this.lineBuf);
    }
}

