/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.impl.cookie;

import com.jakub.jpremium.library.org.apache.http.cookie.SetCookie2;
import com.jakub.jpremium.library.org.apache.http.impl.cookie.BasicClientCookie;
import java.util.Date;

public class BasicClientCookie2
extends BasicClientCookie
implements SetCookie2 {
    private static final long serialVersionUID = -7744598295706617057L;
    private String commentURL;
    private int[] ports;
    private boolean discard;

    public BasicClientCookie2(String string, String string2) {
        super(string, string2);
    }

    @Override
    public int[] getPorts() {
        return this.ports;
    }

    @Override
    public void setPorts(int[] nArray) {
        this.ports = nArray;
    }

    @Override
    public String getCommentURL() {
        return this.commentURL;
    }

    @Override
    public void setCommentURL(String string) {
        this.commentURL = string;
    }

    @Override
    public void setDiscard(boolean bl2) {
        this.discard = bl2;
    }

    @Override
    public boolean isPersistent() {
        return !this.discard && super.isPersistent();
    }

    @Override
    public boolean isExpired(Date date) {
        return this.discard || super.isExpired(date);
    }

    @Override
    public Object clone() {
        BasicClientCookie2 basicClientCookie2 = (BasicClientCookie2)super.clone();
        if (this.ports != null) {
            basicClientCookie2.ports = (int[])this.ports.clone();
        }
        return basicClientCookie2;
    }
}

