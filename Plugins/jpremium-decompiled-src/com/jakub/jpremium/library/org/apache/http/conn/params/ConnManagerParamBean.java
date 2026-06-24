/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.conn.params;

import com.jakub.jpremium.library.org.apache.http.conn.params.ConnPerRouteBean;
import com.jakub.jpremium.library.org.apache.http.params.HttpAbstractParamBean;
import com.jakub.jpremium.library.org.apache.http.params.HttpParams;

@Deprecated
public class ConnManagerParamBean
extends HttpAbstractParamBean {
    public ConnManagerParamBean(HttpParams httpParams) {
        super(httpParams);
    }

    public void setTimeout(long l2) {
        this.params.setLongParameter("http.conn-manager.timeout", l2);
    }

    public void setMaxTotalConnections(int n2) {
        this.params.setIntParameter("http.conn-manager.max-total", n2);
    }

    public void setConnectionsPerRoute(ConnPerRouteBean connPerRouteBean) {
        this.params.setParameter("http.conn-manager.max-per-route", connPerRouteBean);
    }
}

