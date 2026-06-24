/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.impl.client;

import com.jakub.jpremium.library.org.apache.http.HttpException;
import com.jakub.jpremium.library.org.apache.http.HttpHost;
import com.jakub.jpremium.library.org.apache.http.HttpRequest;
import com.jakub.jpremium.library.org.apache.http.annotation.Contract;
import com.jakub.jpremium.library.org.apache.http.annotation.ThreadingBehavior;
import com.jakub.jpremium.library.org.apache.http.client.ClientProtocolException;
import com.jakub.jpremium.library.org.apache.http.client.config.RequestConfig;
import com.jakub.jpremium.library.org.apache.http.client.methods.CloseableHttpResponse;
import com.jakub.jpremium.library.org.apache.http.client.methods.Configurable;
import com.jakub.jpremium.library.org.apache.http.client.methods.HttpExecutionAware;
import com.jakub.jpremium.library.org.apache.http.client.methods.HttpRequestWrapper;
import com.jakub.jpremium.library.org.apache.http.client.protocol.HttpClientContext;
import com.jakub.jpremium.library.org.apache.http.conn.ClientConnectionManager;
import com.jakub.jpremium.library.org.apache.http.conn.ClientConnectionRequest;
import com.jakub.jpremium.library.org.apache.http.conn.HttpClientConnectionManager;
import com.jakub.jpremium.library.org.apache.http.conn.ManagedClientConnection;
import com.jakub.jpremium.library.org.apache.http.conn.routing.HttpRoute;
import com.jakub.jpremium.library.org.apache.http.conn.scheme.SchemeRegistry;
import com.jakub.jpremium.library.org.apache.http.impl.DefaultConnectionReuseStrategy;
import com.jakub.jpremium.library.org.apache.http.impl.client.CloseableHttpClient;
import com.jakub.jpremium.library.org.apache.http.impl.client.DefaultConnectionKeepAliveStrategy;
import com.jakub.jpremium.library.org.apache.http.impl.execchain.MinimalClientExec;
import com.jakub.jpremium.library.org.apache.http.params.BasicHttpParams;
import com.jakub.jpremium.library.org.apache.http.params.HttpParams;
import com.jakub.jpremium.library.org.apache.http.protocol.BasicHttpContext;
import com.jakub.jpremium.library.org.apache.http.protocol.HttpContext;
import com.jakub.jpremium.library.org.apache.http.protocol.HttpRequestExecutor;
import com.jakub.jpremium.library.org.apache.http.util.Args;
import java.util.concurrent.TimeUnit;

@Contract(threading=ThreadingBehavior.SAFE_CONDITIONAL)
class MinimalHttpClient
extends CloseableHttpClient {
    private final HttpClientConnectionManager connManager;
    private final MinimalClientExec requestExecutor;
    private final HttpParams params;

    public MinimalHttpClient(HttpClientConnectionManager httpClientConnectionManager) {
        this.connManager = Args.notNull(httpClientConnectionManager, "HTTP connection manager");
        this.requestExecutor = new MinimalClientExec(new HttpRequestExecutor(), httpClientConnectionManager, DefaultConnectionReuseStrategy.INSTANCE, DefaultConnectionKeepAliveStrategy.INSTANCE);
        this.params = new BasicHttpParams();
    }

    @Override
    protected CloseableHttpResponse doExecute(HttpHost httpHost, HttpRequest httpRequest, HttpContext httpContext) {
        Args.notNull(httpHost, "Target host");
        Args.notNull(httpRequest, "HTTP request");
        HttpExecutionAware httpExecutionAware = null;
        if (httpRequest instanceof HttpExecutionAware) {
            httpExecutionAware = (HttpExecutionAware)((Object)httpRequest);
        }
        try {
            HttpRequestWrapper httpRequestWrapper = HttpRequestWrapper.wrap(httpRequest);
            HttpClientContext httpClientContext = HttpClientContext.adapt(httpContext != null ? httpContext : new BasicHttpContext());
            HttpRoute httpRoute = new HttpRoute(httpHost);
            RequestConfig requestConfig = null;
            if (httpRequest instanceof Configurable) {
                requestConfig = ((Configurable)((Object)httpRequest)).getConfig();
            }
            if (requestConfig != null) {
                httpClientContext.setRequestConfig(requestConfig);
            }
            return this.requestExecutor.execute(httpRoute, httpRequestWrapper, httpClientContext, httpExecutionAware);
        }
        catch (HttpException httpException) {
            throw new ClientProtocolException(httpException);
        }
    }

    @Override
    public HttpParams getParams() {
        return this.params;
    }

    @Override
    public void close() {
        this.connManager.shutdown();
    }

    @Override
    public ClientConnectionManager getConnectionManager() {
        return new ClientConnectionManager(){

            @Override
            public void shutdown() {
                MinimalHttpClient.this.connManager.shutdown();
            }

            @Override
            public ClientConnectionRequest requestConnection(HttpRoute httpRoute, Object object) {
                throw new UnsupportedOperationException();
            }

            @Override
            public void releaseConnection(ManagedClientConnection managedClientConnection, long l2, TimeUnit timeUnit) {
                throw new UnsupportedOperationException();
            }

            @Override
            public SchemeRegistry getSchemeRegistry() {
                throw new UnsupportedOperationException();
            }

            @Override
            public void closeIdleConnections(long l2, TimeUnit timeUnit) {
                MinimalHttpClient.this.connManager.closeIdleConnections(l2, timeUnit);
            }

            @Override
            public void closeExpiredConnections() {
                MinimalHttpClient.this.connManager.closeExpiredConnections();
            }
        };
    }
}

