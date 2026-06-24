/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.velocitypowered.api.event.Subscribe
 *  com.velocitypowered.api.event.connection.PostLoginEvent
 *  com.velocitypowered.api.proxy.Player
 */
package com.jakub.jpremium;

import com.jakub.jpremium.ak_0;
import com.jakub.jpremium.at_0;
import com.jakub.jpremium.az;
import com.jakub.jpremium.by_0;
import com.jakub.jpremium.bz_0;
import com.jakub.jpremium.proxy.api.event.velocity.UserEvent;
import com.jakub.jpremium.velocity.JPremiumVelocity;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.connection.PostLoginEvent;
import com.velocitypowered.api.proxy.Player;
import java.time.Instant;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/*
 * Renamed from com.jakub.jpremium.bP
 */
public class bp_0 {
    private final JPremiumVelocity a;
    private final bz_0 b;
    private final ak_0 c;
    private final by_0 d;

    public bp_0(JPremiumVelocity jPremiumVelocity) {
        this.a = jPremiumVelocity;
        this.b = jPremiumVelocity.a();
        this.c = jPremiumVelocity.l();
        this.d = jPremiumVelocity.c();
    }

    @Subscribe
    public void a(PostLoginEvent postLoginEvent) {
        Player player = postLoginEvent.getPlayer();
        at_0 at_02 = this.a.m().a(player.getUniqueId()).orElse(null);
        if (Objects.isNull(at_02)) {
            return;
        }
        Instant instant = Instant.now();
        Instant instant2 = at_02.getSessionExpires();
        String string = at_02.getLastAddress();
        String string2 = player.getRemoteAddress().getAddress().getHostAddress();
        at_02.a(at_02.isPremium() || at_02.isBedrock());
        if (at_02.hasSession()) {
            if (instant.isBefore(instant2) && string2.equals(string)) {
                at_02.a(true);
            } else {
                at_02.a((Instant)null);
                this.a.a(() -> this.c.b(at_02));
            }
        }
        if (at_02.isLogged()) {
            String string3 = at_02.isBedrock() ? "joinSessionBedrock" : (at_02.isPremium() ? "joinSessionPremium" : "joinSessionCracked");
            at_02.f(string2);
            at_02.b(instant);
            if (!at_02.hasFirstAddress()) {
                at_02.g(string2);
            }
            if (!at_02.hasFirstSeen()) {
                at_02.c(instant);
            }
            int n2 = this.b.a("delayTitlesAfterJoinTime");
            this.a.a(() -> this.c.b(at_02));
            this.a.a(new UserEvent.Login(at_02, null));
            if (n2 > 0) {
                this.a.b(() -> {
                    this.d.d(at_02, string3, new String[0]);
                    if (!at_02.isPremium() && !at_02.isBedrock()) {
                        if (!at_02.hasEmailAddress()) {
                            this.d.a(at_02, "loginReminderEmail", new String[0]);
                        }
                        if (!at_02.hasVerificationToken()) {
                            this.d.a(at_02, "loginReminderSecondFactor", new String[0]);
                        }
                    }
                }, n2, TimeUnit.MILLISECONDS);
            } else {
                this.d.d(at_02, string3, new String[0]);
                if (!at_02.isPremium() && !at_02.isBedrock()) {
                    if (!at_02.hasEmailAddress()) {
                        this.d.a(at_02, "loginReminderEmail", new String[0]);
                    }
                    if (!at_02.hasVerificationToken()) {
                        this.d.a(at_02, "loginReminderSecondFactor", new String[0]);
                    }
                }
            }
        } else {
            String[] stringArray;
            String string4;
            int n3 = this.b.a("maximumAuthorisationTime");
            int n4 = this.b.a("delayTitlesAfterJoinTime");
            long l2 = System.currentTimeMillis() + (long)n3 * 1000L;
            String string5 = az.b();
            String string6 = at_02.isRegistered() ? (at_02.hasVerificationToken() ? "joinRequireSecurityLogin" : "joinRequireLogin") : (string4 = "joinRequireRegister");
            if (at_02.isRegistered()) {
                stringArray = new String[]{};
            } else {
                String[] stringArray2 = new String[2];
                stringArray2[0] = "%captcha_code%";
                stringArray = stringArray2;
                stringArray2[1] = string5;
            }
            String[] stringArray3 = stringArray;
            at_02.i(string5);
            at_02.a(l2);
            if (n4 > 0) {
                this.a.b(() -> this.d.d(at_02, string4, stringArray3), n4, TimeUnit.MILLISECONDS);
            } else {
                this.d.d(at_02, string4, stringArray3);
            }
        }
    }
}

