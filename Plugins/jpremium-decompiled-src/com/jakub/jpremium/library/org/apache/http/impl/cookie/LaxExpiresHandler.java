/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.http.impl.cookie;

import com.jakub.jpremium.library.org.apache.http.annotation.Contract;
import com.jakub.jpremium.library.org.apache.http.annotation.ThreadingBehavior;
import com.jakub.jpremium.library.org.apache.http.cookie.CommonCookieAttributeHandler;
import com.jakub.jpremium.library.org.apache.http.cookie.MalformedCookieException;
import com.jakub.jpremium.library.org.apache.http.cookie.SetCookie;
import com.jakub.jpremium.library.org.apache.http.impl.cookie.AbstractCookieAttributeHandler;
import com.jakub.jpremium.library.org.apache.http.message.ParserCursor;
import com.jakub.jpremium.library.org.apache.http.util.Args;
import java.io.Serializable;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Contract(threading=ThreadingBehavior.IMMUTABLE)
public class LaxExpiresHandler
extends AbstractCookieAttributeHandler
implements CommonCookieAttributeHandler {
    static final TimeZone UTC;
    private static final BitSet DELIMS;
    private static final Map<String, Integer> MONTHS;
    private static final Pattern TIME_PATTERN;
    private static final Pattern DAY_OF_MONTH_PATTERN;
    private static final Pattern MONTH_PATTERN;
    private static final Pattern YEAR_PATTERN;

    @Override
    public void parse(SetCookie setCookie, String string) {
        Object object;
        Args.notNull(setCookie, "Cookie");
        ParserCursor parserCursor = new ParserCursor(0, string.length());
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        int n5 = 0;
        int n6 = 0;
        int n7 = 0;
        boolean bl2 = false;
        boolean bl3 = false;
        boolean bl4 = false;
        boolean bl5 = false;
        try {
            while (!parserCursor.atEnd()) {
                this.skipDelims(string, parserCursor);
                stringBuilder.setLength(0);
                this.copyContent(string, parserCursor, stringBuilder);
                if (stringBuilder.length() != 0) {
                    if (!bl2 && ((Matcher)(object = TIME_PATTERN.matcher(stringBuilder))).matches()) {
                        bl2 = true;
                        n4 = Integer.parseInt(((Matcher)object).group(1));
                        n3 = Integer.parseInt(((Matcher)object).group(2));
                        n2 = Integer.parseInt(((Matcher)object).group(3));
                        continue;
                    }
                    if (!bl3 && ((Matcher)(object = DAY_OF_MONTH_PATTERN.matcher(stringBuilder))).matches()) {
                        bl3 = true;
                        n5 = Integer.parseInt(((Matcher)object).group(1));
                        continue;
                    }
                    if (!bl4 && ((Matcher)(object = MONTH_PATTERN.matcher(stringBuilder))).matches()) {
                        bl4 = true;
                        n6 = MONTHS.get(((Matcher)object).group(1).toLowerCase(Locale.ROOT));
                        continue;
                    }
                    if (bl5 || !((Matcher)(object = YEAR_PATTERN.matcher(stringBuilder))).matches()) continue;
                    bl5 = true;
                    n7 = Integer.parseInt(((Matcher)object).group(1));
                    continue;
                }
                break;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw new MalformedCookieException("Invalid 'expires' attribute: " + string);
        }
        if (!(bl2 && bl3 && bl4 && bl5)) {
            throw new MalformedCookieException("Invalid 'expires' attribute: " + string);
        }
        if (n7 >= 70 && n7 <= 99) {
            n7 = 1900 + n7;
        }
        if (n7 >= 0 && n7 <= 69) {
            n7 = 2000 + n7;
        }
        if (n5 < 1 || n5 > 31 || n7 < 1601 || n4 > 23 || n3 > 59 || n2 > 59) {
            throw new MalformedCookieException("Invalid 'expires' attribute: " + string);
        }
        object = Calendar.getInstance();
        ((Calendar)object).setTimeZone(UTC);
        ((Calendar)object).setTimeInMillis(0L);
        ((Calendar)object).set(13, n2);
        ((Calendar)object).set(12, n3);
        ((Calendar)object).set(11, n4);
        ((Calendar)object).set(5, n5);
        ((Calendar)object).set(2, n6);
        ((Calendar)object).set(1, n7);
        setCookie.setExpiryDate(((Calendar)object).getTime());
    }

    private void skipDelims(CharSequence charSequence, ParserCursor parserCursor) {
        char c2;
        int n2 = parserCursor.getPos();
        int n3 = parserCursor.getPos();
        int n4 = parserCursor.getUpperBound();
        for (int i2 = n3; i2 < n4 && DELIMS.get(c2 = charSequence.charAt(i2)); ++i2) {
            ++n2;
        }
        parserCursor.updatePos(n2);
    }

    private void copyContent(CharSequence charSequence, ParserCursor parserCursor, StringBuilder stringBuilder) {
        char c2;
        int n2 = parserCursor.getPos();
        int n3 = parserCursor.getPos();
        int n4 = parserCursor.getUpperBound();
        for (int i2 = n3; i2 < n4 && !DELIMS.get(c2 = charSequence.charAt(i2)); ++i2) {
            ++n2;
            stringBuilder.append(c2);
        }
        parserCursor.updatePos(n2);
    }

    @Override
    public String getAttributeName() {
        return "expires";
    }

    static {
        int n2;
        UTC = TimeZone.getTimeZone("UTC");
        Serializable serializable = new BitSet();
        ((BitSet)serializable).set(9);
        for (n2 = 32; n2 <= 47; ++n2) {
            ((BitSet)serializable).set(n2);
        }
        for (n2 = 59; n2 <= 64; ++n2) {
            ((BitSet)serializable).set(n2);
        }
        for (n2 = 91; n2 <= 96; ++n2) {
            ((BitSet)serializable).set(n2);
        }
        for (n2 = 123; n2 <= 126; ++n2) {
            ((BitSet)serializable).set(n2);
        }
        DELIMS = serializable;
        serializable = new ConcurrentHashMap(12);
        ((ConcurrentHashMap)serializable).put("jan", 0);
        ((ConcurrentHashMap)serializable).put("feb", 1);
        ((ConcurrentHashMap)serializable).put("mar", 2);
        ((ConcurrentHashMap)serializable).put("apr", 3);
        ((ConcurrentHashMap)serializable).put("may", 4);
        ((ConcurrentHashMap)serializable).put("jun", 5);
        ((ConcurrentHashMap)serializable).put("jul", 6);
        ((ConcurrentHashMap)serializable).put("aug", 7);
        ((ConcurrentHashMap)serializable).put("sep", 8);
        ((ConcurrentHashMap)serializable).put("oct", 9);
        ((ConcurrentHashMap)serializable).put("nov", 10);
        ((ConcurrentHashMap)serializable).put("dec", 11);
        MONTHS = serializable;
        TIME_PATTERN = Pattern.compile("^([0-9]{1,2}):([0-9]{1,2}):([0-9]{1,2})([^0-9].*)?$");
        DAY_OF_MONTH_PATTERN = Pattern.compile("^([0-9]{1,2})([^0-9].*)?$");
        MONTH_PATTERN = Pattern.compile("^(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec)(.*)?$", 2);
        YEAR_PATTERN = Pattern.compile("^([0-9]{2,4})([^0-9].*)?$");
    }
}

