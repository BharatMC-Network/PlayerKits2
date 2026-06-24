/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.conn.scheme;

import com.jakub.jpremium.library.org.apache.http.annotation.Contract;
import com.jakub.jpremium.library.org.apache.http.annotation.ThreadingBehavior;
import com.jakub.jpremium.library.org.apache.http.conn.scheme.LayeredSchemeSocketFactory;
import com.jakub.jpremium.library.org.apache.http.conn.scheme.LayeredSocketFactory;
import com.jakub.jpremium.library.org.apache.http.conn.scheme.LayeredSocketFactoryAdaptor;
import com.jakub.jpremium.library.org.apache.http.conn.scheme.SchemeLayeredSocketFactory;
import com.jakub.jpremium.library.org.apache.http.conn.scheme.SchemeLayeredSocketFactoryAdaptor;
import com.jakub.jpremium.library.org.apache.http.conn.scheme.SchemeLayeredSocketFactoryAdaptor2;
import com.jakub.jpremium.library.org.apache.http.conn.scheme.SchemeSocketFactory;
import com.jakub.jpremium.library.org.apache.http.conn.scheme.SchemeSocketFactoryAdaptor;
import com.jakub.jpremium.library.org.apache.http.conn.scheme.SocketFactory;
import com.jakub.jpremium.library.org.apache.http.conn.scheme.SocketFactoryAdaptor;
import com.jakub.jpremium.library.org.apache.http.util.Args;
import com.jakub.jpremium.library.org.apache.http.util.LangUtils;
import java.util.Locale;

@Deprecated
@Contract(threading=ThreadingBehavior.IMMUTABLE)
public final class Scheme {
    private final String name;
    private final SchemeSocketFactory socketFactory;
    private final int defaultPort;
    private final boolean layered;
    private String stringRep;

    public Scheme(String string, int n2, SchemeSocketFactory schemeSocketFactory) {
        Args.notNull(string, "Scheme name");
        Args.check(n2 > 0 && n2 <= 65535, "Port is invalid");
        Args.notNull(schemeSocketFactory, "Socket factory");
        this.name = string.toLowerCase(Locale.ENGLISH);
        this.defaultPort = n2;
        if (schemeSocketFactory instanceof SchemeLayeredSocketFactory) {
            this.layered = true;
            this.socketFactory = schemeSocketFactory;
        } else if (schemeSocketFactory instanceof LayeredSchemeSocketFactory) {
            this.layered = true;
            this.socketFactory = new SchemeLayeredSocketFactoryAdaptor2((LayeredSchemeSocketFactory)schemeSocketFactory);
        } else {
            this.layered = false;
            this.socketFactory = schemeSocketFactory;
        }
    }

    @Deprecated
    public Scheme(String string, SocketFactory socketFactory, int n2) {
        Args.notNull(string, "Scheme name");
        Args.notNull(socketFactory, "Socket factory");
        Args.check(n2 > 0 && n2 <= 65535, "Port is invalid");
        this.name = string.toLowerCase(Locale.ENGLISH);
        if (socketFactory instanceof LayeredSocketFactory) {
            this.socketFactory = new SchemeLayeredSocketFactoryAdaptor((LayeredSocketFactory)socketFactory);
            this.layered = true;
        } else {
            this.socketFactory = new SchemeSocketFactoryAdaptor(socketFactory);
            this.layered = false;
        }
        this.defaultPort = n2;
    }

    public final int getDefaultPort() {
        return this.defaultPort;
    }

    @Deprecated
    public final SocketFactory getSocketFactory() {
        if (this.socketFactory instanceof SchemeSocketFactoryAdaptor) {
            return ((SchemeSocketFactoryAdaptor)this.socketFactory).getFactory();
        }
        return this.layered ? new LayeredSocketFactoryAdaptor((LayeredSchemeSocketFactory)this.socketFactory) : new SocketFactoryAdaptor(this.socketFactory);
    }

    public final SchemeSocketFactory getSchemeSocketFactory() {
        return this.socketFactory;
    }

    public final String getName() {
        return this.name;
    }

    public final boolean isLayered() {
        return this.layered;
    }

    public final int resolvePort(int n2) {
        return n2 <= 0 ? this.defaultPort : n2;
    }

    public final String toString() {
        if (this.stringRep == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.name);
            stringBuilder.append(':');
            stringBuilder.append(Integer.toString(this.defaultPort));
            this.stringRep = stringBuilder.toString();
        }
        return this.stringRep;
    }

    public final boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object instanceof Scheme) {
            Scheme scheme = (Scheme)object;
            return this.name.equals(scheme.name) && this.defaultPort == scheme.defaultPort && this.layered == scheme.layered;
        }
        return false;
    }

    public int hashCode() {
        int n2 = 17;
        n2 = LangUtils.hashCode(n2, this.defaultPort);
        n2 = LangUtils.hashCode(n2, this.name);
        n2 = LangUtils.hashCode(n2, this.layered);
        return n2;
    }
}

