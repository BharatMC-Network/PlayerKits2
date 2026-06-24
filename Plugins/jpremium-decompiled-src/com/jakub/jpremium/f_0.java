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

/*
 * Renamed from com.jakub.jpremium.F
 */
public class f_0
extends q {
    public f_0(JPremium jPremium) {
        super(jPremium, "startSession");
    }

    @Override
    public void a(ProxiedPlayer proxiedPlayer, at_0 at_02, String[] stringArray) {
        if (at_02.isBedrock()) {
            this.e.a(at_02, "startSessionErrorUserBedrock", new String[0]);
            return;
        }
        if (at_02.isPremium()) {
            this.e.a(at_02, "startSessionErrorUserPremium", new String[0]);
            return;
        }
        if (!at_02.isRegistered()) {
            this.e.a(at_02, "startSessionErrorUserNotRegistered", new String[0]);
            return;
        }
        if (!at_02.isLogged()) {
            this.e.a(at_02, "startSessionErrorUserNotLogged", new String[0]);
            return;
        }
        if (at_02.hasSession()) {
            this.e.a(at_02, "startSessionErrorUserHasAlreadySession", new String[0]);
            return;
        }
        if (stringArray.length != 0) {
            this.e.a(at_02, "startSessionErrorUsage", new String[0]);
            return;
        }
        at_02.a(Instant.now().plusSeconds(this.c.a("manuallySessionTime") * 60));
        this.e.a(at_02, "startSessionSuccessSessionStarted", new String[0]);
        this.d.b(at_02);
        this.a.a(new UserEvent.StartSession(at_02, (CommandSender)proxiedPlayer));
    }
}

