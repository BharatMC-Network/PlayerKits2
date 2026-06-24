/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.impl.client;

import com.jakub.jpremium.library.org.apache.commons.logging.Log;
import com.jakub.jpremium.library.org.apache.commons.logging.LogFactory;
import com.jakub.jpremium.library.org.apache.http.ConnectionReuseStrategy;
import com.jakub.jpremium.library.org.apache.http.HttpEntity;
import com.jakub.jpremium.library.org.apache.http.HttpEntityEnclosingRequest;
import com.jakub.jpremium.library.org.apache.http.HttpException;
import com.jakub.jpremium.library.org.apache.http.HttpHost;
import com.jakub.jpremium.library.org.apache.http.HttpRequest;
import com.jakub.jpremium.library.org.apache.http.HttpResponse;
import com.jakub.jpremium.library.org.apache.http.NoHttpResponseException;
import com.jakub.jpremium.library.org.apache.http.ProtocolException;
import com.jakub.jpremium.library.org.apache.http.ProtocolVersion;
import com.jakub.jpremium.library.org.apache.http.auth.AuthProtocolState;
import com.jakub.jpremium.library.org.apache.http.auth.AuthState;
import com.jakub.jpremium.library.org.apache.http.auth.UsernamePasswordCredentials;
import com.jakub.jpremium.library.org.apache.http.client.AuthenticationHandler;
import com.jakub.jpremium.library.org.apache.http.client.AuthenticationStrategy;
import com.jakub.jpremium.library.org.apache.http.client.HttpRequestRetryHandler;
import com.jakub.jpremium.library.org.apache.http.client.NonRepeatableRequestException;
import com.jakub.jpremium.library.org.apache.http.client.RedirectException;
import com.jakub.jpremium.library.org.apache.http.client.RedirectHandler;
import com.jakub.jpremium.library.org.apache.http.client.RedirectStrategy;
import com.jakub.jpremium.library.org.apache.http.client.RequestDirector;
import com.jakub.jpremium.library.org.apache.http.client.UserTokenHandler;
import com.jakub.jpremium.library.org.apache.http.client.methods.AbortableHttpRequest;
import com.jakub.jpremium.library.org.apache.http.client.params.HttpClientParams;
import com.jakub.jpremium.library.org.apache.http.client.utils.URIUtils;
import com.jakub.jpremium.library.org.apache.http.conn.BasicManagedEntity;
import com.jakub.jpremium.library.org.apache.http.conn.ClientConnectionManager;
import com.jakub.jpremium.library.org.apache.http.conn.ClientConnectionRequest;
import com.jakub.jpremium.library.org.apache.http.conn.ConnectionKeepAliveStrategy;
import com.jakub.jpremium.library.org.apache.http.conn.ManagedClientConnection;
import com.jakub.jpremium.library.org.apache.http.conn.routing.BasicRouteDirector;
import com.jakub.jpremium.library.org.apache.http.conn.routing.HttpRoute;
import com.jakub.jpremium.library.org.apache.http.conn.routing.HttpRoutePlanner;
import com.jakub.jpremium.library.org.apache.http.conn.scheme.Scheme;
import com.jakub.jpremium.library.org.apache.http.entity.BufferedHttpEntity;
import com.jakub.jpremium.library.org.apache.http.impl.auth.BasicScheme;
import com.jakub.jpremium.library.org.apache.http.impl.client.AuthenticationStrategyAdaptor;
import com.jakub.jpremium.library.org.apache.http.impl.client.DefaultRedirectStrategyAdaptor;
import com.jakub.jpremium.library.org.apache.http.impl.client.EntityEnclosingRequestWrapper;
import com.jakub.jpremium.library.org.apache.http.impl.client.HttpAuthenticator;
import com.jakub.jpremium.library.org.apache.http.impl.client.RequestWrapper;
import com.jakub.jpremium.library.org.apache.http.impl.client.RoutedRequest;
import com.jakub.jpremium.library.org.apache.http.impl.client.TunnelRefusedException;
import com.jakub.jpremium.library.org.apache.http.impl.conn.ConnectionShutdownException;
import com.jakub.jpremium.library.org.apache.http.message.AbstractHttpMessage;
import com.jakub.jpremium.library.org.apache.http.message.BasicHttpRequest;
import com.jakub.jpremium.library.org.apache.http.params.HttpConnectionParams;
import com.jakub.jpremium.library.org.apache.http.params.HttpParams;
import com.jakub.jpremium.library.org.apache.http.params.HttpProtocolParams;
import com.jakub.jpremium.library.org.apache.http.protocol.HttpContext;
import com.jakub.jpremium.library.org.apache.http.protocol.HttpProcessor;
import com.jakub.jpremium.library.org.apache.http.protocol.HttpRequestExecutor;
import com.jakub.jpremium.library.org.apache.http.util.Args;
import com.jakub.jpremium.library.org.apache.http.util.EntityUtils;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.io.Serializable;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.concurrent.TimeUnit;

