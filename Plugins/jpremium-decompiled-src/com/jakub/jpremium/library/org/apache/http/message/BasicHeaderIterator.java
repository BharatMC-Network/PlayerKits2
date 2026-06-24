/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.message;

import com.jakub.jpremium.library.org.apache.http.Header;
import com.jakub.jpremium.library.org.apache.http.HeaderIterator;
import com.jakub.jpremium.library.org.apache.http.util.Args;
import java.util.NoSuchElementException;

public class BasicHeaderIterator
implements HeaderIterator {
    protected final Header[] allHeaders;
    protected int currentIndex;
    protected String headerName;

    public BasicHeaderIterator(Header[] headerArray, String string) {
        this.allHeaders = Args.notNull(headerArray, "Header array");
        this.headerName = string;
        this.currentIndex = this.findNext(-1);
    }

    protected int findNext(int n2) {
        int n3 = n2;
        if (n3 < -1) {
            return -1;
        }
        int n4 = this.allHeaders.length - 1;
        boolean bl2 = false;
        while (!bl2 && n3 < n4) {
            bl2 = this.filterHeader(++n3);
        }
        return bl2 ? n3 : -1;
    }

    protected boolean filterHeader(int n2) {
        return this.headerName == null || this.headerName.equalsIgnoreCase(this.allHeaders[n2].getName());
    }

    @Override
    public boolean hasNext() {
        return this.currentIndex >= 0;
    }

    @Override
    public Header nextHeader() {
        int n2 = this.currentIndex;
        if (n2 < 0) {
            throw new NoSuchElementException("Iteration already finished.");
        }
        this.currentIndex = this.findNext(n2);
        return this.allHeaders[n2];
    }

    @Override
    public final Object next() {
        return this.nextHeader();
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Removing headers is not supported.");
    }
}

