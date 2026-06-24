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

public class bq
extends bp {
    public bq(JPremiumVelocity jPremiumVelocity) {
        super(jPremiumVelocity, "forceActivateSecondFactor");
    }

    @Override
    public void a(CommandSource commandSource, at_0 at_02, String ... stringArray) {
        if (stringArray.length != 1) {
            this.e.a(commandSource, "forceActivateSecondFactorErrorUsage");
            return;
        }
        if (at_02 == null) {
            this.e.a(commandSource, "forceActivateSecondFactorErrorUserNotExist");
            return;
        }
        if (at_02.isBedrock()) {
            this.e.a(commandSource, "forceActivateSecondFactorErrorUserBedrock");
            return;
        }
        if (at_02.isPremium()) {
            this.e.a(commandSource, "forceActivateSecondFactorErrorUserPremium");
            return;
        }
        if (!at_02.isRegistered()) {
            this.e.a(commandSource, "forceActivateSecondFactorErrorUserNotRegistered");
            return;
        }
        if (at_02.hasVerificationToken()) {
            this.e.a(commandSource, "forceActivateSecondFactorErrorUserHasAlreadySecondFactor");
            return;
        }
        if (!at_02.g()) {
            this.e.a(commandSource, "forceActivateSecondFactorErrorUserNotRequestedSecondFactor");
            return;
        }
        at_02.d(at_02.l());
        at_02.k(null);
        this.e.a(commandSource, "forceActivateSecondFactorSuccessSecondFactorActivated");
        this.e.a(at_02, "activateSecondFactorSuccessSecondFactorActivated", new String[0]);
        this.d.b(at_02);
        this.a.a(new UserEvent.ActivateSecondFactor(at_02, commandSource));
    }
}

