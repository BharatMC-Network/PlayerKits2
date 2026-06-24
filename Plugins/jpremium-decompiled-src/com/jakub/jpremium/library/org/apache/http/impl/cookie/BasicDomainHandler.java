/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.impl.cookie;

import com.jakub.jpremium.library.org.apache.http.annotation.Contract;
import com.jakub.jpremium.library.org.apache.http.annotation.ThreadingBehavior;
import com.jakub.jpremium.library.org.apache.http.conn.util.InetAddressUtils;
import com.jakub.jpremium.library.org.apache.http.cookie.ClientCookie;
import com.jakub.jpremium.library.org.apache.http.cookie.CommonCookieAttributeHandler;
import com.jakub.jpremium.library.org.apache.http.cookie.Cookie;
import com.jakub.jpremium.library.org.apache.http.cookie.CookieOrigin;
import com.jakub.jpremium.library.org.apache.http.cookie.CookieRestrictionViolationException;
import com.jakub.jpremium.library.org.apache.http.cookie.MalformedCookieException;
import com.jakub.jpremium.library.org.apache.http.cookie.SetCookie;
import com.jakub.jpremium.library.org.apache.http.util.Args;
import com.jakub.jpremium.library.org.apache.http.util.TextUtils;
import java.util.Locale;

@Contract(threading=ThreadingBehavior.IMMUTABLE)
public class BasicDomainHandler
implements CommonCookieAttributeHandler {
    @Override
    public void parse(SetCookie setCookie, String string) {
        Args.notNull(setCookie, "Cookie");
        if (TextUtils.isBlank(string)) {
            throw new MalformedCookieException("Blank or null value for domain attribute");
        }
        if (string.endsWith(".")) {
            return;
        }
        String string2 = string;
        if (string2.startsWith(".")) {
            string2 = string2.substring(1);
        }
        string2 = string2.toLowerCase(Locale.ROOT);
        setCookie.setDomain(string2);
    }

    @Override
    public void validate(Cookie cookie, CookieOrigin cookieOrigin) {
        Args.notNull(cookie, "Cookie");
        Args.notNull(cookieOrigin, "Cookie origin");
        String string = cookieOrigin.getHost();
        String string2 = cookie.getDomain();
        if (string2 == null) {
            throw new CookieRestrictionViolationException("Cookie 'domain' may not be null");
        }
        if (!string.equals(string2) && !BasicDomainHandler.domainMatch(string2, string)) {
            throw new CookieRestrictionViolationException("Illegal 'domain' attribute \"" + string2 + "\". Domain of origin: \"" + string + "\"");
        }
    }

    static boolean domainMatch(String string, String string2) {
        String string3;
        if (InetAddressUtils.isIPv4Address(string2) || InetAddressUtils.isIPv6Address(string2)) {
            return false;
        }
        String string4 = string3 = string.startsWith(".") ? string.substring(1) : string;
        if (string2.endsWith(string3)) {
            int n2 = string2.length() - string3.length();
            if (n2 == 0) {
                return true;
            }
            if (n2 > 1 && string2.charAt(n2 - 1) == '.') {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean match(Cookie cookie, CookieOrigin cookieOrigin) {
        Args.notNull(cookie, "Cookie");
        Args.notNull(cookieOrigin, "Cookie origin");
        String string = cookieOrigin.getHost();
        String string2 = cookie.getDomain();
        if (string2 == null) {
            return false;
        }
        if (string2.startsWith(".")) {
            string2 = string2.substring(1);
        }
        if (string.equals(string2 = string2.toLowerCase(Locale.ROOT))) {
            return true;
        }
        if (cookie instanceof ClientCookie && ((ClientCookie)cookie).containsAttribute("domain")) {
            return BasicDomainHandler.domainMatch(string2, string);
        }
        return false;
    }

    @Override
    public String getAttributeName() {
        return "domain";
    }
}

