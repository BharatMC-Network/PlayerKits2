/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.velocitypowered.api.event.Subscribe
 *  com.velocitypowered.api.event.player.ServerPreConnectEvent
 *  com.velocitypowered.api.event.player.ServerPreConnectEvent$ServerResult
 *  com.velocitypowered.api.proxy.Player
 *  com.velocitypowered.api.proxy.server.RegisteredServer
 */
package com.jakub.jpremium;

import com.jakub.jpremium.as_0;
import com.jakub.jpremium.at_0;
import com.jakub.jpremium.bz_0;
import com.jakub.jpremium.velocity.JPremiumVelocity;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.player.ServerPreConnectEvent;
import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.api.proxy.server.RegisteredServer;
import java.util.List;
import java.util.Objects;

/*
 * Renamed from com.jakub.jpremium.bT
 */
public class bt_0 {
    private final bz_0 a;
    private final as_0 b;

    public bt_0(JPremiumVelocity jPremiumVelocity) {
        this.a = jPremiumVelocity.a();
        this.b = jPremiumVelocity.m();
    }

    @Subscribe
    public void a(ServerPreConnectEvent serverPreConnectEvent) {
        RegisteredServer registeredServer;
        Player player = serverPreConnectEvent.getPlayer();
        at_0 at_02 = this.b.a(player.getUniqueId()).orElse(null);
        if (Objects.isNull(at_02)) {
            return;
        }
        List<String> list = this.a.d("limboServerNames");
        if (!(at_02.isLogged() || (registeredServer = (RegisteredServer)serverPreConnectEvent.getResult().getServer().orElse(null)) == null || list.isEmpty() || list.contains(registeredServer.getServerInfo().getName()))) {
            serverPreConnectEvent.setResult(ServerPreConnectEvent.ServerResult.denied());
        }
    }
}

