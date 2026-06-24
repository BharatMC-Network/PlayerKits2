/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.velocitypowered.api.command.CommandSource
 *  com.velocitypowered.api.proxy.Player
 */
package com.jakub.jpremium;

import com.jakub.jpremium.at_0;
import com.jakub.jpremium.av;
import com.jakub.jpremium.ay_0;
import com.jakub.jpremium.proxy.api.event.velocity.UserEvent;
import com.jakub.jpremium.velocity.JPremiumVelocity;
import com.velocitypowered.api.command.CommandSource;
import com.velocitypowered.api.proxy.Player;

/*
 * Renamed from com.jakub.jpremium.aZ
 */
public class az_0
extends ay_0 {
    public az_0(JPremiumVelocity jPremiumVelocity) {
        super(jPremiumVelocity, "activateSecondFactor");
    }

    @Override
    public void a(Player player, at_0 at_02, String[] stringArray) {
        int n2;
        if (at_02.isBedrock()) {
            this.e.a(at_02, "activateSecondFactorErrorUserBedrock", new String[0]);
            return;
        }
        if (at_02.isPremium()) {
            this.e.a(at_02, "activateSecondFactorErrorUserPremium", new String[0]);
            return;
        }
        if (!at_02.isRegistered()) {
            this.e.a(at_02, "activateSecondFactorErrorUserNotRegistered", new String[0]);
            return;
        }
        if (!at_02.isLogged()) {
            this.e.a(at_02, "activateSecondFactorErrorUserNotLogged", new String[0]);
            return;
        }
        if (at_02.hasVerificationToken()) {
            this.e.a(at_02, "activateSecondFactorErrorUserHasAlreadySecondFactor", new String[0]);
            return;
        }
        if (!at_02.g()) {
            this.e.a(at_02, "activateSecondFactorErrorUserNotRequestedSecondFactor", new String[0]);
            return;
        }
        if (stringArray.length != 2) {
            this.e.a(at_02, "activateSecondFactorErrorUsage", new String[0]);
            return;
        }
        if (!av.a(stringArray[0], at_02.getHashedPassword())) {
            this.e.a(at_02, "activateSecondFactorErrorWrongPassword", new String[0]);
            return;
        }
        try {
            n2 = Integer.parseInt(stringArray[1]);
        }
        catch (NumberFormatException numberFormatException) {
            this.e.a(at_02, "activateSecondFactorErrorWrongCode", new String[0]);
            return;
        }
        if (!this.a.f().authorize(at_02.l(), n2)) {
            this.e.a(at_02, "activateSecondFactorErrorWrongCode", new String[0]);
            return;
        }
        at_02.d(at_02.l());
        at_02.k(null);
        this.e.a(at_02, "activateSecondFactorSuccessSecondFactorActivated", new String[0]);
        this.d.b(at_02);
        this.a.a(new UserEvent.ActivateSecondFactor(at_02, (CommandSource)player));
    }
}

