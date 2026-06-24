/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.auth;

import com.jakub.jpremium.library.org.apache.http.ProtocolException;

public class AuthenticationException
extends ProtocolException {
    private static final long serialVersionUID = -6794031905674764776L;

    public AuthenticationException() {
    }

    public AuthenticationException(String string) {
        super(string);
    }

    public AuthenticationException(String string, Throwable throwable) {
        super(string, throwable);
    }
}

