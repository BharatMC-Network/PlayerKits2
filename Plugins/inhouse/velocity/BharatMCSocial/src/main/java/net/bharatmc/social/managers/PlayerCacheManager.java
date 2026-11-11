package net.bharatmc.social.managers;

import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.api.proxy.ProxyServer;
import com.velocitypowered.api.proxy.ServerConnection;
import net.bharatmc.social.BharatMCSocial;
import net.bharatmc.social.api.SocialApiClient;
import org.slf4j.Logger;

import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * Player Suggestion Engine for Velocity:
 * 
 * Hierarchy of Auto-Tab / Typing suggestions:
 * 1. Current Server Online Players (Highest Priority)
 * 2. Cross-Server / Whole Network Online Players (Second Priority)
 * 
 * Note: Offline database players are completely excluded from tab completions
 * so only currently online players appear in tab suggestions.
 */
public class PlayerCacheManager {
    private final BharatMCSocial plugin;
    private final ProxyServer server;
    private final SocialApiClient apiClient;
    private final Logger logger;

    public PlayerCacheManager(BharatMCSocial plugin) {
        this.plugin = plugin;
        this.server = plugin.getServer();
        this.apiClient = plugin.getApiClient();
        this.logger = plugin.getLogger();
    }

    /**
     * Backward-compatible suggestion lookup (no requester context).
     */
    public List<String> getSuggestions(String partial) {
        return getPrioritizedSuggestions(null, partial);
    }

    /**
     * Online-only Tab Suggestion Engine:
     * 
     * @param requester The player executing the tab completion (null if console)
     * @param partial   The partial string typed so far (e.g. "", "abh", "zo")
     * @return Ordered list of matching usernames (online players only)
     */
    public List<String> getPrioritizedSuggestions(Player requester, String partial) {
        String cleanPartial = partial == null ? "" : partial.trim().toLowerCase();
        boolean isEmptyInput = cleanPartial.isEmpty();

        // LinkedHashSet guarantees exact priority ordering and O(1) deduplication
        Set<String> resultSet = new LinkedHashSet<>();
        Set<String> lowerCaseDeduplicator = new HashSet<>();

        // Identify current server of requester (e.g. "survival", "lobby")
        String currentServerName = null;
        if (requester != null) {
            currentServerName = requester.getCurrentServer()
                .map(sc -> sc.getServerInfo().getName())
                .orElse(null);
        }

        // =========================================================================
        // TIER 1: Current Server Online Players (Highest Priority)
        // =========================================================================
        if (currentServerName != null) {
            final String targetServer = currentServerName;
            List<String> localServerMatches = new ArrayList<>();

            for (Player p : server.getAllPlayers()) {
                // Don't suggest self
                if (requester != null && p.getUniqueId().equals(requester.getUniqueId())) {
                    continue;
                }

                boolean onSameServer = p.getCurrentServer()
                    .map(sc -> sc.getServerInfo().getName().equalsIgnoreCase(targetServer))
                    .orElse(false);

                if (onSameServer) {
                    String username = p.getUsername();
                    if (isEmptyInput || username.toLowerCase().startsWith(cleanPartial)) {
                        localServerMatches.add(username);
                    }
                }
            }

            // Alphabetically sort within same server tier
            localServerMatches.sort(String.CASE_INSENSITIVE_ORDER);
            for (String name : localServerMatches) {
                if (lowerCaseDeduplicator.add(name.toLowerCase())) {
                    resultSet.add(name);
                }
            }
        }

        // =========================================================================
        // TIER 2: Whole Network Online Players (Other Connected Servers)
        // =========================================================================
        List<String> networkMatches = new ArrayList<>();
        for (Player p : server.getAllPlayers()) {
            if (requester != null && p.getUniqueId().equals(requester.getUniqueId())) {
                continue;
            }

            String username = p.getUsername();
            if (lowerCaseDeduplicator.contains(username.toLowerCase())) {
                continue; // Already added in Tier 1
            }

            if (isEmptyInput || username.toLowerCase().startsWith(cleanPartial)) {
                networkMatches.add(username);
            }
        }

        // Alphabetically sort within network tier
        networkMatches.sort(String.CASE_INSENSITIVE_ORDER);
        for (String name : networkMatches) {
            if (lowerCaseDeduplicator.add(name.toLowerCase())) {
                resultSet.add(name);
            }
        }

        return new ArrayList<>(resultSet);
    }
}
