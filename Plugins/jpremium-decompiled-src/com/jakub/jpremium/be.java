/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.velocitypowered.api.command.CommandSource
 *  com.velocitypowered.api.proxy.Player
 */
package com.jakub.jpremium;

import com.jakub.jpremium.at_0;
import com.jakub.jpremium.av;
import com.jakub.jpremium.ay;
import com.jakub.jpremium.ay_0;
import com.jakub.jpremium.proxy.api.event.velocity.UserEvent;
import com.jakub.jpremium.velocity.JPremiumVelocity;
import com.velocitypowered.api.command.CommandSource;
import com.velocitypowered.api.proxy.Player;
import java.util.UUID;

public class be
extends ay_0 {
    public be(JPremiumVelocity jPremiumVelocity) {
        super(jPremiumVelocity, "cracked");
    }

    @Override
    public void a(Player player, at_0 at_02, String[] stringArray) {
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
        this.a(at_02, "crackedConfirmation", () -> {
            at_02.b((UUID)null);
            this.e.b(at_02, "crackedSuccessCrackedTurnedOn", new String[0]);
            this.d.b(at_02);
            this.a.a(new UserEvent.Cracked(at_02, (CommandSource)player));
        });
    }
}

