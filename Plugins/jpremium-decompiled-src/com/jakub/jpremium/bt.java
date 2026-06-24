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

public class bt
extends bp {
    public bt(JPremiumVelocity jPremiumVelocity) {
        super(jPremiumVelocity, "forceConfirmPasswordRecovery");
    }

    @Override
    public void a(CommandSource commandSource, at_0 at_02, String ... stringArray) {
        if (stringArray.length != 2) {
            this.e.a(commandSource, "forceConfirmPasswordRecoveryErrorUsage");
            return;
        }
        if (at_02 == null) {
            this.e.a(commandSource, "forceConfirmPasswordRecoveryErrorUserNotExist");
            return;
        }
        if (!at_02.h()) {
            this.e.a(commandSource, "forceConfirmPasswordRecoveryErrorUserHasNotRecoveryCode");
            return;
        }
        av.a a2 = this.c.a(av.a.class, "passwordHashingAlgorithm");
        String string = av.a(a2, stringArray[1]);
        at_02.c(string);
        at_02.j(null);
        this.e.a(commandSource, "forceConfirmPasswordRecoverySuccessConfirmedPasswordRecovery");
        this.e.a(at_02, "confirmPasswordRecoverySuccessConfirmedPasswordRecovery", new String[0]);
        this.d.b(at_02);
        this.a.a(new UserEvent.RecoveryPassword(at_02, commandSource));
    }
}

