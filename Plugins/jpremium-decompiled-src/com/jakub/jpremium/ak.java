/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.md_5.bungee.api.chat.BaseComponent
 *  net.md_5.bungee.api.chat.TextComponent
 *  net.md_5.bungee.api.config.ServerInfo
 *  net.md_5.bungee.api.connection.ProxiedPlayer
 *  net.md_5.bungee.api.event.ServerKickEvent
 *  net.md_5.bungee.api.event.ServerKickEvent$State
 *  net.md_5.bungee.api.plugin.Listener
 *  net.md_5.bungee.event.EventHandler
 */
package com.jakub.jpremium;

import com.jakub.jpremium.ao;
import com.jakub.jpremium.aq;
import com.jakub.jpremium.ar;
import com.jakub.jpremium.as_0;
import com.jakub.jpremium.at_0;
import com.jakub.jpremium.bungee.JPremium;
import java.util.List;
import java.util.Objects;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.config.ServerInfo;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.event.ServerKickEvent;
import net.md_5.bungee.api.plugin.Listener;
import net.md_5.bungee.event.EventHandler;

public class ak
implements Listener {
    private final ar a;
    private final as_0 b;
    private final aq c;
    private final ao d;

    public ak(JPremium jPremium) {
        this.a = jPremium.a();
        this.b = jPremium.k();
        this.c = jPremium.c();
        this.d = jPremium.d();
    }

    @EventHandler
    public void a(ServerKickEvent serverKickEvent) {
        boolean bl2 = this.a.b("disconnectRedirection");
        if (!bl2) {
            return;
        }
        ProxiedPlayer proxiedPlayer = serverKickEvent.getPlayer();
        at_0 at_02 = this.b.a(proxiedPlayer.getUniqueId()).orElse(null);
        if (Objects.isNull(at_02)) {
            return;
        }
        ServerKickEvent.State state = serverKickEvent.getState();
        BaseComponent[] baseComponentArray = serverKickEvent.getKickReasonComponent();
        ServerInfo serverInfo = serverKickEvent.getKickedFrom();
        String string = serverInfo.getName();
        if (!proxiedPlayer.isConnected() || !state.equals((Object)ServerKickEvent.State.CONNECTED)) {
            return;
        }
        List<String> list = this.a.d("limboServerNames");
        List<String> list2 = this.a.d("mainServerNames");
        list.remove(string);
        list2.remove(string);
        ServerInfo serverInfo2 = this.d.a(at_02.isLogged() ? list2 : list);
        if (serverInfo2 != null) {
            serverKickEvent.setCancelServer(serverInfo2);
            serverKickEvent.setCancelled(true);
            this.c.d(at_02, "disconnectRedirection", "%reason%", TextComponent.toLegacyText((BaseComponent[])baseComponentArray));
        }
    }
}

