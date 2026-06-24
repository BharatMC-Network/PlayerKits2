/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http;

import com.jakub.jpremium.library.org.apache.http.annotation.Contract;
import com.jakub.jpremium.library.org.apache.http.annotation.ThreadingBehavior;
import com.jakub.jpremium.library.org.apache.http.util.Args;
import com.jakub.jpremium.library.org.apache.http.util.LangUtils;
import java.io.Serializable;
import java.net.InetAddress;
import java.util.Locale;

@Contract(threading=ThreadingBehavior.IMMUTABLE)
public final class HttpHost
implements Serializable,
Cloneable {
    private static final long serialVersionUID = -7529410654042457626L;
    public static final String DEFAULT_SCHEME_NAME = "http";
    protected final String hostname;
    protected final String lcHostname;
    protected final int port;
    protected final String schemeName;
    protected final InetAddress address;

    public HttpHost(String string, int n2, String string2) {
        this.hostname = Args.containsNoBlanks(string, "Host name");
        this.lcHostname = string.toLowerCase(Locale.ROOT);
        this.schemeName = string2 != null ? string2.toLowerCase(Locale.ROOT) : DEFAULT_SCHEME_NAME;
        this.port = n2;
        this.address = null;
    }

    public HttpHost(String string, int n2) {
        this(string, n2, null);
    }

    public static HttpHost create(String string) {
        Args.containsNoBlanks(string, "HTTP Host");
        String string2 = string;
        String string3 = null;
        int n2 = string2.indexOf("://");
        if (n2 > 0) {
            string3 = string2.substring(0, n2);
            string2 = string2.substring(n2 + 3);
        }
        int n3 = -1;
        int n4 = string2.lastIndexOf(":");
        if (n4 > 0) {
            try {
                n3 = Integer.parseInt(string2.substring(n4 + 1));
            }
            catch (NumberFormatException numberFormatException) {
                throw new IllegalArgumentException("Invalid HTTP host: " + string2);
            }
            string2 = string2.substring(0, n4);
        }
        return new HttpHost(string2, n3, string3);
    }

    public HttpHost(String string) {
        this(string, -1, null);
    }

    public HttpHost(InetAddress inetAddress, int n2, String string) {
        this(Args.notNull(inetAddress, "Inet address"), inetAddress.getHostName(), n2, string);
    }

    public HttpHost(InetAddress inetAddress, String string, int n2, String string2) {
        this.address = Args.notNull(inetAddress, "Inet address");
        this.hostname = Args.notNull(string, "Hostname");
        this.lcHostname = this.hostname.toLowerCase(Locale.ROOT);
        this.schemeName = string2 != null ? string2.toLowerCase(Locale.ROOT) : DEFAULT_SCHEME_NAME;
        this.port = n2;
    }

    public HttpHost(InetAddress inetAddress, int n2) {
        this(inetAddress, n2, null);
    }

    public HttpHost(InetAddress inetAddress) {
        this(inetAddress, -1, null);
    }

    public HttpHost(HttpHost httpHost) {
        Args.notNull(httpHost, "HTTP host");
        this.hostname = httpHost.hostname;
        this.lcHostname = httpHost.lcHostname;
        this.schemeName = httpHost.schemeName;
        this.port = httpHost.port;
        this.address = httpHost.address;
    }

    public String getHostName() {
        return this.hostname;
    }

    public int getPort() {
        return this.port;
    }

    public String getSchemeName() {
        return this.schemeName;
    }

    public InetAddress getAddress() {
        return this.address;
    }

    public String toURI() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.schemeName);
        stringBuilder.append("://");
        stringBuilder.append(this.hostname);
        if (this.port != -1) {
            stringBuilder.append(':');
            stringBuilder.append(Integer.toString(this.port));
        }
        return stringBuilder.toString();
    }

    public String toHostString() {
        if (this.port != -1) {
            StringBuilder stringBuilder = new StringBuilder(this.hostname.length() + 6);
            stringBuilder.append(this.hostname);
            stringBuilder.append(":");
            stringBuilder.append(Integer.toString(this.port));
            return stringBuilder.toString();
        }
        return this.hostname;
    }

    public String toString() {
        return this.toURI();
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object instanceof HttpHost) {
            HttpHost httpHost = (HttpHost)object;
            return this.lcHostname.equals(httpHost.lcHostname) && this.port == httpHost.port && this.schemeName.equals(httpHost.schemeName) && (this.address == null ? httpHost.address == null : this.address.equals(httpHost.address));
        }
        return false;
    }

    public int hashCode() {
        int n2 = 17;
        n2 = LangUtils.hashCode(n2, this.lcHostname);
        n2 = LangUtils.hashCode(n2, this.port);
        n2 = LangUtils.hashCode(n2, this.schemeName);
        if (this.address != null) {
            n2 = LangUtils.hashCode(n2, this.address);
        }
        return n2;
    }

    public Object clone() {
        return super.clone();
    }
}

