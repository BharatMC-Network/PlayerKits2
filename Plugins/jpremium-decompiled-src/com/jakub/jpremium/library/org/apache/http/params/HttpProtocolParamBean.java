/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.params;

import com.jakub.jpremium.library.org.apache.http.HttpVersion;
import com.jakub.jpremium.library.org.apache.http.params.HttpAbstractParamBean;
import com.jakub.jpremium.library.org.apache.http.params.HttpParams;
import com.jakub.jpremium.library.org.apache.http.params.HttpProtocolParams;

@Deprecated
public class HttpProtocolParamBean
extends HttpAbstractParamBean {
    public HttpProtocolParamBean(HttpParams httpParams) {
        super(httpParams);
    }

    public void setHttpElementCharset(String string) {
        HttpProtocolParams.setHttpElementCharset(this.params, string);
    }

    public void setContentCharset(String string) {
        HttpProtocolParams.setContentCharset(this.params, string);
    }

    public void setVersion(HttpVersion httpVersion) {
        HttpProtocolParams.setVersion(this.params, httpVersion);
    }

    public void setUserAgent(String string) {
        HttpProtocolParams.setUserAgent(this.params, string);
    }

    public void setUseExpectContinue(boolean bl2) {
        HttpProtocolParams.setUseExpectContinue(this.params, bl2);
    }
}

