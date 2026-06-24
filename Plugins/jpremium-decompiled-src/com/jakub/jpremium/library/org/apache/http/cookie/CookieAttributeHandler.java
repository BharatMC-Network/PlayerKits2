/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.cookie;

import com.jakub.jpremium.library.org.apache.http.cookie.Cookie;
import com.jakub.jpremium.library.org.apache.http.cookie.CookieOrigin;
import com.jakub.jpremium.library.org.apache.http.cookie.SetCookie;

public interface CookieAttributeHandler {
    public void parse(SetCookie var1, String var2);

    public void validate(Cookie var1, CookieOrigin var2);

    public boolean match(Cookie var1, CookieOrigin var2);
}

