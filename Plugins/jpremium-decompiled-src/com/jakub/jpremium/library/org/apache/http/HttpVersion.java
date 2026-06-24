/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http;

import com.jakub.jpremium.library.org.apache.http.ProtocolVersion;
import com.jakub.jpremium.library.org.apache.http.annotation.Contract;
import com.jakub.jpremium.library.org.apache.http.annotation.ThreadingBehavior;

@Contract(threading=ThreadingBehavior.IMMUTABLE)
public final class HttpVersion
extends ProtocolVersion {
    private static final long serialVersionUID = -5856653513894415344L;
    public static final String HTTP = "HTTP";
    public static final HttpVersion HTTP_0_9 = new HttpVersion(0, 9);
    public static final HttpVersion HTTP_1_0 = new HttpVersion(1, 0);
    public static final HttpVersion HTTP_1_1 = new HttpVersion(1, 1);

    public HttpVersion(int n2, int n3) {
        super(HTTP, n2, n3);
    }

    @Override
    public ProtocolVersion forVersion(int n2, int n3) {
        if (n2 == this.major && n3 == this.minor) {
            return this;
        }
        if (n2 == 1) {
            if (n3 == 0) {
                return HTTP_1_0;
            }
            if (n3 == 1) {
                return HTTP_1_1;
            }
        }
        if (n2 == 0 && n3 == 9) {
            return HTTP_0_9;
        }
        return new HttpVersion(n2, n3);
    }
}

