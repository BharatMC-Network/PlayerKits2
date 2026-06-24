/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.velocitypowered.api.command.CommandSource
 *  com.velocitypowered.api.proxy.Player
 */
package com.jakub.jpremium;

import com.jakub.jpremium.at_0;
import com.jakub.jpremium.bp;
import com.jakub.jpremium.proxy.api.event.velocity.UserEvent;
import com.jakub.jpremium.velocity.JPremiumVelocity;
import com.velocitypowered.api.command.CommandSource;
import com.velocitypowered.api.proxy.Player;
import java.time.Instant;

public class by
extends bp {
    public by(JPremiumVelocity jPremiumVelocity) {
        super(jPremiumVelocity, "forceLogin");
    }

    @Override
    public void a(CommandSource commandSource, at_0 at_02, String ... stringArray) {
        if (stringArray.length != 1) {
            this.e.a(commandSource, "forceLoginErrorUsage");
            return;
        }
        if (at_02 == null) {
            this.e.a(commandSource, "forceLoginErrorUserNotExist");
            return;
        }
        if (at_02.isBedrock()) {
            this.e.a(commandSource, "forceLoginErrorUserBedrock");
            return;
        }
        if (at_02.isPremium()) {
            this.e.a(commandSource, "forceLoginErrorUserPremium");
            return;
        }
        Player player = this.a.a(at_02);
        if (player == null) {
            this.e.a(commandSource, "forceLoginErrorUserNotOnline");
            return;
        }
        if (!at_02.isRegistered()) {
            this.e.a(commandSource, "forceLoginErrorUserNotRegistered");
            return;
        }
        if (at_02.isLogged()) {
            this.e.a(commandSource, "forceLoginErrorUserAlreadyLogged");
            return;
        }
        int n2 = this.c.a("automaticSessionTime");
        Instant instant = Instant.now();
        Instant instant2 = instant.plusSeconds((long)n2 * 60L);
        String string = player.getRemoteAddress().getAddress().getHostAddress();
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
        this.e.a(commandSource, "forceLoginSuccessLogged");
        if (!at_02.hasEmailAddress()) {
            this.e.a(at_02, "loginReminderEmail", new String[0]);
        }
        if (!at_02.hasVerificationToken()) {
            this.e.a(at_02, "loginReminderSecondFactor", new String[0]);
        }
        this.f.a(at_02, player);
        this.f.a(at_02);
        this.d.b(at_02);
        this.a.a(new UserEvent.Login(at_02, commandSource));
        if (at_02.hasSession()) {
            this.a.a(new UserEvent.StartSession(at_02, (CommandSource)player));
        }
    }
}

