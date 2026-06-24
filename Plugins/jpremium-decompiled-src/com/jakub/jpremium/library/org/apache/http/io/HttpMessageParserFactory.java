/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.io;

import com.jakub.jpremium.library.org.apache.http.HttpMessage;
import com.jakub.jpremium.library.org.apache.http.config.MessageConstraints;
import com.jakub.jpremium.library.org.apache.http.io.HttpMessageParser;
import com.jakub.jpremium.library.org.apache.http.io.SessionInputBuffer;

public interface HttpMessageParserFactory<T extends HttpMessage> {
    public HttpMessageParser<T> create(SessionInputBuffer var1, MessageConstraints var2);
}

