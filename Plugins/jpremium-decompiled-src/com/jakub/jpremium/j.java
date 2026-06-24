/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.destroystokyo.paper.event.player.PlayerHandshakeEvent
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.EventPriority
 *  org.bukkit.event.Listener
 *  org.bukkit.plugin.Plugin
 */
package com.jakub.jpremium;

import com.destroystokyo.paper.event.player.PlayerHandshakeEvent;
import com.jakub.jpremium.b;
import com.jakub.jpremium.h;
import java.util.logging.Logger;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

public class j
implements Listener {
    private final b a;
    private final h b;

    private j(Logger logger, b b2) {
        this.a = b2;
        this.b = new h(logger, b2);
    }

    public static void a(Plugin plugin, Logger logger, b b2) {
        plugin.getServer().getPluginManager().registerEvents((Listener)new j(logger, b2), plugin);
    }

    @EventHandler(priority=EventPriority.LOW)
    public void a(PlayerHandshakeEvent playerHandshakeEvent) {
        String string = playerHandshakeEvent.getOriginalHandshake();
        h.a a2 = this.b.a(string);
        if (a2.d()) {
            playerHandshakeEvent.setServerHostname("");
            playerHandshakeEvent.setUniqueId(a2.a());
            playerHandshakeEvent.setSocketAddressHostname(a2.b());
            playerHandshakeEvent.setPropertiesJson(a2.c());
        } else {
            playerHandshakeEvent.setFailed(true);
            playerHandshakeEvent.setFailMessage(this.a.e());
        }
    }
}

