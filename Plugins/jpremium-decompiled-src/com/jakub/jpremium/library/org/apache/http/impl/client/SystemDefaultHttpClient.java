/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.impl.client;

import com.jakub.jpremium.library.org.apache.http.ConnectionReuseStrategy;
import com.jakub.jpremium.library.org.apache.http.annotation.Contract;
import com.jakub.jpremium.library.org.apache.http.annotation.ThreadingBehavior;
import com.jakub.jpremium.library.org.apache.http.conn.ClientConnectionManager;
import com.jakub.jpremium.library.org.apache.http.conn.routing.HttpRoutePlanner;
import com.jakub.jpremium.library.org.apache.http.impl.DefaultConnectionReuseStrategy;
import com.jakub.jpremium.library.org.apache.http.impl.NoConnectionReuseStrategy;
import com.jakub.jpremium.library.org.apache.http.impl.client.DefaultHttpClient;
import com.jakub.jpremium.library.org.apache.http.impl.conn.PoolingClientConnectionManager;
import com.jakub.jpremium.library.org.apache.http.impl.conn.ProxySelectorRoutePlanner;
import com.jakub.jpremium.library.org.apache.http.impl.conn.SchemeRegistryFactory;
import com.jakub.jpremium.library.org.apache.http.params.HttpParams;
import java.net.ProxySelector;

@Deprecated
@Contract(threading=ThreadingBehavior.SAFE_CONDITIONAL)
public class SystemDefaultHttpClient
extends DefaultHttpClient {
    public SystemDefaultHttpClient(HttpParams httpParams) {
        super(null, httpParams);
    }

    public SystemDefaultHttpClient() {
        super(null, null);
    }

    @Override
    protected ClientConnectionManager createClientConnectionManager() {
        PoolingClientConnectionManager poolingClientConnectionManager = new PoolingClientConnectionManager(SchemeRegistryFactory.createSystemDefault());
        String string = System.getProperty("http.keepAlive", "true");
        if ("true".equalsIgnoreCase(string)) {
            string = System.getProperty("http.maxConnections", "5");
            int n2 = Integer.parseInt(string);
            poolingClientConnectionManager.setDefaultMaxPerRoute(n2);
            poolingClientConnectionManager.setMaxTotal(2 * n2);
        }
        return poolingClientConnectionManager;
    }

    @Override
    protected HttpRoutePlanner createHttpRoutePlanner() {
        return new ProxySelectorRoutePlanner(this.getConnectionManager().getSchemeRegistry(), ProxySelector.getDefault());
    }

    @Override
    protected ConnectionReuseStrategy createConnectionReuseStrategy() {
        String string = System.getProperty("http.keepAlive", "true");
        if ("true".equalsIgnoreCase(string)) {
            return new DefaultConnectionReuseStrategy();
        }
        return new NoConnectionReuseStrategy();
    }
}

