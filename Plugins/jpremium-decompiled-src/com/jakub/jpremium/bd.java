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

public class bd
extends ay_0 {
    public bd(JPremiumVelocity jPremiumVelocity) {
        super(jPremiumVelocity, "confirmPasswordRecovery");
    }

    @Override
    public void a(Player player, at_0 at_02, String[] stringArray) {
        if (!at_02.isRegistered()) {
            this.e.a(at_02, "confirmPasswordRecoveryErrorUserNotRegistered", new String[0]);
            return;
        }
        if (!at_02.h()) {
            this.e.a(at_02, "confirmPasswordRecoveryErrorUserHasNotRecoveryCode", new String[0]);
            return;
        }
        boolean bl2 = this.c.b("confirmPassword");
        if (stringArray.length != (bl2 ? 3 : 2)) {
            this.e.a(at_02, "confirmPasswordRecoveryErrorUsage", new String[0]);
            return;
        }
        if (!stringArray[1].equals(stringArray[bl2 ? 2 : 1])) {
            this.e.a(at_02, "confirmPasswordRecoveryErrorDifferentNewPasswords", new String[0]);
            return;
        }
        String string = this.c.c("safePasswordPattern");
        av.a a2 = this.c.a(av.a.class, "passwordHashingAlgorithm");
        String string2 = av.a(a2, stringArray[1]);
        if (!stringArray[1].matches(string)) {
            this.e.a(at_02, "confirmPasswordRecoveryErrorUnsafeNewPassword", new String[0]);
            return;
        }
        if (stringArray[1].toLowerCase().contains(player.getUsername().toLowerCase())) {
            this.e.a(at_02, "confirmPasswordRecoveryErrorNewPasswordContainsNickname", new String[0]);
            return;
        }
        if (this.a.i().contains(stringArray[1].toLowerCase())) {
            this.e.a(at_02, "confirmPasswordRecoveryErrorPasswordTooWeak", new String[0]);
            return;
        }
        if (!at_02.k().equals(stringArray[0])) {
            this.e.a(at_02, "confirmPasswordRecoveryErrorWrongRecoveryCode", new String[0]);
            return;
        }
        at_02.j(null);
        at_02.c(string2);
        this.e.a(at_02, "confirmPasswordRecoverySuccessConfirmedPasswordRecovery", new String[0]);
        this.d.b(at_02);
        this.a.a(new UserEvent.RecoveryPassword(at_02, (CommandSource)player));
    }
}

