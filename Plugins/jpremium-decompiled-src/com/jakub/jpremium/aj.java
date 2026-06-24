/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.md_5.bungee.api.connection.ProxiedPlayer
 *  net.md_5.bungee.api.connection.Server
 *  net.md_5.bungee.api.event.ServerConnectedEvent
 *  net.md_5.bungee.api.plugin.Listener
 *  net.md_5.bungee.event.EventHandler
 */
package com.jakub.jpremium;

import com.jakub.jpremium.ao;
import com.jakub.jpremium.at_0;
import com.jakub.jpremium.bungee.JPremium;
import java.util.Objects;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.connection.Server;
import net.md_5.bungee.api.event.ServerConnectedEvent;
import net.md_5.bungee.api.plugin.Listener;
import net.md_5.bungee.event.EventHandler;

public class aj
implements Listener {
    private final JPremium a;
    private final ao b;

    public aj(JPremium jPremium) {
        this.a = jPremium;
        this.b = jPremium.d();
    }

    @EventHandler
    public void a(ServerConnectedEvent serverConnectedEvent) {
        ProxiedPlayer proxiedPlayer = serverConnectedEvent.getPlayer();
        Server server = serverConnectedEvent.getServer();
        at_0 at_02 = this.a.k().a(proxiedPlayer.getUniqueId()).orElse(null);
        if (Objects.isNull(at_02)) {
            return;
        }
        this.b.a(at_02, server);
    }
}

