/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.velocitypowered.api.event.Subscribe
 *  com.velocitypowered.api.event.player.PlayerChooseInitialServerEvent
 *  com.velocitypowered.api.proxy.Player
 *  com.velocitypowered.api.proxy.server.RegisteredServer
 */
package com.jakub.jpremium;

import com.jakub.jpremium.as_0;
import com.jakub.jpremium.at_0;
import com.jakub.jpremium.bw_0;
import com.jakub.jpremium.velocity.JPremiumVelocity;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.player.PlayerChooseInitialServerEvent;
import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.api.proxy.server.RegisteredServer;
import java.util.Objects;

/*
 * Renamed from com.jakub.jpremium.bO
 */
public class bo_0 {
    private final as_0 a;
    private final bw_0 b;

    public bo_0(JPremiumVelocity jPremiumVelocity) {
        this.a = jPremiumVelocity.m();
        this.b = jPremiumVelocity.d();
    }

    @Subscribe
    public void a(PlayerChooseInitialServerEvent playerChooseInitialServerEvent) {
        Player player = playerChooseInitialServerEvent.getPlayer();
        at_0 at_02 = this.a.a(player.getUniqueId()).orElse(null);
        if (Objects.isNull(at_02)) {
            return;
        }
        RegisteredServer registeredServer = this.b.b(at_02);
        if (Objects.nonNull(registeredServer)) {
            playerChooseInitialServerEvent.setInitialServer(registeredServer);
        }
    }
}

