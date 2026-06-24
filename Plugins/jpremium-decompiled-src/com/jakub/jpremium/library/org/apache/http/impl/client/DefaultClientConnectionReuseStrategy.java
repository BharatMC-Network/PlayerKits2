/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.impl.client;

import com.jakub.jpremium.library.org.apache.http.Header;
import com.jakub.jpremium.library.org.apache.http.HttpRequest;
import com.jakub.jpremium.library.org.apache.http.HttpResponse;
import com.jakub.jpremium.library.org.apache.http.impl.DefaultConnectionReuseStrategy;
import com.jakub.jpremium.library.org.apache.http.message.BasicHeaderIterator;
import com.jakub.jpremium.library.org.apache.http.message.BasicTokenIterator;
import com.jakub.jpremium.library.org.apache.http.protocol.HttpContext;

public class DefaultClientConnectionReuseStrategy
extends DefaultConnectionReuseStrategy {
    public static final DefaultClientConnectionReuseStrategy INSTANCE = new DefaultClientConnectionReuseStrategy();

    @Override
    public boolean keepAlive(HttpResponse httpResponse, HttpContext httpContext) {
        Header[] headerArray;
        HttpRequest httpRequest = (HttpRequest)httpContext.getAttribute("http.request");
        if (httpRequest != null && (headerArray = httpRequest.getHeaders("Connection")).length != 0) {
            BasicTokenIterator basicTokenIterator = new BasicTokenIterator(new BasicHeaderIterator(headerArray, null));
            while (basicTokenIterator.hasNext()) {
                String string = basicTokenIterator.nextToken();
                if (!"Close".equalsIgnoreCase(string)) continue;
                return false;
            }
        }
        return super.keepAlive(httpResponse, httpContext);
    }
}

