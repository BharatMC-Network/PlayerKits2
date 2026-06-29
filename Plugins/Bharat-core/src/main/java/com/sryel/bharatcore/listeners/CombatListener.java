package com.sryel.bharatcore.listeners;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.util.Vector;

public class CombatListener implements Listener {

    private final BharatCore plugin;

    public CombatListener(BharatCore plugin) {
        this.plugin = plugin;
    }

    // High priority to ensure we only tag if the event wasn't cancelled by WorldGuard/Lands
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public void onDamage(EntityDamageByEntityEvent event) {
        if (!(event.getEntity() instanceof Player victim)) return;

        Player attacker = null;

        if (event.getDamager() instanceof Player p) {
            attacker = p;
        } else if (event.getDamager() instanceof Projectile proj) {
            if (proj.getShooter() instanceof Player p) {
                attacker = p;
            }
        }

        if (attacker == null || attacker.equals(victim)) return;

        // Two-hit rule for God Mode players
        if (plugin.getGodManager() != null && plugin.getGodManager().isGod(attacker.getUniqueId())) {
            long lastHit = plugin.getGodManager().getLastHitTime(attacker.getUniqueId());
            long now = System.currentTimeMillis();
            
            if (now - lastHit <= 10000) {
                // Second hit! Disable God mode and allow combat.
                plugin.getGodManager().disableGodMode(attacker);
                CC.send(attacker, "<red>You entered combat! God mode disabled.");
                plugin.getGodManager().clearHitTime(attacker.getUniqueId());
                // Fallthrough to combat tagging
            } else {
                // First hit! Cancel damage and warn.
                event.setCancelled(true);
                plugin.getGodManager().recordHitTime(attacker.getUniqueId());
                CC.send(attacker, "<red>You are in God Mode! Hit again within 10s to disable God Mode and enter PvP.");
                return; // Do not tag
            }
        }

        // Tag both players
        plugin.getCombatManager().tag(attacker, victim);
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onQuit(PlayerQuitEvent event) {
        Player player = event.getPlayer();
        if (plugin.getCombatManager().isInCombat(player.getUniqueId())) {
            // Combat Logged
            plugin.getCombatManager().untagGlobally(player);
            player.setHealth(0.0); // Kill them instantly
            
            // Broadcast death to action bars instead of chat
            String message = "<red>☠ " + player.getName() + " <gray>logged out in combat!";
            for (Player p : Bukkit.getOnlinePlayers()) {
                CC.sendActionBar(p, message);
            }
        }
    }

    @EventHandler
    public void onDeath(PlayerDeathEvent event) {
        Player player = event.getEntity();
        if (plugin.getCombatManager().isInCombat(player.getUniqueId())) {
            plugin.getCombatManager().untagGlobally(player);
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onMove(PlayerMoveEvent event) {
        Location from = event.getFrom();
        Location to = event.getTo();
        
        if (to == null) return;
        if (from.getBlockX() == to.getBlockX() && from.getBlockY() == to.getBlockY() && from.getBlockZ() == to.getBlockZ()) {
            return; // Only care about block changes
        }

        Player player = event.getPlayer();
        if (plugin.getCombatManager().isInCombat(player.getUniqueId())) {
            if (plugin.getWorldGuardHook() != null && plugin.getWorldGuardHook().isEnabled()) {
                if (!plugin.getWorldGuardHook().isPvpAllowed(to)) {
                    // They are trying to enter a safezone while in combat!
                    event.setCancelled(true);
                    
                    // Knockback calculation
                    Vector direction = from.toVector().subtract(to.toVector()).normalize().multiply(0.5);
                    direction.setY(0.2); // slight hop
                    player.setVelocity(direction);
                    
                    CC.send(player, "<red>You cannot enter a safezone while in combat!");
                }
            }
        }
    }

    @EventHandler(ignoreCancelled = true)
    public void onTeleport(PlayerTeleportEvent event) {
        Player player = event.getPlayer();
        if (plugin.getCombatManager().isInCombat(player.getUniqueId())) {
            // If they are enderpearling into a safezone
            if (event.getCause() == PlayerTeleportEvent.TeleportCause.ENDER_PEARL || event.getCause() == PlayerTeleportEvent.TeleportCause.CHORUS_FRUIT) {
                if (plugin.getWorldGuardHook() != null && plugin.getWorldGuardHook().isEnabled()) {
                    if (!plugin.getWorldGuardHook().isPvpAllowed(event.getTo())) {
                        event.setCancelled(true);
                        CC.send(player, "<red>You cannot teleport into a safezone while in combat!");
                    }
                }
            }
        }
    }
}
