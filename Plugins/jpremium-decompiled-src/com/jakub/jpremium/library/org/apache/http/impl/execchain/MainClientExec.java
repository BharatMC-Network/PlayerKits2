/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.impl.execchain;

import com.jakub.jpremium.library.org.apache.commons.logging.Log;
import com.jakub.jpremium.library.org.apache.commons.logging.LogFactory;
import com.jakub.jpremium.library.org.apache.http.ConnectionReuseStrategy;
import com.jakub.jpremium.library.org.apache.http.HttpClientConnection;
import com.jakub.jpremium.library.org.apache.http.HttpEntity;
import com.jakub.jpremium.library.org.apache.http.HttpEntityEnclosingRequest;
import com.jakub.jpremium.library.org.apache.http.HttpException;
import com.jakub.jpremium.library.org.apache.http.HttpHost;
import com.jakub.jpremium.library.org.apache.http.HttpRequest;
import com.jakub.jpremium.library.org.apache.http.HttpResponse;
import com.jakub.jpremium.library.org.apache.http.annotation.Contract;
import com.jakub.jpremium.library.org.apache.http.annotation.ThreadingBehavior;
import com.jakub.jpremium.library.org.apache.http.auth.AuthProtocolState;
import com.jakub.jpremium.library.org.apache.http.auth.AuthState;
import com.jakub.jpremium.library.org.apache.http.client.AuthenticationStrategy;
import com.jakub.jpremium.library.org.apache.http.client.NonRepeatableRequestException;
import com.jakub.jpremium.library.org.apache.http.client.UserTokenHandler;
import com.jakub.jpremium.library.org.apache.http.client.config.RequestConfig;
import com.jakub.jpremium.library.org.apache.http.client.methods.CloseableHttpResponse;
import com.jakub.jpremium.library.org.apache.http.client.methods.HttpExecutionAware;
import com.jakub.jpremium.library.org.apache.http.client.methods.HttpRequestWrapper;
import com.jakub.jpremium.library.org.apache.http.client.protocol.HttpClientContext;
import com.jakub.jpremium.library.org.apache.http.conn.ConnectionKeepAliveStrategy;
import com.jakub.jpremium.library.org.apache.http.conn.ConnectionRequest;
import com.jakub.jpremium.library.org.apache.http.conn.HttpClientConnectionManager;
import com.jakub.jpremium.library.org.apache.http.conn.routing.BasicRouteDirector;
import com.jakub.jpremium.library.org.apache.http.conn.routing.HttpRoute;
import com.jakub.jpremium.library.org.apache.http.conn.routing.HttpRouteDirector;
import com.jakub.jpremium.library.org.apache.http.conn.routing.RouteTracker;
import com.jakub.jpremium.library.org.apache.http.entity.BufferedHttpEntity;
import com.jakub.jpremium.library.org.apache.http.impl.auth.HttpAuthenticator;
import com.jakub.jpremium.library.org.apache.http.impl.conn.ConnectionShutdownException;
import com.jakub.jpremium.library.org.apache.http.impl.execchain.ClientExecChain;
import com.jakub.jpremium.library.org.apache.http.impl.execchain.ConnectionHolder;
import com.jakub.jpremium.library.org.apache.http.impl.execchain.HttpResponseProxy;
import com.jakub.jpremium.library.org.apache.http.impl.execchain.RequestAbortedException;
import com.jakub.jpremium.library.org.apache.http.impl.execchain.RequestEntityProxy;
import com.jakub.jpremium.library.org.apache.http.impl.execchain.TunnelRefusedException;
import com.jakub.jpremium.library.org.apache.http.message.BasicHttpRequest;
import com.jakub.jpremium.library.org.apache.http.protocol.HttpProcessor;
import com.jakub.jpremium.library.org.apache.http.protocol.HttpRequestExecutor;
import com.jakub.jpremium.library.org.apache.http.protocol.ImmutableHttpProcessor;
import com.jakub.jpremium.library.org.apache.http.protocol.RequestTargetHost;
import com.jakub.jpremium.library.org.apache.http.util.Args;
import com.jakub.jpremium.library.org.apache.http.util.EntityUtils;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

