/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.md_5.bungee.api.CommandSender
 *  net.md_5.bungee.api.connection.ProxiedPlayer
 */
package com.jakub.jpremium;

import com.jakub.jpremium.at_0;
import com.jakub.jpremium.av;
import com.jakub.jpremium.bungee.JPremium;
import com.jakub.jpremium.proxy.api.event.bungee.UserEvent;
import com.jakub.jpremium.q;
import java.time.Instant;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.connection.ProxiedPlayer;

/*
 * Renamed from com.jakub.jpremium.G
 */
public class g_0
extends q {
    public g_0(JPremium jPremium) {
        super(jPremium, "unregister");
    }

    @Override
    public void a(ProxiedPlayer proxiedPlayer, at_0 at_02, String[] stringArray) {
        if (at_02.isBedrock()) {
            this.e.a(at_02, "unregisterErrorUserBedrock", new String[0]);
            return;
        }
        if (at_02.isPremium()) {
            this.e.a(at_02, "unregisterErrorUserPremium", new String[0]);
            return;
        }
        if (!at_02.isRegistered()) {
            this.e.a(at_02, "unregisterErrorUserNotRegistered", new String[0]);
            return;
        }
        if (!at_02.isLogged()) {
            this.e.a(at_02, "unregisterErrorUserNotLogged", new String[0]);
            return;
        }
        if (stringArray.length != 1) {
            this.e.a(at_02, "unregisterErrorUsage", new String[0]);
            return;
        }
        if (!av.a(stringArray[0], at_02.getHashedPassword())) {
            this.e.a(at_02, "unregisterErrorWrongPassword", new String[0]);
            return;
        }
        if (at_02.hasVerificationToken()) {
            this.e.a(at_02, "unregisterErrorSecondFactorActivated", new String[0]);
            return;
        }
        this.a(at_02, "unregisterConfirmation", new a(this.a, at_02));
    }

    private static class a
    implements Runnable {
        private final JPremium a;
        private final at_0 b;

        public a(JPremium jPremium, at_0 at_02) {
            this.a = jPremium;
            this.b = at_02;
        }

        @Override
        public void run() {
            this.b.a(false);
            this.b.c((String)null);
            this.b.d(null);
            this.b.b((String)null);
            this.b.a((Instant)null);
            this.b.f(null);
            this.b.b((Instant)null);
            this.b.g(null);
            this.b.c((Instant)null);
            this.b.k(null);
            this.b.i(null);
            this.a.c().b(this.b, "unregisterSuccessUnregistered", new String[0]);
            this.a.j().b(this.b);
            this.a.a(new UserEvent.Unregister(this.b, (CommandSender)this.a.a(this.b)));
        }
    }
}

