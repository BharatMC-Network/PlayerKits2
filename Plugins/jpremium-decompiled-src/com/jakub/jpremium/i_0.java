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
 * Renamed from com.jakub.jpremium.I
 */
public class i_0
extends h_0 {
    public i_0(JPremium jPremium) {
        super(jPremium, "forceActivateSecondFactor");
    }

    @Override
    public void a(CommandSender commandSender, at_0 at_02, String ... stringArray) {
        if (stringArray.length != 1) {
            this.e.a(commandSender, "forceActivateSecondFactorErrorUsage");
            return;
        }
        if (at_02 == null) {
            this.e.a(commandSender, "forceActivateSecondFactorErrorUserNotExist");
            return;
        }
        if (at_02.isBedrock()) {
            this.e.a(commandSender, "forceActivateSecondFactorErrorUserBedrock");
            return;
        }
        if (at_02.isPremium()) {
            this.e.a(commandSender, "forceActivateSecondFactorErrorUserPremium");
            return;
        }
        if (!at_02.isRegistered()) {
            this.e.a(commandSender, "forceActivateSecondFactorErrorUserNotRegistered");
            return;
        }
        if (at_02.hasVerificationToken()) {
            this.e.a(commandSender, "forceActivateSecondFactorErrorUserHasAlreadySecondFactor");
            return;
        }
        if (!at_02.g()) {
            this.e.a(commandSender, "forceActivateSecondFactorErrorUserNotRequestedSecondFactor");
            return;
        }
        at_02.d(at_02.l());
        at_02.k(null);
        this.e.a(commandSender, "forceActivateSecondFactorSuccessSecondFactorActivated");
        this.e.a(at_02, "activateSecondFactorSuccessSecondFactorActivated", new String[0]);
        this.d.b(at_02);
        this.a.a(new UserEvent.ActivateSecondFactor(at_02, commandSender));
    }
}

