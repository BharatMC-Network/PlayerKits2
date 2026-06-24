package net.bharatmc.pvp.ffa;

import net.bharatmc.pvp.BharatPVP;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class FFAManager {

    private final BharatPVP plugin;
    private final Map<UUID, Integer> killstreaks = new HashMap<>();

    public FFAManager(BharatPVP plugin) {
        this.plugin = plugin;
    }

    public void joinFFA(Player player, String arenaName) {
        net.bharatmc.pvp.arena.MapManager.ArenaTemplate template = plugin.getMapManager().getTemplate(arenaName);
        if (template == null) {
            player.sendMessage("§cArena not found.");
            return;
        }

        player.removeMetadata("build_mode", plugin);
        player.getInventory().clear();
        
        String kit = template.allowedModes.isEmpty() ? "NoDebuff" : template.allowedModes.get(0);
        plugin.getKitManager().applyKit(player, kit);
        
        if (template.center != null) {
            player.teleport(template.center);
        }
        
        player.sendMessage("§eJoined FFA arena: §f" + arenaName);
    }

    public void handleJoin(Player player) {
        if (!"FFA".equalsIgnoreCase(plugin.getServerType())) return;

        player.removeMetadata("build_mode", plugin);
        player.getInventory().clear();
        plugin.getKitManager().applyKit(player, "ffa_default");
        
        Location spawn = plugin.getDatabaseManager().loadGlobalLocation("ffa_spawn");
        if (spawn != null) {
            player.teleport(spawn);
        }
        
        player.sendMessage("§7§m----------------------------------");
        player.sendMessage("§c§l      FFA PIT");
        player.sendMessage("§7   Jump down and start fighting!");
        player.sendMessage("§7§m----------------------------------");
    }

    public void incrementStreak(Player player) {
        int streak = killstreaks.getOrDefault(player.getUniqueId(), 0) + 1;
        killstreaks.put(player.getUniqueId(), streak);

        if (streak % 5 == 0) {
            org.bukkit.Bukkit.broadcastMessage("§c§lSTREAK! §f" + player.getName() + " §7is on a §6" + streak + " §7killstreak!");
        }

        // Check if a bounty should be placed on this player
        plugin.getBountyManager().checkAndPlaceBounty(player, streak);

        // Reward: 1 golden apple per kill
        player.getInventory().addItem(new org.bukkit.inventory.ItemStack(org.bukkit.Material.GOLDEN_APPLE, 1));
    }

    /** Called on any FFA death — pass killer for bounty payout, or null for environmental. */
    public void handleDeath(Player victim, Player killer) {
        if (plugin.getBountyManager().hasBounty(victim.getUniqueId())) {
            if (killer != null) {
                plugin.getBountyManager().processBountyKill(killer, victim);
            } else {
                plugin.getBountyManager().clearBounty(victim);
            }
        }
        resetStreak(victim);
    }

    public void resetStreak(Player player) {
        killstreaks.remove(player.getUniqueId());
    }

    public int getStreak(Player player) {
        return killstreaks.getOrDefault(player.getUniqueId(), 0);
    }
}
