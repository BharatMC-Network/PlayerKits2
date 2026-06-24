/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.velocitypowered.api.proxy.Player
 */
package com.jakub.jpremium;

import com.jakub.jpremium.at_0;
import com.jakub.jpremium.ay_0;
import com.jakub.jpremium.velocity.JPremiumVelocity;
import com.velocitypowered.api.proxy.Player;

public class bc
extends ay_0 {
    public bc(JPremiumVelocity jPremiumVelocity) {
        super(jPremiumVelocity, "confirm");
    }

    @Override
    public void a(Player player, at_0 at_02, String[] stringArray) {
        if (!at_02.b()) {
            this.e.a(at_02, "confirmNotWaiting", new String[0]);
            return;
        }
        at_02.c();
    }
}

