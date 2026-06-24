/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.md_5.bungee.api.CommandSender
 *  net.md_5.bungee.api.connection.ProxiedPlayer
 *  net.md_5.bungee.api.connection.Server
 */
package com.jakub.jpremium;

import com.jakub.jpremium.as;
import com.jakub.jpremium.at_0;
import com.jakub.jpremium.av;
import com.jakub.jpremium.bungee.JPremium;
import com.jakub.jpremium.proxy.api.event.bungee.UserEvent;
import com.jakub.jpremium.q;
import java.time.Instant;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.connection.Server;

/*
 * Renamed from com.jakub.jpremium.A
 */
public class a_0
extends q {
    public a_0(JPremium jPremium) {
        super(jPremium, "login");
    }

    @Override
    public void a(ProxiedPlayer proxiedPlayer, at_0 at_02, String[] stringArray) {
        int n2;
        if (at_02.isBedrock()) {
            this.e.a(at_02, "loginErrorUserBedrock", new String[0]);
            return;
        }
        if (at_02.isPremium()) {
            this.e.a(at_02, "loginErrorUserPremium", new String[0]);
            return;
        }
        if (!at_02.isRegistered()) {
            this.e.a(at_02, "loginErrorUserNotRegistered", new String[0]);
            return;
        }
        if (at_02.isLogged()) {
            this.e.a(at_02, "loginErrorUserAlreadyLogged", new String[0]);
            return;
        }
        if (stringArray.length != (at_02.hasVerificationToken() ? 2 : 1)) {
            this.e.a(at_02, at_02.hasVerificationToken() ? "loginErrorSecurityUsage" : "loginErrorUsage", new String[0]);
            return;
        }
        String string = stringArray[0];
        String string2 = at_02.getHashedPassword();
        int n3 = this.c.a("automaticSessionTime");
        int n4 = this.c.a("maximumLoginTriesBeforeDisconnection");
        boolean bl2 = this.c.b("rehashPasswordWhenUsingDifferentAlgorithm");
        av.a a2 = this.c.a(av.a.class, "passwordHashingAlgorithm");
        String string3 = proxiedPlayer.getAddress().getAddress().getHostAddress();
        if (n4 > 0 && (n2 = as.a(string3)) >= n4) {
            this.e.b(at_02, "loginErrorAddressBanned", new String[0]);
            return;
        }
        if (!av.a(string, string2)) {
            this.a.a(new UserEvent.FailedLogin(at_02, (CommandSender)proxiedPlayer, UserEvent.FailedLogin.Reason.WRONG_PASSWORD));
            this.e.a(at_02, "loginErrorWrongPassword", new String[0]);
            if (n4 > 0) {
                as.b(string3);
            }
            return;
        }
        if (at_02.hasVerificationToken()) {
            try {
                n2 = Integer.parseInt(stringArray[1]);
            }
            catch (NumberFormatException numberFormatException) {
                this.a.a(new UserEvent.FailedLogin(at_02, (CommandSender)proxiedPlayer, UserEvent.FailedLogin.Reason.WRONG_TOTP));
                this.e.a(at_02, "loginErrorWrongCode", new String[0]);
                if (n4 > 0) {
                    as.b(string3);
                }
                return;
            }
            if (!this.a.f().authorize(at_02.getVerificationToken(), n2)) {
                this.a.a(new UserEvent.FailedLogin(at_02, (CommandSender)proxiedPlayer, UserEvent.FailedLogin.Reason.WRONG_TOTP));
                this.e.a(at_02, "loginErrorWrongCode", new String[0]);
                if (n4 > 0) {
                    as.b(string3);
                }
                return;
            }
        }
        Instant instant = Instant.now();
        Instant instant2 = instant.plusSeconds(n3 * 60);
        Server server = proxiedPlayer.getServer();
        at_02.a(true);
        at_02.a(0L);
        at_02.f(string3);
        at_02.b(instant);
        if (bl2 && av.b(a2, string2)) {
            at_02.c(av.a(a2, string));
        }
        if (!at_02.hasFirstAddress()) {
            at_02.g(string3);
        }
        if (!at_02.hasFirstSeen()) {
            at_02.c(instant);
        }
        if (n3 > 0) {
            at_02.a(instant2);
        }
        this.e.a(at_02);
        this.e.b(at_02);
        this.e.d(at_02, "loginSuccessLogged", new String[0]);
        if (!at_02.hasEmailAddress()) {
            this.e.a(at_02, "loginReminderEmail", new String[0]);
        }
        if (!at_02.hasVerificationToken()) {
            this.e.a(at_02, "loginReminderSecondFactor", new String[0]);
        }
        this.f.a(at_02, server);
        this.f.a(at_02);
        this.d.b(at_02);
        this.a.a(new UserEvent.Login(at_02, (CommandSender)proxiedPlayer));
        if (at_02.hasSession()) {
            this.a.a(new UserEvent.StartSession(at_02, (CommandSender)proxiedPlayer));
        }
    }
}

