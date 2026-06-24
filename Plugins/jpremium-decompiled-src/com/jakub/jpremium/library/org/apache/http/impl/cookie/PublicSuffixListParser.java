/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.impl.cookie;

import com.jakub.jpremium.library.org.apache.http.annotation.Contract;
import com.jakub.jpremium.library.org.apache.http.annotation.ThreadingBehavior;
import com.jakub.jpremium.library.org.apache.http.conn.util.PublicSuffixList;
import com.jakub.jpremium.library.org.apache.http.impl.cookie.PublicSuffixFilter;
import java.io.Reader;

@Deprecated
@Contract(threading=ThreadingBehavior.IMMUTABLE)
public class PublicSuffixListParser {
    private final PublicSuffixFilter filter;
    private final com.jakub.jpremium.library.org.apache.http.conn.util.PublicSuffixListParser parser;

    PublicSuffixListParser(PublicSuffixFilter publicSuffixFilter) {
        this.filter = publicSuffixFilter;
        this.parser = new com.jakub.jpremium.library.org.apache.http.conn.util.PublicSuffixListParser();
    }

    public void parse(Reader reader) {
        PublicSuffixList publicSuffixList = this.parser.parse(reader);
        this.filter.setPublicSuffixes(publicSuffixList.getRules());
        this.filter.setExceptions(publicSuffixList.getExceptions());
    }
}

