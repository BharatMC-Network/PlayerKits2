/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.impl.cookie;

import com.jakub.jpremium.library.org.apache.http.annotation.Contract;
import com.jakub.jpremium.library.org.apache.http.annotation.Obsolete;
import com.jakub.jpremium.library.org.apache.http.annotation.ThreadingBehavior;
import com.jakub.jpremium.library.org.apache.http.conn.util.PublicSuffixMatcher;
import com.jakub.jpremium.library.org.apache.http.cookie.CookieSpec;
import com.jakub.jpremium.library.org.apache.http.cookie.CookieSpecProvider;
import com.jakub.jpremium.library.org.apache.http.impl.cookie.BasicCommentHandler;
import com.jakub.jpremium.library.org.apache.http.impl.cookie.BasicMaxAgeHandler;
import com.jakub.jpremium.library.org.apache.http.impl.cookie.BasicPathHandler;
import com.jakub.jpremium.library.org.apache.http.impl.cookie.BasicSecureHandler;
import com.jakub.jpremium.library.org.apache.http.impl.cookie.PublicSuffixDomainFilter;
import com.jakub.jpremium.library.org.apache.http.impl.cookie.RFC2965CommentUrlAttributeHandler;
import com.jakub.jpremium.library.org.apache.http.impl.cookie.RFC2965DiscardAttributeHandler;
import com.jakub.jpremium.library.org.apache.http.impl.cookie.RFC2965DomainAttributeHandler;
import com.jakub.jpremium.library.org.apache.http.impl.cookie.RFC2965PortAttributeHandler;
import com.jakub.jpremium.library.org.apache.http.impl.cookie.RFC2965Spec;
import com.jakub.jpremium.library.org.apache.http.impl.cookie.RFC2965VersionAttributeHandler;
import com.jakub.jpremium.library.org.apache.http.protocol.HttpContext;

@Obsolete
@Contract(threading=ThreadingBehavior.IMMUTABLE_CONDITIONAL)
public class RFC2965SpecProvider
implements CookieSpecProvider {
    private final PublicSuffixMatcher publicSuffixMatcher;
    private final boolean oneHeader;
    private volatile CookieSpec cookieSpec;

    public RFC2965SpecProvider(PublicSuffixMatcher publicSuffixMatcher, boolean bl2) {
        this.oneHeader = bl2;
        this.publicSuffixMatcher = publicSuffixMatcher;
    }

    public RFC2965SpecProvider(PublicSuffixMatcher publicSuffixMatcher) {
        this(publicSuffixMatcher, false);
    }

    public RFC2965SpecProvider() {
        this(null, false);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public CookieSpec create(HttpContext httpContext) {
        if (this.cookieSpec == null) {
            RFC2965SpecProvider rFC2965SpecProvider = this;
            synchronized (rFC2965SpecProvider) {
                if (this.cookieSpec == null) {
                    this.cookieSpec = new RFC2965Spec(this.oneHeader, new RFC2965VersionAttributeHandler(), new BasicPathHandler(), PublicSuffixDomainFilter.decorate(new RFC2965DomainAttributeHandler(), this.publicSuffixMatcher), new RFC2965PortAttributeHandler(), new BasicMaxAgeHandler(), new BasicSecureHandler(), new BasicCommentHandler(), new RFC2965CommentUrlAttributeHandler(), new RFC2965DiscardAttributeHandler());
                }
            }
        }
        return this.cookieSpec;
    }
}

