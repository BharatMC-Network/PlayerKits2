/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.md_5.bungee.api.config.ServerInfo
 *  net.md_5.bungee.api.connection.ProxiedPlayer
 *  net.md_5.bungee.api.event.ServerConnectEvent
 *  net.md_5.bungee.api.event.ServerConnectEvent$Reason
 *  net.md_5.bungee.api.plugin.Listener
 *  net.md_5.bungee.event.EventHandler
 */
package com.jakub.jpremium;

import com.jakub.jpremium.ao;
import com.jakub.jpremium.ar;
import com.jakub.jpremium.as_0;
import com.jakub.jpremium.at_0;
import com.jakub.jpremium.bungee.JPremium;
import java.util.List;
import java.util.Objects;
import net.md_5.bungee.api.config.ServerInfo;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.event.ServerConnectEvent;
import net.md_5.bungee.api.plugin.Listener;
import net.md_5.bungee.event.EventHandler;

public class ai
implements Listener {
    private final ar a;
    private final ao b;
    private final as_0 c;

    public ai(JPremium jPremium) {
        this.a = jPremium.a();
        this.b = jPremium.d();
        this.c = jPremium.k();
    }

    @EventHandler(priority=64)
    public void a(ServerConnectEvent serverConnectEvent) {
        ProxiedPlayer proxiedPlayer = serverConnectEvent.getPlayer();
        at_0 at_02 = this.c.a(proxiedPlayer.getUniqueId()).orElse(null);
        if (Objects.isNull(at_02)) {
            return;
        }
        ServerConnectEvent.Reason reason = serverConnectEvent.getReason();
        ServerInfo serverInfo = serverConnectEvent.getTarget();
        String string = serverInfo.getName();
        List<String> list = this.a.d("limboServerNames");
        if (reason.equals((Object)ServerConnectEvent.Reason.JOIN_PROXY) || reason.equals((Object)ServerConnectEvent.Reason.LOBBY_FALLBACK) || reason.equals((Object)ServerConnectEvent.Reason.UNKNOWN)) {
            ServerInfo serverInfo2 = this.b.a(at_02, serverInfo);
            if (Objects.nonNull(serverInfo2)) {
                serverConnectEvent.setTarget(serverInfo2);
            }
            return;
        }
        if (!(at_02.isLogged() || list.isEmpty() || list.contains(string))) {
            serverConnectEvent.setCancelled(true);
        }
    }
}

