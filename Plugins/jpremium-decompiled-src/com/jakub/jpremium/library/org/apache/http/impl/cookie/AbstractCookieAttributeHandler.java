/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.impl.cookie;

import com.jakub.jpremium.library.org.apache.http.annotation.Contract;
import com.jakub.jpremium.library.org.apache.http.annotation.ThreadingBehavior;
import com.jakub.jpremium.library.org.apache.http.cookie.Cookie;
import com.jakub.jpremium.library.org.apache.http.cookie.CookieAttributeHandler;
import com.jakub.jpremium.library.org.apache.http.cookie.CookieOrigin;

@Contract(threading=ThreadingBehavior.IMMUTABLE)
public abstract class AbstractCookieAttributeHandler
implements CookieAttributeHandler {
    @Override
    public void validate(Cookie cookie, CookieOrigin cookieOrigin) {
    }

    @Override
    public boolean match(Cookie cookie, CookieOrigin cookieOrigin) {
        return true;
    }
}

