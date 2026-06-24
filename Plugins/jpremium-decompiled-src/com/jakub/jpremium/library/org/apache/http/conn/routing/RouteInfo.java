/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.conn.routing;

import com.jakub.jpremium.library.org.apache.http.HttpHost;
import java.net.InetAddress;

public interface RouteInfo {
    public HttpHost getTargetHost();

    public InetAddress getLocalAddress();

    public int getHopCount();

    public HttpHost getHopTarget(int var1);

    public HttpHost getProxyHost();

    public TunnelType getTunnelType();

    public boolean isTunnelled();

    public LayerType getLayerType();

    public boolean isLayered();

    public boolean isSecure();

    public static enum LayerType {
        PLAIN,
        LAYERED;

    }

    public static enum TunnelType {
        PLAIN,
        TUNNELLED;

    }
}

