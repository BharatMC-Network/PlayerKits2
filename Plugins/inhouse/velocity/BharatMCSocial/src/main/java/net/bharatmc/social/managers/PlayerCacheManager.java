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
 * Enterprise-grade Player Suggestion & Cache Engine for Velocity:
 * 
 * Hierarchy of Auto-Tab / Typing suggestions:
 * 1. Current Server Online Players (Highest Priority)
 * 2. Cross-Server / Whole Network Online Players (Second Priority)
 * 3. Offline / Registered Players from Database:
 *    - NEVER shown when tab is pressed with empty input (0 characters typed).
 *    - Only dynamically queried & indexed when player actually types a partial name (>= 1 characters).
 *    - Sorted with prefix matches first, then fuzzy substring matches, capped to prevent client tab overflow.
 */
public class PlayerCacheManager {
    private final BharatMCSocial plugin;
    private final ProxyServer server;
    private final SocialApiClient apiClient;
    private final Logger logger;

    // Thread-safe cached list of all registered player names from database
    private final List<String> cachedPlayerNames = new CopyOnWriteArrayList<>();

    // Maximum offline completions returned to prevent packet bloat and network lag
    private static final int MAX_OFFLINE_SUGGESTIONS = 20;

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
        
        // Then refresh periodically every 60 seconds (prevents backend DB thrashing)
        server.getScheduler()
            .buildTask(plugin, this::updateCache)
            .repeat(60, TimeUnit.SECONDS)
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
     * Backward-compatible suggestion lookup (no requester context).
     */
    public List<String> getSuggestions(String partial) {
        return getPrioritizedSuggestions(null, partial);
    }

    /**
     * Prioritized, SaaS-level Tab Suggestion Engine:
     * 
     * @param requester The player executing the tab completion (null if console)
     * @param partial   The partial string typed so far (e.g. "", "abh", "zo")
     * @return Ordered list of matching usernames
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

        // =========================================================================
        // TIER 3: Offline Database Players (Indexed Prefix & Substring Match)
        // RULE: NEVER show offline database players on raw empty tab press!
        // Only index & suggest when user actually types at least 1 character.
        // =========================================================================
        if (!isEmptyInput) {
            List<String> offlinePrefixMatches = new ArrayList<>();
            List<String> offlineSubstringMatches = new ArrayList<>();

            for (String offlineName : cachedPlayerNames) {
                if (offlineName == null || offlineName.isBlank()) continue;
                String lowerName = offlineName.toLowerCase();

                // Skip if already suggested from online tiers
                if (lowerCaseDeduplicator.contains(lowerName)) {
                    continue;
                }

                // Don't suggest requester themselves
                if (requester != null && offlineName.equalsIgnoreCase(requester.getUsername())) {
                    continue;
                }

                if (lowerName.startsWith(cleanPartial)) {
                    offlinePrefixMatches.add(offlineName);
                } else if (cleanPartial.length() >= 2 && lowerName.contains(cleanPartial)) {
                    // Substring match only for 2+ typed letters to avoid irrelevant noise
                    offlineSubstringMatches.add(offlineName);
                }
            }

            // Sort matches alphabetically
            offlinePrefixMatches.sort(String.CASE_INSENSITIVE_ORDER);
            offlineSubstringMatches.sort(String.CASE_INSENSITIVE_ORDER);

            // Add prefix matches up to cap
            int remainingSlots = MAX_OFFLINE_SUGGESTIONS;
            for (String name : offlinePrefixMatches) {
                if (remainingSlots <= 0) break;
                if (lowerCaseDeduplicator.add(name.toLowerCase())) {
                    resultSet.add(name);
                    remainingSlots--;
                }
            }

            // If still room, append substring matches
            for (String name : offlineSubstringMatches) {
                if (remainingSlots <= 0) break;
                if (lowerCaseDeduplicator.add(name.toLowerCase())) {
                    resultSet.add(name);
                    remainingSlots--;
                }
            }
        }

        return new ArrayList<>(resultSet);
    }
}
