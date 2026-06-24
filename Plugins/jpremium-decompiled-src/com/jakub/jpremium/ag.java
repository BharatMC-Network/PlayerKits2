/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.md_5.bungee.api.connection.ProxiedPlayer
 *  net.md_5.bungee.api.event.PostLoginEvent
 *  net.md_5.bungee.api.plugin.Listener
 *  net.md_5.bungee.event.EventHandler
 */
package com.jakub.jpremium;

import com.jakub.jpremium.ak_0;
import com.jakub.jpremium.aq;
import com.jakub.jpremium.ar;
import com.jakub.jpremium.at_0;
import com.jakub.jpremium.az;
import com.jakub.jpremium.bungee.JPremium;
import com.jakub.jpremium.proxy.api.event.bungee.UserEvent;
import java.time.Instant;
import java.util.concurrent.TimeUnit;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.event.PostLoginEvent;
import net.md_5.bungee.api.plugin.Listener;
import net.md_5.bungee.event.EventHandler;

public class ag
implements Listener {
    private final JPremium a;
    private final ar b;
    private final ak_0 c;
    private final aq d;

    public ag(JPremium jPremium) {
        this.a = jPremium;
        this.b = jPremium.a();
        this.c = jPremium.j();
        this.d = jPremium.c();
    }

    @EventHandler
    public void a(PostLoginEvent postLoginEvent) {
        ProxiedPlayer proxiedPlayer = postLoginEvent.getPlayer();
        at_0 at_02 = this.a.k().a(proxiedPlayer.getUniqueId()).orElseThrow();
        Instant instant = Instant.now();
        Instant instant2 = at_02.getSessionExpires();
        String string = at_02.getLastAddress();
        String string2 = proxiedPlayer.getAddress().getAddress().getHostAddress();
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
                    if (at_02.f()) {
                        at_02.b(false);
                        this.d.a(at_02, "lastServerRedirection", new String[0]);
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
                if (at_02.f()) {
                    at_02.b(false);
                    this.d.a(at_02, "lastServerRedirection", new String[0]);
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

