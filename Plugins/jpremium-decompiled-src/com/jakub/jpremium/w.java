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
import com.jakub.jpremium.ay;
import com.jakub.jpremium.bungee.JPremium;
import com.jakub.jpremium.proxy.api.event.bungee.UserEvent;
import com.jakub.jpremium.q;
import java.util.UUID;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.connection.ProxiedPlayer;

public class w
extends q {
    public w(JPremium jPremium) {
        super(jPremium, "cracked");
    }

    @Override
    public void a(ProxiedPlayer proxiedPlayer, at_0 at_02, String[] stringArray) {
        ay ay2 = this.c.a(ay.class, "uniqueIdsType");
        if (!ay2.b()) {
            this.e.a(at_02, "crackedErrorFeatureDisabled", new String[0]);
            return;
        }
        if (at_02.isBedrock()) {
            this.e.a(at_02, "crackedErrorUserBedrock", new String[0]);
            return;
        }
        if (!at_02.isPremium()) {
            this.e.a(at_02, "crackedErrorUserNotPremium", new String[0]);
            return;
        }
        if (!at_02.hasHashedPassword()) {
            this.e.a(at_02, "crackedErrorUserHasNotPassword", new String[0]);
            return;
        }
        if (stringArray.length != 1) {
            this.e.a(at_02, "crackedErrorUsage", new String[0]);
            return;
        }
        if (!av.a(stringArray[0], at_02.getHashedPassword())) {
            this.e.a(at_02, "crackedErrorWrongPassword", new String[0]);
            return;
        }
        this.a(at_02, "crackedConfirmation", new a(this.a, at_02));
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
            this.b.b((UUID)null);
            this.a.c().b(this.b, "crackedSuccessCrackedTurnedOn", new String[0]);
            this.a.j().b(this.b);
            this.a.a(new UserEvent.Cracked(this.b, (CommandSender)this.a.a(this.b)));
        }
    }
}

