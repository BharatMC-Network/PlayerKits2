/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium.library.org.apache.commons.codec.language.bm;

import com.jakub.jpremium.library.org.apache.commons.codec.Resources;
import com.jakub.jpremium.library.org.apache.commons.codec.language.bm.Languages;
import com.jakub.jpremium.library.org.apache.commons.codec.language.bm.NameType;
import com.jakub.jpremium.library.org.apache.commons.codec.language.bm.RuleType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Rule {
    public static final RPattern ALL_STRINGS_RMATCHER = new RPattern(){

        @Override
        public boolean isMatch(CharSequence charSequence) {
            return true;
        }
    };
    public static final String ALL = "ALL";
    private static final String DOUBLE_QUOTE = "\"";
    private static final String HASH_INCLUDE = "#include";
    private static final Map<NameType, Map<RuleType, Map<String, Map<String, List<Rule>>>>> RULES = new EnumMap<NameType, Map<RuleType, Map<String, Map<String, List<Rule>>>>>(NameType.class);
    private final RPattern lContext;
    private final String pattern;
    private final PhonemeExpr phoneme;
    private final RPattern rContext;

    private static boolean contains(CharSequence charSequence, char c2) {
        for (int i2 = 0; i2 < charSequence.length(); ++i2) {
            if (charSequence.charAt(i2) != c2) continue;
            return true;
        }
        return false;
    }

    private static String createResourceName(NameType nameType, RuleType ruleType, String string) {
        return String.format("com/jakub/jpremium/library/org/apache/commons/codec/language/bm/%s_%s_%s.txt", nameType.getName(), ruleType.getName(), string);
    }

    private static Scanner createScanner(NameType nameType, RuleType ruleType, String string) {
        String string2 = Rule.createResourceName(nameType, ruleType, string);
        return new Scanner(Resources.getInputStream(string2), "UTF-8");
    }

    private static Scanner createScanner(String string) {
        String string2 = String.format("com/jakub/jpremium/library/org/apache/commons/codec/language/bm/%s.txt", string);
        return new Scanner(Resources.getInputStream(string2), "UTF-8");
    }

    private static boolean endsWith(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence2.length() > charSequence.length()) {
            return false;
        }
        int n2 = charSequence.length() - 1;
        for (int i2 = charSequence2.length() - 1; i2 >= 0; --i2) {
            if (charSequence.charAt(n2) != charSequence2.charAt(i2)) {
                return false;
            }
            --n2;
        }
        return true;
    }

    public static List<Rule> getInstance(NameType nameType, RuleType ruleType, Languages.LanguageSet languageSet) {
        Map<String, List<Rule>> map = Rule.getInstanceMap(nameType, ruleType, languageSet);
        ArrayList<Rule> arrayList = new ArrayList<Rule>();
        for (List<Rule> list : map.values()) {
            arrayList.addAll(list);
        }
        return arrayList;
    }

    public static List<Rule> getInstance(NameType nameType, RuleType ruleType, String string) {
        return Rule.getInstance(nameType, ruleType, Languages.LanguageSet.from(new HashSet<String>(Arrays.asList(string))));
    }

    public static Map<String, List<Rule>> getInstanceMap(NameType nameType, RuleType ruleType, Languages.LanguageSet languageSet) {
        return languageSet.isSingleton() ? Rule.getInstanceMap(nameType, ruleType, languageSet.getAny()) : Rule.getInstanceMap(nameType, ruleType, "any");
    }

    public static Map<String, List<Rule>> getInstanceMap(NameType nameType, RuleType ruleType, String string) {
        Map<String, List<Rule>> map = RULES.get((Object)nameType).get((Object)ruleType).get(string);
        if (map == null) {
            throw new IllegalArgumentException(String.format("No rules found for %s, %s, %s.", nameType.getName(), ruleType.getName(), string));
        }
        return map;
    }

    private static Phoneme parsePhoneme(String string) {
        int n2 = string.indexOf("[");
        if (n2 >= 0) {
            if (!string.endsWith("]")) {
                throw new IllegalArgumentException("Phoneme expression contains a '[' but does not end in ']'");
            }
            String string2 = string.substring(0, n2);
            String string3 = string.substring(n2 + 1, string.length() - 1);
            HashSet<String> hashSet = new HashSet<String>(Arrays.asList(string3.split("[+]")));
            return new Phoneme(string2, Languages.LanguageSet.from(hashSet));
        }
        return new Phoneme(string, Languages.ANY_LANGUAGE);
    }

    private static PhonemeExpr parsePhonemeExpr(String string) {
        if (string.startsWith("(")) {
            if (!string.endsWith(")")) {
                throw new IllegalArgumentException("Phoneme starts with '(' so must end with ')'");
            }
            ArrayList<Phoneme> arrayList = new ArrayList<Phoneme>();
            String string2 = string.substring(1, string.length() - 1);
            for (String string3 : string2.split("[|]")) {
                arrayList.add(Rule.parsePhoneme(string3));
            }
            if (string2.startsWith("|") || string2.endsWith("|")) {
                arrayList.add(new Phoneme("", Languages.ANY_LANGUAGE));
            }
            return new PhonemeList(arrayList);
        }
        return Rule.parsePhoneme(string);
    }

    private static Map<String, List<Rule>> parseRules(Scanner scanner, final String string) {
        HashMap<String, List<Rule>> hashMap = new HashMap<String, List<Rule>>();
        int n2 = 0;
        boolean bl2 = false;
        while (scanner.hasNextLine()) {
            Object object;
            Object object2;
            Object object3;
            String string2;
            ++n2;
            String string3 = string2 = scanner.nextLine();
            if (bl2) {
                if (!string3.endsWith("*/")) continue;
                bl2 = false;
                continue;
            }
            if (string3.startsWith("/*")) {
                bl2 = true;
                continue;
            }
            int n3 = string3.indexOf("//");
            if (n3 >= 0) {
                string3 = string3.substring(0, n3);
            }
            if ((string3 = string3.trim()).length() == 0) continue;
            if (string3.startsWith(HASH_INCLUDE)) {
                object3 = string3.substring(HASH_INCLUDE.length()).trim();
                if (((String)object3).contains(" ")) {
                    throw new IllegalArgumentException("Malformed import statement '" + string2 + "' in " + string);
                }
                object2 = Rule.createScanner((String)object3);
                object = null;
                try {
                    hashMap.putAll(Rule.parseRules((Scanner)object2, string + "->" + (String)object3));
                    continue;
                }
                catch (Throwable throwable) {
                    object = throwable;
                    throw throwable;
                }
                finally {
                    if (object2 == null) continue;
                    if (object != null) {
                        try {
                            ((Scanner)object2).close();
                        }
                        catch (Throwable throwable) {
                            ((Throwable)object).addSuppressed(throwable);
                        }
                        continue;
                    }
                    ((Scanner)object2).close();
                    continue;
                }
            }
            object3 = string3.split("\\s+");
            if (((String[])object3).length != 4) {
                throw new IllegalArgumentException("Malformed rule statement split into " + ((Object)object3).length + " parts: " + string2 + " in " + string);
            }
            try {
                object2 = Rule.stripQuotes((String)object3[0]);
                object = Rule.stripQuotes((String)object3[1]);
                String string4 = Rule.stripQuotes((String)object3[2]);
                PhonemeExpr phonemeExpr = Rule.parsePhonemeExpr(Rule.stripQuotes((String)object3[3]));
                final int n4 = n2;
                Rule rule = new Rule((String)object2, (String)object, string4, phonemeExpr, (String)object2, (String)object, string4){
                    private final int myLine;
                    private final String loc;
                    final /* synthetic */ String val$pat;
                    final /* synthetic */ String val$lCon;
                    final /* synthetic */ String val$rCon;
                    {
                        this.val$pat = string5;
                        this.val$lCon = string6;
                        this.val$rCon = string7;
                        super(string8, string2, string3, phonemeExpr);
                        this.myLine = n4;
                        this.loc = string;
                    }

                    public String toString() {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Rule");
                        stringBuilder.append("{line=").append(this.myLine);
                        stringBuilder.append(", loc='").append(this.loc).append('\'');
                        stringBuilder.append(", pat='").append(this.val$pat).append('\'');
                        stringBuilder.append(", lcon='").append(this.val$lCon).append('\'');
                        stringBuilder.append(", rcon='").append(this.val$rCon).append('\'');
                        stringBuilder.append('}');
                        return stringBuilder.toString();
                    }
                };
                String string5 = rule.pattern.substring(0, 1);
                ArrayList<2> arrayList = (ArrayList<2>)hashMap.get(string5);
                if (arrayList == null) {
                    arrayList = new ArrayList<2>();
                    hashMap.put(string5, arrayList);
                }
                arrayList.add(rule);
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw new IllegalStateException("Problem parsing line '" + n2 + "' in " + string, illegalArgumentException);
            }
        }
        return hashMap;
    }

    private static RPattern pattern(final String string) {
        boolean bl2;
        boolean bl3 = string.startsWith("^");
        final String string2 = string.substring(bl3 ? 1 : 0, (bl2 = string.endsWith("$")) ? string.length() - 1 : string.length());
        boolean bl4 = string2.contains("[");
        if (!bl4) {
            if (bl3 && bl2) {
                if (string2.length() == 0) {
                    return new RPattern(){

                        @Override
                        public boolean isMatch(CharSequence charSequence) {
                            return charSequence.length() == 0;
                        }
                    };
                }
                return new RPattern(){

                    @Override
                    public boolean isMatch(CharSequence charSequence) {
                        return charSequence.equals(string2);
                    }
                };
            }
            if ((bl3 || bl2) && string2.length() == 0) {
                return ALL_STRINGS_RMATCHER;
            }
            if (bl3) {
                return new RPattern(){

                    @Override
                    public boolean isMatch(CharSequence charSequence) {
                        return Rule.startsWith(charSequence, string2);
                    }
                };
            }
            if (bl2) {
                return new RPattern(){

                    @Override
                    public boolean isMatch(CharSequence charSequence) {
                        return Rule.endsWith(charSequence, string2);
                    }
                };
            }
        } else {
            String string3;
            boolean bl5 = string2.startsWith("[");
            boolean bl6 = string2.endsWith("]");
            if (bl5 && bl6 && !(string3 = string2.substring(1, string2.length() - 1)).contains("[")) {
                boolean bl7;
                boolean bl8 = string3.startsWith("^");
                if (bl8) {
                    string3 = string3.substring(1);
                }
                final String string4 = string3;
                boolean bl9 = bl7 = !bl8;
                if (bl3 && bl2) {
                    return new RPattern(){

                        @Override
                        public boolean isMatch(CharSequence charSequence) {
                            return charSequence.length() == 1 && Rule.contains(string4, charSequence.charAt(0)) == bl7;
                        }
                    };
                }
                if (bl3) {
                    return new RPattern(){

                        @Override
                        public boolean isMatch(CharSequence charSequence) {
                            return charSequence.length() > 0 && Rule.contains(string4, charSequence.charAt(0)) == bl7;
                        }
                    };
                }
                if (bl2) {
                    return new RPattern(){

                        @Override
                        public boolean isMatch(CharSequence charSequence) {
                            return charSequence.length() > 0 && Rule.contains(string4, charSequence.charAt(charSequence.length() - 1)) == bl7;
                        }
                    };
                }
            }
        }
        return new RPattern(){
            Pattern pattern;
            {
                this.pattern = Pattern.compile(string);
            }

            @Override
            public boolean isMatch(CharSequence charSequence) {
                Matcher matcher = this.pattern.matcher(charSequence);
                return matcher.find();
            }
        };
    }

    private static boolean startsWith(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence2.length() > charSequence.length()) {
            return false;
        }
        for (int i2 = 0; i2 < charSequence2.length(); ++i2) {
            if (charSequence.charAt(i2) == charSequence2.charAt(i2)) continue;
            return false;
        }
        return true;
    }

    private static String stripQuotes(String string) {
        if (string.startsWith(DOUBLE_QUOTE)) {
            string = string.substring(1);
        }
        if (string.endsWith(DOUBLE_QUOTE)) {
            string = string.substring(0, string.length() - 1);
        }
        return string;
    }

    public Rule(String string, String string2, String string3, PhonemeExpr phonemeExpr) {
        this.pattern = string;
        this.lContext = Rule.pattern(string2 + "$");
        this.rContext = Rule.pattern("^" + string3);
        this.phoneme = phonemeExpr;
    }

    public RPattern getLContext() {
        return this.lContext;
    }

    public String getPattern() {
        return this.pattern;
    }

    public PhonemeExpr getPhoneme() {
        return this.phoneme;
    }

    public RPattern getRContext() {
        return this.rContext;
    }

    public boolean patternAndContextMatches(CharSequence charSequence, int n2) {
        if (n2 < 0) {
            throw new IndexOutOfBoundsException("Can not match pattern at negative indexes");
        }
        int n3 = this.pattern.length();
        int n4 = n2 + n3;
        if (n4 > charSequence.length()) {
            return false;
        }
        if (!charSequence.subSequence(n2, n4).equals(this.pattern)) {
            return false;
        }
        if (!this.rContext.isMatch(charSequence.subSequence(n4, charSequence.length()))) {
            return false;
        }
        return this.lContext.isMatch(charSequence.subSequence(0, n2));
    }

    static {
        for (NameType nameType : NameType.values()) {
            EnumMap enumMap = new EnumMap(RuleType.class);
            for (RuleType ruleType : RuleType.values()) {
                HashMap<String, Map<String, List<Rule>>> hashMap = new HashMap<String, Map<String, List<Rule>>>();
                Languages languages = Languages.getInstance(nameType);
                for (String string : languages.getLanguages()) {
                    try {
                        Scanner throwable = Rule.createScanner(nameType, ruleType, string);
                        Throwable throwable2 = null;
                        try {
                            hashMap.put(string, Rule.parseRules(throwable, Rule.createResourceName(nameType, ruleType, string)));
                        }
                        catch (Throwable throwable3) {
                            throwable2 = throwable3;
                            throw throwable3;
                        }
                        finally {
                            if (throwable == null) continue;
                            if (throwable2 != null) {
                                try {
                                    throwable.close();
                                }
                                catch (Throwable throwable4) {
                                    throwable2.addSuppressed(throwable4);
                                }
                                continue;
                            }
                            throwable.close();
                        }
                    }
                    catch (IllegalStateException illegalStateException) {
                        throw new IllegalStateException("Problem processing " + Rule.createResourceName(nameType, ruleType, string), illegalStateException);
                    }
                }
                if (!ruleType.equals((Object)RuleType.RULES)) {
                    Throwable throwable = null;
                    try (Scanner scanner = Rule.createScanner(nameType, ruleType, "common");){
                        hashMap.put("common", Rule.parseRules(scanner, Rule.createResourceName(nameType, ruleType, "common")));
                    }
                    catch (Throwable throwable5) {
                        Throwable throwable6 = throwable5;
                        throw throwable5;
                    }
                }
                enumMap.put(ruleType, Collections.unmodifiableMap(hashMap));
            }
            RULES.put(nameType, Collections.unmodifiableMap(enumMap));
        }
    }

    public static interface RPattern {
        public boolean isMatch(CharSequence var1);
    }

    public static final class PhonemeList
    implements PhonemeExpr {
        private final List<Phoneme> phonemes;

        public PhonemeList(List<Phoneme> list) {
            this.phonemes = list;
        }

        public List<Phoneme> getPhonemes() {
            return this.phonemes;
        }
    }

    public static interface PhonemeExpr {
        public Iterable<Phoneme> getPhonemes();
    }

    public static final class Phoneme
    implements PhonemeExpr {
        public static final Comparator<Phoneme> COMPARATOR = new Comparator<Phoneme>(){

            @Override
            public int compare(Phoneme phoneme, Phoneme phoneme2) {
                for (int i2 = 0; i2 < phoneme.phonemeText.length(); ++i2) {
                    if (i2 >= phoneme2.phonemeText.length()) {
                        return 1;
                    }
                    int n2 = phoneme.phonemeText.charAt(i2) - phoneme2.phonemeText.charAt(i2);
                    if (n2 == 0) continue;
                    return n2;
                }
                if (phoneme.phonemeText.length() < phoneme2.phonemeText.length()) {
                    return -1;
                }
                return 0;
            }
        };
        private final StringBuilder phonemeText;
        private final Languages.LanguageSet languages;

        public Phoneme(CharSequence charSequence, Languages.LanguageSet languageSet) {
            this.phonemeText = new StringBuilder(charSequence);
            this.languages = languageSet;
        }

        public Phoneme(Phoneme phoneme, Phoneme phoneme2) {
            this(phoneme.phonemeText, phoneme.languages);
            this.phonemeText.append((CharSequence)phoneme2.phonemeText);
        }

        public Phoneme(Phoneme phoneme, Phoneme phoneme2, Languages.LanguageSet languageSet) {
            this(phoneme.phonemeText, languageSet);
            this.phonemeText.append((CharSequence)phoneme2.phonemeText);
        }

        public Phoneme append(CharSequence charSequence) {
            this.phonemeText.append(charSequence);
            return this;
        }

        public Languages.LanguageSet getLanguages() {
            return this.languages;
        }

        @Override
        public Iterable<Phoneme> getPhonemes() {
            return Collections.singleton(this);
        }

        public CharSequence getPhonemeText() {
            return this.phonemeText;
        }

        @Deprecated
        public Phoneme join(Phoneme phoneme) {
            return new Phoneme(this.phonemeText.toString() + phoneme.phonemeText.toString(), this.languages.restrictTo(phoneme.languages));
        }

        public Phoneme mergeWithLanguage(Languages.LanguageSet languageSet) {
            return new Phoneme(this.phonemeText.toString(), this.languages.merge(languageSet));
        }

        public String toString() {
            return this.phonemeText.toString() + "[" + this.languages + "]";
        }
    }
}

