/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.client;

import com.jakub.jpremium.library.org.apache.http.ProtocolException;

public class RedirectException
extends ProtocolException {
    private static final long serialVersionUID = 4418824536372559326L;

    public RedirectException() {
    }

    public RedirectException(String string) {
        super(string);
    }

    public RedirectException(String string, Throwable throwable) {
        super(string, throwable);
    }
}

