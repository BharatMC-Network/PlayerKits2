/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.velocitypowered.api.command.CommandSource
 */
package com.jakub.jpremium;

import com.jakub.jpremium.at_0;
import com.jakub.jpremium.av;
import com.jakub.jpremium.bp;
import com.jakub.jpremium.proxy.api.event.velocity.UserEvent;
import com.jakub.jpremium.velocity.JPremiumVelocity;
import com.velocitypowered.api.command.CommandSource;

public class bv
extends bp {
    public bv(JPremiumVelocity jPremiumVelocity) {
        super(jPremiumVelocity, "forceCreatePassword");
    }

    @Override
    public void a(CommandSource commandSource, at_0 at_02, String ... stringArray) {
        if (stringArray.length != 2) {
            this.e.a(commandSource, "forceCreatePasswordErrorUsage");
            return;
        }
        if (at_02 == null) {
            this.e.a(commandSource, "forceCreatePasswordErrorUserNotExist");
            return;
        }
        if (!at_02.isRegistered()) {
            this.e.a(commandSource, "forceCreatePasswordErrorUserNotRegistered");
            return;
        }
        if (at_02.hasHashedPassword()) {
            this.e.a(commandSource, "forceCreatePasswordErrorUserAlreadyHasPassword");
            return;
        }
        av.a a2 = this.c.a(av.a.class, "passwordHashingAlgorithm");
        String string = av.a(a2, stringArray[1]);
        at_02.c(string);
        this.e.a(commandSource, "forceCreatePasswordSuccessPasswordCreated");
        this.e.a(at_02, "createPasswordSuccessPasswordCreated", new String[0]);
        this.d.b(at_02);
        this.a.a(new UserEvent.CreatePassword(at_02, commandSource));
    }
}

