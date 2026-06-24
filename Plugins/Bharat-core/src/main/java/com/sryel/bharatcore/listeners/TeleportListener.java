package com.sryel.bharatcore.listeners;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerRespawnEvent;
import org.bukkit.event.player.PlayerTeleportEvent;

import java.util.Map;

public class TeleportListener implements Listener {

    private final BharatCore plugin;

    public TeleportListener(BharatCore plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public void onDamage(EntityDamageEvent event) {
        if (!(event.getEntity() instanceof Player)) return;
        Player player = (Player) event.getEntity();

        // 1. Teleport Protection (God Mode after TP)
        if (plugin.getTeleportManager().isInvulnerable(player.getUniqueId())) {
            event.setCancelled(true);
            return;
        }

        // 2. Warmup Cancellation (HuskHomes Logic)
        plugin.getTeleportManager().cancelWarmup(player.getUniqueId());
    }

    @EventHandler(priority = EventPriority.HIGH)
    public void onRespawn(PlayerRespawnEvent event) {
        // If respawning at bed or anchor, let vanilla handle it
        if (event.isBedSpawn() || event.isAnchorSpawn()) {
            return;
        }

        boolean forceSpawnIfNoHome = plugin.getConfig().getBoolean("spawn-settings.respawn-at-spawn-if-no-home", true);
        if (forceSpawnIfNoHome) {
            Map<String, Location> homes = plugin.getHomesManager().getHomes(event.getPlayer().getUniqueId());
            if (homes.isEmpty()) {
                Location customSpawn = plugin.getConfigManager().getSpawnLocation();
                if (customSpawn != null) {
                    event.setRespawnLocation(customSpawn);
                } else {
                    event.setRespawnLocation(event.getPlayer().getWorld().getSpawnLocation());
                }
            }
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST)
    public void onJoin(PlayerJoinEvent event) {
        if (!plugin.isModuleEnabled("spawn")) return;
        
        Location spawn = plugin.getConfigManager().getSpawnLocation();
        if (spawn == null) return;
        
        boolean alwaysSpawn = plugin.getConfig().getBoolean("spawn-settings.teleport-on-join", false);
        boolean firstJoinSpawn = plugin.getConfig().getBoolean("spawn-settings.teleport-on-first-join", true);
        
        // Always spawn logic
        if (alwaysSpawn) {
            event.getPlayer().teleport(spawn);
            return;
        }

        // First join spawn logic
        if (firstJoinSpawn && !event.getPlayer().hasPlayedBefore()) {
            event.getPlayer().teleport(spawn);
        }
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onDeath(PlayerDeathEvent event) {
        plugin.getTeleportManager().setLastLocation(event.getEntity().getUniqueId(), event.getEntity().getLocation().clone());
    }

    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void onTeleport(PlayerTeleportEvent event) {
        // Track the 'from' location whenever a player teleports
        // This makes /back work for all teleports (tp, home, warp, etc.)
        plugin.getTeleportManager().setLastLocation(event.getPlayer().getUniqueId(), event.getFrom().clone());
    }
}
