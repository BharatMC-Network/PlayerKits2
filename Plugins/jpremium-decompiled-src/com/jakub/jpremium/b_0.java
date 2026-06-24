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
import com.jakub.jpremium.proxy.api.resolver.Profile;
import com.jakub.jpremium.proxy.api.resolver.ResolverException;
import com.jakub.jpremium.q;
import java.time.Instant;
import java.util.UUID;
import net.md_5.bungee.api.CommandSender;
import net.md_5.bungee.api.connection.ProxiedPlayer;

/*
 * Renamed from com.jakub.jpremium.B
 */
public class b_0
extends q {
    public b_0(JPremium jPremium) {
        super(jPremium, "premium");
    }

    @Override
    public void a(ProxiedPlayer proxiedPlayer, at_0 at_02, String[] stringArray) {
        UUID uUID;
        ay ay2 = this.c.a(ay.class, "uniqueIdsType");
        if (!ay2.b()) {
            this.e.a(at_02, "premiumErrorFeatureDisabled", new String[0]);
            return;
        }
        if (at_02.isBedrock()) {
            this.e.a(at_02, "premiumErrorUserBedrock", new String[0]);
            return;
        }
        if (at_02.isPremium()) {
            this.e.a(at_02, "premiumErrorUserAlreadyPremium", new String[0]);
            return;
        }
        if (!at_02.isRegistered()) {
            this.e.a(at_02, "premiumErrorUserNotRegistered", new String[0]);
            return;
        }
        if (!at_02.isLogged()) {
            this.e.a(at_02, "premiumErrorUserNotLogged", new String[0]);
            return;
        }
        if (stringArray.length != 1) {
            this.e.a(at_02, "premiumErrorUsage", new String[0]);
            return;
        }
        if (!av.a(stringArray[0], at_02.getHashedPassword())) {
            this.e.a(at_02, "premiumErrorWrongPassword", new String[0]);
            return;
        }
        if (at_02.hasVerificationToken()) {
            this.e.a(at_02, "premiumErrorSecondFactorActivated", new String[0]);
            return;
        }
        try {
            uUID = this.g.fetchProfile(proxiedPlayer.getName()).map(Profile::id).orElse(null);
        }
        catch (ResolverException resolverException) {
            this.e.a(at_02, "premiumErrorServersDown", new String[0]);
            return;
        }
        if (uUID == null) {
            this.e.a(at_02, "premiumErrorUserNotPremium", new String[0]);
            return;
        }
        at_0 at_03 = this.d.b(uUID).orElse(null);
        if (at_03 != null) {
            this.e.a(at_02, "premiumErrorUserAlreadyExists", new String[0]);
            return;
        }
        this.a(at_02, "premiumConfirmation", new a(this.a, at_02, uUID));
    }

    private static class a
    implements Runnable {
        private final JPremium a;
        private final at_0 b;
        private final UUID c;

        public a(JPremium jPremium, at_0 at_02, UUID uUID) {
            this.a = jPremium;
            this.b = at_02;
            this.c = uUID;
        }

        @Override
        public void run() {
            this.b.b(this.c);
            this.b.d(null);
            this.b.a((Instant)null);
            this.a.c().b(this.b, "premiumSuccessPremiumTurnedOn", new String[0]);
            this.a.j().b(this.b);
            this.a.a(new UserEvent.Premium(this.b, (CommandSender)this.a.a(this.b)));
        }
    }
}

