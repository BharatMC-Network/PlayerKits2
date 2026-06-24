/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.impl.entity;

import com.jakub.jpremium.library.org.apache.http.HttpEntity;
import com.jakub.jpremium.library.org.apache.http.HttpMessage;
import com.jakub.jpremium.library.org.apache.http.annotation.Contract;
import com.jakub.jpremium.library.org.apache.http.annotation.ThreadingBehavior;
import com.jakub.jpremium.library.org.apache.http.entity.ContentLengthStrategy;
import com.jakub.jpremium.library.org.apache.http.impl.io.ChunkedOutputStream;
import com.jakub.jpremium.library.org.apache.http.impl.io.ContentLengthOutputStream;
import com.jakub.jpremium.library.org.apache.http.impl.io.IdentityOutputStream;
import com.jakub.jpremium.library.org.apache.http.io.SessionOutputBuffer;
import com.jakub.jpremium.library.org.apache.http.util.Args;
import java.io.OutputStream;

@Deprecated
@Contract(threading=ThreadingBehavior.IMMUTABLE_CONDITIONAL)
public class EntitySerializer {
    private final ContentLengthStrategy lenStrategy;

    public EntitySerializer(ContentLengthStrategy contentLengthStrategy) {
        this.lenStrategy = Args.notNull(contentLengthStrategy, "Content length strategy");
    }

    protected OutputStream doSerialize(SessionOutputBuffer sessionOutputBuffer, HttpMessage httpMessage) {
        long l2 = this.lenStrategy.determineLength(httpMessage);
        if (l2 == -2L) {
            return new ChunkedOutputStream(sessionOutputBuffer);
        }
        if (l2 == -1L) {
            return new IdentityOutputStream(sessionOutputBuffer);
        }
        return new ContentLengthOutputStream(sessionOutputBuffer, l2);
    }

    public void serialize(SessionOutputBuffer sessionOutputBuffer, HttpMessage httpMessage, HttpEntity httpEntity) {
        Args.notNull(sessionOutputBuffer, "Session output buffer");
        Args.notNull(httpMessage, "HTTP message");
        Args.notNull(httpEntity, "HTTP entity");
        OutputStream outputStream = this.doSerialize(sessionOutputBuffer, httpMessage);
        httpEntity.writeTo(outputStream);
        outputStream.close();
    }
}

