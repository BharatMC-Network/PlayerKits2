/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.cookie;

import com.jakub.jpremium.library.org.apache.http.annotation.Contract;
import com.jakub.jpremium.library.org.apache.http.annotation.ThreadingBehavior;
import com.jakub.jpremium.library.org.apache.http.cookie.Cookie;
import java.io.Serializable;
import java.util.Comparator;

@Contract(threading=ThreadingBehavior.IMMUTABLE)
public class CookieIdentityComparator
implements Serializable,
Comparator<Cookie> {
    private static final long serialVersionUID = 4466565437490631532L;

    @Override
    public int compare(Cookie cookie, Cookie cookie2) {
        String string;
        String string2;
        int n2 = cookie.getName().compareTo(cookie2.getName());
        if (n2 == 0) {
            string2 = cookie.getDomain();
            if (string2 == null) {
                string2 = "";
            } else if (string2.indexOf(46) == -1) {
                string2 = string2 + ".local";
            }
            string = cookie2.getDomain();
            if (string == null) {
                string = "";
            } else if (string.indexOf(46) == -1) {
                string = string + ".local";
            }
            n2 = string2.compareToIgnoreCase(string);
        }
        if (n2 == 0) {
            string2 = cookie.getPath();
            if (string2 == null) {
                string2 = "/";
            }
            if ((string = cookie2.getPath()) == null) {
                string = "/";
            }
            n2 = string2.compareTo(string);
        }
        return n2;
    }
}

