/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.velocitypowered.api.event.PostOrder
 *  com.velocitypowered.api.event.Subscribe
 *  com.velocitypowered.api.event.player.PlayerChatEvent
 *  com.velocitypowered.api.event.player.PlayerChatEvent$ChatResult
 *  com.velocitypowered.api.proxy.Player
 */
package com.jakub.jpremium;

import com.jakub.jpremium.as_0;
import com.jakub.jpremium.at_0;
import com.jakub.jpremium.velocity.JPremiumVelocity;
import com.velocitypowered.api.event.PostOrder;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.player.PlayerChatEvent;
import com.velocitypowered.api.proxy.Player;
import java.util.Objects;

/*
 * Renamed from com.jakub.jpremium.bJ
 */
public class bj_0 {
    private final as_0 a;

    public bj_0(JPremiumVelocity jPremiumVelocity) {
        this.a = jPremiumVelocity.m();
    }

    @Subscribe(order=PostOrder.LATE)
    public void a(PlayerChatEvent playerChatEvent) {
        if (playerChatEvent.getResult().isAllowed()) {
            this.b(playerChatEvent);
        }
    }

    private void b(PlayerChatEvent playerChatEvent) {
        Player player = playerChatEvent.getPlayer();
        at_0 at_02 = this.a.a(player.getUniqueId()).orElse(null);
        if (Objects.isNull(at_02) || !at_02.isLogged()) {
            playerChatEvent.setResult(PlayerChatEvent.ChatResult.denied());
        }
    }
}

