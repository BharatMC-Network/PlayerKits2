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
import com.jakub.jpremium.az;
import com.jakub.jpremium.proxy.api.event.velocity.UserEvent;
import com.jakub.jpremium.velocity.JPremiumVelocity;
import com.velocitypowered.api.command.CommandSource;
import com.velocitypowered.api.proxy.Player;

public class ba
extends ay_0 {
    public ba(JPremiumVelocity jPremiumVelocity) {
        super(jPremiumVelocity, "changeEmailAddress");
    }

    @Override
    public void a(Player player, at_0 at_02, String[] stringArray) {
        if (!at_02.isRegistered()) {
            this.e.a(at_02, "changeEmailAddressErrorUserNotRegistered", new String[0]);
            return;
        }
        if (!at_02.isLogged()) {
            this.e.a(at_02, "changeEmailAddressErrorUserNotLogged", new String[0]);
            return;
        }
        if (!at_02.hasHashedPassword()) {
            this.e.a(at_02, "changeEmailAddressErrorUserHasNotPassword", new String[0]);
            return;
        }
        if (stringArray.length != 2) {
            this.e.a(at_02, "changeEmailAddressErrorUsage", new String[0]);
            return;
        }
        if (!av.a(stringArray[0], at_02.getHashedPassword())) {
            this.e.a(at_02, "changeEmailAddressErrorWrongPassword", new String[0]);
            return;
        }
        if (!az.b.matcher(stringArray[1]).matches()) {
            this.e.a(at_02, "changeEmailAddressErrorWrongEmailAddress", new String[0]);
            return;
        }
        at_02.b(stringArray[1]);
        this.e.a(at_02, "changeEmailAddressSuccessEmailAddressChanged", new String[0]);
        this.d.b(at_02);
        this.a.a(new UserEvent.ChangeEmailAddress(at_02, (CommandSource)player));
    }
}

