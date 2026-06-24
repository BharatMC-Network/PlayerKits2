/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.velocitypowered.api.event.Subscribe
 *  com.velocitypowered.api.event.player.KickedFromServerEvent
 *  com.velocitypowered.api.event.player.KickedFromServerEvent$Notify
 *  com.velocitypowered.api.event.player.KickedFromServerEvent$RedirectPlayer
 *  com.velocitypowered.api.event.player.KickedFromServerEvent$ServerKickResult
 *  com.velocitypowered.api.proxy.Player
 *  com.velocitypowered.api.proxy.ServerConnection
 *  com.velocitypowered.api.proxy.server.RegisteredServer
 *  net.kyori.adventure.text.Component
 */
package com.jakub.jpremium;

import com.jakub.jpremium.at_0;
import com.jakub.jpremium.velocity.JPremiumVelocity;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.player.KickedFromServerEvent;
import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.api.proxy.ServerConnection;
import com.velocitypowered.api.proxy.server.RegisteredServer;
import java.util.List;
import java.util.Objects;
import net.kyori.adventure.text.Component;

/*
 * Renamed from com.jakub.jpremium.bM
 */
public class bm_0 {
    private final JPremiumVelocity a;

    public bm_0(JPremiumVelocity jPremiumVelocity) {
        this.a = jPremiumVelocity;
    }

    @Subscribe
    public void a(KickedFromServerEvent kickedFromServerEvent) {
        Player player = kickedFromServerEvent.getPlayer();
        at_0 at_02 = this.a.m().a(player.getUniqueId()).orElse(null);
        if (Objects.nonNull(at_02) && at_02.f()) {
            at_02.b(false);
            List<String> list = this.a.a().d("mainServerNames");
            Component component = this.a.c().a("lastServerRedirectionError", player.getUsername(), new String[0]);
            if (player.getCurrentServer().isPresent() && list.contains(((ServerConnection)player.getCurrentServer().get()).getServerInfo().getName())) {
                kickedFromServerEvent.setResult((KickedFromServerEvent.ServerKickResult)KickedFromServerEvent.Notify.create((Component)component));
                return;
            }
            RegisteredServer registeredServer = this.a.d().a(list);
            kickedFromServerEvent.setResult((KickedFromServerEvent.ServerKickResult)KickedFromServerEvent.RedirectPlayer.create((RegisteredServer)registeredServer, (Component)component));
        }
    }
}

