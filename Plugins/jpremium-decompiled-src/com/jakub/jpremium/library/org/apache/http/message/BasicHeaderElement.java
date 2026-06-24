/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.message;

import com.jakub.jpremium.library.org.apache.http.HeaderElement;
import com.jakub.jpremium.library.org.apache.http.NameValuePair;
import com.jakub.jpremium.library.org.apache.http.util.Args;
import com.jakub.jpremium.library.org.apache.http.util.LangUtils;

public class BasicHeaderElement
implements HeaderElement,
Cloneable {
    private final String name;
    private final String value;
    private final NameValuePair[] parameters;

    public BasicHeaderElement(String string, String string2, NameValuePair[] nameValuePairArray) {
        this.name = Args.notNull(string, "Name");
        this.value = string2;
        this.parameters = nameValuePairArray != null ? nameValuePairArray : new NameValuePair[0];
    }

    public BasicHeaderElement(String string, String string2) {
        this(string, string2, null);
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public String getValue() {
        return this.value;
    }

    @Override
    public NameValuePair[] getParameters() {
        return (NameValuePair[])this.parameters.clone();
    }

    @Override
    public int getParameterCount() {
        return this.parameters.length;
    }

    @Override
    public NameValuePair getParameter(int n2) {
        return this.parameters[n2];
    }

    @Override
    public NameValuePair getParameterByName(String string) {
        Args.notNull(string, "Name");
        NameValuePair nameValuePair = null;
        for (NameValuePair nameValuePair2 : this.parameters) {
            if (!nameValuePair2.getName().equalsIgnoreCase(string)) continue;
            nameValuePair = nameValuePair2;
            break;
        }
        return nameValuePair;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object instanceof HeaderElement) {
            BasicHeaderElement basicHeaderElement = (BasicHeaderElement)object;
            return this.name.equals(basicHeaderElement.name) && LangUtils.equals(this.value, basicHeaderElement.value) && LangUtils.equals(this.parameters, basicHeaderElement.parameters);
        }
        return false;
    }

    public int hashCode() {
        int n2 = 17;
        n2 = LangUtils.hashCode(n2, this.name);
        n2 = LangUtils.hashCode(n2, this.value);
        for (NameValuePair nameValuePair : this.parameters) {
            n2 = LangUtils.hashCode(n2, nameValuePair);
        }
        return n2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.name);
        if (this.value != null) {
            stringBuilder.append("=");
            stringBuilder.append(this.value);
        }
        for (NameValuePair nameValuePair : this.parameters) {
            stringBuilder.append("; ");
            stringBuilder.append(nameValuePair);
        }
        return stringBuilder.toString();
    }

    public Object clone() {
        return super.clone();
    }
}

