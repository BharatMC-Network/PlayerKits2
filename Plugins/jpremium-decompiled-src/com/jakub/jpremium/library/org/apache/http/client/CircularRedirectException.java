/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.client;

import com.jakub.jpremium.library.org.apache.http.client.RedirectException;

public class CircularRedirectException
extends RedirectException {
    private static final long serialVersionUID = 6830063487001091803L;

    public CircularRedirectException() {
    }

    public CircularRedirectException(String string) {
        super(string);
    }

    public CircularRedirectException(String string, Throwable throwable) {
        super(string, throwable);
    }
}

