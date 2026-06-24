/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.md_5.bungee.api.CommandSender
 */
package com.jakub.jpremium;

import com.jakub.jpremium.at_0;
import com.jakub.jpremium.az;
import com.jakub.jpremium.bungee.JPremium;
import com.jakub.jpremium.h_0;
import com.jakub.jpremium.proxy.api.event.bungee.UserEvent;
import java.util.Map;
import net.md_5.bungee.api.CommandSender;

/*
 * Renamed from com.jakub.jpremium.V
 */
public class v_0
extends h_0 {
    public v_0(JPremium jPremium) {
        super(jPremium, "forceRequestPasswordRecovery");
    }

    @Override
    public void a(CommandSender commandSender, at_0 at_02, String ... stringArray) {
        if (stringArray.length != 1) {
            this.e.a(commandSender, "forceRequestPasswordRecoveryErrorUsage");
            return;
        }
        if (at_02 == null) {
            this.e.a(commandSender, "forceRequestPasswordRecoveryErrorUserNotExist");
            return;
        }
        if (!at_02.isRegistered()) {
            this.e.a(commandSender, "forceRequestPasswordRecoveryErrorUserNotRegistered");
            return;
        }
        if (!at_02.hasHashedPassword()) {
            this.e.a(commandSender, "forceRequestPasswordRecoveryErrorUserHasNotPassword");
            return;
        }
        if (!at_02.hasEmailAddress()) {
            this.e.a(commandSender, "forceRequestPasswordRecoveryErrorUserHasNotEmailAddress");
            return;
        }
        String string = az.a();
        at_02.j(string);
        this.e.a(commandSender, "forceRequestPasswordRecoverySuccessRequestedPasswordRecovery");
        this.e.a(at_02, "requestPasswordRecoverySuccessRequestedPasswordRecovery", new String[0]);
        this.d.b(at_02);
        this.a.a(new UserEvent.RecoveryPassword(at_02, commandSender));
        this.a.a(() -> this.e.a(at_02, this.c.c("passwordRecoverySubject"), this.a.h(), Map.of("%code%", string, "%nickname%", at_02.getLastNickname(), "%address%", at_02.getLastAddress())));
    }
}

