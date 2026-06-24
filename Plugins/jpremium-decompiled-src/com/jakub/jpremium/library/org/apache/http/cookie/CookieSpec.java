/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.cookie;

import com.jakub.jpremium.library.org.apache.http.Header;
import com.jakub.jpremium.library.org.apache.http.annotation.Obsolete;
import com.jakub.jpremium.library.org.apache.http.cookie.Cookie;
import com.jakub.jpremium.library.org.apache.http.cookie.CookieOrigin;
import java.util.List;

public interface CookieSpec {
    @Obsolete
    public int getVersion();

    public List<Cookie> parse(Header var1, CookieOrigin var2);

    public void validate(Cookie var1, CookieOrigin var2);

    public boolean match(Cookie var1, CookieOrigin var2);

    public List<Header> formatCookies(List<Cookie> var1);

    @Obsolete
    public Header getVersionHeader();
}

