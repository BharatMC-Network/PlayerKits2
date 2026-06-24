/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.client.utils;

import com.jakub.jpremium.library.org.apache.http.HttpHost;
import com.jakub.jpremium.library.org.apache.http.client.utils.URIBuilder;
import com.jakub.jpremium.library.org.apache.http.conn.routing.RouteInfo;
import com.jakub.jpremium.library.org.apache.http.util.Args;
import com.jakub.jpremium.library.org.apache.http.util.TextUtils;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Stack;

public class URIUtils {
    public static final EnumSet<UriFlag> NO_FLAGS = EnumSet.noneOf(UriFlag.class);
    public static final EnumSet<UriFlag> DROP_FRAGMENT = EnumSet.of(UriFlag.DROP_FRAGMENT);
    public static final EnumSet<UriFlag> NORMALIZE = EnumSet.of(UriFlag.NORMALIZE);
    public static final EnumSet<UriFlag> DROP_FRAGMENT_AND_NORMALIZE = EnumSet.of(UriFlag.DROP_FRAGMENT, UriFlag.NORMALIZE);

    @Deprecated
    public static URI createURI(String string, String string2, int n2, String string3, String string4, String string5) {
        StringBuilder stringBuilder = new StringBuilder();
        if (string2 != null) {
            if (string != null) {
                stringBuilder.append(string);
                stringBuilder.append("://");
            }
            stringBuilder.append(string2);
            if (n2 > 0) {
                stringBuilder.append(':');
                stringBuilder.append(n2);
            }
        }
        if (string3 == null || !string3.startsWith("/")) {
            stringBuilder.append('/');
        }
        if (string3 != null) {
            stringBuilder.append(string3);
        }
        if (string4 != null) {
            stringBuilder.append('?');
            stringBuilder.append(string4);
        }
        if (string5 != null) {
            stringBuilder.append('#');
            stringBuilder.append(string5);
        }
        return new URI(stringBuilder.toString());
    }

    @Deprecated
    public static URI rewriteURI(URI uRI, HttpHost httpHost, boolean bl2) {
        return URIUtils.rewriteURI(uRI, httpHost, bl2 ? DROP_FRAGMENT : NO_FLAGS);
    }

    public static URI rewriteURI(URI uRI, HttpHost httpHost, EnumSet<UriFlag> enumSet) {
        Args.notNull(uRI, "URI");
        Args.notNull(enumSet, "URI flags");
        if (uRI.isOpaque()) {
            return uRI;
        }
        URIBuilder uRIBuilder = new URIBuilder(uRI);
        if (httpHost != null) {
            uRIBuilder.setScheme(httpHost.getSchemeName());
            uRIBuilder.setHost(httpHost.getHostName());
            uRIBuilder.setPort(httpHost.getPort());
        } else {
            uRIBuilder.setScheme(null);
            uRIBuilder.setHost(null);
            uRIBuilder.setPort(-1);
        }
        if (enumSet.contains((Object)UriFlag.DROP_FRAGMENT)) {
            uRIBuilder.setFragment(null);
        }
        if (enumSet.contains((Object)UriFlag.NORMALIZE)) {
            List<String> list = uRIBuilder.getPathSegments();
            ArrayList<String> arrayList = new ArrayList<String>(list);
            Iterator iterator = arrayList.iterator();
            while (iterator.hasNext()) {
                String string = (String)iterator.next();
                if (!string.isEmpty() || !iterator.hasNext()) continue;
                iterator.remove();
            }
            if (arrayList.size() != list.size()) {
                uRIBuilder.setPathSegments(arrayList);
            }
        }
        if (uRIBuilder.isPathEmpty()) {
            uRIBuilder.setPathSegments("");
        }
        return uRIBuilder.build();
    }

    public static URI rewriteURI(URI uRI, HttpHost httpHost) {
        return URIUtils.rewriteURI(uRI, httpHost, NORMALIZE);
    }

    public static URI rewriteURI(URI uRI) {
        Args.notNull(uRI, "URI");
        if (uRI.isOpaque()) {
            return uRI;
        }
        URIBuilder uRIBuilder = new URIBuilder(uRI);
        if (uRIBuilder.getUserInfo() != null) {
            uRIBuilder.setUserInfo(null);
        }
        if (uRIBuilder.getPathSegments().isEmpty()) {
            uRIBuilder.setPathSegments("");
        }
        if (TextUtils.isEmpty(uRIBuilder.getPath())) {
            uRIBuilder.setPath("/");
        }
        if (uRIBuilder.getHost() != null) {
            uRIBuilder.setHost(uRIBuilder.getHost().toLowerCase(Locale.ROOT));
        }
        uRIBuilder.setFragment(null);
        return uRIBuilder.build();
    }

    public static URI rewriteURIForRoute(URI uRI, RouteInfo routeInfo) {
        return URIUtils.rewriteURIForRoute(uRI, routeInfo, true);
    }

