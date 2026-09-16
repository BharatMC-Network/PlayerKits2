package com.sryel.bharatcore.listeners;

import com.sryel.bharatcore.BharatCore;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.server.ServerListPingEvent;

import java.util.Iterator;

/**
 * Hooks into the server list ping to remove vanished players from the
 * displayed online count and the player sample list.
 *
 * ServerListPingEvent is Iterable<Player> — iterating and removing entries
 * directly reduces both the shown count AND the hover player list.
 * This is the same technique used by Essentials and SuperVanish.
 */
public class ServerListListener implements Listener {

    private final BharatCore plugin;

    public ServerListListener(BharatCore plugin) {
        this.plugin = plugin;
    }

    @SuppressWarnings("removal")
    @EventHandler(priority = EventPriority.HIGHEST)
    public void onServerListPing(org.bukkit.event.server.ServerListPingEvent event) {
        if (!plugin.isModuleEnabled("staff")) return;

        Iterator<org.bukkit.entity.Player> it = event.iterator();
        while (it.hasNext()) {
            org.bukkit.entity.Player p = it.next();
            if (plugin.getStaffManager().isVanished(p.getUniqueId())) {
                it.remove();
            }
        }
    }
}
