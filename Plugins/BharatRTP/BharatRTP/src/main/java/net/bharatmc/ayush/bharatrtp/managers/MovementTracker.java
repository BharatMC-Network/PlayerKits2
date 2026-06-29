package net.bharatmc.ayush.bharatrtp.managers;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class MovementTracker {
    private final Map<UUID, Location> activeSearches = new ConcurrentHashMap<>();
    private final Map<UUID, Boolean> cancelledSearches = new ConcurrentHashMap<>();

    public void registerSearch(Player player) {
        activeSearches.put(player.getUniqueId(), player.getLocation().clone());
        cancelledSearches.put(player.getUniqueId(), false);
    }

    public void unregisterSearch(Player player) {
        activeSearches.remove(player.getUniqueId());
        cancelledSearches.remove(player.getUniqueId());
    }

    public boolean isSearching(Player player) {
        return activeSearches.containsKey(player.getUniqueId());
    }

    public boolean isCancelled(Player player) {
        return cancelledSearches.getOrDefault(player.getUniqueId(), false);
    }

    public void cancelSearch(Player player) {
        cancelledSearches.put(player.getUniqueId(), true);
        activeSearches.remove(player.getUniqueId());
    }
}