    public static URI rewriteURIForRoute(URI uRI, RouteInfo routeInfo, boolean bl2) {
        if (uRI == null) {
            return null;
        }
        if (routeInfo.getProxyHost() != null && !routeInfo.isTunnelled()) {
            return uRI.isAbsolute() ? URIUtils.rewriteURI(uRI) : URIUtils.rewriteURI(uRI, routeInfo.getTargetHost(), bl2 ? DROP_FRAGMENT_AND_NORMALIZE : DROP_FRAGMENT);
        }
        return uRI.isAbsolute() ? URIUtils.rewriteURI(uRI, null, bl2 ? DROP_FRAGMENT_AND_NORMALIZE : DROP_FRAGMENT) : URIUtils.rewriteURI(uRI);
    }

    public static URI resolve(URI uRI, String string) {
        return URIUtils.resolve(uRI, URI.create(string));
    }

    public static URI resolve(URI uRI, URI uRI2) {
        URI uRI3;
        Args.notNull(uRI, "Base URI");
        Args.notNull(uRI2, "Reference URI");
        String string = uRI2.toASCIIString();
        if (string.startsWith("?")) {
            String string2 = uRI.toASCIIString();
            int n2 = string2.indexOf(63);
            string2 = n2 > -1 ? string2.substring(0, n2) : string2;
            return URI.create(string2 + string);
        }
        boolean bl2 = string.isEmpty();
        if (bl2) {
            uRI3 = uRI.resolve(URI.create("#"));
            String string3 = uRI3.toASCIIString();
            uRI3 = URI.create(string3.substring(0, string3.indexOf(35)));
        } else {
            uRI3 = uRI.resolve(uRI2);
        }
        try {
            return URIUtils.normalizeSyntax(uRI3);
        }
        catch (URISyntaxException uRISyntaxException) {
            throw new IllegalArgumentException(uRISyntaxException);
        }
    }

    public static URI normalizeSyntax(URI uRI) {
        if (uRI.isOpaque() || uRI.getAuthority() == null) {
            return uRI;
        }
        URIBuilder uRIBuilder = new URIBuilder(uRI);
        List<String> list = uRIBuilder.getPathSegments();
        Stack<String> stack = new Stack<String>();
        for (String string : list) {
            if (".".equals(string)) continue;
            if ("..".equals(string)) {
                if (stack.isEmpty()) continue;
                stack.pop();
                continue;
            }
            stack.push(string);
        }
        if (stack.size() == 0) {
            stack.add("");
        }
        uRIBuilder.setPathSegments(stack);
        if (uRIBuilder.getScheme() != null) {
            uRIBuilder.setScheme(uRIBuilder.getScheme().toLowerCase(Locale.ROOT));
        }
        if (uRIBuilder.getHost() != null) {
            uRIBuilder.setHost(uRIBuilder.getHost().toLowerCase(Locale.ROOT));
        }
        return uRIBuilder.build();
    }

    public static HttpHost extractHost(URI uRI) {
        if (uRI == null) {
            return null;
        }
        HttpHost httpHost = null;
        if (uRI.isAbsolute()) {
            int n2 = uRI.getPort();
            String string = uRI.getHost();
            if (string == null && (string = uRI.getAuthority()) != null) {
                int n3;
                int n4 = string.indexOf(64);
                if (n4 >= 0) {
                    string = string.length() > n4 + 1 ? string.substring(n4 + 1) : null;
                }
                if (string != null && (n3 = string.indexOf(58)) >= 0) {
                    int n5 = n3 + 1;
                    int n6 = 0;
                    for (int i2 = n5; i2 < string.length() && Character.isDigit(string.charAt(i2)); ++i2) {
                        ++n6;
                    }
                    if (n6 > 0) {
                        try {
                            n2 = Integer.parseInt(string.substring(n5, n5 + n6));
                        }
                        catch (NumberFormatException numberFormatException) {
                            // empty catch block
                        }
                    }
                    string = string.substring(0, n3);
                }
            }
            String string2 = uRI.getScheme();
            if (!TextUtils.isBlank(string)) {
                try {
                    httpHost = new HttpHost(string, n2, string2);
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    // empty catch block
                }
            }
        }
        return httpHost;
    }

    public static URI resolve(URI uRI, HttpHost httpHost, List<URI> list) {
        URIBuilder uRIBuilder;
        Args.notNull(uRI, "Request URI");
        if (list == null || list.isEmpty()) {
            uRIBuilder = new URIBuilder(uRI);
        } else {
            uRIBuilder = new URIBuilder(list.get(list.size() - 1));
            String string = uRIBuilder.getFragment();
            for (int i2 = list.size() - 1; string == null && i2 >= 0; --i2) {
                string = list.get(i2).getFragment();
            }
            uRIBuilder.setFragment(string);
        }
        if (uRIBuilder.getFragment() == null) {
            uRIBuilder.setFragment(uRI.getFragment());
        }
        if (httpHost != null && !uRIBuilder.isAbsolute()) {
            uRIBuilder.setScheme(httpHost.getSchemeName());
            uRIBuilder.setHost(httpHost.getHostName());
            uRIBuilder.setPort(httpHost.getPort());
        }
        return uRIBuilder.build();
    }

    private URIUtils() {
    }

    public static enum UriFlag {
        DROP_FRAGMENT,
        NORMALIZE;

    }
}

