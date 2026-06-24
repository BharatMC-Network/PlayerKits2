/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.impl.cookie;

import com.jakub.jpremium.library.org.apache.http.annotation.Contract;
import com.jakub.jpremium.library.org.apache.http.annotation.ThreadingBehavior;
import com.jakub.jpremium.library.org.apache.http.cookie.CookieSpec;
import com.jakub.jpremium.library.org.apache.http.cookie.CookieSpecProvider;
import com.jakub.jpremium.library.org.apache.http.impl.cookie.IgnoreSpec;
import com.jakub.jpremium.library.org.apache.http.protocol.HttpContext;

@Contract(threading=ThreadingBehavior.IMMUTABLE)
public class IgnoreSpecProvider
implements CookieSpecProvider {
    private volatile CookieSpec cookieSpec;

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CookieSpec create(HttpContext httpContext) {
        if (this.cookieSpec == null) {
            IgnoreSpecProvider ignoreSpecProvider = this;
            synchronized (ignoreSpecProvider) {
                if (this.cookieSpec == null) {
                    this.cookieSpec = new IgnoreSpec();
                }
            }
        }
        return this.cookieSpec;
    }
}

