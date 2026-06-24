/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.cookie;

import com.jakub.jpremium.library.org.apache.http.annotation.Contract;
import com.jakub.jpremium.library.org.apache.http.annotation.ThreadingBehavior;
import com.jakub.jpremium.library.org.apache.http.cookie.Cookie;
import com.jakub.jpremium.library.org.apache.http.impl.cookie.BasicClientCookie;
import java.util.Comparator;
import java.util.Date;

@Contract(threading=ThreadingBehavior.IMMUTABLE)
public class CookiePriorityComparator
implements Comparator<Cookie> {
    public static final CookiePriorityComparator INSTANCE = new CookiePriorityComparator();

    private int getPathLength(Cookie cookie) {
        String string = cookie.getPath();
        return string != null ? string.length() : 1;
    }

    @Override
    public int compare(Cookie cookie, Cookie cookie2) {
        int n2 = this.getPathLength(cookie);
        int n3 = this.getPathLength(cookie2);
        int n4 = n3 - n2;
        if (n4 == 0 && cookie instanceof BasicClientCookie && cookie2 instanceof BasicClientCookie) {
            Date date = ((BasicClientCookie)cookie).getCreationDate();
            Date date2 = ((BasicClientCookie)cookie2).getCreationDate();
            if (date != null && date2 != null) {
                return (int)(date.getTime() - date2.getTime());
            }
        }
        return n4;
    }
}

