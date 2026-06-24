/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.message;

import com.jakub.jpremium.library.org.apache.http.Header;
import com.jakub.jpremium.library.org.apache.http.HeaderIterator;
import com.jakub.jpremium.library.org.apache.http.util.Args;
import com.jakub.jpremium.library.org.apache.http.util.Asserts;
import java.util.List;
import java.util.NoSuchElementException;

public class BasicListHeaderIterator
implements HeaderIterator {
    protected final List<Header> allHeaders;
    protected int currentIndex;
    protected int lastIndex;
    protected String headerName;

    public BasicListHeaderIterator(List<Header> list, String string) {
        this.allHeaders = Args.notNull(list, "Header list");
        this.headerName = string;
        this.currentIndex = this.findNext(-1);
        this.lastIndex = -1;
    }

    protected int findNext(int n2) {
        int n3 = n2;
        if (n3 < -1) {
            return -1;
        }
        int n4 = this.allHeaders.size() - 1;
        boolean bl2 = false;
        while (!bl2 && n3 < n4) {
            bl2 = this.filterHeader(++n3);
        }
        return bl2 ? n3 : -1;
    }

    protected boolean filterHeader(int n2) {
        if (this.headerName == null) {
            return true;
        }
        String string = this.allHeaders.get(n2).getName();
        return this.headerName.equalsIgnoreCase(string);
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
        this.lastIndex = n2;
        this.currentIndex = this.findNext(n2);
        return this.allHeaders.get(n2);
    }

    @Override
    public final Object next() {
        return this.nextHeader();
    }

    @Override
    public void remove() {
        Asserts.check(this.lastIndex >= 0, "No header to remove");
        this.allHeaders.remove(this.lastIndex);
        this.lastIndex = -1;
        --this.currentIndex;
    }
}

