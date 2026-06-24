/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http;

import com.jakub.jpremium.library.org.apache.http.HttpEntity;
import com.jakub.jpremium.library.org.apache.http.HttpMessage;
import com.jakub.jpremium.library.org.apache.http.ProtocolVersion;
import com.jakub.jpremium.library.org.apache.http.StatusLine;
import java.util.Locale;

public interface HttpResponse
extends HttpMessage {
    public StatusLine getStatusLine();

    public void setStatusLine(StatusLine var1);

    public void setStatusLine(ProtocolVersion var1, int var2);

    public void setStatusLine(ProtocolVersion var1, int var2, String var3);

    public void setStatusCode(int var1);

    public void setReasonPhrase(String var1);

    public HttpEntity getEntity();

    public void setEntity(HttpEntity var1);

    public Locale getLocale();

    public void setLocale(Locale var1);
}

