package com.sryel.bharatcore.listeners;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.model.PlayerProfile;
import com.sryel.bharatcore.model.Team;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;

public class DeathListener implements Listener {

    private final BharatCore plugin;

    public DeathListener(BharatCore plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onPlayerDeath(PlayerDeathEvent event) {
        Player victim = event.getEntity();
        Player killer = victim.getKiller();
        Component deathMsg = event.deathMessage();

        // Track location for /back
        plugin.getTeleportManager().setLastLocation(victim.getUniqueId(), victim.getLocation(), "Death");

        // --- Handle Death Message Visibility ---
        if (deathMsg != null) {
            event.deathMessage(null); // Cancel default broadcast
            Component actionBarMsg = deathMsg.decoration(net.kyori.adventure.text.format.TextDecoration.BOLD, net.kyori.adventure.text.format.TextDecoration.State.FALSE);
            for (Player p : Bukkit.getOnlinePlayers()) {
                PlayerProfile profile = plugin.getProfileManager().getProfile(p.getUniqueId());
                if (profile == null || profile.isDeathMessagesEnabled()) {
                    p.sendActionBar(actionBarMsg);
                }
            }
            // Also log to console
            Bukkit.getConsoleSender().sendMessage(actionBarMsg);
        }

        // Update Victim Deaths
        PlayerProfile victimProfile = plugin.getProfileManager().getProfile(victim.getUniqueId());
        if (victimProfile != null) {
            victimProfile.addDeath();
        }
        
        // Update Team Deaths
        if (plugin.getTeamManager() != null) {
            Team victimTeam = plugin.getTeamManager().getTeam(victim.getUniqueId());
            if (victimTeam != null) {
                victimTeam.addDeath();
            }

            // Update Killer Kills
            if (killer != null) {
                PlayerProfile killerProfile = plugin.getProfileManager().getProfile(killer.getUniqueId());
                if (killerProfile != null) {
                    killerProfile.addKill();

                    // 1.21.11 Spear detection
                    try {
                        String item = killer.getInventory().getItemInMainHand().getType().name();
                        if (item.contains("SPEAR")) {
                            killerProfile.addSpearKill();
                        }
                    } catch (Exception ignored) {}
                }
                
                // Update Team Kills
                Team killerTeam = plugin.getTeamManager().getTeam(killer.getUniqueId());
                if (killerTeam != null) {
                    // Prevent boosting if killing own teammate
                    if (victimTeam == null || !victimTeam.getLeader().equals(killerTeam.getLeader())) {
                        killerTeam.addKill();
                        // XP handled by member stats
                    }
                }
            }
        } else if (killer != null) {
            PlayerProfile killerProfile = plugin.getProfileManager().getProfile(killer.getUniqueId());
            if (killerProfile != null) {
                killerProfile.addKill();
                try {
                    String item = killer.getInventory().getItemInMainHand().getType().name();
                    if (item.contains("SPEAR")) {
                        killerProfile.addSpearKill();
                    }
                } catch (Exception ignored) {}
            }
        }
    }
}

