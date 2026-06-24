/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.velocitypowered.api.command.CommandSource
 */
package com.jakub.jpremium;

import com.jakub.jpremium.at_0;
import com.jakub.jpremium.ay;
import com.jakub.jpremium.bp;
import com.jakub.jpremium.proxy.api.event.velocity.UserEvent;
import com.jakub.jpremium.proxy.api.resolver.Profile;
import com.jakub.jpremium.proxy.api.resolver.ResolverException;
import com.jakub.jpremium.velocity.JPremiumVelocity;
import com.velocitypowered.api.command.CommandSource;
import java.time.Instant;
import java.util.UUID;

/*
 * Renamed from com.jakub.jpremium.bA
 */
public class ba_0
extends bp {
    public ba_0(JPremiumVelocity jPremiumVelocity) {
        super(jPremiumVelocity, "forcePremium");
    }

    @Override
    public void a(CommandSource commandSource, at_0 at_02, String ... stringArray) {
        UUID uUID;
        ay ay2 = this.c.a(ay.class, "uniqueIdsType");
        if (!ay2.b()) {
            this.e.a(commandSource, "forcePremiumErrorFeatureDisabled");
            return;
        }
        if (stringArray.length != 1) {
            this.e.a(commandSource, "forcePremiumErrorUsage");
            return;
        }
        if (at_02 == null) {
            this.e.a(commandSource, "forcePremiumErrorUserNotExist");
            return;
        }
        if (at_02.isBedrock()) {
            this.e.a(commandSource, "forcePremiumErrorUserBedrock");
            return;
        }
        if (at_02.isPremium()) {
            this.e.a(commandSource, "forcePremiumErrorUserAlreadyPremium");
            return;
        }
        if (!at_02.isRegistered()) {
            this.e.a(commandSource, "forcePremiumErrorUserNotRegistered");
            return;
        }
        if (at_02.hasVerificationToken()) {
            this.e.a(at_02, "forcePremiumErrorSecondFactorActivated", new String[0]);
            return;
        }
        String string = at_02.getLastNickname();
        try {
            uUID = this.g.fetchProfile(string).map(Profile::id).orElse(null);
        }
        catch (ResolverException resolverException) {
            this.e.a(commandSource, "forcePremiumErrorServersDown");
            return;
        }
        if (uUID == null) {
            this.e.a(commandSource, "forcePremiumErrorUserNotPremium");
            return;
        }
        at_0 at_03 = this.d.b(uUID).orElse(null);
        if (at_03 != null) {
            this.e.a(commandSource, "forcePremiumErrorUserAlreadyExists");
            return;
        }
        at_02.b(uUID);
        at_02.d(null);
        at_02.a((Instant)null);
        this.e.a(commandSource, "forcePremiumSuccessPremiumTurnedOn");
        this.e.b(at_02, "premiumSuccessPremiumTurnedOn", new String[0]);
        this.d.b(at_02);
        this.a.a(new UserEvent.Premium(at_02, commandSource));
    }
}

