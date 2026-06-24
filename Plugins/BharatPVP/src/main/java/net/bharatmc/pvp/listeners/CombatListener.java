package net.bharatmc.pvp.listeners;

import net.bharatmc.pvp.BharatPVP;
import net.bharatmc.pvp.arena.CombatManager;
import net.bharatmc.pvp.arena.MapManager;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.entity.EntityExplodeEvent;

public class CombatListener implements Listener {

    private final BharatPVP plugin;
    private final CombatManager combatManager;

    public CombatListener(BharatPVP plugin, CombatManager combatManager) {
        this.plugin = plugin;
        this.combatManager = combatManager;
    }

    @EventHandler
    public void onSafezoneDamage(EntityDamageEvent e) {
        if (!(e.getEntity() instanceof Player player)) return;
        String type = plugin.getServerType();
        if (!"ARENA".equalsIgnoreCase(type) && !"FFA".equalsIgnoreCase(type)) return;

        MapManager.ArenaTemplate template = plugin.getMapManager().getTemplate(player.getWorld().getName());
        if (template != null && template.isInSafeZone(player.getLocation())) {
            e.setCancelled(true);
        }
    }

    @EventHandler
    public void onSafezonePvP(EntityDamageByEntityEvent e) {
        String type = plugin.getServerType();
        if (!"ARENA".equalsIgnoreCase(type) && !"FFA".equalsIgnoreCase(type)) return;
        
        Player attacker = null;
        if (e.getDamager() instanceof Player) {
            attacker = (Player) e.getDamager();
        } else if (e.getDamager() instanceof org.bukkit.entity.Projectile proj && proj.getShooter() instanceof Player) {
            attacker = (Player) proj.getShooter();
        }

        if (attacker == null) return;

        MapManager.ArenaTemplate template = plugin.getMapManager().getTemplate(attacker.getWorld().getName());
        if (template != null && template.isInSafeZone(attacker.getLocation())) {
            e.setCancelled(true);
            attacker.sendMessage("§cYou cannot attack while in the safezone!");
            return;
        }

        if (e.getEntity() instanceof Player victim) {
            if (template != null && template.isInSafeZone(victim.getLocation())) {
                e.setCancelled(true);
                attacker.sendMessage("§cThat player is in the safezone!");
            }
            
            // Attribution logic: If player is damaged by a Crystal or Anchor, tag them
            if (e.getDamager() instanceof org.bukkit.entity.EnderCrystal || e.getDamager() instanceof org.bukkit.entity.TNTPrimed) {
                 // Unfortunately Bukkit doesn't store WHO exploded the crystal easily in this event
                 // But in a DUEL, it's almost certainly the opponent.
                 // In FFA, we use the Combat Tag.
            }
            
            // Tag them anyway for any damage source that involves an attacker
            plugin.getCombatTagManager().tag(victim, attacker);
        }
    }
    
    @EventHandler
    public void onCombatDamage(EntityDamageEvent e) {
        if (!(e.getEntity() instanceof Player victim)) return;
        
        // --- Low Health Tint Animation ---
        // Run 1 tick later so health is updated
        plugin.getServer().getRegionScheduler().runDelayed(plugin, victim.getLocation(), task -> {
            if (victim.isOnline()) {
                updateHealthTint(victim);
            }
        }, 1L);
    }

    @EventHandler
    public void onHeal(org.bukkit.event.entity.EntityRegainHealthEvent e) {
        if (!(e.getEntity() instanceof Player player)) return;
        
        plugin.getServer().getRegionScheduler().runDelayed(plugin, player.getLocation(), task -> {
            if (player.isOnline()) {
                updateHealthTint(player);
            }
        }, 1L);
    }

    private void updateHealthTint(Player player) {
        // 6.0 HP = 3 Hearts
        if (player.getHealth() <= 6.0 && player.getGameMode() == org.bukkit.GameMode.SURVIVAL) {
            net.bharatmc.pvp.utils.AnimationUtils.showLowHealthTint(player, true);
        } else {
            net.bharatmc.pvp.utils.AnimationUtils.showLowHealthTint(player, false);
        }
    }

    @EventHandler
    public void onSpectatorDamage(EntityDamageEvent e) {
        if (e.getEntity() instanceof Player player) {
            if (plugin.getSpectateManager().isSpectating(player.getUniqueId())) {
                e.setCancelled(true);
            }
        }
    }

    @EventHandler
    public void onSpectatorInteract(org.bukkit.event.player.PlayerInteractEvent e) {
        if (plugin.getSpectateManager().isSpectating(e.getPlayer().getUniqueId())) {
            e.setCancelled(true);
        }
    }

    @EventHandler
    public void onCommand(org.bukkit.event.player.PlayerCommandPreprocessEvent e) {
        if (!"ARENA".equalsIgnoreCase(plugin.getServerType())) return;
        
        Player player = e.getPlayer();
        if (combatManager.getMatch(player) != null) {
            String cmd = e.getMessage().split(" ")[0].toLowerCase();
            // BUG-17: allow informational commands during matches
            java.util.Set<String> allowed = java.util.Set.of("/msg", "/r", "/rematch", "/leavematch", "/leavefight", "/forfeit", "/stats", "/viewinv");
            if (!allowed.contains(cmd)) {
                e.setCancelled(true);
                player.sendMessage("\u00a7cYou cannot use this command while in a match!");
            }
        }
    }

    @EventHandler
    public void onPlayerDeath(PlayerDeathEvent e) {
        // Only run death logic if the server is actively an Arena!
        if (!"ARENA".equalsIgnoreCase(plugin.getServerType())) return;

        Player loser = e.getEntity();
        Player winner = loser.getKiller();

        // BUG-04: capture snapshot BEFORE clearing so loser's inventory is saved correctly
        plugin.getCombatManager().captureSnapshot(loser);

        // Standardize the combat experience
        e.setCancelled(true); // Don't show the standard Vanilla death screen
        loser.setHealth(20.0);
        loser.setFoodLevel(20);
        
        // Remove item drops to prevent arena clutter in custom modes
        loser.getInventory().clear();
        loser.getActivePotionEffects().forEach(effect -> loser.removePotionEffect(effect.getType()));

        if (winner == null) {
            // Check combat tags
            java.util.UUID taggerId = plugin.getCombatTagManager().getTagger(loser);
            if (taggerId != null) {
                winner = org.bukkit.Bukkit.getPlayer(taggerId);
            }
            
            // If still null in a DUEL, find the opponent
            if (winner == null) {
                CombatManager.DuelMatch match = combatManager.getMatch(loser);
                if (match != null) {
                    java.util.UUID opponentId = match.p1.equals(loser.getUniqueId()) ? match.p2 : match.p1;
                    winner = org.bukkit.Bukkit.getPlayer(opponentId);
                }
            }
        }

        if (winner != null) {
            // Trigger the Elo Math calculation and end of match sequence
            combatManager.endMatch(winner, loser);
        } else {
            // This should rarely happen in duels, but if it does, forcefully end
            combatManager.endMatch(loser, loser); 
        }
        
        plugin.getCombatTagManager().removeTag(loser);
        net.bharatmc.pvp.utils.AnimationUtils.showLowHealthTint(loser, false);
    }
}
