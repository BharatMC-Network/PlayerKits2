/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.impl;

import com.jakub.jpremium.library.org.apache.http.ConnectionReuseStrategy;
import com.jakub.jpremium.library.org.apache.http.Header;
import com.jakub.jpremium.library.org.apache.http.HeaderIterator;
import com.jakub.jpremium.library.org.apache.http.HttpRequest;
import com.jakub.jpremium.library.org.apache.http.HttpResponse;
import com.jakub.jpremium.library.org.apache.http.HttpVersion;
import com.jakub.jpremium.library.org.apache.http.ParseException;
import com.jakub.jpremium.library.org.apache.http.ProtocolVersion;
import com.jakub.jpremium.library.org.apache.http.TokenIterator;
import com.jakub.jpremium.library.org.apache.http.annotation.Contract;
import com.jakub.jpremium.library.org.apache.http.annotation.ThreadingBehavior;
import com.jakub.jpremium.library.org.apache.http.message.BasicTokenIterator;
import com.jakub.jpremium.library.org.apache.http.protocol.HttpContext;
import com.jakub.jpremium.library.org.apache.http.util.Args;

@Contract(threading=ThreadingBehavior.IMMUTABLE)
public class DefaultConnectionReuseStrategy
implements ConnectionReuseStrategy {
    public static final DefaultConnectionReuseStrategy INSTANCE = new DefaultConnectionReuseStrategy();

    @Override
    public boolean keepAlive(HttpResponse httpResponse, HttpContext httpContext) {
        Object object;
        Object object2;
        Object object3;
        block25: {
            Object object4;
            Object object5;
            Args.notNull(httpResponse, "HTTP response");
            Args.notNull(httpContext, "HTTP context");
            if (httpResponse.getStatusLine().getStatusCode() == 204) {
                object5 = httpResponse.getFirstHeader("Content-Length");
                if (object5 != null) {
                    try {
                        int n2 = Integer.parseInt(object5.getValue());
                        if (n2 > 0) {
                            return false;
                        }
                    }
                    catch (NumberFormatException numberFormatException) {
                        // empty catch block
                    }
                }
                if ((object3 = httpResponse.getFirstHeader("Transfer-Encoding")) != null) {
                    return false;
                }
            }
            if ((object5 = (HttpRequest)httpContext.getAttribute("http.request")) != null) {
                try {
                    object3 = new BasicTokenIterator(object5.headerIterator("Connection"));
                    while (object3.hasNext()) {
                        object4 = object3.nextToken();
                        if (!"Close".equalsIgnoreCase((String)object4)) continue;
                        return false;
                    }
                }
                catch (ParseException parseException) {
                    return false;
                }
            }
            object3 = httpResponse.getStatusLine().getProtocolVersion();
            object4 = httpResponse.getFirstHeader("Transfer-Encoding");
            if (object4 != null) {
                if (!"chunked".equalsIgnoreCase(object4.getValue())) {
                    return false;
                }
            } else if (this.canResponseHaveBody((HttpRequest)object5, httpResponse)) {
                object2 = httpResponse.getHeaders("Content-Length");
                if (((Header[])object2).length == 1) {
                    object = object2[0];
                    try {
                        long l2 = Long.parseLong(object.getValue());
                        if (l2 < 0L) {
                            return false;
                        }
                        break block25;
                    }
                    catch (NumberFormatException numberFormatException) {
                        return false;
                    }
                }
                return false;
            }
        }
        if (!(object2 = httpResponse.headerIterator("Connection")).hasNext()) {
            object2 = httpResponse.headerIterator("Proxy-Connection");
        }
        if (object2.hasNext()) {
            try {
                object = new BasicTokenIterator((HeaderIterator)object2);
                boolean bl2 = false;
                while (object.hasNext()) {
                    String string = object.nextToken();
                    if ("Close".equalsIgnoreCase(string)) {
                        return false;
                    }
                    if (!"Keep-Alive".equalsIgnoreCase(string)) continue;
                    bl2 = true;
                }
                if (bl2) {
                    return true;
                }
            }
            catch (ParseException parseException) {
                return false;
            }
        }
        return !((ProtocolVersion)object3).lessEquals(HttpVersion.HTTP_1_0);
    }

    protected TokenIterator createTokenIterator(HeaderIterator headerIterator) {
        return new BasicTokenIterator(headerIterator);
    }

    private boolean canResponseHaveBody(HttpRequest httpRequest, HttpResponse httpResponse) {
        if (httpRequest != null && httpRequest.getRequestLine().getMethod().equalsIgnoreCase("HEAD")) {
            return false;
        }
        int n2 = httpResponse.getStatusLine().getStatusCode();
        return n2 >= 200 && n2 != 204 && n2 != 304 && n2 != 205;
    }
}

