/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.client.methods;

import com.jakub.jpremium.library.org.apache.http.Header;
import com.jakub.jpremium.library.org.apache.http.HeaderElement;
import com.jakub.jpremium.library.org.apache.http.HeaderIterator;
import com.jakub.jpremium.library.org.apache.http.HttpResponse;
import com.jakub.jpremium.library.org.apache.http.client.methods.HttpRequestBase;
import com.jakub.jpremium.library.org.apache.http.util.Args;
import java.net.URI;
import java.util.HashSet;
import java.util.Set;

public class HttpOptions
extends HttpRequestBase {
    public static final String METHOD_NAME = "OPTIONS";

    public HttpOptions() {
    }

    public HttpOptions(URI uRI) {
        this.setURI(uRI);
    }

    public HttpOptions(String string) {
        this.setURI(URI.create(string));
    }

    @Override
    public String getMethod() {
        return METHOD_NAME;
    }

    public Set<String> getAllowedMethods(HttpResponse httpResponse) {
        Args.notNull(httpResponse, "HTTP response");
        HeaderIterator headerIterator = httpResponse.headerIterator("Allow");
        HashSet<String> hashSet = new HashSet<String>();
        while (headerIterator.hasNext()) {
            HeaderElement[] headerElementArray;
            Header header = headerIterator.nextHeader();
            for (HeaderElement headerElement : headerElementArray = header.getElements()) {
                hashSet.add(headerElement.getName());
            }
        }
        return hashSet;
    }
}

