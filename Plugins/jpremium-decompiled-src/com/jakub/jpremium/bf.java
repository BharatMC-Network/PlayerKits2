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

public class bf
extends ay_0 {
    public bf(JPremiumVelocity jPremiumVelocity) {
        super(jPremiumVelocity, "createPassword");
    }

    @Override
    public void a(Player player, at_0 at_02, String[] stringArray) {
        if (!at_02.isRegistered()) {
            this.e.a(at_02, "createPasswordErrorUserNotRegistered", new String[0]);
            return;
        }
        if (!at_02.isLogged()) {
            this.e.a(at_02, "createPasswordErrorUserNotLogged", new String[0]);
            return;
        }
        if (at_02.hasHashedPassword()) {
            this.e.a(at_02, "createPasswordErrorUserAlreadyHasPassword", new String[0]);
            return;
        }
        boolean bl2 = this.c.b("confirmPassword");
        if (stringArray.length != (bl2 ? 2 : 1)) {
            this.e.a(at_02, "createPasswordErrorUsage", new String[0]);
            return;
        }
        String string = this.c.c("safePasswordPattern");
        av.a a2 = this.c.a(av.a.class, "passwordHashingAlgorithm");
        String string2 = av.a(a2, stringArray[0]);
        if (!stringArray[0].equals(stringArray[bl2 ? 1 : 0])) {
            this.e.a(at_02, "createPasswordErrorDifferentPasswords", new String[0]);
            return;
        }
        if (!stringArray[0].matches(string)) {
            this.e.a(at_02, "createPasswordErrorUnsafePassword", new String[0]);
            return;
        }
        if (stringArray[0].toLowerCase().contains(player.getUsername().toLowerCase())) {
            this.e.a(at_02, "createPasswordErrorPasswordContainsNickname", new String[0]);
            return;
        }
        if (this.a.i().contains(stringArray[0].toLowerCase())) {
            this.e.a(at_02, "createPasswordErrorPasswordTooWeak", new String[0]);
            return;
        }
        at_02.c(string2);
        this.e.a(at_02, "createPasswordSuccessPasswordCreated", new String[0]);
        this.d.b(at_02);
        this.a.a(new UserEvent.CreatePassword(at_02, (CommandSource)player));
    }
}

