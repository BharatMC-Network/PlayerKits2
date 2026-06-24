/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.impl.bootstrap;

import com.jakub.jpremium.library.org.apache.http.ExceptionLogger;
import com.jakub.jpremium.library.org.apache.http.HttpServerConnection;
import com.jakub.jpremium.library.org.apache.http.protocol.BasicHttpContext;
import com.jakub.jpremium.library.org.apache.http.protocol.HttpCoreContext;
import com.jakub.jpremium.library.org.apache.http.protocol.HttpService;
import java.io.IOException;

class Worker
implements Runnable {
    private final HttpService httpservice;
    private final HttpServerConnection conn;
    private final ExceptionLogger exceptionLogger;

    Worker(HttpService httpService, HttpServerConnection httpServerConnection, ExceptionLogger exceptionLogger) {
        this.httpservice = httpService;
        this.conn = httpServerConnection;
        this.exceptionLogger = exceptionLogger;
    }

    public HttpServerConnection getConnection() {
        return this.conn;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void run() {
        try {
            BasicHttpContext basicHttpContext = new BasicHttpContext();
            HttpCoreContext httpCoreContext = HttpCoreContext.adapt(basicHttpContext);
            while (!Thread.interrupted() && this.conn.isOpen()) {
                this.httpservice.handleRequest(this.conn, httpCoreContext);
                basicHttpContext.clear();
            }
            this.conn.close();
        }
        catch (Exception exception) {
            this.exceptionLogger.log(exception);
        }
        finally {
            try {
                this.conn.shutdown();
            }
            catch (IOException iOException) {
                this.exceptionLogger.log(iOException);
            }
        }
    }
}

