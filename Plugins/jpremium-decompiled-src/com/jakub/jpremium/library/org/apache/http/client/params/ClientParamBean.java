/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.client.params;

import com.jakub.jpremium.library.org.apache.http.Header;
import com.jakub.jpremium.library.org.apache.http.HttpHost;
import com.jakub.jpremium.library.org.apache.http.params.HttpAbstractParamBean;
import com.jakub.jpremium.library.org.apache.http.params.HttpParams;
import java.util.Collection;

@Deprecated
public class ClientParamBean
extends HttpAbstractParamBean {
    public ClientParamBean(HttpParams httpParams) {
        super(httpParams);
    }

    @Deprecated
    public void setConnectionManagerFactoryClassName(String string) {
        this.params.setParameter("http.connection-manager.factory-class-name", string);
    }

    public void setHandleRedirects(boolean bl2) {
        this.params.setBooleanParameter("http.protocol.handle-redirects", bl2);
    }

    public void setRejectRelativeRedirect(boolean bl2) {
        this.params.setBooleanParameter("http.protocol.reject-relative-redirect", bl2);
    }

    public void setMaxRedirects(int n2) {
        this.params.setIntParameter("http.protocol.max-redirects", n2);
    }

    public void setAllowCircularRedirects(boolean bl2) {
        this.params.setBooleanParameter("http.protocol.allow-circular-redirects", bl2);
    }

    public void setHandleAuthentication(boolean bl2) {
        this.params.setBooleanParameter("http.protocol.handle-authentication", bl2);
    }

    public void setCookiePolicy(String string) {
        this.params.setParameter("http.protocol.cookie-policy", string);
    }

    public void setVirtualHost(HttpHost httpHost) {
        this.params.setParameter("http.virtual-host", httpHost);
    }

    public void setDefaultHeaders(Collection<Header> collection) {
        this.params.setParameter("http.default-headers", collection);
    }

    public void setDefaultHost(HttpHost httpHost) {
        this.params.setParameter("http.default-host", httpHost);
    }

    public void setConnectionManagerTimeout(long l2) {
        this.params.setLongParameter("http.conn-manager.timeout", l2);
    }
}

