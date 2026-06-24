package net.bharatmc.pvp.spectate;

import net.bharatmc.pvp.BharatPVP;
import net.bharatmc.pvp.arena.CombatManager;
import org.bukkit.GameMode;
import org.bukkit.entity.Player;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class SpectateManager {

    private final BharatPVP plugin;
    // ConcurrentHashMap-backed set for thread safety
    private final Set<UUID> spectators = ConcurrentHashMap.newKeySet();

    public SpectateManager(BharatPVP plugin) {
        this.plugin = plugin;
    }

    /**
     * Put the caller into spectator mode targeting a specific player in a match.
     * Validates the target is actually in an active match before allowing.
     */
    public boolean startSpectating(Player spectator, Player target) {
        CombatManager.DuelMatch match = plugin.getCombatManager().getMatch(target);
        if (match == null) {
            spectator.sendMessage("§cThat player is not currently in a match.");
            return false;
        }
        if (plugin.getCombatManager().getMatch(spectator) != null) {
            spectator.sendMessage("§cYou cannot spectate while in a match.");
            return false;
        }
        if (spectators.contains(spectator.getUniqueId())) {
            spectator.sendMessage("§cYou are already spectating someone. Use /stopspectate first.");
            return false;
        }

        spectators.add(spectator.getUniqueId());
        spectator.setGameMode(GameMode.SPECTATOR);
        spectator.teleport(target.getLocation());
        spectator.sendMessage("§eSpectating §b" + target.getName() + " §e— type §c/stopspectate §eto leave.");
        target.sendMessage("§7[Spectator] §f" + spectator.getName() + " §7is now watching your match.");
        return true;
    }

    /**
     * Remove spectator, restore survival mode, and send back to lobby.
     */
    public void stopSpectating(Player spectator) {
        if (!spectators.remove(spectator.getUniqueId())) {
            spectator.sendMessage("§cYou are not spectating anyone.");
            return;
        }
        spectator.setGameMode(GameMode.SURVIVAL);
        spectator.getInventory().clear();
        // Send back to lobby via proxy — do NOT use performCommand("spawn")
        plugin.getProxyManager().sendToServer(spectator, "lobby-1");
        spectator.sendMessage("§aYou stopped spectating.");
    }

    /**
     * Called when a match ends — forcibly stop anyone spectating these players.
     */
    public void cleanupMatchSpectators(Player p1, Player p2) {
        for (UUID uid : spectators) {
            Player spec = org.bukkit.Bukkit.getPlayer(uid);
            if (spec == null) { spectators.remove(uid); continue; }
            // If the spectator is in the same world as the match
            if (spec.getWorld().equals(p1.getWorld())) {
                stopSpectating(spec);
            }
        }
    }

    public boolean isSpectating(UUID uuid) {
        return spectators.contains(uuid);
    }
}
