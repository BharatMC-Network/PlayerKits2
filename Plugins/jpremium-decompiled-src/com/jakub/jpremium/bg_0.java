/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.velocitypowered.api.command.CommandSource
 */
package com.jakub.jpremium;

import com.jakub.jpremium.at_0;
import com.jakub.jpremium.bp;
import com.jakub.jpremium.proxy.api.event.velocity.UserEvent;
import com.jakub.jpremium.velocity.JPremiumVelocity;
import com.velocitypowered.api.command.CommandSource;
import java.time.Instant;

/*
 * Renamed from com.jakub.jpremium.bG
 */
public class bg_0
extends bp {
    public bg_0(JPremiumVelocity jPremiumVelocity) {
        super(jPremiumVelocity, "forceUnregister");
    }

    @Override
    public void a(CommandSource commandSource, at_0 at_02, String ... stringArray) {
        if (stringArray.length != 1) {
            this.e.a(commandSource, "forceUnregisterErrorUsage");
            return;
        }
        if (at_02 == null) {
            this.e.a(commandSource, "forceUnregisterErrorUserNotExist");
            return;
        }
        if (at_02.isBedrock()) {
            this.e.a(commandSource, "forceUnregisterErrorUserBedrock");
            return;
        }
        if (at_02.isPremium()) {
            this.e.a(commandSource, "forceUnregisterErrorUserPremium");
            return;
        }
        if (!at_02.isRegistered()) {
            this.e.a(commandSource, "forceUnregisterErrorUserNotRegistered");
            return;
        }
        at_02.a(false);
        at_02.c((String)null);
        at_02.d(null);
        at_02.b((String)null);
        at_02.a((Instant)null);
        at_02.f(null);
        at_02.b((Instant)null);
        at_02.g(null);
        at_02.c((Instant)null);
        at_02.k(null);
        at_02.i(null);
        this.e.a(commandSource, "forceUnregisterSuccessUnregistered");
        this.e.b(at_02, "unregisterSuccessUnregistered", new String[0]);
        this.d.b(at_02);
        this.a.a(new UserEvent.Unregister(at_02, commandSource));
    }
}

