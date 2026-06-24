/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.md_5.bungee.api.connection.ProxiedPlayer
 */
package com.jakub.jpremium;

import com.jakub.jpremium.at_0;
import com.jakub.jpremium.bungee.JPremium;
import com.jakub.jpremium.q;
import net.md_5.bungee.api.connection.ProxiedPlayer;

public class u
extends q {
    public u(JPremium jPremium) {
        super(jPremium, "confirm");
    }

    @Override
    public void a(ProxiedPlayer proxiedPlayer, at_0 at_02, String[] stringArray) {
        if (!at_02.b()) {
            this.e.a(at_02, "confirmNotWaiting", new String[0]);
            return;
        }
        at_02.c();
    }
}

