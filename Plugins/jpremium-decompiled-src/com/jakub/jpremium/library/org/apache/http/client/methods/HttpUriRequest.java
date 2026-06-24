/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.client.methods;

import com.jakub.jpremium.library.org.apache.http.HttpRequest;
import java.net.URI;

public interface HttpUriRequest
extends HttpRequest {
    public String getMethod();

    public URI getURI();

    public void abort();

    public boolean isAborted();
}

