/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.velocitypowered.api.command.CommandSource
 */
package com.jakub.jpremium;

import com.jakub.jpremium.at_0;
import com.jakub.jpremium.az;
import com.jakub.jpremium.bp;
import com.jakub.jpremium.proxy.api.event.velocity.UserEvent;
import com.jakub.jpremium.velocity.JPremiumVelocity;
import com.velocitypowered.api.command.CommandSource;
import java.util.Map;

/*
 * Renamed from com.jakub.jpremium.bD
 */
public class bd_0
extends bp {
    public bd_0(JPremiumVelocity jPremiumVelocity) {
        super(jPremiumVelocity, "forceRequestPasswordRecovery");
    }

    @Override
    public void a(CommandSource commandSource, at_0 at_02, String ... stringArray) {
        if (stringArray.length != 1) {
            this.e.a(commandSource, "forceRequestPasswordRecoveryErrorUsage");
            return;
        }
        if (at_02 == null) {
            this.e.a(commandSource, "forceRequestPasswordRecoveryErrorUserNotExist");
            return;
        }
        if (!at_02.isRegistered()) {
            this.e.a(commandSource, "forceRequestPasswordRecoveryErrorUserNotRegistered");
            return;
        }
        if (!at_02.hasHashedPassword()) {
            this.e.a(commandSource, "forceRequestPasswordRecoveryErrorUserHasNotPassword");
            return;
        }
        if (!at_02.hasEmailAddress()) {
            this.e.a(commandSource, "forceRequestPasswordRecoveryErrorUserHasNotEmailAddress");
            return;
        }
        String string = az.a();
        at_02.j(string);
        this.e.a(commandSource, "forceRequestPasswordRecoverySuccessRequestedPasswordRecovery");
        this.e.a(at_02, "requestPasswordRecoverySuccessRequestedPasswordRecovery", new String[0]);
        this.d.b(at_02);
        this.a.a(new UserEvent.RecoveryPassword(at_02, commandSource));
        String string2 = this.c.c("passwordRecoverySubject");
        String string3 = this.a.j();
        this.a.a(() -> this.e.a(at_02, string2, string3, Map.of("%code%", string, "%nickname%", at_02.getLastNickname(), "%address%", at_02.getLastAddress())));
    }
}

