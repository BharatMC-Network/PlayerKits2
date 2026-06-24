/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.velocitypowered.api.command.CommandSource
 *  com.velocitypowered.api.proxy.Player
 */
package com.jakub.jpremium;

import com.jakub.jpremium.at_0;
import com.jakub.jpremium.av;
import com.jakub.jpremium.ay_0;
import com.jakub.jpremium.proxy.api.event.velocity.UserEvent;
import com.jakub.jpremium.velocity.JPremiumVelocity;
import com.velocitypowered.api.command.CommandSource;
import com.velocitypowered.api.proxy.Player;
import java.time.Instant;

public class bo
extends ay_0 {
    public bo(JPremiumVelocity jPremiumVelocity) {
        super(jPremiumVelocity, "unregister");
    }

    @Override
    public void a(Player player, at_0 at_02, String[] stringArray) {
        if (at_02.isBedrock()) {
            this.e.a(at_02, "unregisterErrorUserBedrock", new String[0]);
            return;
        }
        if (at_02.isPremium()) {
            this.e.a(at_02, "unregisterErrorUserPremium", new String[0]);
            return;
        }
        if (!at_02.isRegistered()) {
            this.e.a(at_02, "unregisterErrorUserNotRegistered", new String[0]);
            return;
        }
        if (!at_02.isLogged()) {
            this.e.a(at_02, "unregisterErrorUserNotLogged", new String[0]);
            return;
        }
        if (stringArray.length != 1) {
            this.e.a(at_02, "unregisterErrorUsage", new String[0]);
            return;
        }
        if (!av.a(stringArray[0], at_02.getHashedPassword())) {
            this.e.a(at_02, "unregisterErrorWrongPassword", new String[0]);
            return;
        }
        if (at_02.hasVerificationToken()) {
            this.e.a(at_02, "unregisterErrorSecondFactorActivated", new String[0]);
            return;
        }
        this.a(at_02, "unregisterConfirmation", () -> {
            at_02.a(false);
            at_02.c((String)null);
            at_02.d(null);
            at_02.b((String)null);
            at_02.a((Instant)null);
            at_02.f(null);
            at_02.b((Instant)null);
            at_02.g(null);
            at_02.c((Instant)null);
            at_02.k(null);
            at_02.i(null);
            this.e.b(at_02, "unregisterSuccessUnregistered", new String[0]);
            this.d.b(at_02);
            this.a.a(new UserEvent.Unregister(at_02, (CommandSource)player));
        });
    }
}

