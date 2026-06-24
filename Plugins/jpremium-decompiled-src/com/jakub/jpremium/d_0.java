/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.md_5.bungee.api.CommandSender
 *  net.md_5.bungee.api.connection.ProxiedPlayer
 */
package com.jakub.jpremium;

import com.jakub.jpremium.at_0;
import com.jakub.jpremium.az;
import com.jakub.jpremium.bungee.JPremium;
import com.jakub.jpremium.proxy.api.event.bungee.UserEvent;
import com.jakub.jpremium.q;
import java.util.Map;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.connection.ProxiedPlayer;

/*
 * Renamed from com.jakub.jpremium.D
 */
public class d_0
extends q {
    public d_0(JPremium jPremium) {
        super(jPremium, "requestPasswordRecovery");
    }

    @Override
    public void a(ProxiedPlayer proxiedPlayer, at_0 at_02, String[] stringArray) {
        if (!at_02.isRegistered()) {
            this.e.a(at_02, "requestPasswordRecoveryErrorUserNotRegistered", new String[0]);
            return;
        }
        if (!at_02.hasHashedPassword()) {
            this.e.a(at_02, "requestPasswordRecoveryErrorUserHasNotPassword", new String[0]);
            return;
        }
        if (!at_02.hasEmailAddress()) {
            this.e.a(at_02, "requestPasswordRecoveryErrorUserHasNotEmailAddress", new String[0]);
            return;
        }
        if (stringArray.length != 1) {
            this.e.a(at_02, "requestPasswordRecoveryErrorUsage", new String[0]);
            return;
        }
        if (!at_02.getEmailAddress().equalsIgnoreCase(stringArray[0])) {
            this.e.a(at_02, "requestPasswordRecoveryErrorWrongEmailAddress", new String[0]);
            return;
        }
        if (at_02.h()) {
            this.e.a(at_02, "requestPasswordRecoveryErrorRecoveringDelay", new String[0]);
            return;
        }
        String string = az.a();
        at_02.j(string);
        this.e.a(at_02, "requestPasswordRecoverySuccessRequestedPasswordRecovery", new String[0]);
        this.d.b(at_02);
        this.a.a(new UserEvent.RecoveryPassword(at_02, (CommandSender)proxiedPlayer));
        String string2 = this.c.c("passwordRecoverySubject");
        String string3 = this.a.h();
        this.a.a(() -> this.e.a(at_02, string2, string3, Map.of("%code%", string, "%nickname%", at_02.getLastNickname(), "%address%", at_02.getLastAddress())));
    }
}

