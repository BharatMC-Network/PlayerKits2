/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.message;

import com.jakub.jpremium.library.org.apache.http.ProtocolVersion;
import com.jakub.jpremium.library.org.apache.http.RequestLine;
import com.jakub.jpremium.library.org.apache.http.annotation.Contract;
import com.jakub.jpremium.library.org.apache.http.annotation.ThreadingBehavior;
import com.jakub.jpremium.library.org.apache.http.message.BasicLineFormatter;
import com.jakub.jpremium.library.org.apache.http.util.Args;
import java.io.Serializable;

@Contract(threading=ThreadingBehavior.IMMUTABLE)
public class BasicRequestLine
implements RequestLine,
Serializable,
Cloneable {
    private static final long serialVersionUID = 2810581718468737193L;
    private final ProtocolVersion protoversion;
    private final String method;
    private final String uri;

    public BasicRequestLine(String string, String string2, ProtocolVersion protocolVersion) {
        this.method = Args.notNull(string, "Method");
        this.uri = Args.notNull(string2, "URI");
        this.protoversion = Args.notNull(protocolVersion, "Version");
    }

    @Override
    public String getMethod() {
        return this.method;
    }

    @Override
    public ProtocolVersion getProtocolVersion() {
        return this.protoversion;
    }

    @Override
    public String getUri() {
        return this.uri;
    }

    public String toString() {
        return BasicLineFormatter.INSTANCE.formatRequestLine(null, this).toString();
    }

    public Object clone() {
        return super.clone();
    }
}

