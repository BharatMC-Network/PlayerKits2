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

public class bs
extends bp {
    public bs(JPremiumVelocity jPremiumVelocity) {
        super(jPremiumVelocity, "forceChangePassword");
    }

    @Override
    public void a(CommandSource commandSource, at_0 at_02, String ... stringArray) {
        if (stringArray.length != 2) {
            this.e.a(commandSource, "forceChangePasswordErrorUsage");
            return;
        }
        if (at_02 == null) {
            this.e.a(commandSource, "forceChangePasswordErrorUserNotExist");
            return;
        }
        if (!at_02.isRegistered()) {
            this.e.a(commandSource, "forceChangePasswordErrorUserNotRegistered");
            return;
        }
        if (!at_02.hasHashedPassword()) {
            this.e.a(commandSource, "forceChangePasswordErrorUserHasNotPassword");
            return;
        }
        av.a a2 = this.c.a(av.a.class, "passwordHashingAlgorithm");
        String string = av.a(a2, stringArray[1]);
        at_02.c(string);
        this.e.a(commandSource, "forceChangePasswordSuccessPasswordChanged");
        this.e.a(at_02, "changePasswordSuccessPasswordChanged", new String[0]);
        this.d.b(at_02);
        this.a.a(new UserEvent.ChangePassword(at_02, commandSource));
    }
}

