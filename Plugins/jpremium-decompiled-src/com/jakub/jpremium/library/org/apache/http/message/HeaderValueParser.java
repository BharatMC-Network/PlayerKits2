/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.message;

import com.jakub.jpremium.library.org.apache.http.HeaderElement;
import com.jakub.jpremium.library.org.apache.http.NameValuePair;
import com.jakub.jpremium.library.org.apache.http.message.ParserCursor;
import com.jakub.jpremium.library.org.apache.http.util.CharArrayBuffer;

public interface HeaderValueParser {
    public HeaderElement[] parseElements(CharArrayBuffer var1, ParserCursor var2);

    public HeaderElement parseHeaderElement(CharArrayBuffer var1, ParserCursor var2);

    public NameValuePair[] parseParameters(CharArrayBuffer var1, ParserCursor var2);

    public NameValuePair parseNameValuePair(CharArrayBuffer var1, ParserCursor var2);
}

