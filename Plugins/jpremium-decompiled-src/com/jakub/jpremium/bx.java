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

public class bx
extends bp {
    public bx(JPremiumVelocity jPremiumVelocity) {
        super(jPremiumVelocity, "forceDestroySession");
    }

    @Override
    public void a(CommandSource commandSource, at_0 at_02, String ... stringArray) {
        if (stringArray.length != 1) {
            this.e.a(commandSource, "forceDestroySessionErrorUsage");
            return;
        }
        if (at_02 == null) {
            this.e.a(commandSource, "forceDestroySessionErrorUserNotExist");
            return;
        }
        if (at_02.isBedrock()) {
            this.e.a(commandSource, "forceDestroySessionErrorUserBedrock");
            return;
        }
        if (at_02.isPremium()) {
            this.e.a(commandSource, "forceDestroySessionErrorUserPremium");
            return;
        }
        if (!at_02.isRegistered()) {
            this.e.a(commandSource, "forceDestroySessionErrorUserNotRegistered");
            return;
        }
        if (!at_02.hasSession()) {
            this.e.a(commandSource, "forceDestroySessionErrorUserHasNotSession");
            return;
        }
        at_02.a((Instant)null);
        this.e.a(commandSource, "forceDestroySessionSuccessSessionDestroyed");
        this.e.a(at_02, "destroySessionSuccessSessionDestroyed", new String[0]);
        this.d.b(at_02);
        this.a.a(new UserEvent.DestroySession(at_02, commandSource));
    }
}

