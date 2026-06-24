/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http;

import com.jakub.jpremium.library.org.apache.http.HttpException;
import java.io.IOException;

public class NoHttpResponseException
extends IOException {
    private static final long serialVersionUID = -7658940387386078766L;

    public NoHttpResponseException(String string) {
        super(HttpException.clean(string));
    }
}

