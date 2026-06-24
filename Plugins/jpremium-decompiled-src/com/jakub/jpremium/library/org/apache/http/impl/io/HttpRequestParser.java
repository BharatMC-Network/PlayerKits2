/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.impl.io;

import com.jakub.jpremium.library.org.apache.http.ConnectionClosedException;
import com.jakub.jpremium.library.org.apache.http.HttpMessage;
import com.jakub.jpremium.library.org.apache.http.HttpRequestFactory;
import com.jakub.jpremium.library.org.apache.http.RequestLine;
import com.jakub.jpremium.library.org.apache.http.impl.io.AbstractMessageParser;
import com.jakub.jpremium.library.org.apache.http.io.SessionInputBuffer;
import com.jakub.jpremium.library.org.apache.http.message.LineParser;
import com.jakub.jpremium.library.org.apache.http.message.ParserCursor;
import com.jakub.jpremium.library.org.apache.http.params.HttpParams;
import com.jakub.jpremium.library.org.apache.http.util.Args;
import com.jakub.jpremium.library.org.apache.http.util.CharArrayBuffer;

@Deprecated
public class HttpRequestParser
extends AbstractMessageParser<HttpMessage> {
    private final HttpRequestFactory requestFactory;
    private final CharArrayBuffer lineBuf;

    public HttpRequestParser(SessionInputBuffer sessionInputBuffer, LineParser lineParser, HttpRequestFactory httpRequestFactory, HttpParams httpParams) {
        super(sessionInputBuffer, lineParser, httpParams);
        this.requestFactory = Args.notNull(httpRequestFactory, "Request factory");
        this.lineBuf = new CharArrayBuffer(128);
    }

    @Override
    protected HttpMessage parseHead(SessionInputBuffer sessionInputBuffer) {
        this.lineBuf.clear();
        int n2 = sessionInputBuffer.readLine(this.lineBuf);
        if (n2 == -1) {
            throw new ConnectionClosedException("Client closed connection");
        }
        ParserCursor parserCursor = new ParserCursor(0, this.lineBuf.length());
        RequestLine requestLine = this.lineParser.parseRequestLine(this.lineBuf, parserCursor);
        return this.requestFactory.newHttpRequest(requestLine);
    }
}

