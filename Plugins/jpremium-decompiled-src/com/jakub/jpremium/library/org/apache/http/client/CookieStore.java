/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.client;

import com.jakub.jpremium.library.org.apache.http.cookie.Cookie;
import java.util.Date;
import java.util.List;

public interface CookieStore {
    public void addCookie(Cookie var1);

    public List<Cookie> getCookies();

    public boolean clearExpired(Date var1);

    public void clear();
}

