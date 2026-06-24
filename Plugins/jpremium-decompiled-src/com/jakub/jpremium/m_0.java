/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.md_5.bungee.api.CommandSender
 */
package com.jakub.jpremium;

import com.jakub.jpremium.at_0;
import com.jakub.jpremium.ay;
import com.jakub.jpremium.bungee.JPremium;
import com.jakub.jpremium.h_0;
import com.jakub.jpremium.proxy.api.event.bungee.UserEvent;
import java.util.UUID;
import net.md_5.bungee.api.CommandSender;

/*
 * Renamed from com.jakub.jpremium.M
 */
public class m_0
extends h_0 {
    public m_0(JPremium jPremium) {
        super(jPremium, "forceCracked");
    }

    @Override
    public void a(CommandSender commandSender, at_0 at_02, String ... stringArray) {
        ay ay2 = this.c.a(ay.class, "uniqueIdsType");
        if (!ay2.b()) {
            this.e.a(commandSender, "forceCrackedErrorFeatureDisabled");
            return;
        }
        if (stringArray.length != 1) {
            this.e.a(commandSender, "forceCrackedErrorUsage");
            return;
        }
        if (at_02 == null) {
            this.e.a(commandSender, "forceCrackedErrorUserNotExist");
            return;
        }
        if (at_02.isBedrock()) {
            this.e.a(commandSender, "forceCrackedErrorUserBedrock");
            return;
        }
        if (!at_02.isPremium()) {
            this.e.a(commandSender, "forceCrackedUserAlreadyCracked");
            return;
        }
        if (!at_02.hasHashedPassword()) {
            this.e.a(commandSender, "forceCrackedUserHasNotPassword");
            return;
        }
        at_02.b((UUID)null);
        this.e.a(commandSender, "forceCrackedSuccessCrackedTurnedOn");
        this.e.b(at_02, "crackedSuccessCrackedTurnedOn", new String[0]);
        this.d.b(at_02);
        this.a.a(new UserEvent.Cracked(at_02, commandSender));
    }
}

