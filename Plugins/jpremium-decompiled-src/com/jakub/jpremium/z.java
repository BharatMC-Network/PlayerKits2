/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.md_5.bungee.api.CommandSender
 *  net.md_5.bungee.api.connection.ProxiedPlayer
 */
package com.jakub.jpremium;

import com.jakub.jpremium.at_0;
import com.jakub.jpremium.bungee.JPremium;
import com.jakub.jpremium.proxy.api.event.bungee.UserEvent;
import com.jakub.jpremium.q;
import java.time.Instant;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.connection.ProxiedPlayer;

public class z
extends q {
    public z(JPremium jPremium) {
        super(jPremium, "destroySession");
    }

    @Override
    public void a(ProxiedPlayer proxiedPlayer, at_0 at_02, String[] stringArray) {
        if (at_02.isBedrock()) {
            this.e.a(at_02, "destroySessionErrorUserBedrock", new String[0]);
            return;
        }
        if (at_02.isPremium()) {
            this.e.a(at_02, "destroySessionErrorUserPremium", new String[0]);
            return;
        }
        if (!at_02.isRegistered()) {
            this.e.a(at_02, "destroySessionErrorUserNotRegistered", new String[0]);
            return;
        }
        if (!at_02.isLogged()) {
            this.e.a(at_02, "destroySessionErrorUserNotLogged", new String[0]);
            return;
        }
        if (!at_02.hasSession()) {
            this.e.a(at_02, "destroySessionErrorUserHasNotSession", new String[0]);
            return;
        }
        if (stringArray.length != 0) {
            this.e.a(at_02, "destroySessionErrorUsage", new String[0]);
            return;
        }
        at_02.a((Instant)null);
        this.e.a(at_02, "destroySessionSuccessSessionDestroyed", new String[0]);
        this.d.b(at_02);
        this.a.a(new UserEvent.DestroySession(at_02, (CommandSender)proxiedPlayer));
    }
}

