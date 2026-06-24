package net.bharatmc.pvp.listeners;

import net.bharatmc.pvp.BharatPVP;
import net.bharatmc.pvp.arena.MapManager;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.player.PlayerRespawnEvent;

public class FFAListener implements Listener {

    private final BharatPVP plugin;

    public FFAListener(BharatPVP plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.MONITOR)
    public void onDamage(EntityDamageByEntityEvent event) {
        if (!(event.getEntity() instanceof Player victim) || !(event.getDamager() instanceof Player attacker)) return;
        
        // We tag them if it's an FFA server or arena
        if ("FFA".equalsIgnoreCase(plugin.getServerType()) || "ARENA".equalsIgnoreCase(plugin.getServerType())) {
            plugin.getCombatTagManager().tag(victim, attacker);
            plugin.getCombatTagManager().tag(attacker, victim);
        }
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onDeath(PlayerDeathEvent event) {
        Player victim = event.getEntity();
        String worldName = victim.getWorld().getName();
        
        // Find if this is an FFA Arena template
        MapManager.ArenaTemplate template = plugin.getMapManager().getTemplate(worldName);
        
        // Multi-Arena FFA check OR Dedicated FFA Server check
        boolean isFFA = (template != null && "FFA".equalsIgnoreCase(template.arenaType)) || 
                        "FFA".equalsIgnoreCase(plugin.getServerType());

        if (isFFA) {
            event.getDrops().clear();
            event.setDroppedExp(0);
            event.setDeathMessage(null);
            
            // Handle killer streak
            Player killer = victim.getKiller();
            boolean wasIndirect = false;

            if (killer == null) {
                // Fallback to combat tagger (indirect: lava, crystal, fall after hit)
                java.util.UUID taggerId = plugin.getCombatTagManager().getTagger(victim);
                if (taggerId != null) {
                    killer = org.bukkit.Bukkit.getPlayer(taggerId);
                    wasIndirect = true;
                }
            }

            if (killer != null && killer != victim) {
                plugin.getFfaManager().incrementStreak(killer);
                killer.setHealth(20);
                // BUG-11: only show [Indirect] when kill was from combat tagger, not direct hit
                String suffix = wasIndirect ? " §8[Indirect]" : "";
                killer.sendMessage("§a§l+1 Kill §7(Streak: " + plugin.getFfaManager().getStreak(killer) + ")" + suffix);
            }

            plugin.getFfaManager().resetStreak(victim);
            plugin.getCombatTagManager().removeTag(victim);
            
            // Auto-Respawn
            plugin.getServer().getRegionScheduler().run(plugin, victim.getLocation(), task -> victim.spigot().respawn());
        }
    }

    @EventHandler
    public void onRespawn(PlayerRespawnEvent event) {
        Player player = event.getPlayer();
        String worldName = event.getRespawnLocation().getWorld().getName();

        MapManager.ArenaTemplate template = plugin.getMapManager().getTemplate(worldName);
        boolean isFFA = (template != null && "FFA".equalsIgnoreCase(template.arenaType)) ||
                        "FFA".equalsIgnoreCase(plugin.getServerType());

        if (isFFA) {
            String kitName = "NoDebuff";
            if (template != null && !template.allowedModes.isEmpty()) {
                kitName = template.allowedModes.get(0);
            }

            // BUG-16: set respawn location first, then apply kit immediately within the event
            // so there is zero window where the player has no items
            if (template != null && template.center != null) {
                event.setRespawnLocation(template.center);
            }

            final String finalKit = kitName;
            // Apply kit in the next tick (respawn event fires before the player is fully in the world)
            plugin.getServer().getGlobalRegionScheduler().run(plugin, t ->
                plugin.getKitManager().applyKit(player, finalKit)
            );
        }
    }

    @EventHandler
    public void onCommand(PlayerCommandPreprocessEvent event) {
        Player player = event.getPlayer();
        if (plugin.getCombatTagManager().isTagged(player)) {
            String cmd = event.getMessage().split(" ")[0].toLowerCase();
            if (cmd.equals("/spawn") || cmd.equals("/lobby") || cmd.equals("/leave") || cmd.equals("/hub")) {
                event.setCancelled(true);
                long left = plugin.getCombatTagManager().getRemainingTime(player) / 1000;
                player.sendMessage("§cYou cannot use escape commands while in combat! (" + left + "s left)");
            }
        }
    }

    @EventHandler
    public void onMove(org.bukkit.event.player.PlayerMoveEvent e) {
        if (e.getFrom().getBlockX() == e.getTo().getBlockX() && e.getFrom().getBlockZ() == e.getTo().getBlockZ()) return;
        
        Player player = e.getPlayer();
        if ("FFA".equalsIgnoreCase(plugin.getServerType()) || "ARENA".equalsIgnoreCase(plugin.getServerType())) {
            if (plugin.getCombatTagManager().isTagged(player)) {
                MapManager.ArenaTemplate template = plugin.getMapManager().getTemplate(player.getWorld().getName());
                if (template != null && template.isInSafeZone(e.getTo())) {
                    // Entry prohibited while tagged
                    e.setCancelled(true);
                    player.sendMessage("§cYou cannot enter the safezone while in combat!");
                }
            }
        }
    }
}
