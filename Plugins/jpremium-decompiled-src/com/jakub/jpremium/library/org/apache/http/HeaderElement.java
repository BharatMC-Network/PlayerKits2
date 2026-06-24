/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http;

import com.jakub.jpremium.library.org.apache.http.NameValuePair;

public interface HeaderElement {
    public String getName();

    public String getValue();

    public NameValuePair[] getParameters();

    public NameValuePair getParameterByName(String var1);

    public int getParameterCount();

    public NameValuePair getParameter(int var1);
}