@Deprecated
public class DefaultRequestDirector
implements RequestDirector {
    private final Log log;
    protected final ClientConnectionManager connManager;
    protected final HttpRoutePlanner routePlanner;
    protected final ConnectionReuseStrategy reuseStrategy;
    protected final ConnectionKeepAliveStrategy keepAliveStrategy;
    protected final HttpRequestExecutor requestExec;
    protected final HttpProcessor httpProcessor;
    protected final HttpRequestRetryHandler retryHandler;
    protected final RedirectHandler redirectHandler;
    protected final RedirectStrategy redirectStrategy;
    protected final AuthenticationHandler targetAuthHandler;
    protected final AuthenticationStrategy targetAuthStrategy;
    protected final AuthenticationHandler proxyAuthHandler;
    protected final AuthenticationStrategy proxyAuthStrategy;
    protected final UserTokenHandler userTokenHandler;
    protected final HttpParams params;
    protected ManagedClientConnection managedConn;
    protected final AuthState targetAuthState;
    protected final AuthState proxyAuthState;
    private final HttpAuthenticator authenticator;
    private int execCount;
    private int redirectCount;
    private final int maxRedirects;
    private HttpHost virtualHost;

    public DefaultRequestDirector(HttpRequestExecutor httpRequestExecutor, ClientConnectionManager clientConnectionManager, ConnectionReuseStrategy connectionReuseStrategy, ConnectionKeepAliveStrategy connectionKeepAliveStrategy, HttpRoutePlanner httpRoutePlanner, HttpProcessor httpProcessor, HttpRequestRetryHandler httpRequestRetryHandler, RedirectHandler redirectHandler, AuthenticationHandler authenticationHandler, AuthenticationHandler authenticationHandler2, UserTokenHandler userTokenHandler, HttpParams httpParams) {
        this(LogFactory.getLog(DefaultRequestDirector.class), httpRequestExecutor, clientConnectionManager, connectionReuseStrategy, connectionKeepAliveStrategy, httpRoutePlanner, httpProcessor, httpRequestRetryHandler, (RedirectStrategy)new DefaultRedirectStrategyAdaptor(redirectHandler), new AuthenticationStrategyAdaptor(authenticationHandler), new AuthenticationStrategyAdaptor(authenticationHandler2), userTokenHandler, httpParams);
    }

    public DefaultRequestDirector(Log log, HttpRequestExecutor httpRequestExecutor, ClientConnectionManager clientConnectionManager, ConnectionReuseStrategy connectionReuseStrategy, ConnectionKeepAliveStrategy connectionKeepAliveStrategy, HttpRoutePlanner httpRoutePlanner, HttpProcessor httpProcessor, HttpRequestRetryHandler httpRequestRetryHandler, RedirectStrategy redirectStrategy, AuthenticationHandler authenticationHandler, AuthenticationHandler authenticationHandler2, UserTokenHandler userTokenHandler, HttpParams httpParams) {
        this(LogFactory.getLog(DefaultRequestDirector.class), httpRequestExecutor, clientConnectionManager, connectionReuseStrategy, connectionKeepAliveStrategy, httpRoutePlanner, httpProcessor, httpRequestRetryHandler, redirectStrategy, new AuthenticationStrategyAdaptor(authenticationHandler), new AuthenticationStrategyAdaptor(authenticationHandler2), userTokenHandler, httpParams);
    }

    public DefaultRequestDirector(Log log, HttpRequestExecutor httpRequestExecutor, ClientConnectionManager clientConnectionManager, ConnectionReuseStrategy connectionReuseStrategy, ConnectionKeepAliveStrategy connectionKeepAliveStrategy, HttpRoutePlanner httpRoutePlanner, HttpProcessor httpProcessor, HttpRequestRetryHandler httpRequestRetryHandler, RedirectStrategy redirectStrategy, AuthenticationStrategy authenticationStrategy, AuthenticationStrategy authenticationStrategy2, UserTokenHandler userTokenHandler, HttpParams httpParams) {
        Args.notNull(log, "Log");
        Args.notNull(httpRequestExecutor, "Request executor");
        Args.notNull(clientConnectionManager, "Client connection manager");
        Args.notNull(connectionReuseStrategy, "Connection reuse strategy");
        Args.notNull(connectionKeepAliveStrategy, "Connection keep alive strategy");
        Args.notNull(httpRoutePlanner, "Route planner");
        Args.notNull(httpProcessor, "HTTP protocol processor");
        Args.notNull(httpRequestRetryHandler, "HTTP request retry handler");
        Args.notNull(redirectStrategy, "Redirect strategy");
        Args.notNull(authenticationStrategy, "Target authentication strategy");
        Args.notNull(authenticationStrategy2, "Proxy authentication strategy");
        Args.notNull(userTokenHandler, "User token handler");
        Args.notNull(httpParams, "HTTP parameters");
        this.log = log;
        this.authenticator = new HttpAuthenticator(log);
        this.requestExec = httpRequestExecutor;
        this.connManager = clientConnectionManager;
        this.reuseStrategy = connectionReuseStrategy;
        this.keepAliveStrategy = connectionKeepAliveStrategy;
        this.routePlanner = httpRoutePlanner;
        this.httpProcessor = httpProcessor;
        this.retryHandler = httpRequestRetryHandler;
        this.redirectStrategy = redirectStrategy;
        this.targetAuthStrategy = authenticationStrategy;
        this.proxyAuthStrategy = authenticationStrategy2;
        this.userTokenHandler = userTokenHandler;
        this.params = httpParams;
        this.redirectHandler = redirectStrategy instanceof DefaultRedirectStrategyAdaptor ? ((DefaultRedirectStrategyAdaptor)redirectStrategy).getHandler() : null;
        this.targetAuthHandler = authenticationStrategy instanceof AuthenticationStrategyAdaptor ? ((AuthenticationStrategyAdaptor)authenticationStrategy).getHandler() : null;
        this.proxyAuthHandler = authenticationStrategy2 instanceof AuthenticationStrategyAdaptor ? ((AuthenticationStrategyAdaptor)authenticationStrategy2).getHandler() : null;
        this.managedConn = null;
        this.execCount = 0;
        this.redirectCount = 0;
        this.targetAuthState = new AuthState();
        this.proxyAuthState = new AuthState();
        this.maxRedirects = this.params.getIntParameter("http.protocol.max-redirects", 100);
    }

    private RequestWrapper wrapRequest(HttpRequest httpRequest) {
        if (httpRequest instanceof HttpEntityEnclosingRequest) {
            return new EntityEnclosingRequestWrapper((HttpEntityEnclosingRequest)httpRequest);
        }
        return new RequestWrapper(httpRequest);
    }

    protected void rewriteRequestURI(RequestWrapper requestWrapper, HttpRoute httpRoute) {
        try {
            URI uRI = requestWrapper.getURI();
            if (httpRoute.getProxyHost() != null && !httpRoute.isTunnelled()) {
                if (!uRI.isAbsolute()) {
                    HttpHost httpHost = httpRoute.getTargetHost();
                    uRI = URIUtils.rewriteURI(uRI, httpHost, URIUtils.DROP_FRAGMENT_AND_NORMALIZE);
                } else {
                    uRI = URIUtils.rewriteURI(uRI);
                }
            } else {
                uRI = uRI.isAbsolute() ? URIUtils.rewriteURI(uRI, null, URIUtils.DROP_FRAGMENT_AND_NORMALIZE) : URIUtils.rewriteURI(uRI);
            }
            requestWrapper.setURI(uRI);
        }
        catch (URISyntaxException uRISyntaxException) {
            throw new ProtocolException("Invalid URI: " + requestWrapper.getRequestLine().getUri(), uRISyntaxException);
        }
    }

    @Override
    public HttpResponse execute(HttpHost httpHost, HttpRequest httpRequest, HttpContext httpContext) {
        Object object;
        boolean bl2;
        httpContext.setAttribute("http.auth.target-scope", this.targetAuthState);
        httpContext.setAttribute("http.auth.proxy-scope", this.proxyAuthState);
        HttpHost httpHost2 = httpHost;
        HttpRequest httpRequest2 = httpRequest;
        RequestWrapper requestWrapper = this.wrapRequest(httpRequest2);
        requestWrapper.setParams(this.params);
        HttpRoute httpRoute = this.determineRoute(httpHost2, requestWrapper, httpContext);
        this.virtualHost = (HttpHost)requestWrapper.getParams().getParameter("http.virtual-host");
        if (this.virtualHost != null && this.virtualHost.getPort() == -1 && !(bl2 = ((HttpHost)(object = httpHost2 != null ? httpHost2 : httpRoute.getTargetHost())).getPort())) {
            this.virtualHost = new HttpHost(this.virtualHost.getHostName(), bl2 ? 1 : 0, this.virtualHost.getSchemeName());
        }
        object = new RoutedRequest(requestWrapper, httpRoute);
        bl2 = false;
        boolean bl3 = false;
        try {
            Object object2;
            HttpResponse httpResponse = null;
            while (!bl3) {
                RoutedRequest routedRequest;
                Object object3;
                object2 = ((RoutedRequest)object).getRequest();
                HttpRoute httpRoute2 = ((RoutedRequest)object).getRoute();
                httpResponse = null;
                Object object4 = httpContext.getAttribute("http.user-token");
                if (this.managedConn == null) {
                    object3 = this.connManager.requestConnection(httpRoute2, object4);
                    if (httpRequest2 instanceof AbortableHttpRequest) {
                        ((AbortableHttpRequest)((Object)httpRequest2)).setConnectionRequest((ClientConnectionRequest)object3);
                    }
                    long l2 = HttpClientParams.getConnectionManagerTimeout(this.params);
                    try {
                        this.managedConn = object3.getConnection(l2, TimeUnit.MILLISECONDS);
                    }
                    catch (InterruptedException interruptedException) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                    if (HttpConnectionParams.isStaleCheckingEnabled(this.params) && this.managedConn.isOpen()) {
                        this.log.debug("Stale connection check");
                        if (this.managedConn.isStale()) {
                            this.log.debug("Stale connection detected");
                            this.managedConn.close();
                        }
                    }
                }
                if (httpRequest2 instanceof AbortableHttpRequest) {
                    ((AbortableHttpRequest)((Object)httpRequest2)).setReleaseTrigger(this.managedConn);
                }
                try {
                    this.tryConnect((RoutedRequest)object, httpContext);
                }
                catch (TunnelRefusedException tunnelRefusedException) {
                    if (this.log.isDebugEnabled()) {
                        this.log.debug(tunnelRefusedException.getMessage());
                    }
                    httpResponse = tunnelRefusedException.getResponse();
                    break;
                }
                object3 = ((RequestWrapper)object2).getURI().getUserInfo();
                if (object3 != null) {
                    this.targetAuthState.update(new BasicScheme(), new UsernamePasswordCredentials((String)object3));
                }
                if (this.virtualHost != null) {
                    httpHost2 = this.virtualHost;
                } else {
                    URI uRI = ((RequestWrapper)object2).getURI();
                    if (uRI.isAbsolute()) {
                        httpHost2 = URIUtils.extractHost(uRI);
                    }
                }
                if (httpHost2 == null) {
                    httpHost2 = httpRoute2.getTargetHost();
                }
                ((RequestWrapper)object2).resetHeaders();
                this.rewriteRequestURI((RequestWrapper)object2, httpRoute2);
                httpContext.setAttribute("http.target_host", httpHost2);
                httpContext.setAttribute("http.route", httpRoute2);
                httpContext.setAttribute("http.connection", this.managedConn);
                this.requestExec.preProcess((HttpRequest)object2, this.httpProcessor, httpContext);
                httpResponse = this.tryExecute((RoutedRequest)object, httpContext);
                if (httpResponse == null) continue;
                httpResponse.setParams(this.params);
                this.requestExec.postProcess(httpResponse, this.httpProcessor, httpContext);
                bl2 = this.reuseStrategy.keepAlive(httpResponse, httpContext);
                if (bl2) {
                    long l3 = this.keepAliveStrategy.getKeepAliveDuration(httpResponse, httpContext);
                    if (this.log.isDebugEnabled()) {
                        String string = l3 > 0L ? "for " + l3 + " " + (Object)((Object)TimeUnit.MILLISECONDS) : "indefinitely";
                        this.log.debug("Connection can be kept alive " + string);
                    }
                    this.managedConn.setIdleDuration(l3, TimeUnit.MILLISECONDS);
                }
                if ((routedRequest = this.handleResponse((RoutedRequest)object, httpResponse, httpContext)) == null) {
                    bl3 = true;
                } else {
                    if (bl2) {
                        HttpEntity httpEntity = httpResponse.getEntity();
                        EntityUtils.consume(httpEntity);
                        this.managedConn.markReusable();
                    } else {
                        this.managedConn.close();
                        if (this.proxyAuthState.getState().compareTo(AuthProtocolState.CHALLENGED) > 0 && this.proxyAuthState.getAuthScheme() != null && this.proxyAuthState.getAuthScheme().isConnectionBased()) {
                            this.log.debug("Resetting proxy auth state");
                            this.proxyAuthState.reset();
                        }
                        if (this.targetAuthState.getState().compareTo(AuthProtocolState.CHALLENGED) > 0 && this.targetAuthState.getAuthScheme() != null && this.targetAuthState.getAuthScheme().isConnectionBased()) {
                            this.log.debug("Resetting target auth state");
                            this.targetAuthState.reset();
                        }
                    }
                    if (!routedRequest.getRoute().equals(((RoutedRequest)object).getRoute())) {
                        this.releaseConnection();
                    }
                    object = routedRequest;
                }
                if (this.managedConn == null) continue;
                if (object4 == null) {
                    object4 = this.userTokenHandler.getUserToken(httpContext);
                    httpContext.setAttribute("http.user-token", object4);
                }
                if (object4 == null) continue;
                this.managedConn.setState(object4);
            }
            if (httpResponse == null || httpResponse.getEntity() == null || !httpResponse.getEntity().isStreaming()) {
                if (bl2) {
                    this.managedConn.markReusable();
                }
                this.releaseConnection();
            } else {
                object2 = httpResponse.getEntity();
                object2 = new BasicManagedEntity((HttpEntity)object2, this.managedConn, bl2);
                httpResponse.setEntity((HttpEntity)object2);
            }
            return httpResponse;
        }
        catch (ConnectionShutdownException connectionShutdownException) {
            InterruptedIOException interruptedIOException = new InterruptedIOException("Connection has been shut down");
            interruptedIOException.initCause(connectionShutdownException);
            throw interruptedIOException;
        }
        catch (HttpException httpException) {
            this.abortConnection();
            throw httpException;
        }
        catch (IOException iOException) {
            this.abortConnection();
            throw iOException;
        }
        catch (RuntimeException runtimeException) {
            this.abortConnection();
            throw runtimeException;
        }
    }

    private void tryConnect(RoutedRequest routedRequest, HttpContext httpContext) {
        HttpRoute httpRoute = routedRequest.getRoute();
        RequestWrapper requestWrapper = routedRequest.getRequest();
        int n2 = 0;
        while (true) {
            httpContext.setAttribute("http.request", requestWrapper);
            ++n2;
            try {
                if (!this.managedConn.isOpen()) {
                    this.managedConn.open(httpRoute, httpContext, this.params);
                } else {
                    this.managedConn.setSocketTimeout(HttpConnectionParams.getSoTimeout(this.params));
                }
                this.establishRoute(httpRoute, httpContext);
            }
            catch (IOException iOException) {
                try {
                    this.managedConn.close();
                }
                catch (IOException iOException2) {
                    // empty catch block
                }
                if (this.retryHandler.retryRequest(iOException, n2, httpContext)) {
                    if (!this.log.isInfoEnabled()) continue;
                    this.log.info("I/O exception (" + iOException.getClass().getName() + ") caught when connecting to " + httpRoute + ": " + iOException.getMessage());
                    if (this.log.isDebugEnabled()) {
                        this.log.debug(iOException.getMessage(), iOException);
                    }
                    this.log.info("Retrying connect to " + httpRoute);
                    continue;
                }
                throw iOException;
            }
            break;
        }
    }

    private HttpResponse tryExecute(RoutedRequest routedRequest, HttpContext httpContext) {
        RequestWrapper requestWrapper = routedRequest.getRequest();
        HttpRoute httpRoute = routedRequest.getRoute();
        HttpResponse httpResponse = null;
        IOException iOException = null;
        while (true) {
            ++this.execCount;
            requestWrapper.incrementExecCount();
            if (!requestWrapper.isRepeatable()) {
                this.log.debug("Cannot retry non-repeatable request");
                if (iOException != null) {
                    throw new NonRepeatableRequestException("Cannot retry request with a non-repeatable request entity.  The cause lists the reason the original request failed.", iOException);
                }
                throw new NonRepeatableRequestException("Cannot retry request with a non-repeatable request entity.");
            }
            try {
                if (!this.managedConn.isOpen()) {
                    if (!httpRoute.isTunnelled()) {
                        this.log.debug("Reopening the direct connection.");
                        this.managedConn.open(httpRoute, httpContext, this.params);
                    } else {
                        this.log.debug("Proxied connection. Need to start over.");
                        break;
                    }
                }
                if (this.log.isDebugEnabled()) {
                    this.log.debug("Attempt " + this.execCount + " to execute request");
                }
                httpResponse = this.requestExec.execute(requestWrapper, this.managedConn, httpContext);
            }
            catch (IOException iOException2) {
                this.log.debug("Closing the connection.");
                try {
                    this.managedConn.close();
                }
                catch (IOException iOException3) {
                    // empty catch block
                }
                if (this.retryHandler.retryRequest(iOException2, requestWrapper.getExecCount(), httpContext)) {
                    if (this.log.isInfoEnabled()) {
                        this.log.info("I/O exception (" + iOException2.getClass().getName() + ") caught when processing request to " + httpRoute + ": " + iOException2.getMessage());
                    }
                    if (this.log.isDebugEnabled()) {
                        this.log.debug(iOException2.getMessage(), iOException2);
                    }
                    if (this.log.isInfoEnabled()) {
                        this.log.info("Retrying request to " + httpRoute);
                    }
                    iOException = iOException2;
                    continue;
                }
                if (iOException2 instanceof NoHttpResponseException) {
                    NoHttpResponseException noHttpResponseException = new NoHttpResponseException(httpRoute.getTargetHost().toHostString() + " failed to respond");
                    noHttpResponseException.setStackTrace(iOException2.getStackTrace());
                    throw noHttpResponseException;
                }
                throw iOException2;
            }
            break;
        }
        return httpResponse;
    }

    protected void releaseConnection() {
        try {
            this.managedConn.releaseConnection();
        }
        catch (IOException iOException) {
            this.log.debug("IOException releasing connection", iOException);
        }
        this.managedConn = null;
    }

    protected HttpRoute determineRoute(HttpHost httpHost, HttpRequest httpRequest, HttpContext httpContext) {
        return this.routePlanner.determineRoute(httpHost != null ? httpHost : (HttpHost)httpRequest.getParams().getParameter("http.default-host"), httpRequest, httpContext);
    }

    protected void establishRoute(HttpRoute httpRoute, HttpContext httpContext) {
        int n2;
        BasicRouteDirector basicRouteDirector = new BasicRouteDirector();
        do {
            HttpRoute httpRoute2 = this.managedConn.getRoute();
            n2 = basicRouteDirector.nextStep(httpRoute, httpRoute2);
            switch (n2) {
                case 1: 
                case 2: {
                    this.managedConn.open(httpRoute, httpContext, this.params);
                    break;
                }
                case 3: {
                    int n3 = this.createTunnelToTarget(httpRoute, httpContext);
                    this.log.debug("Tunnel to target created.");
                    this.managedConn.tunnelTarget(n3 != 0, this.params);
                    break;
                }
                case 4: {
                    int n3 = httpRoute2.getHopCount() - 1;
                    boolean bl2 = this.createTunnelToProxy(httpRoute, n3, httpContext);
                    this.log.debug("Tunnel to proxy created.");
                    this.managedConn.tunnelProxy(httpRoute.getHopTarget(n3), bl2, this.params);
                    break;
                }
                case 5: {
                    this.managedConn.layerProtocol(httpContext, this.params);
                    break;
                }
                case -1: {
                    throw new HttpException("Unable to establish route: planned = " + httpRoute + "; current = " + httpRoute2);
                }
                case 0: {
                    break;
                }
                default: {
                    throw new IllegalStateException("Unknown step indicator " + n2 + " from RouteDirector.");
                }
            }
        } while (n2 > 0);
    }

    protected boolean createTunnelToTarget(HttpRoute httpRoute, HttpContext httpContext) {
        HttpHost httpHost = httpRoute.getProxyHost();
        HttpHost httpHost2 = httpRoute.getTargetHost();
        HttpResponse httpResponse = null;
        while (true) {
            if (!this.managedConn.isOpen()) {
                this.managedConn.open(httpRoute, httpContext, this.params);
            }
            HttpRequest httpRequest = this.createConnectRequest(httpRoute, httpContext);
            httpRequest.setParams(this.params);
            httpContext.setAttribute("http.target_host", httpHost2);
            httpContext.setAttribute("http.route", httpRoute);
            httpContext.setAttribute("http.proxy_host", httpHost);
            httpContext.setAttribute("http.connection", this.managedConn);
            httpContext.setAttribute("http.request", httpRequest);
            this.requestExec.preProcess(httpRequest, this.httpProcessor, httpContext);
            httpResponse = this.requestExec.execute(httpRequest, this.managedConn, httpContext);
            httpResponse.setParams(this.params);
            this.requestExec.postProcess(httpResponse, this.httpProcessor, httpContext);
            int n2 = httpResponse.getStatusLine().getStatusCode();
            if (n2 < 200) {
                throw new HttpException("Unexpected response to CONNECT request: " + httpResponse.getStatusLine());
            }
            if (!HttpClientParams.isAuthenticating(this.params)) continue;
            if (!this.authenticator.isAuthenticationRequested(httpHost, httpResponse, this.proxyAuthStrategy, this.proxyAuthState, httpContext) || !this.authenticator.authenticate(httpHost, httpResponse, this.proxyAuthStrategy, this.proxyAuthState, httpContext)) break;
            if (this.reuseStrategy.keepAlive(httpResponse, httpContext)) {
                this.log.debug("Connection kept alive");
                HttpEntity httpEntity = httpResponse.getEntity();
                EntityUtils.consume(httpEntity);
                continue;
            }
            this.managedConn.close();
        }
        int n3 = httpResponse.getStatusLine().getStatusCode();
        if (n3 > 299) {
            HttpEntity httpEntity = httpResponse.getEntity();
            if (httpEntity != null) {
                httpResponse.setEntity(new BufferedHttpEntity(httpEntity));
            }
            this.managedConn.close();
            throw new TunnelRefusedException("CONNECT refused by proxy: " + httpResponse.getStatusLine(), httpResponse);
        }
        this.managedConn.markReusable();
        return false;
    }

    protected boolean createTunnelToProxy(HttpRoute httpRoute, int n2, HttpContext httpContext) {
        throw new HttpException("Proxy chains are not supported.");
    }

    protected HttpRequest createConnectRequest(HttpRoute httpRoute, HttpContext httpContext) {
        Object object;
        HttpHost httpHost = httpRoute.getTargetHost();
        String string = httpHost.getHostName();
        int n2 = httpHost.getPort();
        if (n2 < 0) {
            object = this.connManager.getSchemeRegistry().getScheme(httpHost.getSchemeName());
            n2 = ((Scheme)object).getDefaultPort();
        }
        object = new StringBuilder(string.length() + 6);
        ((StringBuilder)object).append(string);
        ((StringBuilder)object).append(':');
        ((StringBuilder)object).append(Integer.toString(n2));
        String string2 = ((StringBuilder)object).toString();
        ProtocolVersion protocolVersion = HttpProtocolParams.getVersion(this.params);
        BasicHttpRequest basicHttpRequest = new BasicHttpRequest("CONNECT", string2, protocolVersion);
        return basicHttpRequest;
    }

    protected RoutedRequest handleResponse(RoutedRequest routedRequest, HttpResponse httpResponse, HttpContext httpContext) {
        Serializable serializable;
        Object object;
        HttpRoute httpRoute = routedRequest.getRoute();
        RequestWrapper requestWrapper = routedRequest.getRequest();
        HttpParams httpParams = requestWrapper.getParams();
        if (HttpClientParams.isAuthenticating(httpParams)) {
            object = (HttpHost)httpContext.getAttribute("http.target_host");
            if (object == null) {
                object = httpRoute.getTargetHost();
            }
            if (((HttpHost)object).getPort() < 0) {
                Scheme scheme = this.connManager.getSchemeRegistry().getScheme((HttpHost)object);
                object = new HttpHost(((HttpHost)object).getHostName(), scheme.getDefaultPort(), ((HttpHost)object).getSchemeName());
            }
            boolean bl2 = this.authenticator.isAuthenticationRequested((HttpHost)object, httpResponse, this.targetAuthStrategy, this.targetAuthState, httpContext);
            serializable = httpRoute.getProxyHost();
            if (serializable == null) {
                serializable = httpRoute.getTargetHost();
            }
            boolean bl3 = this.authenticator.isAuthenticationRequested((HttpHost)serializable, httpResponse, this.proxyAuthStrategy, this.proxyAuthState, httpContext);
            if (bl2 && this.authenticator.authenticate((HttpHost)object, httpResponse, this.targetAuthStrategy, this.targetAuthState, httpContext)) {
                return routedRequest;
            }
            if (bl3 && this.authenticator.authenticate((HttpHost)serializable, httpResponse, this.proxyAuthStrategy, this.proxyAuthState, httpContext)) {
                return routedRequest;
            }
        }
        if (HttpClientParams.isRedirecting(httpParams) && this.redirectStrategy.isRedirected(requestWrapper, httpResponse, httpContext)) {
            Object object2;
            if (this.redirectCount >= this.maxRedirects) {
                throw new RedirectException("Maximum redirects (" + this.maxRedirects + ") exceeded");
            }
            ++this.redirectCount;
            this.virtualHost = null;
            object = this.redirectStrategy.getRedirect(requestWrapper, httpResponse, httpContext);
            HttpRequest httpRequest = requestWrapper.getOriginal();
            object.setHeaders(httpRequest.getAllHeaders());
            serializable = object.getURI();
            HttpHost httpHost = URIUtils.extractHost((URI)serializable);
            if (httpHost == null) {
                throw new ProtocolException("Redirect URI does not specify a valid host name: " + serializable);
            }
            if (!httpRoute.getTargetHost().equals(httpHost)) {
                this.log.debug("Resetting target auth state");
                this.targetAuthState.reset();
                object2 = this.proxyAuthState.getAuthScheme();
                if (object2 != null && object2.isConnectionBased()) {
                    this.log.debug("Resetting proxy auth state");
                    this.proxyAuthState.reset();
                }
            }
            object2 = this.wrapRequest((HttpRequest)object);
            ((AbstractHttpMessage)object2).setParams(httpParams);
            HttpRoute httpRoute2 = this.determineRoute(httpHost, (HttpRequest)object2, httpContext);
            RoutedRequest routedRequest2 = new RoutedRequest((RequestWrapper)object2, httpRoute2);
            if (this.log.isDebugEnabled()) {
                this.log.debug("Redirecting to '" + serializable + "' via " + httpRoute2);
            }
            return routedRequest2;
        }
        return null;
    }

    private void abortConnection() {
        ManagedClientConnection managedClientConnection = this.managedConn;
        if (managedClientConnection != null) {
            block5: {
                this.managedConn = null;
                try {
                    managedClientConnection.abortConnection();
                }
                catch (IOException iOException) {
                    if (!this.log.isDebugEnabled()) break block5;
                    this.log.debug(iOException.getMessage(), iOException);
                }
            }
            try {
                managedClientConnection.releaseConnection();
            }
            catch (IOException iOException) {
                this.log.debug("Error releasing connection", iOException);
            }
        }
    }
}

