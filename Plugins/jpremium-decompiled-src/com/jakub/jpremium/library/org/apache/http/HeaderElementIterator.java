/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http;

import com.jakub.jpremium.library.org.apache.http.HeaderElement;
import java.util.Iterator;

public interface HeaderElementIterator
extends Iterator<Object> {
    @Override
    public boolean hasNext();

    public HeaderElement nextElement();
}

