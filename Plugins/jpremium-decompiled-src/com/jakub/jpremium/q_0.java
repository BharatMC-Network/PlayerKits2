/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.md_5.bungee.api.CommandSender
 *  net.md_5.bungee.api.connection.ProxiedPlayer
 *  net.md_5.bungee.api.connection.Server
 */
package com.jakub.jpremium;

import com.jakub.jpremium.at_0;
import com.jakub.jpremium.bungee.JPremium;
import com.jakub.jpremium.h_0;
import com.jakub.jpremium.proxy.api.event.bungee.UserEvent;
import java.time.Instant;
import java.util.Objects;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.connection.Server;

/*
 * Renamed from com.jakub.jpremium.Q
 */
public class q_0
extends h_0 {
    public q_0(JPremium jPremium) {
        super(jPremium, "forceLogin");
    }

    @Override
    public void a(CommandSender commandSender, at_0 at_02, String ... stringArray) {
        if (stringArray.length != 1) {
            this.e.a(commandSender, "forceLoginErrorUsage");
            return;
        }
        if (at_02 == null) {
            this.e.a(commandSender, "forceLoginErrorUserNotExist");
            return;
        }
        if (at_02.isBedrock()) {
            this.e.a(commandSender, "forceLoginErrorUserBedrock");
            return;
        }
        if (at_02.isPremium()) {
            this.e.a(commandSender, "forceLoginErrorUserPremium");
            return;
        }
        ProxiedPlayer proxiedPlayer = this.a.a(at_02);
        if (Objects.isNull(proxiedPlayer)) {
            this.e.a(commandSender, "forceLoginErrorUserNotOnline");
            return;
        }
        if (!at_02.isRegistered()) {
            this.e.a(commandSender, "forceLoginErrorUserNotRegistered");
            return;
        }
        if (at_02.isLogged()) {
            this.e.a(commandSender, "forceLoginErrorUserAlreadyLogged");
            return;
        }
        int n2 = this.c.a("automaticSessionTime");
        Instant instant = Instant.now();
        Instant instant2 = instant.plusSeconds(n2 * 60);
        Server server = proxiedPlayer.getServer();
        String string = proxiedPlayer.getAddress().getAddress().getHostAddress();
        at_02.a(true);
        at_02.a(0L);
        at_02.f(string);
        at_02.b(instant);
        if (!at_02.hasFirstAddress()) {
            at_02.g(string);
        }
        if (!at_02.hasFirstSeen()) {
            at_02.c(instant);
        }
        if (n2 > 0) {
            at_02.a(instant2);
        }
        this.e.a(at_02);
        this.e.b(at_02);
        this.e.d(at_02, "loginSuccessLogged", new String[0]);
        this.e.a(commandSender, "forceLoginSuccessLogged");
        if (!at_02.hasEmailAddress()) {
            this.e.a(at_02, "loginReminderEmail", new String[0]);
        }
        if (!at_02.hasVerificationToken()) {
            this.e.a(at_02, "loginReminderSecondFactor", new String[0]);
        }
        this.f.a(at_02, server);
        this.f.a(at_02);
        this.d.b(at_02);
        this.a.a(new UserEvent.Login(at_02, commandSender));
        if (at_02.hasSession()) {
            this.a.a(new UserEvent.StartSession(at_02, (CommandSender)proxiedPlayer));
        }
    }
}

