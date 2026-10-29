package net.bharatmc.social.managers;

import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.api.proxy.ProxyServer;
import net.bharatmc.social.BharatMCSocial;
import net.bharatmc.social.api.SocialApiClient;
import org.slf4j.Logger;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * Periodically fetches and caches all registered player usernames
 * from the backend API for offline tab-completion.
 */
public class PlayerCacheManager {
    private final BharatMCSocial plugin;
    private final ProxyServer server;
    private final SocialApiClient apiClient;
    private final Logger logger;

    // Thread-safe list of all known player names
    private final List<String> cachedPlayerNames = new CopyOnWriteArrayList<>();

    public PlayerCacheManager(BharatMCSocial plugin) {
        this.plugin = plugin;
        this.server = plugin.getServer();
        this.apiClient = plugin.getApiClient();
        this.logger = plugin.getLogger();
        
        startTask();
    }

    private void startTask() {
        // Fetch immediately
        updateCache();
        
        // Then every 15 seconds
        server.getScheduler()
            .buildTask(plugin, this::updateCache)
            .repeat(15, TimeUnit.SECONDS)
            .schedule();
    }

    private void updateCache() {
        apiClient.getAllPlayerNames().thenAccept(names -> {
            if (names != null && !names.isEmpty()) {
                cachedPlayerNames.clear();
                cachedPlayerNames.addAll(names);
            }
        }).exceptionally(e -> {
            logger.warn("Failed to update player name cache: " + e.getMessage());
            return null;
        });
    }

    /**
     * Gets a list of suggestions matching the partial name.
     * Includes both online players (always fresh) and cached offline players.
     */
    public List<String> getSuggestions(String partial) {
        String lowerPartial = partial.toLowerCase();
        
        // First get online players (most important, always accurate)
        List<String> suggestions = server.getAllPlayers().stream()
            .map(Player::getUsername)
            .filter(n -> n.toLowerCase().startsWith(lowerPartial))
            .collect(Collectors.toCollection(ArrayList::new));
            
        // Then add cached offline players that match, avoiding duplicates
        for (String name : cachedPlayerNames) {
            if (name.toLowerCase().startsWith(lowerPartial)) {
                // Case-insensitive duplicate check
                boolean exists = false;
                for (String existing : suggestions) {
                    if (existing.equalsIgnoreCase(name)) {
                        exists = true;
                        break;
                    }
                }
                if (!exists) {
                    suggestions.add(name);
                }
            }
        }
        
        return suggestions;
    }
}
