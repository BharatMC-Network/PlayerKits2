/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.md_5.bungee.api.CommandSender
 */
package com.jakub.jpremium;

import com.jakub.jpremium.at_0;
import com.jakub.jpremium.ay;
import com.jakub.jpremium.bungee.JPremium;
import com.jakub.jpremium.h_0;
import com.jakub.jpremium.proxy.api.event.bungee.UserEvent;
import com.jakub.jpremium.proxy.api.resolver.Profile;
import com.jakub.jpremium.proxy.api.resolver.ResolverException;
import java.time.Instant;
import java.util.UUID;
import net.md_5.bungee.api.CommandSender;

/*
 * Renamed from com.jakub.jpremium.S
 */
public class s_0
extends h_0 {
    public s_0(JPremium jPremium) {
        super(jPremium, "forcePremium");
    }

    @Override
    public void a(CommandSender commandSender, at_0 at_02, String ... stringArray) {
        UUID uUID;
        ay ay2 = this.c.a(ay.class, "uniqueIdsType");
        if (!ay2.b()) {
            this.e.a(commandSender, "forcePremiumErrorFeatureDisabled");
            return;
        }
        if (stringArray.length != 1) {
            this.e.a(commandSender, "forcePremiumErrorUsage");
            return;
        }
        if (at_02 == null) {
            this.e.a(commandSender, "forcePremiumErrorUserNotExist");
            return;
        }
        if (at_02.isBedrock()) {
            this.e.a(commandSender, "forcePremiumErrorUserBedrock");
            return;
        }
        if (at_02.isPremium()) {
            this.e.a(commandSender, "forcePremiumErrorUserAlreadyPremium");
            return;
        }
        if (!at_02.isRegistered()) {
            this.e.a(commandSender, "forcePremiumErrorUserNotRegistered");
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
            this.e.a(commandSender, "forcePremiumErrorServersDown");
            return;
        }
        if (uUID == null) {
            this.e.a(commandSender, "forcePremiumErrorUserNotPremium");
            return;
        }
        at_0 at_03 = this.d.b(uUID).orElse(null);
        if (at_03 != null) {
            this.e.a(commandSender, "forcePremiumErrorUserAlreadyExists");
            return;
        }
        at_02.b(uUID);
        at_02.d(null);
        at_02.a((Instant)null);
        this.e.a(commandSender, "forcePremiumSuccessPremiumTurnedOn");
        this.e.b(at_02, "premiumSuccessPremiumTurnedOn", new String[0]);
        this.d.b(at_02);
        this.a.a(new UserEvent.Premium(at_02, commandSender));
    }
}

