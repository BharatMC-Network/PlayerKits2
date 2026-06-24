/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.impl.conn;

import com.jakub.jpremium.library.org.apache.commons.logging.Log;
import com.jakub.jpremium.library.org.apache.commons.logging.LogFactory;
import com.jakub.jpremium.library.org.apache.http.HttpConnection;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@Deprecated
public class IdleConnectionHandler {
    private final Log log = LogFactory.getLog(this.getClass());
    private final Map<HttpConnection, TimeValues> connectionToTimes = new HashMap<HttpConnection, TimeValues>();

    public void add(HttpConnection httpConnection, long l2, TimeUnit timeUnit) {
        long l3 = System.currentTimeMillis();
        if (this.log.isDebugEnabled()) {
            this.log.debug("Adding connection at: " + l3);
        }
        this.connectionToTimes.put(httpConnection, new TimeValues(l3, l2, timeUnit));
    }

    public boolean remove(HttpConnection httpConnection) {
        TimeValues timeValues = this.connectionToTimes.remove(httpConnection);
        if (timeValues == null) {
            this.log.warn("Removing a connection that never existed!");
            return true;
        }
        return System.currentTimeMillis() <= timeValues.timeExpires;
    }

    public void removeAll() {
        this.connectionToTimes.clear();
    }

    public void closeIdleConnections(long l2) {
        long l3 = System.currentTimeMillis() - l2;
        if (this.log.isDebugEnabled()) {
            this.log.debug("Checking for connections, idle timeout: " + l3);
        }
        for (Map.Entry<HttpConnection, TimeValues> entry : this.connectionToTimes.entrySet()) {
            HttpConnection httpConnection = entry.getKey();
            TimeValues timeValues = entry.getValue();
            long l4 = timeValues.timeAdded;
            if (l4 > l3) continue;
            if (this.log.isDebugEnabled()) {
                this.log.debug("Closing idle connection, connection time: " + l4);
            }
            try {
                httpConnection.close();
            }
            catch (IOException iOException) {
                this.log.debug("I/O error closing connection", iOException);
            }
        }
    }

    public void closeExpiredConnections() {
        long l2 = System.currentTimeMillis();
        if (this.log.isDebugEnabled()) {
            this.log.debug("Checking for expired connections, now: " + l2);
        }
        for (Map.Entry<HttpConnection, TimeValues> entry : this.connectionToTimes.entrySet()) {
            HttpConnection httpConnection = entry.getKey();
            TimeValues timeValues = entry.getValue();
            if (timeValues.timeExpires > l2) continue;
            if (this.log.isDebugEnabled()) {
                this.log.debug("Closing connection, expired @: " + timeValues.timeExpires);
            }
            try {
                httpConnection.close();
            }
            catch (IOException iOException) {
                this.log.debug("I/O error closing connection", iOException);
            }
        }
    }

    private static class TimeValues {
        private final long timeAdded;
        private final long timeExpires;

        TimeValues(long l2, long l3, TimeUnit timeUnit) {
            this.timeAdded = l2;
            this.timeExpires = l3 > 0L ? l2 + timeUnit.toMillis(l3) : Long.MAX_VALUE;
        }
    }
}

