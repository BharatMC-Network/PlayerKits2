/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.impl.conn;

import com.jakub.jpremium.library.org.apache.commons.logging.Log;
import com.jakub.jpremium.library.org.apache.http.conn.ClientConnectionOperator;
import com.jakub.jpremium.library.org.apache.http.conn.OperatedClientConnection;
import com.jakub.jpremium.library.org.apache.http.conn.routing.HttpRoute;
import com.jakub.jpremium.library.org.apache.http.impl.conn.HttpPoolEntry;
import com.jakub.jpremium.library.org.apache.http.pool.AbstractConnPool;
import com.jakub.jpremium.library.org.apache.http.pool.ConnFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

@Deprecated
class HttpConnPool
extends AbstractConnPool<HttpRoute, OperatedClientConnection, HttpPoolEntry> {
    private static final AtomicLong COUNTER = new AtomicLong();
    private final Log log;
    private final long timeToLive;
    private final TimeUnit timeUnit;

    public HttpConnPool(Log log, ClientConnectionOperator clientConnectionOperator, int n2, int n3, long l2, TimeUnit timeUnit) {
        super(new InternalConnFactory(clientConnectionOperator), n2, n3);
        this.log = log;
        this.timeToLive = l2;
        this.timeUnit = timeUnit;
    }

    @Override
    protected HttpPoolEntry createEntry(HttpRoute httpRoute, OperatedClientConnection operatedClientConnection) {
        String string = Long.toString(COUNTER.getAndIncrement());
        return new HttpPoolEntry(this.log, string, httpRoute, operatedClientConnection, this.timeToLive, this.timeUnit);
    }

    static class InternalConnFactory
    implements ConnFactory<HttpRoute, OperatedClientConnection> {
        private final ClientConnectionOperator connOperator;

        InternalConnFactory(ClientConnectionOperator clientConnectionOperator) {
            this.connOperator = clientConnectionOperator;
        }

        @Override
        public OperatedClientConnection create(HttpRoute httpRoute) {
            return this.connOperator.createConnection();
        }
    }
}

