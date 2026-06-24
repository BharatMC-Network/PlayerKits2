/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.impl.conn;

import com.jakub.jpremium.library.org.apache.http.HttpRequest;
import com.jakub.jpremium.library.org.apache.http.HttpResponse;
import com.jakub.jpremium.library.org.apache.http.config.MessageConstraints;
import com.jakub.jpremium.library.org.apache.http.conn.ManagedHttpClientConnection;
import com.jakub.jpremium.library.org.apache.http.entity.ContentLengthStrategy;
import com.jakub.jpremium.library.org.apache.http.impl.DefaultBHttpClientConnection;
import com.jakub.jpremium.library.org.apache.http.io.HttpMessageParserFactory;
import com.jakub.jpremium.library.org.apache.http.io.HttpMessageWriterFactory;
import com.jakub.jpremium.library.org.apache.http.protocol.HttpContext;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CharsetEncoder;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;

public class DefaultManagedHttpClientConnection
extends DefaultBHttpClientConnection
implements ManagedHttpClientConnection,
HttpContext {
    private final String id;
    private final Map<String, Object> attributes;
    private volatile boolean shutdown;

    public DefaultManagedHttpClientConnection(String string, int n2, int n3, CharsetDecoder charsetDecoder, CharsetEncoder charsetEncoder, MessageConstraints messageConstraints, ContentLengthStrategy contentLengthStrategy, ContentLengthStrategy contentLengthStrategy2, HttpMessageWriterFactory<HttpRequest> httpMessageWriterFactory, HttpMessageParserFactory<HttpResponse> httpMessageParserFactory) {
        super(n2, n3, charsetDecoder, charsetEncoder, messageConstraints, contentLengthStrategy, contentLengthStrategy2, httpMessageWriterFactory, httpMessageParserFactory);
        this.id = string;
        this.attributes = new ConcurrentHashMap<String, Object>();
    }

    public DefaultManagedHttpClientConnection(String string, int n2) {
        this(string, n2, n2, null, null, null, null, null, null, null);
    }

    @Override
    public String getId() {
        return this.id;
    }

    @Override
    public void shutdown() {
        this.shutdown = true;
        super.shutdown();
    }

    @Override
    public Object getAttribute(String string) {
        return this.attributes.get(string);
    }

    @Override
    public Object removeAttribute(String string) {
        return this.attributes.remove(string);
    }

    @Override
    public void setAttribute(String string, Object object) {
        this.attributes.put(string, object);
    }

    @Override
    public void bind(Socket socket) {
        if (this.shutdown) {
            socket.close();
            throw new InterruptedIOException("Connection already shutdown");
        }
        super.bind(socket);
    }

    @Override
    public Socket getSocket() {
        return super.getSocket();
    }

    @Override
    public SSLSession getSSLSession() {
        Socket socket = super.getSocket();
        return socket instanceof SSLSocket ? ((SSLSocket)socket).getSession() : null;
    }
}

