package net.bharatmc.pvp.matchmaking;

import net.bharatmc.pvp.BharatPVP;
import org.bukkit.entity.Player;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

public class RematchManager {

    private final BharatPVP plugin;
    // BUG-07: pendingRequests now only stores explicit player-clicked requests, NOT auto-stored at match end
    private final Map<UUID, UUID> pendingRequests = new ConcurrentHashMap<>();
    // Stores the last match mode and ranked flag for both players after a match
    private final Map<UUID, String> lastModes = new ConcurrentHashMap<>();
    private final Map<UUID, Boolean> lastRanked = new ConcurrentHashMap<>(); // BUG-20

    public RematchManager(BharatPVP plugin) {
        this.plugin = plugin;
    }

    /**
     * Called at match end to store the mode/ranked state for future rematch requests.
     * BUG-07: Does NOT create a pending request — just stores metadata.
     */
    public void storeMatchResult(Player p1, Player p2, String mode, boolean ranked) {
        lastModes.put(p1.getUniqueId(), mode);
        lastModes.put(p2.getUniqueId(), mode);
        lastRanked.put(p1.getUniqueId(), ranked);
        lastRanked.put(p2.getUniqueId(), ranked);
    }

    /**
     * Called when a player explicitly clicks the rematch button.
     */
    public void requestRematch(Player sender, Player target) {
        pendingRequests.put(sender.getUniqueId(), target.getUniqueId());
        
        sender.playSound(sender.getLocation(), org.bukkit.Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1.0f, 1.2f);
        if (target.isOnline()) {
            target.playSound(target.getLocation(), org.bukkit.Sound.BLOCK_NOTE_BLOCK_CHIME, 1.0f, 1.5f);
        }

        // BUG-06: expire task removes from BOTH maps
        plugin.getServer().getAsyncScheduler().runDelayed(plugin, task -> {
            pendingRequests.remove(sender.getUniqueId(), target.getUniqueId());
        }, 30, TimeUnit.SECONDS);
    }

    public boolean hasRequested(Player sender, Player target) {
        return target.getUniqueId().equals(pendingRequests.get(sender.getUniqueId()));
    }

    public String getLastMode(Player player) {
        return lastModes.getOrDefault(player.getUniqueId(), "NoDebuff");
    }

    public boolean getLastRanked(Player player) {
        return lastRanked.getOrDefault(player.getUniqueId(), false);
    }

    public void clear(Player player) {
        pendingRequests.remove(player.getUniqueId());
        // BUG-06: also clean up lastModes on clear
        lastModes.remove(player.getUniqueId());
        lastRanked.remove(player.getUniqueId());
    }
}
