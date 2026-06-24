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
import net.md_5.bungee.api.CommandSender;

/*
 * Renamed from com.jakub.jpremium.O
 */
public class o_0
extends h_0 {
    public o_0(JPremium jPremium) {
        super(jPremium, "forceDeactivateSecondFactor");
    }

    @Override
    public void a(CommandSender commandSender, at_0 at_02, String ... stringArray) {
        if (stringArray.length != 1) {
            this.e.a(commandSender, "forceDeactivateSecondFactorErrorUsage");
            return;
        }
        if (at_02 == null) {
            this.e.a(commandSender, "forceDeactivateSecondFactorErrorUserNotExist");
            return;
        }
        if (at_02.isBedrock()) {
            this.e.a(commandSender, "forceDeactivateSecondFactorErrorUserBedrock");
            return;
        }
        if (at_02.isPremium()) {
            this.e.a(commandSender, "forceDeactivateSecondFactorErrorUserPremium");
            return;
        }
        if (!at_02.isRegistered()) {
            this.e.a(commandSender, "forceDeactivateSecondFactorErrorUserNotRegistered");
            return;
        }
        if (!at_02.hasVerificationToken()) {
            this.e.a(commandSender, "forceDeactivateSecondFactorErrorUserHasNotSecondFactor");
            return;
        }
        at_02.d(null);
        this.e.a(commandSender, "forceDeactivateSecondFactorSuccessSecondFactorDeactivated");
        this.e.a(at_02, "deactivateSecondFactorSuccessSecondFactorDeactivated", new String[0]);
        this.d.b(at_02);
        this.a.a(new UserEvent.DeactivateSecondFactor(at_02, commandSender));
    }
}

