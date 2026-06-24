/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.impl.io;

import com.jakub.jpremium.library.org.apache.http.HttpMessage;
import com.jakub.jpremium.library.org.apache.http.HttpResponseFactory;
import com.jakub.jpremium.library.org.apache.http.NoHttpResponseException;
import com.jakub.jpremium.library.org.apache.http.StatusLine;
import com.jakub.jpremium.library.org.apache.http.impl.io.AbstractMessageParser;
import com.jakub.jpremium.library.org.apache.http.io.SessionInputBuffer;
import com.jakub.jpremium.library.org.apache.http.message.LineParser;
import com.jakub.jpremium.library.org.apache.http.message.ParserCursor;
import com.jakub.jpremium.library.org.apache.http.params.HttpParams;
import com.jakub.jpremium.library.org.apache.http.util.Args;
import com.jakub.jpremium.library.org.apache.http.util.CharArrayBuffer;

@Deprecated
public class HttpResponseParser
extends AbstractMessageParser<HttpMessage> {
    private final HttpResponseFactory responseFactory;
    private final CharArrayBuffer lineBuf;

    public HttpResponseParser(SessionInputBuffer sessionInputBuffer, LineParser lineParser, HttpResponseFactory httpResponseFactory, HttpParams httpParams) {
        super(sessionInputBuffer, lineParser, httpParams);
        this.responseFactory = Args.notNull(httpResponseFactory, "Response factory");
        this.lineBuf = new CharArrayBuffer(128);
    }

    @Override
    protected HttpMessage parseHead(SessionInputBuffer sessionInputBuffer) {
        this.lineBuf.clear();
        int n2 = sessionInputBuffer.readLine(this.lineBuf);
        if (n2 == -1) {
            throw new NoHttpResponseException("The target server failed to respond");
        }
        ParserCursor parserCursor = new ParserCursor(0, this.lineBuf.length());
        StatusLine statusLine = this.lineParser.parseStatusLine(this.lineBuf, parserCursor);
        return this.responseFactory.newHttpResponse(statusLine, null);
    }
}

