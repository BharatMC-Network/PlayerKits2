/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.impl.cookie;

import com.jakub.jpremium.library.org.apache.http.annotation.Contract;
import com.jakub.jpremium.library.org.apache.http.annotation.ThreadingBehavior;
import com.jakub.jpremium.library.org.apache.http.cookie.CommonCookieAttributeHandler;
import com.jakub.jpremium.library.org.apache.http.cookie.MalformedCookieException;
import com.jakub.jpremium.library.org.apache.http.cookie.SetCookie;
import com.jakub.jpremium.library.org.apache.http.impl.cookie.AbstractCookieAttributeHandler;
import com.jakub.jpremium.library.org.apache.http.util.Args;

@Deprecated
@Contract(threading=ThreadingBehavior.IMMUTABLE)
public class BrowserCompatVersionAttributeHandler
extends AbstractCookieAttributeHandler
implements CommonCookieAttributeHandler {
    @Override
    public void parse(SetCookie setCookie, String string) {
        Args.notNull(setCookie, "Cookie");
        if (string == null) {
            throw new MalformedCookieException("Missing value for version attribute");
        }
        int n2 = 0;
        try {
            n2 = Integer.parseInt(string);
        }
        catch (NumberFormatException numberFormatException) {
            // empty catch block
        }
        setCookie.setVersion(n2);
    }

    @Override
    public String getAttributeName() {
        return "version";
    }
}

