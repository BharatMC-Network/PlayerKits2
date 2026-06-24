package com.sryel.bharatkeyall.listeners;

import com.sryel.bharatkeyall.BharatKeyall;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class PlayerJoinListener implements Listener {

    private final BharatKeyall plugin;

    public PlayerJoinListener(BharatKeyall plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        // Run later to ensure online count is updated properly by the server
        Bukkit.getScheduler().runTaskLater(plugin, () -> {
            int online = Bukkit.getOnlinePlayers().size();
            plugin.getKeyallManager().checkMilestones(online);
        }, 20L); // 1 second delay
    }
}
