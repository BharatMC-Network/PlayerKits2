/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.velocitypowered.api.event.Subscribe
 *  com.velocitypowered.api.event.connection.DisconnectEvent
 *  com.velocitypowered.api.proxy.Player
 *  com.velocitypowered.api.proxy.ServerConnection
 *  com.velocitypowered.api.proxy.server.ServerInfo
 */
package com.jakub.jpremium;

import com.jakub.jpremium.ak_0;
import com.jakub.jpremium.as_0;
import com.jakub.jpremium.at_0;
import com.jakub.jpremium.by_0;
import com.jakub.jpremium.bz_0;
import com.jakub.jpremium.velocity.JPremiumVelocity;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.connection.DisconnectEvent;
import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.api.proxy.ServerConnection;
import com.velocitypowered.api.proxy.server.ServerInfo;
import java.util.List;

/*
 * Renamed from com.jakub.jpremium.bL
 */
public class bl_0 {
    private final JPremiumVelocity a;
    private final as_0 b;
    private final bz_0 c;
    private final ak_0 d;
    private final by_0 e;

    public bl_0(JPremiumVelocity jPremiumVelocity) {
        this.a = jPremiumVelocity;
        this.b = jPremiumVelocity.m();
        this.c = jPremiumVelocity.a();
        this.d = jPremiumVelocity.l();
        this.e = jPremiumVelocity.c();
    }

    @Subscribe
    public void a(DisconnectEvent disconnectEvent) {
        Player player = disconnectEvent.getPlayer();
        at_0 at_02 = this.b.a(player.getUniqueId()).orElse(null);
        if (at_02 == null) {
            return;
        }
        this.b.b(at_02);
        if (!at_02.isLogged()) {
            at_02.a(0L);
            at_02.h(null);
            this.e.b(at_02);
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
        ServerConnection serverConnection = player.getCurrentServer().orElse(null);
        if (serverConnection == null) {
            return;
        }
        ServerInfo serverInfo = serverConnection.getServerInfo();
        String string = serverInfo.getName();
        if (!list2.contains(string) && !list.contains(string)) {
            at_02.e(string);
            this.a.a(() -> this.d.b(at_02));
        }
    }
}

