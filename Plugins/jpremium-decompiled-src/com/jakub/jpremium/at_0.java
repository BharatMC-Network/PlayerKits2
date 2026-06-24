/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.Expose
 *  com.google.gson.annotations.SerializedName
 */
package com.jakub.jpremium;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.jakub.jpremium.as;
import com.jakub.jpremium.proxy.api.user.User;
import java.time.Duration;
import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

/*
 * Renamed from com.jakub.jpremium.aT
 */
public class at_0
implements User {
    @Expose
    @SerializedName(value="uniqueId")
    private UUID a;
    @Expose
    @SerializedName(value="premiumId")
    private UUID b;
    @Expose
    @SerializedName(value="lastNickname")
    private String c;
    @Expose
    @SerializedName(value="emailAddress")
    private String d;
    @Expose
    @SerializedName(value="hashedPassword")
    private String e;
    @Expose
    @SerializedName(value="verificationToken")
    private String f;
    @Expose
    @SerializedName(value="sessionExpires")
    private Instant g;
    @Expose
    @SerializedName(value="lastServer")
    private String h;
    @Expose
    @SerializedName(value="lastSeen")
    private Instant i;
    @Expose
    @SerializedName(value="lastAddress")
    private String j;
    @Expose
    @SerializedName(value="firstSeen")
    private Instant k;
    @Expose
    @SerializedName(value="firstAddress")
    private String l;
    private long m;
    private boolean n;
    private boolean o;
    private String p;
    private String q;
    private Runnable r;
    private long s;
    private String t;

    @Override
    public UUID getUniqueId() {
        return this.a;
    }

    public void a(UUID uUID) {
        this.a = uUID;
    }

    @Override
    public UUID getPremiumId() {
        return this.b;
    }

    public void b(UUID uUID) {
        this.b = uUID;
    }

    @Override
    public String getLastNickname() {
        return this.c;
    }

    public void a(String string) {
        this.c = string;
    }

    @Override
    public String getEmailAddress() {
        return this.d;
    }

    public void b(String string) {
        this.d = string;
    }

    @Override
    public String getHashedPassword() {
        return this.e;
    }

    public void c(String string) {
        this.e = string;
    }

    @Override
    public String getVerificationToken() {
        return this.f;
    }

    public void d(String string) {
        this.f = string;
    }

    @Override
    public Instant getSessionExpires() {
        return this.g;
    }

    public void a(Instant instant) {
        this.g = instant;
    }

    @Override
    public String getLastServer() {
        return this.h;
    }

    public void e(String string) {
        this.h = string;
    }

    @Override
    public Instant getLastSeen() {
        return this.i;
    }

    public void b(Instant instant) {
        this.i = instant;
    }

    @Override
    public String getLastAddress() {
        return this.j;
    }

    public void f(String string) {
        this.j = string;
    }

    @Override
    public Instant getFirstSeen() {
        return this.k;
    }

    public void c(Instant instant) {
        this.k = instant;
    }

    @Override
    public String getFirstAddress() {
        return this.l;
    }

    public void g(String string) {
        this.l = string;
    }

    public at_0() {
        this.p = "";
    }

    public at_0(UUID uUID) {
        this.a = uUID;
        this.p = "";
    }

    public String a() {
        return this.t;
    }

    public void h(String string) {
        this.t = string;
    }

    public boolean b() {
        return this.r != null && this.s > System.currentTimeMillis();
    }

    public void a(Runnable runnable) {
        Objects.requireNonNull(runnable, "confirmableCommand");
        this.r = runnable;
        this.s = System.currentTimeMillis() + Duration.ofMinutes(2L).toMillis();
    }

    public void c() {
        Objects.requireNonNull(this.r, "confirmableCommand");
        this.r.run();
        this.r = null;
        this.s = 0L;
    }

    public void d() {
        this.r = null;
        this.s = 0L;
    }

    public String toString() {
        return String.format("User[uniqueId=%s, username=%s, premiumId=%s]", this.a, this.c, this.b);
    }

    @Override
    public boolean hasLastNickname() {
        return this.c != null;
    }

    @Override
    public boolean hasHashedPassword() {
        return this.e != null;
    }

    @Override
    public boolean hasVerificationToken() {
        return this.f != null && !this.f.isEmpty();
    }

    @Override
    public boolean hasEmailAddress() {
        return this.d != null;
    }

    @Override
    public boolean hasSession() {
        return this.g != null;
    }

    @Override
    public boolean hasLastServer() {
        return this.h != null;
    }

    @Override
    public boolean hasLastAddress() {
        return this.j != null;
    }

    @Override
    public boolean hasLastSeen() {
        return this.i != null;
    }

    @Override
    public boolean hasFirstAddress() {
        return this.l != null;
    }

    @Override
    public boolean hasFirstSeen() {
        return this.k != null;
    }

    @Override
    public boolean isBedrock() {
        return this.a.getMostSignificantBits() == 0L;
    }

    @Override
    public boolean isPremium() {
        return this.b != null;
    }

    @Override
    public boolean isRegistered() {
        return this.isBedrock() || this.isPremium() || this.hasHashedPassword();
    }

    @Override
    public boolean isLogged() {
        return this.n;
    }

    public long e() {
        return this.m;
    }

    public boolean f() {
        return this.o;
    }

    public boolean g() {
        return this.q != null;
    }

    public boolean h() {
        return this.k() != null;
    }

    public a i() {
        if (this.isPremium()) {
            return com.jakub.jpremium.aT$a.PREMIUM;
        }
        if (this.isLogged()) {
            return com.jakub.jpremium.aT$a.LOGGED;
        }
        if (this.isRegistered()) {
            return com.jakub.jpremium.aT$a.REGISTERED;
        }
        return com.jakub.jpremium.aT$a.UNREGISTERED;
    }

    public String j() {
        return this.p;
    }

    public String k() {
        return as.a(this.a);
    }

    public String l() {
        return this.q;
    }

    public void a(boolean bl2) {
        this.n = bl2;
    }

    public void b(boolean bl2) {
        this.o = bl2;
    }

    public void a(long l2) {
        this.m = l2;
    }

    public void i(String string) {
        this.p = string;
    }

    public void j(String string) {
        if (string != null) {
            as.a(this.a, string);
        } else {
            as.b(this.a);
        }
    }

    public void k(String string) {
        this.q = string;
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a PREMIUM = new a();
        public static final /* enum */ a LOGGED = new a();
        public static final /* enum */ a REGISTERED = new a();
        public static final /* enum */ a UNREGISTERED = new a();
        public static final /* enum */ a UNKNOWN = new a();
        private static final /* synthetic */ a[] $VALUES;

        public static a[] values() {
            return (a[])$VALUES.clone();
        }

        public static a valueOf(String string) {
            return Enum.valueOf(a.class, string);
        }

        public boolean a() {
            return this.equals((Object)PREMIUM) || this.equals((Object)LOGGED);
        }

        private static /* synthetic */ a[] b() {
            return new a[]{PREMIUM, LOGGED, REGISTERED, UNREGISTERED, UNKNOWN};
        }

        static {
            $VALUES = com.jakub.jpremium.aT$a.b();
        }
    }
}

