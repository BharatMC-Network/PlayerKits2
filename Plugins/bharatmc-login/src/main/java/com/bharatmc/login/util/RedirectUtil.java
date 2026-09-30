package com.bharatmc.login.util;

import com.bharatmc.login.BharatLogin;
import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.api.proxy.server.RegisteredServer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class RedirectUtil {

    @SuppressWarnings("unchecked")
    public static void releaseAndRedirect(Player player, BharatLogin plugin) {
        plugin.debug("[LimboFlow] RedirectUtil.releaseAndRedirect called for {}", player.getUsername());

        // 1. Check grace period reconnection first
        String graceServer = plugin.getRedisManager().getGracePeriodServer(player.getUsername());
        if (graceServer != null) {
            Map<String, Object> graceCfg = (Map<String, Object>) plugin.getConfig().get("grace-period");
            boolean graceEnabled = graceCfg != null && (boolean) graceCfg.getOrDefault("enabled", true);
            if (graceEnabled) {
                List<String> excluded = (List<String>) graceCfg.getOrDefault("excluded-servers", List.of());
                List<String> allowed = (List<String>) graceCfg.getOrDefault("servers", List.of());

                boolean isExcluded = excluded.stream().anyMatch(ex -> graceServer.toLowerCase().startsWith(ex.toLowerCase()));
                boolean isAllowed = allowed.isEmpty() || allowed.stream().anyMatch(al -> graceServer.toLowerCase().startsWith(al.toLowerCase()));

                if (!isExcluded && isAllowed) {
                    Optional<?> target = plugin.getServer().getServer(graceServer);
                    if (target.isPresent() && plugin.isServerOnline((RegisteredServer) target.get())) {
                        plugin.getRedisManager().clearGracePeriod(player.getUsername());
                        RegisteredServer targetServer = (RegisteredServer) target.get();
                        if (plugin.getEmbeddedAuthServer() != null && plugin.getEmbeddedAuthServer().getCoordinator() != null) {
                            plugin.getEmbeddedAuthServer().getCoordinator().releaseAndRedirect(player, targetServer);
                        } else {
                            player.createConnectionRequest(targetServer).connect();
                        }
                        return;
                    }
                }
            }
        }

        // 2. Build prioritized candidate list based on velocity.toml's attempt-connection-order ('try')
        List<String> pipeline = plugin.getServer().getConfiguration().getAttemptConnectionOrder();
        List<RegisteredServer> candidates = buildCandidateList(plugin, pipeline);

        // 3. Try each candidate sequentially with ping verification (Native Velocity style)
        tryNextCandidate(player, plugin, candidates, 0);
    }

    /**
     * Builds the ordered candidate list from velocity.toml 'try' order.
     * Supports:
     *   - "group:<groupName>" : Forces dynamic group discovery first (BharatNode nodes)
     *   - "server:<name>"     : Forces exact static server in velocity.toml
     *   - "<name>"            : Smart Hybrid (Tries dynamic group node first, then falls back to static server)
     */
    private static List<RegisteredServer> buildCandidateList(BharatLogin plugin, List<String> pipeline) {
        List<RegisteredServer> candidates = new ArrayList<>();

        for (String target : pipeline) {
            if (target.equalsIgnoreCase(com.bharatmc.login.embedded.EmbeddedAuthServer.SERVER_NAME)) continue;

            boolean explicitGroup = target.startsWith("group:");
            boolean explicitServer = target.startsWith("server:");
            String cleanName = explicitGroup ? target.substring(6) : (explicitServer ? target.substring(7) : target);

            // CASE 1: Dynamic group check ("group:lobby" or smart hybrid "lobby")
            if (!explicitServer) {
                // Query ServerGroupManager for dynamic node (e.g. lobby-8cfd from BharatNode)
                RegisteredServer bestNode = plugin.findServer(cleanName);
                if (bestNode != null && !candidates.contains(bestNode) && plugin.isServerOnline(bestNode)) {
                    candidates.add(bestNode);
                }

                // If explicit group was requested, do not check for static fallback server
                if (explicitGroup) {
                    continue;
                }
            }

            // CASE 2: Static server check ("server:lobby" or static fallback for "lobby")
            Optional<?> staticServer = plugin.getServer().getServer(cleanName);
            if (staticServer.isPresent()) {
                RegisteredServer rs = (RegisteredServer) staticServer.get();
                if (!candidates.contains(rs) && plugin.isServerOnline(rs)) {
                    candidates.add(rs);
                }
            }
        }

        // Fallback: If no candidate was found from pipeline, ask plugin.findInitialServer()
        if (candidates.isEmpty()) {
            RegisteredServer initialFallback = plugin.findInitialServer();
            if (initialFallback != null && !candidates.contains(initialFallback)) {
                candidates.add(initialFallback);
            }
        }

        return candidates;
    }

    /**
     * Tries candidate servers in order using asynchronous ping.
     * If a server is offline or rebooting, it proceeds to the next candidate.
     * If all servers are offline, it transitions the player into Waiting Limbo Room.
     */
    private static void tryNextCandidate(Player player, BharatLogin plugin, List<RegisteredServer> candidates, int index) {
        if (!player.isActive()) return;

        // Base case: All candidates in try order are offline or rebooting
        if (index >= candidates.size()) {
            if (plugin.isPlayerInLimbo(player.getUniqueId())) {
                plugin.debug("[LimboFlow] No backend servers available for {}. Transitioning to Waiting Room.", player.getUsername());
                if (plugin.getEmbeddedAuthServer() != null && plugin.getEmbeddedAuthServer().getCoordinator() != null) {
                    plugin.getEmbeddedAuthServer().getCoordinator().transitionToWaiting(player);
                }
                return;
            }

            plugin.debug("[LimboFlow] No backend servers available for {}. Capturing into Waiting Room.", player.getUsername());
            plugin.captureToLimbo(player);
            return;
        }

        RegisteredServer target = candidates.get(index);

        // Ping check before release & redirect to guarantee server is accepting packets
        target.ping().whenComplete((pingResult, throwable) -> {
            if (throwable == null && pingResult != null) {
                // Server is alive & accepting connections!
                plugin.debug("[LimboFlow] Target '{}' ping succeeded for {}. Redirecting...", target.getServerInfo().getName(), player.getUsername());
                if (plugin.getEmbeddedAuthServer() != null && plugin.getEmbeddedAuthServer().getCoordinator() != null) {
                    plugin.getEmbeddedAuthServer().getCoordinator().releaseAndRedirect(player, target);
                } else {
                    player.createConnectionRequest(target).connect();
                }
            } else {
                // Server is offline or restarting! Wait 3 seconds before trying the next candidate to prevent ping DDoS / NPE
                plugin.debug("[LimboFlow] Target '{}' is offline/unreachable for {}. Waiting 3s before next attempt...", target.getServerInfo().getName(), player.getUsername());
                plugin.getServer().getScheduler()
                    .buildTask(plugin, () -> tryNextCandidate(player, plugin, candidates, index + 1))
                    .delay(3, java.util.concurrent.TimeUnit.SECONDS)
                    .schedule();
            }
        });
    }
}

