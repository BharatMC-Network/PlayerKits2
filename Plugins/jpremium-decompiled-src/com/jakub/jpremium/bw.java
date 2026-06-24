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

public class bw
extends bp {
    public bw(JPremiumVelocity jPremiumVelocity) {
        super(jPremiumVelocity, "forceDeactivateSecondFactor");
    }

    @Override
    public void a(CommandSource commandSource, at_0 at_02, String ... stringArray) {
        if (stringArray.length != 1) {
            this.e.a(commandSource, "forceDeactivateSecondFactorErrorUsage");
            return;
        }
        if (at_02 == null) {
            this.e.a(commandSource, "forceDeactivateSecondFactorErrorUserNotExist");
            return;
        }
        if (at_02.isBedrock()) {
            this.e.a(commandSource, "forceDeactivateSecondFactorErrorUserBedrock");
            return;
        }
        if (at_02.isPremium()) {
            this.e.a(commandSource, "forceDeactivateSecondFactorErrorUserPremium");
            return;
        }
        if (!at_02.isRegistered()) {
            this.e.a(commandSource, "forceDeactivateSecondFactorErrorUserNotRegistered");
            return;
        }
        if (!at_02.hasVerificationToken()) {
            this.e.a(commandSource, "forceDeactivateSecondFactorErrorUserHasNotSecondFactor");
            return;
        }
        at_02.d(null);
        this.e.a(commandSource, "forceDeactivateSecondFactorSuccessSecondFactorDeactivated");
        this.e.a(at_02, "deactivateSecondFactorSuccessSecondFactorDeactivated", new String[0]);
        this.d.b(at_02);
        this.a.a(new UserEvent.DeactivateSecondFactor(at_02, commandSource));
    }
}

