/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.entity;

import com.jakub.jpremium.library.org.apache.http.entity.AbstractHttpEntity;
import com.jakub.jpremium.library.org.apache.http.entity.ContentType;
import com.jakub.jpremium.library.org.apache.http.protocol.HTTP;
import com.jakub.jpremium.library.org.apache.http.util.Args;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.Charset;

public class StringEntity
extends AbstractHttpEntity
implements Cloneable {
    protected final byte[] content;

    public StringEntity(String string, ContentType contentType) {
        Charset charset;
        Args.notNull(string, "Source string");
        Charset charset2 = charset = contentType != null ? contentType.getCharset() : null;
        if (charset == null) {
            charset = HTTP.DEF_CONTENT_CHARSET;
        }
        this.content = string.getBytes(charset);
        if (contentType != null) {
            this.setContentType(contentType.toString());
        }
    }

    @Deprecated
    public StringEntity(String string, String string2, String string3) {
        Args.notNull(string, "Source string");
        String string4 = string2 != null ? string2 : "text/plain";
        String string5 = string3 != null ? string3 : "ISO-8859-1";
        this.content = string.getBytes(string5);
        this.setContentType(string4 + "; charset=" + string5);
    }

    public StringEntity(String string, String string2) {
        this(string, ContentType.create(ContentType.TEXT_PLAIN.getMimeType(), string2));
    }

    public StringEntity(String string, Charset charset) {
        this(string, ContentType.create(ContentType.TEXT_PLAIN.getMimeType(), charset));
    }

    public StringEntity(String string) {
        this(string, ContentType.DEFAULT_TEXT);
    }

    @Override
    public boolean isRepeatable() {
        return true;
    }

    @Override
    public long getContentLength() {
        return this.content.length;
    }

    @Override
    public InputStream getContent() {
        return new ByteArrayInputStream(this.content);
    }

    @Override
    public void writeTo(OutputStream outputStream) {
        Args.notNull(outputStream, "Output stream");
        outputStream.write(this.content);
        outputStream.flush();
    }

    @Override
    public boolean isStreaming() {
        return false;
    }

    public Object clone() {
        return super.clone();
    }
}

