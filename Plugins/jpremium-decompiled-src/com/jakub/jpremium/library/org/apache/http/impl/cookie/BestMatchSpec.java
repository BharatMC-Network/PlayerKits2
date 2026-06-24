/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.impl.cookie;

import com.jakub.jpremium.library.org.apache.http.annotation.Contract;
import com.jakub.jpremium.library.org.apache.http.annotation.ThreadingBehavior;
import com.jakub.jpremium.library.org.apache.http.impl.cookie.DefaultCookieSpec;

@Deprecated
@Contract(threading=ThreadingBehavior.SAFE)
public class BestMatchSpec
extends DefaultCookieSpec {
    public BestMatchSpec(String[] stringArray, boolean bl2) {
        super(stringArray, bl2);
    }

    public BestMatchSpec() {
        this(null, false);
    }

    @Override
    public String toString() {
        return "best-match";
    }
}

