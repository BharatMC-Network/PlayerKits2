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
import com.jakub.jpremium.ay;
import com.jakub.jpremium.ay_0;
import com.jakub.jpremium.proxy.api.event.velocity.UserEvent;
import com.jakub.jpremium.proxy.api.resolver.Profile;
import com.jakub.jpremium.proxy.api.resolver.ResolverException;
import com.jakub.jpremium.velocity.JPremiumVelocity;
import com.velocitypowered.api.command.CommandSource;
import com.velocitypowered.api.proxy.Player;
import java.time.Instant;
import java.util.UUID;

public class bj
extends ay_0 {
    public bj(JPremiumVelocity jPremiumVelocity) {
        super(jPremiumVelocity, "premium");
    }

    @Override
    public void a(Player player, at_0 at_02, String[] stringArray) {
        UUID uUID;
        ay ay2 = this.c.a(ay.class, "uniqueIdsType");
        if (!ay2.b()) {
            this.e.a(at_02, "premiumErrorFeatureDisabled", new String[0]);
            return;
        }
        if (at_02.isBedrock()) {
            this.e.a(at_02, "premiumErrorUserBedrock", new String[0]);
            return;
        }
        if (at_02.isPremium()) {
            this.e.a(at_02, "premiumErrorUserAlreadyPremium", new String[0]);
            return;
        }
        if (!at_02.isRegistered()) {
            this.e.a(at_02, "premiumErrorUserNotRegistered", new String[0]);
            return;
        }
        if (!at_02.isLogged()) {
            this.e.a(at_02, "premiumErrorUserNotLogged", new String[0]);
            return;
        }
        if (stringArray.length != 1) {
            this.e.a(at_02, "premiumErrorUsage", new String[0]);
            return;
        }
        if (!av.a(stringArray[0], at_02.getHashedPassword())) {
            this.e.a(at_02, "premiumErrorWrongPassword", new String[0]);
            return;
        }
        if (at_02.hasVerificationToken()) {
            this.e.a(at_02, "premiumErrorSecondFactorActivated", new String[0]);
            return;
        }
        try {
            uUID = this.g.fetchProfile(player.getUsername()).map(Profile::id).orElse(null);
        }
        catch (ResolverException resolverException) {
            this.e.a(at_02, "premiumErrorServersDown", new String[0]);
            return;
        }
        if (uUID == null) {
            this.e.a(at_02, "premiumErrorUserNotPremium", new String[0]);
            return;
        }
        at_0 at_03 = this.d.b(uUID).orElse(null);
        if (at_03 != null) {
            this.e.a(at_02, "premiumErrorUserAlreadyExists", new String[0]);
            return;
        }
        this.a(at_02, "premiumConfirmation", () -> {
            at_02.b(uUID);
            at_02.d(null);
            at_02.a((Instant)null);
            this.e.b(at_02, "premiumSuccessPremiumTurnedOn", new String[0]);
            this.d.b(at_02);
            this.a.a(new UserEvent.Premium(at_02, (CommandSource)player));
        });
    }
}

