/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.velocitypowered.api.event.Subscribe
 *  com.velocitypowered.api.event.player.ServerPostConnectEvent
 *  com.velocitypowered.api.proxy.Player
 */
package com.jakub.jpremium;

import com.jakub.jpremium.as_0;
import com.jakub.jpremium.at_0;
import com.jakub.jpremium.bw_0;
import com.jakub.jpremium.by_0;
import com.jakub.jpremium.velocity.JPremiumVelocity;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.player.ServerPostConnectEvent;
import com.velocitypowered.api.proxy.Player;
import java.util.Objects;

/*
 * Renamed from com.jakub.jpremium.bS
 */
public class bs_0 {
    private final as_0 a;
    private final bw_0 b;
    private final by_0 c;

    public bs_0(JPremiumVelocity jPremiumVelocity) {
        this.a = jPremiumVelocity.m();
        this.b = jPremiumVelocity.d();
        this.c = jPremiumVelocity.c();
    }

    @Subscribe
    public void a(ServerPostConnectEvent serverPostConnectEvent) {
        Player player = serverPostConnectEvent.getPlayer();
        at_0 at_02 = this.a.a(player.getUniqueId()).orElse(null);
        if (Objects.isNull(at_02)) {
            return;
        }
        if (at_02.f()) {
            at_02.b(false);
            this.c.a(at_02, "lastServerRedirection", new String[0]);
        }
        this.b.a(at_02, player);
    }
}

