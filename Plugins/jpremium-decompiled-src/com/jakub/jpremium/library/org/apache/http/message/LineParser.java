/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.message;

import com.jakub.jpremium.library.org.apache.http.Header;
import com.jakub.jpremium.library.org.apache.http.ProtocolVersion;
import com.jakub.jpremium.library.org.apache.http.RequestLine;
import com.jakub.jpremium.library.org.apache.http.StatusLine;
import com.jakub.jpremium.library.org.apache.http.message.ParserCursor;
import com.jakub.jpremium.library.org.apache.http.util.CharArrayBuffer;

public interface LineParser {
    public ProtocolVersion parseProtocolVersion(CharArrayBuffer var1, ParserCursor var2);

    public boolean hasProtocolVersion(CharArrayBuffer var1, ParserCursor var2);

    public RequestLine parseRequestLine(CharArrayBuffer var1, ParserCursor var2);

    public StatusLine parseStatusLine(CharArrayBuffer var1, ParserCursor var2);

    public Header parseHeader(CharArrayBuffer var1);
}

