/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.auth;

import com.jakub.jpremium.library.org.apache.http.Header;
import com.jakub.jpremium.library.org.apache.http.HttpRequest;
import com.jakub.jpremium.library.org.apache.http.auth.AuthScheme;
import com.jakub.jpremium.library.org.apache.http.auth.Credentials;
import com.jakub.jpremium.library.org.apache.http.protocol.HttpContext;

public interface ContextAwareAuthScheme
extends AuthScheme {
    public Header authenticate(Credentials var1, HttpRequest var2, HttpContext var3);
}

