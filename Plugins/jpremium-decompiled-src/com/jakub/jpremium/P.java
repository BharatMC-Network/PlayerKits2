/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.md_5.bungee.api.CommandSender
 */
package com.jakub.jpremium;

import com.jakub.jpremium.at_0;
import com.jakub.jpremium.bungee.JPremium;
import com.jakub.jpremium.h_0;
import com.jakub.jpremium.proxy.api.event.bungee.UserEvent;
import java.time.Instant;
import net.md_5.bungee.api.CommandSender;

public class P
extends h_0 {
    public P(JPremium jPremium) {
        super(jPremium, "forceDestroySession");
    }

    @Override
    public void a(CommandSender commandSender, at_0 at_02, String ... stringArray) {
        if (stringArray.length != 1) {
            this.e.a(commandSender, "forceDestroySessionErrorUsage");
            return;
        }
        if (at_02 == null) {
            this.e.a(commandSender, "forceDestroySessionErrorUserNotExist");
            return;
        }
        if (at_02.isBedrock()) {
            this.e.a(commandSender, "forceDestroySessionErrorUserBedrock");
            return;
        }
        if (at_02.isPremium()) {
            this.e.a(commandSender, "forceDestroySessionErrorUserPremium");
            return;
        }
        if (!at_02.isRegistered()) {
            this.e.a(commandSender, "forceDestroySessionErrorUserNotRegistered");
            return;
        }
        if (!at_02.hasSession()) {
            this.e.a(commandSender, "forceDestroySessionErrorUserHasNotSession");
            return;
        }
        at_02.a((Instant)null);
        this.e.a(commandSender, "forceDestroySessionSuccessSessionDestroyed");
        this.e.a(at_02, "destroySessionSuccessSessionDestroyed", new String[0]);
        this.d.b(at_02);
        this.a.a(new UserEvent.DestroySession(at_02, commandSender));
    }
}

