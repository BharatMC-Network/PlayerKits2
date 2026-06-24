/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.impl.client;

import com.jakub.jpremium.library.org.apache.http.HttpRequest;
import com.jakub.jpremium.library.org.apache.http.ProtocolException;
import com.jakub.jpremium.library.org.apache.http.ProtocolVersion;
import com.jakub.jpremium.library.org.apache.http.RequestLine;
import com.jakub.jpremium.library.org.apache.http.client.methods.HttpUriRequest;
import com.jakub.jpremium.library.org.apache.http.message.AbstractHttpMessage;
import com.jakub.jpremium.library.org.apache.http.message.BasicRequestLine;
import com.jakub.jpremium.library.org.apache.http.params.HttpProtocolParams;
import com.jakub.jpremium.library.org.apache.http.util.Args;
import java.net.URI;
import java.net.URISyntaxException;

@Deprecated
public class RequestWrapper
extends AbstractHttpMessage
implements HttpUriRequest {
    private final HttpRequest original;
    private URI uri;
    private String method;
    private ProtocolVersion version;
    private int execCount;

    public RequestWrapper(HttpRequest httpRequest) {
        Args.notNull(httpRequest, "HTTP request");
        this.original = httpRequest;
        this.setParams(httpRequest.getParams());
        this.setHeaders(httpRequest.getAllHeaders());
        if (httpRequest instanceof HttpUriRequest) {
            this.uri = ((HttpUriRequest)httpRequest).getURI();
            this.method = ((HttpUriRequest)httpRequest).getMethod();
            this.version = null;
        } else {
            RequestLine requestLine = httpRequest.getRequestLine();
            try {
                this.uri = new URI(requestLine.getUri());
            }
            catch (URISyntaxException uRISyntaxException) {
                throw new ProtocolException("Invalid request URI: " + requestLine.getUri(), uRISyntaxException);
            }
            this.method = requestLine.getMethod();
            this.version = httpRequest.getProtocolVersion();
        }
        this.execCount = 0;
    }

    public void resetHeaders() {
        this.headergroup.clear();
        this.setHeaders(this.original.getAllHeaders());
    }

    @Override
    public String getMethod() {
        return this.method;
    }

    public void setMethod(String string) {
        Args.notNull(string, "Method name");
        this.method = string;
    }

    @Override
    public ProtocolVersion getProtocolVersion() {
        if (this.version == null) {
            this.version = HttpProtocolParams.getVersion(this.getParams());
        }
        return this.version;
    }

    public void setProtocolVersion(ProtocolVersion protocolVersion) {
        this.version = protocolVersion;
    }

    @Override
    public URI getURI() {
        return this.uri;
    }

    public void setURI(URI uRI) {
        this.uri = uRI;
    }

    @Override
    public RequestLine getRequestLine() {
        ProtocolVersion protocolVersion = this.getProtocolVersion();
        String string = null;
        if (this.uri != null) {
            string = this.uri.toASCIIString();
        }
        if (string == null || string.isEmpty()) {
            string = "/";
        }
        return new BasicRequestLine(this.getMethod(), string, protocolVersion);
    }

    @Override
    public void abort() {
        throw new UnsupportedOperationException();
    }

    @Override
    public boolean isAborted() {
        return false;
    }

    public HttpRequest getOriginal() {
        return this.original;
    }

    public boolean isRepeatable() {
        return true;
    }

    public int getExecCount() {
        return this.execCount;
    }

    public void incrementExecCount() {
        ++this.execCount;
    }
}

