/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.velocitypowered.api.command.CommandSource
 */
package com.jakub.jpremium;

import com.jakub.jpremium.at_0;
import com.jakub.jpremium.ay;
import com.jakub.jpremium.bp;
import com.jakub.jpremium.proxy.api.event.velocity.UserEvent;
import com.jakub.jpremium.velocity.JPremiumVelocity;
import com.velocitypowered.api.command.CommandSource;
import java.util.UUID;

public class bu
extends bp {
    public bu(JPremiumVelocity jPremiumVelocity) {
        super(jPremiumVelocity, "forceCracked");
    }

    @Override
    public void a(CommandSource commandSource, at_0 at_02, String ... stringArray) {
        ay ay2 = this.c.a(ay.class, "uniqueIdsType");
        if (!ay2.b()) {
            this.e.a(commandSource, "forceCrackedErrorFeatureDisabled");
            return;
        }
        if (stringArray.length != 1) {
            this.e.a(commandSource, "forceCrackedErrorUsage");
            return;
        }
        if (at_02 == null) {
            this.e.a(commandSource, "forceCrackedErrorUserNotExist");
            return;
        }
        if (at_02.isBedrock()) {
            this.e.a(commandSource, "forceCrackedErrorUserBedrock");
            return;
        }
        if (!at_02.isPremium()) {
            this.e.a(commandSource, "forceCrackedUserAlreadyCracked");
            return;
        }
        if (!at_02.hasHashedPassword()) {
            this.e.a(commandSource, "forceCrackedUserHasNotPassword");
            return;
        }
        at_02.b((UUID)null);
        this.e.a(commandSource, "forceCrackedSuccessCrackedTurnedOn");
        this.e.b(at_02, "crackedSuccessCrackedTurnedOn", new String[0]);
        this.d.b(at_02);
        this.a.a(new UserEvent.Cracked(at_02, commandSource));
    }
}

