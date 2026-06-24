/*
 * Decompiled with CFR 0.152.
 */
package com.jakub.jpremium;

import com.jakub.jpremium.P;
import com.jakub.jpremium.at_0;
import com.jakub.jpremium.av;
import com.jakub.jpremium.bungee.JPremium;
import com.jakub.jpremium.j_0;
import com.jakub.jpremium.k_0;
import com.jakub.jpremium.m_0;
import com.jakub.jpremium.n_0;
import com.jakub.jpremium.proxy.api.App;
import com.jakub.jpremium.proxy.api.user.User;
import com.jakub.jpremium.q_0;
import com.jakub.jpremium.s_0;
import com.jakub.jpremium.t_0;
import com.jakub.jpremium.u_0;
import com.jakub.jpremium.x_0;
import com.jakub.jpremium.y_0;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

public class an
implements App {
    private final JPremium a;
    private final q_0 b;
    private final u_0 c;
    private final y_0 d;
    private final k_0 e;
    private final n_0 f;
    private final s_0 g;
    private final m_0 h;
    private final x_0 i;
    private final P j;
    private final j_0 k;
    private final t_0 l;

    public an(JPremium jPremium) {
        this.a = jPremium;
        this.b = new q_0(jPremium);
        this.c = new u_0(jPremium);
        this.d = new y_0(jPremium);
        this.e = new k_0(jPremium);
        this.f = new n_0(jPremium);
        this.g = new s_0(jPremium);
        this.h = new m_0(jPremium);
        this.i = new x_0(jPremium);
        this.j = new P(jPremium);
        this.k = new j_0(jPremium);
        this.l = new t_0(jPremium);
    }

    @Override
    public Set<? extends User> getUserProfiles() {
        return this.a.k().a();
    }

    @Override
    public Optional<? extends User> getUserProfileByUniqueId(UUID uUID) {
        return this.a.k().a(Objects.requireNonNull(uUID, "uniqueId"));
    }

    @Override
    public Optional<? extends User> getUserProfileByPremiumId(UUID uUID) {
        return this.a.k().b(Objects.requireNonNull(uUID, "premiumId"));
    }

    @Override
    public Optional<? extends User> getUserProfileByNickname(String string) {
        return this.a.k().a(Objects.requireNonNull(string, "nickname"));
    }

    @Override
    public Optional<? extends User> fetchUserProfileByUniqueId(UUID uUID) {
        return this.a.j().a(Objects.requireNonNull(uUID, "uniqueId"));
    }

    @Override
    public Optional<? extends User> fetchUserProfileByPremiumId(UUID uUID) {
        return this.a.j().b(Objects.requireNonNull(uUID, "premiumId"));
    }

    @Override
    public Optional<? extends User> fetchUserProfileByNickname(String string) {
        return this.a.j().a(Objects.requireNonNull(string, "nickname"));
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

