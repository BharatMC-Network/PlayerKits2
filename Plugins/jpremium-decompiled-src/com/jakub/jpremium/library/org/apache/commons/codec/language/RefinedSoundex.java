/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.commons.codec.language;

import com.jakub.jpremium.library.org.apache.commons.codec.EncoderException;
import com.jakub.jpremium.library.org.apache.commons.codec.StringEncoder;
import com.jakub.jpremium.library.org.apache.commons.codec.language.SoundexUtils;

public class RefinedSoundex
implements StringEncoder {
    public static final String US_ENGLISH_MAPPING_STRING = "01360240043788015936020505";
    private static final char[] US_ENGLISH_MAPPING = "01360240043788015936020505".toCharArray();
    private final char[] soundexMapping;
    public static final RefinedSoundex US_ENGLISH = new RefinedSoundex();

    public RefinedSoundex() {
        this.soundexMapping = US_ENGLISH_MAPPING;
    }

    public RefinedSoundex(char[] cArray) {
        this.soundexMapping = new char[cArray.length];
        System.arraycopy(cArray, 0, this.soundexMapping, 0, cArray.length);
    }

    public RefinedSoundex(String string) {
        this.soundexMapping = string.toCharArray();
    }

    public int difference(String string, String string2) {
        return SoundexUtils.difference(this, string, string2);
    }

    @Override
    public Object encode(Object object) {
        if (!(object instanceof String)) {
            throw new EncoderException("Parameter supplied to RefinedSoundex encode is not of type java.lang.String");
        }
        return this.soundex((String)object);
    }

    @Override
    public String encode(String string) {
        return this.soundex(string);
    }

    char getMappingCode(char c2) {
        if (!Character.isLetter(c2)) {
            return '\u0000';
        }
        return this.soundexMapping[Character.toUpperCase(c2) - 65];
    }

    public String soundex(String string) {
        if (string == null) {
            return null;
        }
        if ((string = SoundexUtils.clean(string)).length() == 0) {
            return string;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string.charAt(0));
        char c2 = '*';
        for (int i2 = 0; i2 < string.length(); ++i2) {
            char c3 = this.getMappingCode(string.charAt(i2));
            if (c3 == c2) continue;
            if (c3 != '\u0000') {
                stringBuilder.append(c3);
            }
            c2 = c3;
        }
        return stringBuilder.toString();
    }
}

