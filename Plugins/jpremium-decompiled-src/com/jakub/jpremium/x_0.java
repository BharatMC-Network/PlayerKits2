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

/*
 * Renamed from com.jakub.jpremium.X
 */
public class x_0
extends h_0 {
    public x_0(JPremium jPremium) {
        super(jPremium, "forceStartSession");
    }

    @Override
    public void a(CommandSender commandSender, at_0 at_02, String ... stringArray) {
        if (stringArray.length != 1) {
            this.e.a(commandSender, "forceStartSessionErrorUsage");
            return;
        }
        if (at_02 == null) {
            this.e.a(commandSender, "forceStartSessionErrorUserNotExist");
            return;
        }
        if (at_02.isBedrock()) {
            this.e.a(commandSender, "forceStartSessionErrorUserBedrock");
            return;
        }
        if (at_02.isPremium()) {
            this.e.a(commandSender, "forceStartSessionErrorUserPremium");
            return;
        }
        if (!at_02.isRegistered()) {
            this.e.a(commandSender, "forceStartSessionErrorUserNotRegistered");
            return;
        }
        if (!at_02.isLogged()) {
            this.e.a(commandSender, "forceStartSessionErrorUserNotLogged");
            return;
        }
        if (at_02.hasSession()) {
            this.e.a(commandSender, "forceStartSessionErrorUserAlreadyHasSession");
            return;
        }
        at_02.a(Instant.now().plusSeconds(this.c.a("manuallySessionTime") * 60));
        this.e.a(commandSender, "forceStartSessionSuccessSessionStarted");
        this.e.a(at_02, "startSessionSuccessSessionStarted", new String[0]);
        this.d.b(at_02);
        this.a.a(new UserEvent.StartSession(at_02, commandSender));
    }
}

