/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.velocitypowered.api.command.CommandSource
 */
package com.jakub.jpremium;

import com.jakub.jpremium.at_0;
import com.jakub.jpremium.bp;
import com.jakub.jpremium.proxy.api.event.velocity.UserEvent;
import com.jakub.jpremium.velocity.JPremiumVelocity;
import com.velocitypowered.api.command.CommandSource;
import java.time.Instant;

/*
 * Renamed from com.jakub.jpremium.bF
 */
public class bf_0
extends bp {
    public bf_0(JPremiumVelocity jPremiumVelocity) {
        super(jPremiumVelocity, "forceStartSession");
    }

    @Override
    public void a(CommandSource commandSource, at_0 at_02, String ... stringArray) {
        if (stringArray.length != 1) {
            this.e.a(commandSource, "forceStartSessionErrorUsage");
            return;
        }
        if (at_02 == null) {
            this.e.a(commandSource, "forceStartSessionErrorUserNotExist");
            return;
        }
        if (at_02.isBedrock()) {
            this.e.a(commandSource, "forceStartSessionErrorUserBedrock");
            return;
        }
        if (at_02.isPremium()) {
            this.e.a(commandSource, "forceStartSessionErrorUserPremium");
            return;
        }
        if (!at_02.isRegistered()) {
            this.e.a(commandSource, "forceStartSessionErrorUserNotRegistered");
            return;
        }
        if (!at_02.isLogged()) {
            this.e.a(commandSource, "forceStartSessionErrorUserNotLogged");
            return;
        }
        if (at_02.hasSession()) {
            this.e.a(commandSource, "forceStartSessionErrorUserAlreadyHasSession");
            return;
        }
        at_02.a(Instant.now().plusSeconds((long)this.c.a("manuallySessionTime") * 60L));
        this.e.a(commandSource, "forceStartSessionSuccessSessionStarted");
        this.e.a(at_02, "startSessionSuccessSessionStarted", new String[0]);
        this.d.b(at_02);
        this.a.a(new UserEvent.StartSession(at_02, commandSource));
    }
}

