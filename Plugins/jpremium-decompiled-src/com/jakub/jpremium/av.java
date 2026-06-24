/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium;

import com.jakub.jpremium.library.BCrypt;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Objects;

public class av {
    private static final c a = new c(com.jakub.jpremium.av$a.SHA256);
    private static final c b = new c(com.jakub.jpremium.av$a.SHA512);
    private static final b c = new b();

    private av() {
        throw new AssertionError();
    }

    public static String a(a a2, String string) {
        switch (a2) {
            case SHA256: {
                return a.b(string);
            }
            case SHA512: {
                return b.b(string);
            }
            case BCRYPT: {
                return c.a(string);
            }
        }
        throw new IllegalArgumentException();
    }

    public static boolean a(String string, String string2) {
        a a2 = com.jakub.jpremium.av$a.valueOf(string2.split("\\$")[0]);
        switch (a2) {
            case SHA256: {
                return a.a(string, string2);
            }
            case SHA512: {
                return b.a(string, string2);
            }
            case BCRYPT: {
                return c.a(string, string2);
            }
        }
        throw new IllegalArgumentException();
    }

    public static boolean b(a a2, String string) {
        a a3 = com.jakub.jpremium.av$a.valueOf(string.split("\\$")[0]);
        return !Objects.equals((Object)a2, (Object)a3);
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a SHA256 = new a("SHA-256", 64);
        public static final /* enum */ a SHA512 = new a("SHA-512", 128);
        public static final /* enum */ a BCRYPT = new a("BCRYPT", -1);
        private final String name;
        private final int bits;
        private static final /* synthetic */ a[] $VALUES;

        public static a[] values() {
            return (a[])$VALUES.clone();
        }

        public static a valueOf(String string) {
            return Enum.valueOf(a.class, string);
        }

        private a(String string2, int n3) {
            this.name = string2;
            this.bits = n3;
        }

        private static /* synthetic */ a[] a() {
            return new a[]{SHA256, SHA512, BCRYPT};
        }

        static {
            $VALUES = com.jakub.jpremium.av$a.a();
        }
    }

    private static class c {
        private final a a;
        private final SecureRandom b;
        private final MessageDigest c;

        private c(a a2) {
            try {
                this.a = a2;
                this.b = new SecureRandom();
                this.c = MessageDigest.getInstance(a2.name);
            }
            catch (NoSuchAlgorithmException noSuchAlgorithmException) {
                throw new RuntimeException(noSuchAlgorithmException);
            }
        }

        private String a() {
            byte[] byArray = new byte[16];
            this.b.nextBytes(byArray);
            return String.format("%016x", new BigInteger(1, byArray));
        }

        private String a(String string) {
            byte[] byArray = string.getBytes();
            byte[] byArray2 = this.c.digest(byArray);
            return String.format("%0" + this.a.bits + "x", new BigInteger(1, byArray2));
        }

        private String b(String string) {
            String string2 = this.a();
            String string3 = this.a(string);
            String string4 = this.a(string3 + string2);
            return this.a + "$" + string2 + "$" + string4;
        }

        private boolean a(String string, String string2) {
            String[] stringArray = string2.split("\\$");
            String string3 = stringArray[1];
            String string4 = stringArray[2];
            String string5 = this.a(this.a(string) + string3);
            return string5.equals(string4);
        }
    }

    private static class b {
        private b() {
        }

        private String a(String string) {
            String string2 = BCrypt.gensalt();
            String string3 = BCrypt.hashpw(string, string2);
            return string3.replace("$2a", "BCRYPT");
        }

        private boolean a(String string, String string2) {
            String string3 = string2.replace("BCRYPT", "$2a");
            return BCrypt.checkpw(string, string3);
        }
    }
}

