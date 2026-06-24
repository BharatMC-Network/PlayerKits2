package com.sryel.bharatcore.listeners;

import com.sryel.bharatcore.BharatCore;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

public class NickListener implements Listener {

    private final BharatCore plugin;

    public NickListener(BharatCore plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onJoin(org.bukkit.event.player.PlayerJoinEvent event) {
        if (!plugin.isModuleEnabled("staff")) return;
        
        // Give time for profile to load
        com.sryel.bharatcore.utils.SchedulerUtil.runEntityDelayed(event.getPlayer(), () -> {
            plugin.getNickManager().applyNickOnJoin(event.getPlayer());
        }, 10L);
    }

    @EventHandler
    public void onQuit(org.bukkit.event.player.PlayerQuitEvent event) {
        plugin.getNickManager().handleLogout(event.getPlayer());
    }
}
