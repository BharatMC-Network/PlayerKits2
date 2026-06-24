package com.sryel.bharatcore.manager;

import com.sryel.bharatcore.BharatCore;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.*;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class AFKManager implements Listener {

    private final BharatCore plugin;
    private final Map<UUID, Long> lastActivity;
    private final long afkThresholdMillis;

    public AFKManager(BharatCore plugin) {
        this.plugin = plugin;
        this.lastActivity = new ConcurrentHashMap<>();
        this.afkThresholdMillis = plugin.getConfig().getLong("teleport-settings.playtime-afk-threshold", 300) * 1000L;
        
        Bukkit.getPluginManager().registerEvents(this, plugin);
    }

    public boolean isAFK(UUID uuid) {
        long last = lastActivity.getOrDefault(uuid, System.currentTimeMillis());
        return (System.currentTimeMillis() - last) > afkThresholdMillis;
    }

    public void updateActivity(UUID uuid) {
        lastActivity.put(uuid, System.currentTimeMillis());
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onMove(PlayerMoveEvent event) {
        if (event.getFrom().getBlockX() != event.getTo().getBlockX() || 
            event.getFrom().getBlockZ() != event.getTo().getBlockZ() || 
            event.getFrom().getBlockY() != event.getTo().getBlockY()) {
            updateActivity(event.getPlayer().getUniqueId());
        }
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onChat(AsyncPlayerChatEvent event) {
        updateActivity(event.getPlayer().getUniqueId());
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onInteract(PlayerInteractEvent event) {
        updateActivity(event.getPlayer().getUniqueId());
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onJoin(PlayerJoinEvent event) {
        updateActivity(event.getPlayer().getUniqueId());
    }

    @EventHandler
    public void onQuit(PlayerQuitEvent event) {
        lastActivity.remove(event.getPlayer().getUniqueId());
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onBreak(BlockBreakEvent event) {
        updateActivity(event.getPlayer().getUniqueId());
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onPlace(BlockPlaceEvent event) {
        updateActivity(event.getPlayer().getUniqueId());
    }
}
