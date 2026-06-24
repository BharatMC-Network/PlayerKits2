/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.client.methods;

import com.jakub.jpremium.library.org.apache.http.Header;
import com.jakub.jpremium.library.org.apache.http.HttpEntity;
import com.jakub.jpremium.library.org.apache.http.HttpEntityEnclosingRequest;
import com.jakub.jpremium.library.org.apache.http.client.methods.HttpRequestBase;
import com.jakub.jpremium.library.org.apache.http.client.utils.CloneUtils;

public abstract class HttpEntityEnclosingRequestBase
extends HttpRequestBase
implements HttpEntityEnclosingRequest {
    private HttpEntity entity;

    @Override
    public HttpEntity getEntity() {
        return this.entity;
    }

    @Override
    public void setEntity(HttpEntity httpEntity) {
        this.entity = httpEntity;
    }

    @Override
    public boolean expectContinue() {
        Header header = this.getFirstHeader("Expect");
        return header != null && "100-continue".equalsIgnoreCase(header.getValue());
    }

    @Override
    public Object clone() {
        HttpEntityEnclosingRequestBase httpEntityEnclosingRequestBase = (HttpEntityEnclosingRequestBase)super.clone();
        if (this.entity != null) {
            httpEntityEnclosingRequestBase.entity = CloneUtils.cloneObject(this.entity);
        }
        return httpEntityEnclosingRequestBase;
    }
}

