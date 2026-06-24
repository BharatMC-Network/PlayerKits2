/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.params;

import com.jakub.jpremium.library.org.apache.http.params.HttpParams;
import com.jakub.jpremium.library.org.apache.http.params.HttpParamsNames;
import java.util.Set;

@Deprecated
public abstract class AbstractHttpParams
implements HttpParams,
HttpParamsNames {
    protected AbstractHttpParams() {
    }

    @Override
    public long getLongParameter(String string, long l2) {
        Object object = this.getParameter(string);
        if (object == null) {
            return l2;
        }
        return (Long)object;
    }

    @Override
    public HttpParams setLongParameter(String string, long l2) {
        this.setParameter(string, l2);
        return this;
    }

    @Override
    public int getIntParameter(String string, int n2) {
        Object object = this.getParameter(string);
        if (object == null) {
            return n2;
        }
        return (Integer)object;
    }

    @Override
    public HttpParams setIntParameter(String string, int n2) {
        this.setParameter(string, n2);
        return this;
    }

    @Override
    public double getDoubleParameter(String string, double d2) {
        Object object = this.getParameter(string);
        if (object == null) {
            return d2;
        }
        return (Double)object;
    }

    @Override
    public HttpParams setDoubleParameter(String string, double d2) {
        this.setParameter(string, d2);
        return this;
    }

    @Override
    public boolean getBooleanParameter(String string, boolean bl2) {
        Object object = this.getParameter(string);
        if (object == null) {
            return bl2;
        }
        return (Boolean)object;
    }

    @Override
    public HttpParams setBooleanParameter(String string, boolean bl2) {
        this.setParameter(string, bl2 ? Boolean.TRUE : Boolean.FALSE);
        return this;
    }

    @Override
    public boolean isParameterTrue(String string) {
        return this.getBooleanParameter(string, false);
    }

    @Override
    public boolean isParameterFalse(String string) {
        return !this.getBooleanParameter(string, false);
    }

    @Override
    public Set<String> getNames() {
        throw new UnsupportedOperationException();
    }
}

