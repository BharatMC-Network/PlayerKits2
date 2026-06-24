/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.impl.cookie;

import com.jakub.jpremium.library.org.apache.http.annotation.Contract;
import com.jakub.jpremium.library.org.apache.http.annotation.ThreadingBehavior;
import com.jakub.jpremium.library.org.apache.http.cookie.CookieSpec;
import com.jakub.jpremium.library.org.apache.http.cookie.CookieSpecFactory;
import com.jakub.jpremium.library.org.apache.http.cookie.CookieSpecProvider;
import com.jakub.jpremium.library.org.apache.http.impl.cookie.RFC2965Spec;
import com.jakub.jpremium.library.org.apache.http.params.HttpParams;
import com.jakub.jpremium.library.org.apache.http.protocol.HttpContext;
import java.util.Collection;

@Deprecated
@Contract(threading=ThreadingBehavior.IMMUTABLE)
public class RFC2965SpecFactory
implements CookieSpecFactory,
CookieSpecProvider {
    private final CookieSpec cookieSpec;

    public RFC2965SpecFactory(String[] stringArray, boolean bl2) {
        this.cookieSpec = new RFC2965Spec(stringArray, bl2);
    }

    public RFC2965SpecFactory() {
        this(null, false);
    }

    @Override
    public CookieSpec newInstance(HttpParams httpParams) {
        if (httpParams != null) {
            String[] stringArray = null;
            Collection collection = (Collection)httpParams.getParameter("http.protocol.cookie-datepatterns");
            if (collection != null) {
                stringArray = new String[collection.size()];
                stringArray = collection.toArray(stringArray);
            }
            boolean bl2 = httpParams.getBooleanParameter("http.protocol.single-cookie-header", false);
            return new RFC2965Spec(stringArray, bl2);
        }
        return new RFC2965Spec();
    }

    @Override
    public CookieSpec create(HttpContext httpContext) {
        return this.cookieSpec;
    }
}

