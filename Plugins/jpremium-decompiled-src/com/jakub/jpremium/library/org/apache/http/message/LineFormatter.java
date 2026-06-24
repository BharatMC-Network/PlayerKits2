/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.message;

import com.jakub.jpremium.library.org.apache.http.Header;
import com.jakub.jpremium.library.org.apache.http.ProtocolVersion;
import com.jakub.jpremium.library.org.apache.http.RequestLine;
import com.jakub.jpremium.library.org.apache.http.StatusLine;
import com.jakub.jpremium.library.org.apache.http.util.CharArrayBuffer;

public interface LineFormatter {
    public CharArrayBuffer appendProtocolVersion(CharArrayBuffer var1, ProtocolVersion var2);

    public CharArrayBuffer formatRequestLine(CharArrayBuffer var1, RequestLine var2);

    public CharArrayBuffer formatStatusLine(CharArrayBuffer var1, StatusLine var2);

    public CharArrayBuffer formatHeader(CharArrayBuffer var1, Header var2);
}

