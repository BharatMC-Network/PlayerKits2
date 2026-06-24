/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.md_5.bungee.api.CommandSender
 */
package com.jakub.jpremium;

import com.jakub.jpremium.at_0;
import com.jakub.jpremium.bungee.JPremium;
import com.jakub.jpremium.h_0;
import com.jakub.jpremium.proxy.api.event.bungee.UserEvent;
import java.time.Instant;
import net.md_5.bungee.api.CommandSender;

/*
 * Renamed from com.jakub.jpremium.Y
 */
public class y_0
extends h_0 {
    public y_0(JPremium jPremium) {
        super(jPremium, "forceUnregister");
    }

    @Override
    public void a(CommandSender commandSender, at_0 at_02, String ... stringArray) {
        if (stringArray.length != 1) {
            this.e.a(commandSender, "forceUnregisterErrorUsage");
            return;
        }
        if (at_02 == null) {
            this.e.a(commandSender, "forceUnregisterErrorUserNotExist");
            return;
        }
        if (at_02.isBedrock()) {
            this.e.a(commandSender, "forceUnregisterErrorUserBedrock");
            return;
        }
        if (at_02.isPremium()) {
            this.e.a(commandSender, "forceUnregisterErrorUserPremium");
            return;
        }
        if (!at_02.isRegistered()) {
            this.e.a(commandSender, "forceUnregisterErrorUserNotRegistered");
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
        this.e.a(commandSender, "forceUnregisterSuccessUnregistered");
        this.e.b(at_02, "unregisterSuccessUnregistered", new String[0]);
        this.d.b(at_02);
        this.a.a(new UserEvent.Unregister(at_02, commandSender));
    }
}

