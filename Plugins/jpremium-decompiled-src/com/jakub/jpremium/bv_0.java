/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium;

import com.jakub.jpremium.at_0;
import com.jakub.jpremium.av;
import com.jakub.jpremium.ba_0;
import com.jakub.jpremium.bb_0;
import com.jakub.jpremium.bc_0;
import com.jakub.jpremium.bf_0;
import com.jakub.jpremium.bg_0;
import com.jakub.jpremium.br;
import com.jakub.jpremium.bs;
import com.jakub.jpremium.bu;
import com.jakub.jpremium.bv;
import com.jakub.jpremium.bx;
import com.jakub.jpremium.by;
import com.jakub.jpremium.proxy.api.App;
import com.jakub.jpremium.proxy.api.user.User;
import com.jakub.jpremium.velocity.JPremiumVelocity;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

/*
 * Renamed from com.jakub.jpremium.bV
 */
public class bv_0
implements App {
    private final JPremiumVelocity a;
    private final by b;
    private final bc_0 c;
    private final bg_0 d;
    private final bs e;
    private final bv f;
    private final ba_0 g;
    private final bu h;
    private final bf_0 i;
    private final bx j;
    private final br k;
    private final bb_0 l;

    public bv_0(JPremiumVelocity jPremiumVelocity) {
        this.a = jPremiumVelocity;
        this.b = new by(jPremiumVelocity);
        this.c = new bc_0(jPremiumVelocity);
        this.d = new bg_0(jPremiumVelocity);
        this.e = new bs(jPremiumVelocity);
        this.f = new bv(jPremiumVelocity);
        this.g = new ba_0(jPremiumVelocity);
        this.h = new bu(jPremiumVelocity);
        this.i = new bf_0(jPremiumVelocity);
        this.j = new bx(jPremiumVelocity);
        this.k = new br(jPremiumVelocity);
        this.l = new bb_0(jPremiumVelocity);
    }

    @Override
    public Set<? extends User> getUserProfiles() {
        return this.a.m().a();
    }

    @Override
    public Optional<? extends User> getUserProfileByUniqueId(UUID uUID) {
        return this.a.m().a(Objects.requireNonNull(uUID, "uniqueId"));
    }

    @Override
    public Optional<? extends User> getUserProfileByPremiumId(UUID uUID) {
        return this.a.m().b(Objects.requireNonNull(uUID, "premiumId"));
    }

    @Override
    public Optional<? extends User> getUserProfileByNickname(String string) {
        return this.a.m().a(Objects.requireNonNull(string, "nickname"));
    }

    @Override
    public Optional<? extends User> fetchUserProfileByUniqueId(UUID uUID) {
        return this.a.l().a(Objects.requireNonNull(uUID, "uniqueId"));
    }

    @Override
    public Optional<? extends User> fetchUserProfileByPremiumId(UUID uUID) {
        return this.a.l().b(Objects.requireNonNull(uUID, "premiumId"));
    }

    @Override
    public Optional<? extends User> fetchUserProfileByNickname(String string) {
        return this.a.l().a(Objects.requireNonNull(string, "nickname"));
    }

    @Override
    public void forceLogin(User user) {
        this.b.a((at_0)user, new String[0]);
    }

    @Override
    public void forceRegister(User user, String string) {
        this.c.a((at_0)user, string);
    }

    @Override
    public void forceUnregister(User user) {
        this.d.a((at_0)user, new String[0]);
    }

    @Override
    public void forceChangePassword(User user, String string) {
        this.e.a((at_0)user, string);
    }

    @Override
    public void forceCreatePassword(User user, String string) {
        this.f.a((at_0)user, string);
    }

    @Override
    public void forcePremium(User user) {
        this.g.a((at_0)user, new String[0]);
    }

    @Override
    public void forceCracked(User user) {
        this.h.a((at_0)user, new String[0]);
    }

    @Override
    public void forceStartSession(User user) {
        this.i.a((at_0)user, new String[0]);
    }

    @Override
    public void forceDestroySession(User user) {
        this.j.a((at_0)user, new String[0]);
    }

    @Override
    public void forceChangeEmailAddress(User user, String string) {
        this.k.a((at_0)user, string);
    }

    @Override
    public void forcePurgeUserProfile(User user) {
        this.l.a((at_0)user, new String[0]);
    }

    @Override
    public void forceRecoveryPassword(User user) {
        throw new UnsupportedOperationException();
    }

    @Override
    public boolean validatePassword(User user, String string) {
        Objects.requireNonNull(user, "user");
        Objects.requireNonNull(string, "password");
        if (user.hasHashedPassword()) {
            return av.a(string, user.getHashedPassword());
        }
        throw new IllegalStateException("This user does not have a password!");
    }

    @Override
    public boolean validateSecondFactorCode(User user, int n2) {
        Objects.requireNonNull(user, "user");
        if (user.hasVerificationToken()) {
            return this.a.f().authorize(user.getVerificationToken(), n2);
        }
        throw new IllegalStateException("This user does not have a second factor secret!");
    }
}

