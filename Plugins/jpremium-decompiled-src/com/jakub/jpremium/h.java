/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium;

import com.jakub.jpremium.au;
import com.jakub.jpremium.az;
import com.jakub.jpremium.b;
import java.util.UUID;
import java.util.logging.Logger;

public class h {
    private static final String a = "An unexpected exception occurred during decoding the handshake packet (%s)!";
    private static final String b = "The handshake packet is too large (%s) - maximum is 8000!";
    private static final String c = "The handshake packet contains incorrect arguments count (%s)!";
    private static final String d = "The handshake packet contains an incorrect access token (%s)!";
    private final Logger e;
    private final b f;

    public h(Logger logger, b b2) {
        this.e = logger;
        this.f = b2;
    }

    public a a(String string) {
        try {
            return this.b(string);
        }
        catch (Throwable throwable) {
            this.a(a, au.a(string));
            throwable.printStackTrace();
            return com.jakub.jpremium.h$a.f();
        }
    }

    private a b(String string) {
        if (string.length() > 8000) {
            this.a(b, string.length());
            return com.jakub.jpremium.h$a.f();
        }
        String[] stringArray = string.split("\u0000");
        if (stringArray.length != 3 && stringArray.length != 4) {
            this.a(c, au.a(string));
            return com.jakub.jpremium.h$a.f();
        }
        String string2 = stringArray[0];
        String string3 = stringArray[1];
        String string4 = stringArray[2];
        String string5 = stringArray.length > 3 ? stringArray[3] : "[]";
        String string6 = this.f.b();
        if (!string6.equals(string2)) {
            this.a(d, au.a(string));
            return com.jakub.jpremium.h$a.f();
        }
        return com.jakub.jpremium.h$a.a(az.b(string4), string3, string5);
    }

    private void a(String string, Object ... objectArray) {
        this.e.warning(String.format(string, objectArray));
    }

    public static class a {
        private static final a a = new a(null, null, null);
        private final UUID b;
        private final String c;
        private final String d;

        public UUID a() {
            return this.b;
        }

        public String b() {
            return this.c;
        }

        public String c() {
            return this.d;
        }

        public boolean d() {
            return this.b != null && this.c != null && this.d != null;
        }

        private a(UUID uUID, String string, String string2) {
            this.b = uUID;
            this.c = string;
            this.d = string2;
        }

        public String e() {
            return "\u0000" + this.c + "\u0000" + this.b + "\u0000" + this.d;
        }

        public static a f() {
            return a;
        }

        public static a a(UUID uUID, String string, String string2) {
            return new a(uUID, string, string2);
        }
    }
}

