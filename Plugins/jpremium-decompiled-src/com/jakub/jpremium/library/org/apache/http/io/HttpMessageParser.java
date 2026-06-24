/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.io;

import com.jakub.jpremium.library.org.apache.http.HttpMessage;

public interface HttpMessageParser<T extends HttpMessage> {
    public T parse();
}

