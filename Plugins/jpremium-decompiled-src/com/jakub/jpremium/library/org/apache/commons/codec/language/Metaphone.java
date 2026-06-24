/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.commons.codec.language;

import com.jakub.jpremium.library.org.apache.commons.codec.EncoderException;
import com.jakub.jpremium.library.org.apache.commons.codec.StringEncoder;
import java.util.Locale;

public class Metaphone
implements StringEncoder {
    private static final String VOWELS = "AEIOU";
    private static final String FRONTV = "EIY";
    private static final String VARSON = "CSPTG";
    private int maxCodeLen = 4;

    public String metaphone(String string) {
        int n2;
        boolean bl2 = false;
        if (string == null || (n2 = string.length()) == 0) {
            return "";
        }
        if (n2 == 1) {
            return string.toUpperCase(Locale.ENGLISH);
        }
        char[] cArray = string.toUpperCase(Locale.ENGLISH).toCharArray();
        StringBuilder stringBuilder = new StringBuilder(40);
        StringBuilder stringBuilder2 = new StringBuilder(10);
        switch (cArray[0]) {
            case 'G': 
            case 'K': 
            case 'P': {
                if (cArray[1] == 'N') {
                    stringBuilder.append(cArray, 1, cArray.length - 1);
                    break;
                }
                stringBuilder.append(cArray);
                break;
            }
            case 'A': {
                if (cArray[1] == 'E') {
                    stringBuilder.append(cArray, 1, cArray.length - 1);
                    break;
                }
                stringBuilder.append(cArray);
                break;
            }
            case 'W': {
                if (cArray[1] == 'R') {
                    stringBuilder.append(cArray, 1, cArray.length - 1);
                    break;
                }
                if (cArray[1] == 'H') {
                    stringBuilder.append(cArray, 1, cArray.length - 1);
                    stringBuilder.setCharAt(0, 'W');
                    break;
                }
                stringBuilder.append(cArray);
                break;
            }
            case 'X': {
                cArray[0] = 83;
                stringBuilder.append(cArray);
                break;
            }
            default: {
                stringBuilder.append(cArray);
            }
        }
        int n3 = stringBuilder.length();
        int n4 = 0;
        while (stringBuilder2.length() < this.getMaxCodeLen() && n4 < n3) {
            char c2 = stringBuilder.charAt(n4);
            if (c2 != 'C' && this.isPreviousChar(stringBuilder, n4, c2)) {
                ++n4;
            } else {
                switch (c2) {
                    case 'A': 
                    case 'E': 
                    case 'I': 
                    case 'O': 
                    case 'U': {
                        if (n4 != 0) break;
                        stringBuilder2.append(c2);
                        break;
                    }
                    case 'B': {
                        if (this.isPreviousChar(stringBuilder, n4, 'M') && this.isLastChar(n3, n4)) break;
                        stringBuilder2.append(c2);
                        break;
                    }
                    case 'C': {
                        if (this.isPreviousChar(stringBuilder, n4, 'S') && !this.isLastChar(n3, n4) && FRONTV.indexOf(stringBuilder.charAt(n4 + 1)) >= 0) break;
                        if (this.regionMatch(stringBuilder, n4, "CIA")) {
                            stringBuilder2.append('X');
                            break;
                        }
                        if (!this.isLastChar(n3, n4) && FRONTV.indexOf(stringBuilder.charAt(n4 + 1)) >= 0) {
                            stringBuilder2.append('S');
                            break;
                        }
                        if (this.isPreviousChar(stringBuilder, n4, 'S') && this.isNextChar(stringBuilder, n4, 'H')) {
                            stringBuilder2.append('K');
                            break;
                        }
                        if (this.isNextChar(stringBuilder, n4, 'H')) {
                            if (n4 == 0 && n3 >= 3 && this.isVowel(stringBuilder, 2)) {
                                stringBuilder2.append('K');
                                break;
                            }
                            stringBuilder2.append('X');
                            break;
                        }
                        stringBuilder2.append('K');
                        break;
                    }
                    case 'D': {
                        if (!this.isLastChar(n3, n4 + 1) && this.isNextChar(stringBuilder, n4, 'G') && FRONTV.indexOf(stringBuilder.charAt(n4 + 2)) >= 0) {
                            stringBuilder2.append('J');
                            n4 += 2;
                            break;
                        }
                        stringBuilder2.append('T');
                        break;
                    }
                    case 'G': {
                        if (this.isLastChar(n3, n4 + 1) && this.isNextChar(stringBuilder, n4, 'H') || !this.isLastChar(n3, n4 + 1) && this.isNextChar(stringBuilder, n4, 'H') && !this.isVowel(stringBuilder, n4 + 2) || n4 > 0 && (this.regionMatch(stringBuilder, n4, "GN") || this.regionMatch(stringBuilder, n4, "GNED"))) break;
                        bl2 = this.isPreviousChar(stringBuilder, n4, 'G');
                        if (!this.isLastChar(n3, n4) && FRONTV.indexOf(stringBuilder.charAt(n4 + 1)) >= 0 && !bl2) {
                            stringBuilder2.append('J');
                            break;
                        }
                        stringBuilder2.append('K');
                        break;
                    }
                    case 'H': {
                        if (this.isLastChar(n3, n4) || n4 > 0 && VARSON.indexOf(stringBuilder.charAt(n4 - 1)) >= 0 || !this.isVowel(stringBuilder, n4 + 1)) break;
                        stringBuilder2.append('H');
                        break;
                    }
                    case 'F': 
                    case 'J': 
                    case 'L': 
                    case 'M': 
                    case 'N': 
                    case 'R': {
                        stringBuilder2.append(c2);
                        break;
                    }
                    case 'K': {
                        if (n4 > 0) {
                            if (this.isPreviousChar(stringBuilder, n4, 'C')) break;
                            stringBuilder2.append(c2);
                            break;
                        }
                        stringBuilder2.append(c2);
                        break;
                    }
                    case 'P': {
                        if (this.isNextChar(stringBuilder, n4, 'H')) {
                            stringBuilder2.append('F');
                            break;
                        }
                        stringBuilder2.append(c2);
                        break;
                    }
                    case 'Q': {
                        stringBuilder2.append('K');
                        break;
                    }
                    case 'S': {
                        if (this.regionMatch(stringBuilder, n4, "SH") || this.regionMatch(stringBuilder, n4, "SIO") || this.regionMatch(stringBuilder, n4, "SIA")) {
                            stringBuilder2.append('X');
                            break;
                        }
                        stringBuilder2.append('S');
                        break;
                    }
                    case 'T': {
                        if (this.regionMatch(stringBuilder, n4, "TIA") || this.regionMatch(stringBuilder, n4, "TIO")) {
                            stringBuilder2.append('X');
                            break;
                        }
                        if (this.regionMatch(stringBuilder, n4, "TCH")) break;
                        if (this.regionMatch(stringBuilder, n4, "TH")) {
                            stringBuilder2.append('0');
                            break;
                        }
                        stringBuilder2.append('T');
                        break;
                    }
                    case 'V': {
                        stringBuilder2.append('F');
                        break;
                    }
                    case 'W': 
                    case 'Y': {
                        if (this.isLastChar(n3, n4) || !this.isVowel(stringBuilder, n4 + 1)) break;
                        stringBuilder2.append(c2);
                        break;
                    }
                    case 'X': {
                        stringBuilder2.append('K');
                        stringBuilder2.append('S');
                        break;
                    }
                    case 'Z': {
                        stringBuilder2.append('S');
                        break;
                    }
                }
                ++n4;
            }
            if (stringBuilder2.length() <= this.getMaxCodeLen()) continue;
            stringBuilder2.setLength(this.getMaxCodeLen());
        }
        return stringBuilder2.toString();
    }

    private boolean isVowel(StringBuilder stringBuilder, int n2) {
        return VOWELS.indexOf(stringBuilder.charAt(n2)) >= 0;
    }

    private boolean isPreviousChar(StringBuilder stringBuilder, int n2, char c2) {
        boolean bl2 = false;
        if (n2 > 0 && n2 < stringBuilder.length()) {
            bl2 = stringBuilder.charAt(n2 - 1) == c2;
        }
        return bl2;
    }

    private boolean isNextChar(StringBuilder stringBuilder, int n2, char c2) {
        boolean bl2 = false;
        if (n2 >= 0 && n2 < stringBuilder.length() - 1) {
            bl2 = stringBuilder.charAt(n2 + 1) == c2;
        }
        return bl2;
    }

    private boolean regionMatch(StringBuilder stringBuilder, int n2, String string) {
        boolean bl2 = false;
        if (n2 >= 0 && n2 + string.length() - 1 < stringBuilder.length()) {
            String string2 = stringBuilder.substring(n2, n2 + string.length());
            bl2 = string2.equals(string);
        }
        return bl2;
    }

    private boolean isLastChar(int n2, int n3) {
        return n3 + 1 == n2;
    }

    @Override
    public Object encode(Object object) {
        if (!(object instanceof String)) {
            throw new EncoderException("Parameter supplied to Metaphone encode is not of type java.lang.String");
        }
        return this.metaphone((String)object);
    }

    @Override
    public String encode(String string) {
        return this.metaphone(string);
    }

    public boolean isMetaphoneEqual(String string, String string2) {
        return this.metaphone(string).equals(this.metaphone(string2));
    }

    public int getMaxCodeLen() {
        return this.maxCodeLen;
    }

    public void setMaxCodeLen(int n2) {
        this.maxCodeLen = n2;
    }
}

