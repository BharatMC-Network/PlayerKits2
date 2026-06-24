/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.md_5.bungee.api.connection.ProxiedPlayer
 *  net.md_5.bungee.api.event.TabCompleteEvent
 *  net.md_5.bungee.api.plugin.Listener
 *  net.md_5.bungee.event.EventHandler
 */
package com.jakub.jpremium;

import com.jakub.jpremium.ar;
import com.jakub.jpremium.as_0;
import com.jakub.jpremium.at_0;
import com.jakub.jpremium.bungee.JPremium;
import java.util.List;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import net.md_5.bungee.api.event.TabCompleteEvent;
import net.md_5.bungee.api.plugin.Listener;
import net.md_5.bungee.event.EventHandler;

public class al
implements Listener {
    private final ar a;
    private final as_0 b;

    public al(JPremium jPremium) {
        this.a = jPremium.a();
        this.b = jPremium.k();
    }

    @EventHandler(priority=-64)
    public void a(TabCompleteEvent tabCompleteEvent) {
        if (!tabCompleteEvent.isCancelled()) {
            this.c(tabCompleteEvent);
        }
    }

    @EventHandler(priority=64)
    public void b(TabCompleteEvent tabCompleteEvent) {
        if (!tabCompleteEvent.isCancelled()) {
            this.c(tabCompleteEvent);
        }
    }

    private void c(TabCompleteEvent tabCompleteEvent) {
        ProxiedPlayer proxiedPlayer = (ProxiedPlayer)tabCompleteEvent.getSender();
        at_0 at_02 = this.b.a(proxiedPlayer.getUniqueId()).orElseThrow();
        if (at_02.isLogged()) {
            return;
        }
        List<String> list = this.a.d("logoutUserCommands");
        if (!list.contains(this.d(tabCompleteEvent))) {
            tabCompleteEvent.setCancelled(true);
        }
    }

    private String d(TabCompleteEvent tabCompleteEvent) {
        String string = tabCompleteEvent.getCursor().split(" ")[0];
        return string.length() > 1 ? string.substring(1) : string;
    }
}

