/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.impl.conn;

import com.jakub.jpremium.library.org.apache.http.HttpHost;
import com.jakub.jpremium.library.org.apache.http.conn.ClientConnectionManager;
import com.jakub.jpremium.library.org.apache.http.conn.OperatedClientConnection;
import com.jakub.jpremium.library.org.apache.http.conn.routing.HttpRoute;
import com.jakub.jpremium.library.org.apache.http.impl.conn.AbstractClientConnAdapter;
import com.jakub.jpremium.library.org.apache.http.impl.conn.AbstractPoolEntry;
import com.jakub.jpremium.library.org.apache.http.impl.conn.ConnectionShutdownException;
import com.jakub.jpremium.library.org.apache.http.params.HttpParams;
import com.jakub.jpremium.library.org.apache.http.protocol.HttpContext;

@Deprecated
public abstract class AbstractPooledConnAdapter
extends AbstractClientConnAdapter {
    protected volatile AbstractPoolEntry poolEntry;

    protected AbstractPooledConnAdapter(ClientConnectionManager clientConnectionManager, AbstractPoolEntry abstractPoolEntry) {
        super(clientConnectionManager, abstractPoolEntry.connection);
        this.poolEntry = abstractPoolEntry;
    }

    @Override
    public String getId() {
        return null;
    }

    @Deprecated
    protected AbstractPoolEntry getPoolEntry() {
        return this.poolEntry;
    }

    protected void assertValid(AbstractPoolEntry abstractPoolEntry) {
        if (this.isReleased() || abstractPoolEntry == null) {
            throw new ConnectionShutdownException();
        }
    }

    @Deprecated
    protected final void assertAttached() {
        if (this.poolEntry == null) {
            throw new ConnectionShutdownException();
        }
    }

    @Override
    protected synchronized void detach() {
        this.poolEntry = null;
        super.detach();
    }

    @Override
    public HttpRoute getRoute() {
        AbstractPoolEntry abstractPoolEntry = this.getPoolEntry();
        this.assertValid(abstractPoolEntry);
        return abstractPoolEntry.tracker == null ? null : abstractPoolEntry.tracker.toRoute();
    }

    @Override
    public void open(HttpRoute httpRoute, HttpContext httpContext, HttpParams httpParams) {
        AbstractPoolEntry abstractPoolEntry = this.getPoolEntry();
        this.assertValid(abstractPoolEntry);
        abstractPoolEntry.open(httpRoute, httpContext, httpParams);
    }

    @Override
    public void tunnelTarget(boolean bl2, HttpParams httpParams) {
        AbstractPoolEntry abstractPoolEntry = this.getPoolEntry();
        this.assertValid(abstractPoolEntry);
        abstractPoolEntry.tunnelTarget(bl2, httpParams);
    }

    @Override
    public void tunnelProxy(HttpHost httpHost, boolean bl2, HttpParams httpParams) {
        AbstractPoolEntry abstractPoolEntry = this.getPoolEntry();
        this.assertValid(abstractPoolEntry);
        abstractPoolEntry.tunnelProxy(httpHost, bl2, httpParams);
    }

    @Override
    public void layerProtocol(HttpContext httpContext, HttpParams httpParams) {
        AbstractPoolEntry abstractPoolEntry = this.getPoolEntry();
        this.assertValid(abstractPoolEntry);
        abstractPoolEntry.layerProtocol(httpContext, httpParams);
    }

    @Override
    public void close() {
        OperatedClientConnection operatedClientConnection;
        AbstractPoolEntry abstractPoolEntry = this.getPoolEntry();
        if (abstractPoolEntry != null) {
            abstractPoolEntry.shutdownEntry();
        }
        if ((operatedClientConnection = this.getWrappedConnection()) != null) {
            operatedClientConnection.close();
        }
    }

    @Override
    public void shutdown() {
        OperatedClientConnection operatedClientConnection;
        AbstractPoolEntry abstractPoolEntry = this.getPoolEntry();
        if (abstractPoolEntry != null) {
            abstractPoolEntry.shutdownEntry();
        }
        if ((operatedClientConnection = this.getWrappedConnection()) != null) {
            operatedClientConnection.shutdown();
        }
    }

    @Override
    public Object getState() {
        AbstractPoolEntry abstractPoolEntry = this.getPoolEntry();
        this.assertValid(abstractPoolEntry);
        return abstractPoolEntry.getState();
    }

    @Override
    public void setState(Object object) {
        AbstractPoolEntry abstractPoolEntry = this.getPoolEntry();
        this.assertValid(abstractPoolEntry);
        abstractPoolEntry.setState(object);
    }
}