@Contract(threading=ThreadingBehavior.IMMUTABLE_CONDITIONAL)
public class MainClientExec
implements ClientExecChain {
    private final Log log = LogFactory.getLog(this.getClass());
    private final HttpRequestExecutor requestExecutor;
    private final HttpClientConnectionManager connManager;
    private final ConnectionReuseStrategy reuseStrategy;
    private final ConnectionKeepAliveStrategy keepAliveStrategy;
    private final HttpProcessor proxyHttpProcessor;
    private final AuthenticationStrategy targetAuthStrategy;
    private final AuthenticationStrategy proxyAuthStrategy;
    private final HttpAuthenticator authenticator;
    private final UserTokenHandler userTokenHandler;
    private final HttpRouteDirector routeDirector;

    public MainClientExec(HttpRequestExecutor httpRequestExecutor, HttpClientConnectionManager httpClientConnectionManager, ConnectionReuseStrategy connectionReuseStrategy, ConnectionKeepAliveStrategy connectionKeepAliveStrategy, HttpProcessor httpProcessor, AuthenticationStrategy authenticationStrategy, AuthenticationStrategy authenticationStrategy2, UserTokenHandler userTokenHandler) {
        Args.notNull(httpRequestExecutor, "HTTP request executor");
        Args.notNull(httpClientConnectionManager, "Client connection manager");
        Args.notNull(connectionReuseStrategy, "Connection reuse strategy");
        Args.notNull(connectionKeepAliveStrategy, "Connection keep alive strategy");
        Args.notNull(httpProcessor, "Proxy HTTP processor");
        Args.notNull(authenticationStrategy, "Target authentication strategy");
        Args.notNull(authenticationStrategy2, "Proxy authentication strategy");
        Args.notNull(userTokenHandler, "User token handler");
        this.authenticator = new HttpAuthenticator();
        this.routeDirector = new BasicRouteDirector();
        this.requestExecutor = httpRequestExecutor;
        this.connManager = httpClientConnectionManager;
        this.reuseStrategy = connectionReuseStrategy;
        this.keepAliveStrategy = connectionKeepAliveStrategy;
        this.proxyHttpProcessor = httpProcessor;
        this.targetAuthStrategy = authenticationStrategy;
        this.proxyAuthStrategy = authenticationStrategy2;
        this.userTokenHandler = userTokenHandler;
    }

    public MainClientExec(HttpRequestExecutor httpRequestExecutor, HttpClientConnectionManager httpClientConnectionManager, ConnectionReuseStrategy connectionReuseStrategy, ConnectionKeepAliveStrategy connectionKeepAliveStrategy, AuthenticationStrategy authenticationStrategy, AuthenticationStrategy authenticationStrategy2, UserTokenHandler userTokenHandler) {
        this(httpRequestExecutor, httpClientConnectionManager, connectionReuseStrategy, connectionKeepAliveStrategy, new ImmutableHttpProcessor(new RequestTargetHost()), authenticationStrategy, authenticationStrategy2, userTokenHandler);
    }

    @Override
    public CloseableHttpResponse execute(HttpRoute httpRoute, HttpRequestWrapper httpRequestWrapper, HttpClientContext httpClientContext, HttpExecutionAware httpExecutionAware) {
        HttpClientConnection httpClientConnection;
        AuthState authState;
        Args.notNull(httpRoute, "HTTP route");
        Args.notNull(httpRequestWrapper, "HTTP request");
        Args.notNull(httpClientContext, "HTTP context");
        AuthState authState2 = httpClientContext.getTargetAuthState();
        if (authState2 == null) {
            authState2 = new AuthState();
            httpClientContext.setAttribute("http.auth.target-scope", authState2);
        }
        if ((authState = httpClientContext.getProxyAuthState()) == null) {
            authState = new AuthState();
            httpClientContext.setAttribute("http.auth.proxy-scope", authState);
        }
        if (httpRequestWrapper instanceof HttpEntityEnclosingRequest) {
            RequestEntityProxy.enhance((HttpEntityEnclosingRequest)((Object)httpRequestWrapper));
        }
        Object object = httpClientContext.getUserToken();
        ConnectionRequest connectionRequest = this.connManager.requestConnection(httpRoute, object);
        if (httpExecutionAware != null) {
            if (httpExecutionAware.isAborted()) {
                connectionRequest.cancel();
                throw new RequestAbortedException("Request aborted");
            }
            httpExecutionAware.setCancellable(connectionRequest);
        }
        RequestConfig requestConfig = httpClientContext.getRequestConfig();
        try {
            int n2 = requestConfig.getConnectionRequestTimeout();
            httpClientConnection = connectionRequest.get(n2 > 0 ? (long)n2 : 0L, TimeUnit.MILLISECONDS);
        }
        catch (InterruptedException interruptedException) {
            Thread.currentThread().interrupt();
            throw new RequestAbortedException("Request aborted", interruptedException);
        }
        catch (ExecutionException executionException) {
            Throwable throwable = executionException.getCause();
            if (throwable == null) {
                throwable = executionException;
            }
            throw new RequestAbortedException("Request execution failed", throwable);
        }
        httpClientContext.setAttribute("http.connection", httpClientConnection);
        if (requestConfig.isStaleConnectionCheckEnabled() && httpClientConnection.isOpen()) {
            this.log.debug("Stale connection check");
            if (httpClientConnection.isStale()) {
                this.log.debug("Stale connection detected");
                httpClientConnection.close();
            }
        }
        ConnectionHolder connectionHolder = new ConnectionHolder(this.log, this.connManager, httpClientConnection);
        try {
            HttpEntity httpEntity;
            HttpResponse httpResponse;
            if (httpExecutionAware != null) {
                httpExecutionAware.setCancellable(connectionHolder);
            }
            int n3 = 1;
            while (true) {
                int n4;
                if (n3 > 1 && !RequestEntityProxy.isRepeatable(httpRequestWrapper)) {
                    throw new NonRepeatableRequestException("Cannot retry request with a non-repeatable request entity.");
                }
                if (httpExecutionAware != null && httpExecutionAware.isAborted()) {
                    throw new RequestAbortedException("Request aborted");
                }
                if (!httpClientConnection.isOpen()) {
                    this.log.debug("Opening connection " + httpRoute);
                    try {
                        this.establishRoute(authState, httpClientConnection, httpRoute, httpRequestWrapper, httpClientContext);
                    }
                    catch (TunnelRefusedException tunnelRefusedException) {
                        if (this.log.isDebugEnabled()) {
                            this.log.debug(tunnelRefusedException.getMessage());
                        }
                        httpResponse = tunnelRefusedException.getResponse();
                        break;
                    }
                }
                if ((n4 = requestConfig.getSocketTimeout()) >= 0) {
                    httpClientConnection.setSocketTimeout(n4);
                }
                if (httpExecutionAware != null && httpExecutionAware.isAborted()) {
                    throw new RequestAbortedException("Request aborted");
                }
                if (this.log.isDebugEnabled()) {
                    this.log.debug("Executing request " + httpRequestWrapper.getRequestLine());
                }
                if (!httpRequestWrapper.containsHeader("Authorization")) {
                    if (this.log.isDebugEnabled()) {
                        this.log.debug("Target auth state: " + (Object)((Object)authState2.getState()));
                    }
                    this.authenticator.generateAuthResponse(httpRequestWrapper, authState2, httpClientContext);
                }
                if (!httpRequestWrapper.containsHeader("Proxy-Authorization") && !httpRoute.isTunnelled()) {
                    if (this.log.isDebugEnabled()) {
                        this.log.debug("Proxy auth state: " + (Object)((Object)authState.getState()));
                    }
                    this.authenticator.generateAuthResponse(httpRequestWrapper, authState, httpClientContext);
                }
                httpClientContext.setAttribute("http.request", httpRequestWrapper);
                httpResponse = this.requestExecutor.execute(httpRequestWrapper, httpClientConnection, httpClientContext);
                if (this.reuseStrategy.keepAlive(httpResponse, httpClientContext)) {
                    long l2 = this.keepAliveStrategy.getKeepAliveDuration(httpResponse, httpClientContext);
                    if (this.log.isDebugEnabled()) {
                        String string = l2 > 0L ? "for " + l2 + " " + (Object)((Object)TimeUnit.MILLISECONDS) : "indefinitely";
                        this.log.debug("Connection can be kept alive " + string);
                    }
                    connectionHolder.setValidFor(l2, TimeUnit.MILLISECONDS);
                    connectionHolder.markReusable();
                } else {
                    connectionHolder.markNonReusable();
                }
                if (!this.needAuthentication(authState2, authState, httpRoute, httpResponse, httpClientContext)) break;
                HttpEntity httpEntity2 = httpResponse.getEntity();
                if (connectionHolder.isReusable()) {
                    EntityUtils.consume(httpEntity2);
                } else {
                    httpClientConnection.close();
                    if (authState.getState() == AuthProtocolState.SUCCESS && authState.isConnectionBased()) {
                        this.log.debug("Resetting proxy auth state");
                        authState.reset();
                    }
                    if (authState2.getState() == AuthProtocolState.SUCCESS && authState2.isConnectionBased()) {
                        this.log.debug("Resetting target auth state");
                        authState2.reset();
                    }
                }
                HttpRequest httpRequest = httpRequestWrapper.getOriginal();
                if (!httpRequest.containsHeader("Authorization")) {
                    httpRequestWrapper.removeHeaders("Authorization");
                }
                if (!httpRequest.containsHeader("Proxy-Authorization")) {
                    httpRequestWrapper.removeHeaders("Proxy-Authorization");
                }
                ++n3;
            }
            if (object == null) {
                object = this.userTokenHandler.getUserToken(httpClientContext);
                httpClientContext.setAttribute("http.user-token", object);
            }
            if (object != null) {
                connectionHolder.setState(object);
            }
            if ((httpEntity = httpResponse.getEntity()) == null || !httpEntity.isStreaming()) {
                connectionHolder.releaseConnection();
                return new HttpResponseProxy(httpResponse, null);
            }
            return new HttpResponseProxy(httpResponse, connectionHolder);
        }
        catch (ConnectionShutdownException connectionShutdownException) {
            InterruptedIOException interruptedIOException = new InterruptedIOException("Connection has been shut down");
            interruptedIOException.initCause(connectionShutdownException);
            throw interruptedIOException;
        }
        catch (HttpException httpException) {
            connectionHolder.abortConnection();
            throw httpException;
        }
        catch (IOException iOException) {
            connectionHolder.abortConnection();
            if (authState.isConnectionBased()) {
                authState.reset();
            }
            if (authState2.isConnectionBased()) {
                authState2.reset();
            }
            throw iOException;
        }
        catch (RuntimeException runtimeException) {
            connectionHolder.abortConnection();
            if (authState.isConnectionBased()) {
                authState.reset();
            }
            if (authState2.isConnectionBased()) {
                authState2.reset();
            }
            throw runtimeException;
        }
        catch (Error error) {
            this.connManager.shutdown();
            throw error;
        }
    }

    void establishRoute(AuthState authState, HttpClientConnection httpClientConnection, HttpRoute httpRoute, HttpRequest httpRequest, HttpClientContext httpClientContext) {
        int n2;
        RequestConfig requestConfig = httpClientContext.getRequestConfig();
        int n3 = requestConfig.getConnectTimeout();
        RouteTracker routeTracker = new RouteTracker(httpRoute);
        do {
            HttpRoute httpRoute2 = routeTracker.toRoute();
            n2 = this.routeDirector.nextStep(httpRoute, httpRoute2);
            switch (n2) {
                case 1: {
                    this.connManager.connect(httpClientConnection, httpRoute, n3 > 0 ? n3 : 0, httpClientContext);
                    routeTracker.connectTarget(httpRoute.isSecure());
                    break;
                }
                case 2: {
                    this.connManager.connect(httpClientConnection, httpRoute, n3 > 0 ? n3 : 0, httpClientContext);
                    HttpHost httpHost = httpRoute.getProxyHost();
                    routeTracker.connectProxy(httpHost, httpRoute.isSecure() && !httpRoute.isTunnelled());
                    break;
                }
                case 3: {
                    int n4 = this.createTunnelToTarget(authState, httpClientConnection, httpRoute, httpRequest, httpClientContext) ? 1 : 0;
                    this.log.debug("Tunnel to target created.");
                    routeTracker.tunnelTarget(n4 != 0);
                    break;
                }
                case 4: {
                    int n4 = httpRoute2.getHopCount() - 1;
                    boolean bl2 = this.createTunnelToProxy(httpRoute, n4, httpClientContext);
                    this.log.debug("Tunnel to proxy created.");
                    routeTracker.tunnelProxy(httpRoute.getHopTarget(n4), bl2);
                    break;
                }
                case 5: {
                    this.connManager.upgrade(httpClientConnection, httpRoute, httpClientContext);
                    routeTracker.layerProtocol(httpRoute.isSecure());
                    break;
                }
                case -1: {
                    throw new HttpException("Unable to establish route: planned = " + httpRoute + "; current = " + httpRoute2);
                }
                case 0: {
                    this.connManager.routeComplete(httpClientConnection, httpRoute, httpClientContext);
                    break;
                }
                default: {
                    throw new IllegalStateException("Unknown step indicator " + n2 + " from RouteDirector.");
                }
            }
        } while (n2 > 0);
    }

    private boolean createTunnelToTarget(AuthState authState, HttpClientConnection httpClientConnection, HttpRoute httpRoute, HttpRequest httpRequest, HttpClientContext httpClientContext) {
        HttpEntity httpEntity;
        int n2;
        RequestConfig requestConfig = httpClientContext.getRequestConfig();
        int n3 = requestConfig.getConnectTimeout();
        HttpHost httpHost = httpRoute.getTargetHost();
        HttpHost httpHost2 = httpRoute.getProxyHost();
        HttpResponse httpResponse = null;
        String string = httpHost.toHostString();
        BasicHttpRequest basicHttpRequest = new BasicHttpRequest("CONNECT", string, httpRequest.getProtocolVersion());
        this.requestExecutor.preProcess(basicHttpRequest, this.proxyHttpProcessor, httpClientContext);
        while (httpResponse == null) {
            if (!httpClientConnection.isOpen()) {
                this.connManager.connect(httpClientConnection, httpRoute, n3 > 0 ? n3 : 0, httpClientContext);
            }
            basicHttpRequest.removeHeaders("Proxy-Authorization");
            this.authenticator.generateAuthResponse(basicHttpRequest, authState, httpClientContext);
            httpResponse = this.requestExecutor.execute(basicHttpRequest, httpClientConnection, httpClientContext);
            this.requestExecutor.postProcess(httpResponse, this.proxyHttpProcessor, httpClientContext);
            n2 = httpResponse.getStatusLine().getStatusCode();
            if (n2 < 200) {
                throw new HttpException("Unexpected response to CONNECT request: " + httpResponse.getStatusLine());
            }
            if (!requestConfig.isAuthenticationEnabled() || !this.authenticator.isAuthenticationRequested(httpHost2, httpResponse, this.proxyAuthStrategy, authState, httpClientContext) || !this.authenticator.handleAuthChallenge(httpHost2, httpResponse, this.proxyAuthStrategy, authState, httpClientContext)) continue;
            if (this.reuseStrategy.keepAlive(httpResponse, httpClientContext)) {
                this.log.debug("Connection kept alive");
                httpEntity = httpResponse.getEntity();
                EntityUtils.consume(httpEntity);
            } else {
                httpClientConnection.close();
            }
            httpResponse = null;
        }
        n2 = httpResponse.getStatusLine().getStatusCode();
        if (n2 > 299) {
            httpEntity = httpResponse.getEntity();
            if (httpEntity != null) {
                httpResponse.setEntity(new BufferedHttpEntity(httpEntity));
            }
            httpClientConnection.close();
            throw new TunnelRefusedException("CONNECT refused by proxy: " + httpResponse.getStatusLine(), httpResponse);
        }
        return false;
    }

    private boolean createTunnelToProxy(HttpRoute httpRoute, int n2, HttpClientContext httpClientContext) {
        throw new HttpException("Proxy chains are not supported.");
    }

    private boolean needAuthentication(AuthState authState, AuthState authState2, HttpRoute httpRoute, HttpResponse httpResponse, HttpClientContext httpClientContext) {
        RequestConfig requestConfig = httpClientContext.getRequestConfig();
        if (requestConfig.isAuthenticationEnabled()) {
            HttpHost httpHost = httpClientContext.getTargetHost();
            if (httpHost == null) {
                httpHost = httpRoute.getTargetHost();
            }
            if (httpHost.getPort() < 0) {
                httpHost = new HttpHost(httpHost.getHostName(), httpRoute.getTargetHost().getPort(), httpHost.getSchemeName());
            }
            boolean bl2 = this.authenticator.isAuthenticationRequested(httpHost, httpResponse, this.targetAuthStrategy, authState, httpClientContext);
            HttpHost httpHost2 = httpRoute.getProxyHost();
            if (httpHost2 == null) {
                httpHost2 = httpRoute.getTargetHost();
            }
            boolean bl3 = this.authenticator.isAuthenticationRequested(httpHost2, httpResponse, this.proxyAuthStrategy, authState2, httpClientContext);
            if (bl2) {
                return this.authenticator.handleAuthChallenge(httpHost, httpResponse, this.targetAuthStrategy, authState, httpClientContext);
            }
            if (bl3) {
                return this.authenticator.handleAuthChallenge(httpHost2, httpResponse, this.proxyAuthStrategy, authState2, httpClientContext);
            }
        }
        return false;
    }
}

