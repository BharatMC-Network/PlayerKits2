/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.params;

import com.jakub.jpremium.library.org.apache.http.params.HttpAbstractParamBean;
import com.jakub.jpremium.library.org.apache.http.params.HttpConnectionParams;
import com.jakub.jpremium.library.org.apache.http.params.HttpParams;

@Deprecated
public class HttpConnectionParamBean
extends HttpAbstractParamBean {
    public HttpConnectionParamBean(HttpParams httpParams) {
        super(httpParams);
    }

    public void setSoTimeout(int n2) {
        HttpConnectionParams.setSoTimeout(this.params, n2);
    }

    public void setTcpNoDelay(boolean bl2) {
        HttpConnectionParams.setTcpNoDelay(this.params, bl2);
    }

    public void setSocketBufferSize(int n2) {
        HttpConnectionParams.setSocketBufferSize(this.params, n2);
    }

    public void setLinger(int n2) {
        HttpConnectionParams.setLinger(this.params, n2);
    }

    public void setConnectionTimeout(int n2) {
        HttpConnectionParams.setConnectionTimeout(this.params, n2);
    }

    public void setStaleCheckingEnabled(boolean bl2) {
        HttpConnectionParams.setStaleCheckingEnabled(this.params, bl2);
    }
}

