/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.impl.client;

import com.jakub.jpremium.library.org.apache.http.HttpEntity;
import com.jakub.jpremium.library.org.apache.http.HttpEntityEnclosingRequest;
import com.jakub.jpremium.library.org.apache.http.HttpException;
import com.jakub.jpremium.library.org.apache.http.HttpHost;
import com.jakub.jpremium.library.org.apache.http.HttpRequest;
import com.jakub.jpremium.library.org.apache.http.HttpRequestInterceptor;
import com.jakub.jpremium.library.org.apache.http.HttpResponse;
import com.jakub.jpremium.library.org.apache.http.HttpResponseInterceptor;
import com.jakub.jpremium.library.org.apache.http.client.ClientProtocolException;
import com.jakub.jpremium.library.org.apache.http.client.HttpClient;
import com.jakub.jpremium.library.org.apache.http.client.ResponseHandler;
import com.jakub.jpremium.library.org.apache.http.client.methods.HttpUriRequest;
import com.jakub.jpremium.library.org.apache.http.client.protocol.RequestAcceptEncoding;
import com.jakub.jpremium.library.org.apache.http.client.protocol.ResponseContentEncoding;
import com.jakub.jpremium.library.org.apache.http.client.utils.URIUtils;
import com.jakub.jpremium.library.org.apache.http.conn.ClientConnectionManager;
import com.jakub.jpremium.library.org.apache.http.impl.client.DefaultHttpClient;
import com.jakub.jpremium.library.org.apache.http.impl.client.EntityEnclosingRequestWrapper;
import com.jakub.jpremium.library.org.apache.http.impl.client.RequestWrapper;
import com.jakub.jpremium.library.org.apache.http.params.HttpParams;
import com.jakub.jpremium.library.org.apache.http.protocol.BasicHttpContext;
import com.jakub.jpremium.library.org.apache.http.protocol.HttpContext;
import com.jakub.jpremium.library.org.apache.http.util.EntityUtils;
import java.io.IOException;
import java.net.URI;

@Deprecated
public class DecompressingHttpClient
implements HttpClient {
    private final HttpClient backend;
    private final HttpRequestInterceptor acceptEncodingInterceptor;
    private final HttpResponseInterceptor contentEncodingInterceptor;

    public DecompressingHttpClient() {
        this(new DefaultHttpClient());
    }

    public DecompressingHttpClient(HttpClient httpClient) {
        this(httpClient, new RequestAcceptEncoding(), new ResponseContentEncoding());
    }

    DecompressingHttpClient(HttpClient httpClient, HttpRequestInterceptor httpRequestInterceptor, HttpResponseInterceptor httpResponseInterceptor) {
        this.backend = httpClient;
        this.acceptEncodingInterceptor = httpRequestInterceptor;
        this.contentEncodingInterceptor = httpResponseInterceptor;
    }

    @Override
    public HttpParams getParams() {
        return this.backend.getParams();
    }

    @Override
    public ClientConnectionManager getConnectionManager() {
        return this.backend.getConnectionManager();
    }

    @Override
    public HttpResponse execute(HttpUriRequest httpUriRequest) {
        return this.execute(this.getHttpHost(httpUriRequest), (HttpRequest)httpUriRequest, (HttpContext)null);
    }

    public HttpClient getHttpClient() {
        return this.backend;
    }

    HttpHost getHttpHost(HttpUriRequest httpUriRequest) {
        URI uRI = httpUriRequest.getURI();
        return URIUtils.extractHost(uRI);
    }

    @Override
    public HttpResponse execute(HttpUriRequest httpUriRequest, HttpContext httpContext) {
        return this.execute(this.getHttpHost(httpUriRequest), (HttpRequest)httpUriRequest, httpContext);
    }

    @Override
    public HttpResponse execute(HttpHost httpHost, HttpRequest httpRequest) {
        return this.execute(httpHost, httpRequest, (HttpContext)null);
    }

    @Override
    public HttpResponse execute(HttpHost httpHost, HttpRequest httpRequest, HttpContext httpContext) {
        try {
            HttpContext httpContext2 = httpContext != null ? httpContext : new BasicHttpContext();
            RequestWrapper requestWrapper = httpRequest instanceof HttpEntityEnclosingRequest ? new EntityEnclosingRequestWrapper((HttpEntityEnclosingRequest)httpRequest) : new RequestWrapper(httpRequest);
            this.acceptEncodingInterceptor.process(requestWrapper, httpContext2);
            HttpResponse httpResponse = this.backend.execute(httpHost, (HttpRequest)requestWrapper, httpContext2);
            try {
                this.contentEncodingInterceptor.process(httpResponse, httpContext2);
                if (Boolean.TRUE.equals(httpContext2.getAttribute("http.client.response.uncompressed"))) {
                    httpResponse.removeHeaders("Content-Length");
                    httpResponse.removeHeaders("Content-Encoding");
                    httpResponse.removeHeaders("Content-MD5");
                }
                return httpResponse;
            }
            catch (HttpException httpException) {
                EntityUtils.consume(httpResponse.getEntity());
                throw httpException;
            }
            catch (IOException iOException) {
                EntityUtils.consume(httpResponse.getEntity());
                throw iOException;
            }
            catch (RuntimeException runtimeException) {
                EntityUtils.consume(httpResponse.getEntity());
                throw runtimeException;
            }
        }
        catch (HttpException httpException) {
            throw new ClientProtocolException(httpException);
        }
    }

    @Override
    public <T> T execute(HttpUriRequest httpUriRequest, ResponseHandler<? extends T> responseHandler) {
        return this.execute(this.getHttpHost(httpUriRequest), (HttpRequest)httpUriRequest, responseHandler);
    }

    @Override
    public <T> T execute(HttpUriRequest httpUriRequest, ResponseHandler<? extends T> responseHandler, HttpContext httpContext) {
        return this.execute(this.getHttpHost(httpUriRequest), httpUriRequest, responseHandler, httpContext);
    }

    @Override
    public <T> T execute(HttpHost httpHost, HttpRequest httpRequest, ResponseHandler<? extends T> responseHandler) {
        return this.execute(httpHost, httpRequest, responseHandler, null);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public <T> T execute(HttpHost httpHost, HttpRequest httpRequest, ResponseHandler<? extends T> responseHandler, HttpContext httpContext) {
        HttpResponse httpResponse = this.execute(httpHost, httpRequest, httpContext);
        try {
            T t2 = responseHandler.handleResponse(httpResponse);
            return t2;
        }
        finally {
            HttpEntity httpEntity = httpResponse.getEntity();
            if (httpEntity != null) {
                EntityUtils.consume(httpEntity);
            }
        }
    }
}

