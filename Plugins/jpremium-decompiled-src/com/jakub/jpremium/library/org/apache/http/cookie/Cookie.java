/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.cookie;

import com.jakub.jpremium.library.org.apache.http.annotation.Obsolete;
import java.util.Date;

public interface Cookie {
    public String getName();

    public String getValue();

    @Obsolete
    public String getComment();

    @Obsolete
    public String getCommentURL();

    public Date getExpiryDate();

    public boolean isPersistent();

    public String getDomain();

    public String getPath();

    @Obsolete
    public int[] getPorts();

    public boolean isSecure();

    @Obsolete
    public int getVersion();

    public boolean isExpired(Date var1);
}

