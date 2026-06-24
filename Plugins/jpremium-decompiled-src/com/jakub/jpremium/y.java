/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.md_5.bungee.api.CommandSender
 *  net.md_5.bungee.api.connection.ProxiedPlayer
 */
package com.jakub.jpremium;

import com.jakub.jpremium.at_0;
import com.jakub.jpremium.av;
import com.jakub.jpremium.bungee.JPremium;
import com.jakub.jpremium.proxy.api.event.bungee.UserEvent;
import com.jakub.jpremium.q;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.connection.ProxiedPlayer;

public class y
extends q {
    public y(JPremium jPremium) {
        super(jPremium, "deactivateSecondFactor");
    }

    @Override
    public void a(ProxiedPlayer proxiedPlayer, at_0 at_02, String[] stringArray) {
        int n2;
        if (at_02.isBedrock()) {
            this.e.a(at_02, "deactivateSecondFactorErrorUserBedrock", new String[0]);
            return;
        }
        if (at_02.isPremium()) {
            this.e.a(at_02, "deactivateSecondFactorErrorUserPremium", new String[0]);
            return;
        }
        if (!at_02.isRegistered()) {
            this.e.a(at_02, "deactivateSecondFactorErrorUserNotRegistered", new String[0]);
            return;
        }
        if (!at_02.isLogged()) {
            this.e.a(at_02, "deactivateSecondFactorErrorUserNotLogged", new String[0]);
            return;
        }
        if (!at_02.hasVerificationToken()) {
            this.e.a(at_02, "deactivateSecondFactorErrorUserHasNotSecondFactor", new String[0]);
            return;
        }
        if (stringArray.length != 2) {
            this.e.a(at_02, "deactivateSecondFactorErrorUsage", new String[0]);
            return;
        }
        if (!av.a(stringArray[0], at_02.getHashedPassword())) {
            this.e.a(at_02, "deactivateSecondFactorErrorWrongPassword", new String[0]);
            return;
        }
        try {
            n2 = Integer.parseInt(stringArray[1]);
        }
        catch (NumberFormatException numberFormatException) {
            this.e.a(at_02, "deactivateSecondFactorErrorWrongCode", new String[0]);
            return;
        }
        if (!this.a.f().authorize(at_02.getVerificationToken(), n2)) {
            this.e.a(at_02, "deactivateSecondFactorErrorWrongCode", new String[0]);
            return;
        }
        at_02.d(null);
        this.e.a(at_02, "deactivateSecondFactorSuccessSecondFactorDeactivated", new String[0]);
        this.d.b(at_02);
        this.a.a(new UserEvent.DeactivateSecondFactor(at_02, (CommandSender)proxiedPlayer));
    }
}

