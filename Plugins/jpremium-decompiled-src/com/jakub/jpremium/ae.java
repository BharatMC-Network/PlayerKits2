/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.md_5.bungee.api.config.ServerInfo
 *  net.md_5.bungee.api.connection.ProxiedPlayer
 *  net.md_5.bungee.api.connection.Server
 *  net.md_5.bungee.api.event.PlayerDisconnectEvent
 *  net.md_5.bungee.api.plugin.Listener
 *  net.md_5.bungee.event.EventHandler
 */
package com.jakub.jpremium;

import com.jakub.jpremium.ak_0;
import com.jakub.jpremium.aq;
import com.jakub.jpremium.ar;
import com.jakub.jpremium.as_0;
import com.jakub.jpremium.at_0;
import com.jakub.jpremium.bungee.JPremium;
import java.util.List;
import net.md_5.bungee.api.config.ServerInfo;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.connection.Server;
import net.md_5.bungee.api.event.PlayerDisconnectEvent;
import net.md_5.bungee.api.plugin.Listener;
import net.md_5.bungee.event.EventHandler;

public class ae
implements Listener {
    private final JPremium a;
    private final as_0 b;
    private final ar c;
    private final ak_0 d;
    private final aq e;

    public ae(JPremium jPremium) {
        this.a = jPremium;
        this.b = jPremium.k();
        this.c = jPremium.a();
        this.d = jPremium.j();
        this.e = jPremium.c();
    }

    @EventHandler
    public void a(PlayerDisconnectEvent playerDisconnectEvent) {
        ProxiedPlayer proxiedPlayer = playerDisconnectEvent.getPlayer();
        at_0 at_02 = this.b.a(proxiedPlayer.getUniqueId()).orElse(null);
        if (at_02 == null) {
            return;
        }
        this.b.b(at_02);
        if (!at_02.isLogged()) {
            at_02.a(0L);
            at_02.h(null);
        }
        at_02.a(false);
        at_02.k(null);
        at_02.d();
        boolean bl2 = this.c.b("lastServerRedirection");
        if (!bl2) {
            return;
        }
        List<String> list = this.c.d("limboServerNames");
        List<String> list2 = this.c.d("mainServerNames");
        Server server = proxiedPlayer.getServer();
        if (server == null) {
            return;
        }
        ServerInfo serverInfo = server.getInfo();
        String string = serverInfo.getName();
        if (!list2.contains(string) && !list.contains(string)) {
            at_02.e(string);
            this.a.a(() -> this.d.b(at_02));
        }
    }
}

