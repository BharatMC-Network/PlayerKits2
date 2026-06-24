/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.cookie;

import com.jakub.jpremium.library.org.apache.http.annotation.Obsolete;
import com.jakub.jpremium.library.org.apache.http.cookie.Cookie;
import java.util.Date;

public interface SetCookie
extends Cookie {
    public void setValue(String var1);

    @Obsolete
    public void setComment(String var1);

    public void setExpiryDate(Date var1);

    public void setDomain(String var1);

    public void setPath(String var1);

    public void setSecure(boolean var1);

    @Obsolete
    public void setVersion(int var1);
}

