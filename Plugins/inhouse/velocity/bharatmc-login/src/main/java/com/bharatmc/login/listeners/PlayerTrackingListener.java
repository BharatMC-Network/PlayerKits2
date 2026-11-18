package com.bharatmc.login.listeners;

import com.bharatmc.login.BharatLogin;
import com.bharatmc.login.util.AuthUtils;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.connection.DisconnectEvent;
import com.velocitypowered.api.event.player.ServerConnectedEvent;
import com.velocitypowered.api.proxy.Player;
import com.google.gson.JsonObject;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.ZonedDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.CompletableFuture;

public class PlayerTrackingListener {

    private final BharatLogin plugin;
    private static final DateTimeFormatter ISO_FORMATTER = DateTimeFormatter.ISO_OFFSET_DATE_TIME;
    private final java.util.concurrent.ConcurrentHashMap<java.util.UUID, String> activeSessionIds = new java.util.concurrent.ConcurrentHashMap<>();

    public PlayerTrackingListener(BharatLogin plugin) {
        this.plugin = plugin;
    }

    @Subscribe
    public void onServerConnected(ServerConnectedEvent event) {
        if (plugin.isShuttingDown()) return;
        Player player = event.getPlayer();
        String serverName = event.getServer().getServerInfo().getName();

        // Ignore virtual Limbo connections so limbo state doesn't overwrite real location
        String limboName = plugin.getLimboServerName();
        if (limboName.equalsIgnoreCase(serverName)) {
            return;
        }

        // Exact millisecond Redis update: persist active server routing instantly
        if (plugin.getRedisManager() != null && !plugin.getRedisManager().isClosed()) {
            plugin.getRedisManager().setPlayerServer(player.getUsername(), player.getUniqueId(), serverName);
        }

        // Determine player type accurately from Velocity's view
        boolean isBedrock = AuthUtils.isBedrockPlayer(plugin.getServer(), player);
        boolean isPremium = player.isOnlineMode();
        String playerType = getPlayerType(player);

        String previousServerName = event.getPreviousServer().map(s -> s.getServerInfo().getName()).orElse(null);
        boolean isFromLimbo = previousServerName != null && previousServerName.equalsIgnoreCase(limboName);
        String action = (event.getPreviousServer().isPresent() && !isFromLimbo) ? "server_switch" : "login";

        sendPlayerUpdate(player, serverName, action, playerType, null, previousServerName);
    }

    // Note: Disconnect tracking is handled and routed via BharatLogin's onPlayerDisconnect
    public void onDisconnect(DisconnectEvent event) {
        String eventUsername = (event != null && event.getPlayer() != null) ? event.getPlayer().getUsername() : "unknown";
        try {
            Player player = event.getPlayer();
            if (player == null) return;

            // Safely get server or default to "proxy_drop"
            String serverName = "proxy_drop";
            try {
                if (player.getCurrentServer().isPresent()) {
                    serverName = player.getCurrentServer().get().getServerInfo().getName();
                }
            } catch (Throwable ignored) {
                serverName = "proxy_drop";
            }

            // Safely determine disconnect reason
            String reason = "User Cancelled / Quit";
            try {
                DisconnectEvent.LoginStatus loginStatus = event.getLoginStatus();
                if (loginStatus != null && loginStatus != DisconnectEvent.LoginStatus.SUCCESSFUL_LOGIN) {
                    if (loginStatus == DisconnectEvent.LoginStatus.CONFLICTING_LOGIN) {
                        reason = "Conflicting Login (Logged in elsewhere)";
                    } else if (loginStatus == DisconnectEvent.LoginStatus.PRE_SERVER_JOIN) {
                        boolean hadGameplayServer = serverName != null && !serverName.equals("proxy_drop")
                                && !serverName.equalsIgnoreCase(plugin.getLimboServerName());
                        if (hadGameplayServer) {
                            reason = "User Cancelled / Quit";
                        } else {
                            reason = "Abandoned in Auth/Limbo (Never Joined Server)";
                        }
                    } else {
                        reason = "Abandoned in Auth/Limbo";
                    }
                } else {
                    Throwable ex = null;
                    try {
                        java.lang.reflect.Method mEx = event.getClass().getMethod("getLastConnectionException");
                        Object opt = mEx.invoke(event);
                        if (opt instanceof java.util.Optional<?> o && o.isPresent() && o.get() instanceof Throwable t) {
                            ex = t;
                        }
                    } catch (Throwable ignored) {}

                    String strReason = "";
                    try {
                        java.lang.reflect.Method mReason = event.getClass().getMethod("getReason");
                        Object opt = mReason.invoke(event);
                        if (opt instanceof java.util.Optional<?> o && o.isPresent() && o.get() instanceof net.kyori.adventure.text.Component comp) {
                            strReason = net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer.plainText().serialize(comp);
                        }
                    } catch (Throwable ignored) {}

                    String exMsg = ex != null ? (ex.getClass().getSimpleName() + ": " + ex.getMessage()) : "";
                    String combined = (strReason + " " + exMsg).toLowerCase();

                    if (combined.contains("read timed out")
                            || combined.contains("readtimeoutexception")
                            || combined.contains("internal-server-connection-error")
                            || combined.contains("server connection error")
                            || combined.contains("connection error")) {
                        reason = "Read timed out";
                    } else if (combined.contains("full or restarting")) {
                        reason = "Read timed out (Server Full/Restarting)";
                    } else if (!strReason.isBlank() && !strReason.contains("has disconnected")) {
                        reason = strReason;
                    }
                }
            } catch (Throwable t) {
                reason = "User Cancelled / Quit";
            }

            if (plugin.getRedisManager() != null && !plugin.getRedisManager().isClosed()) {
                plugin.getRedisManager().removePlayerServer(player.getUsername(), player.getUniqueId());
            }

            sendPlayerUpdate(player, serverName, "disconnect", getPlayerType(player), reason, null);
        } catch (Throwable e) {
            plugin.getLogger().error("[PlayerTracking] Error in onDisconnect for " + eventUsername, e);
        }
    }



    public String getPlayerType(Player player) {
        if (player == null) return "Cracked";
        try {
            boolean isBedrock = AuthUtils.isBedrockPlayer(plugin.getServer(), player);
            boolean isPremium = player.isOnlineMode();
            return isBedrock ? "Bedrock" : (isPremium ? "Java" : "Cracked");
        } catch (Throwable t) {
            return "Cracked";
        }
    }

    public void sendPlayerUpdate(Player player, String server, String action, String playerType) {
        sendPlayerUpdate(player, server, action, playerType, null, null);
    }

    public void sendPlayerUpdate(Player player, String server, String action, String playerType, String reason) {
        sendPlayerUpdate(player, server, action, playerType, reason, null);
    }

    public void sendPlayerUpdate(Player player, String server, String action, String playerType, String reason, String previousServer) {
        if (plugin.isShuttingDown()) {
            return;
        }

        final String username = player.getUsername();
        final String uuid = player.getUniqueId().toString();
        final String rawIp = (player.getRemoteAddress() != null && player.getRemoteAddress().getAddress() != null)
                ? player.getRemoteAddress().getAddress().getHostAddress()
                : null;
        final int protocolVersion = player.getProtocolVersion() != null ? player.getProtocolVersion().getProtocol() : 0;
        final String clientVersion = (player.getProtocolVersion() != null && player.getProtocolVersion().getVersionIntroducedIn() != null)
                ? player.getProtocolVersion().getVersionIntroducedIn()
                : (player.getProtocolVersion() != null ? player.getProtocolVersion().getName() : "Unknown");
        final String clientBrand = (player.getClientBrand() != null && !player.getClientBrand().isEmpty())
                ? player.getClientBrand()
                : "vanilla";

        if ("disconnect".equalsIgnoreCase(action)) {
            // Directive requirement: Log disconnect event immediately at INFO level for console visibility
            plugin.getLogger().info("[SessionDebug] DISCONNECT | player=" + username + " | reason=" + reason);
        }

        plugin.getServer().getScheduler().buildTask(plugin, () -> {
            if (plugin.isShuttingDown()) return;

            try {
                // Read timezone from config (analytics.timezone), default Asia/Kolkata
                ZoneId zone;
                try {
                    java.util.Map<String, Object> analyticsCfg = (java.util.Map<String, Object>) plugin.getConfig().get("analytics");
                    String tzId = analyticsCfg != null
                        ? (String) analyticsCfg.getOrDefault("timezone", "Asia/Kolkata")
                        : "Asia/Kolkata";
                    zone = ZoneId.of(tzId);
                } catch (Exception e) {
                    zone = ZoneId.of("Asia/Kolkata"); // safe fallback
                }

                // Generate timestamp using configured timezone
                long nowEpochMs = System.currentTimeMillis();
                String istTime = ZonedDateTime.now(zone).format(ISO_FORMATTER);

                // Unique, stable session ID: sess_<uuid>_<randomHex>
                // Genuinely unique even during rapid reconnects within the same millisecond.
                // Persistent across server switches for the lifetime of this connection on this proxy.
                String sessionId;
                if ("login".equalsIgnoreCase(action)) {
                    sessionId = "sess_" + uuid.replace("-", "") + "_" + java.util.UUID.randomUUID().toString().replace("-", "").substring(0, 12);
                    activeSessionIds.put(player.getUniqueId(), sessionId);
                    // Also persist in Redis so a newly restarted proxy instance or alternate proxy can recover it if needed
                    if (plugin.getRedisManager() != null && !plugin.getRedisManager().isClosed()) {
                        final String sId = sessionId;
                        plugin.getRedisManager().execute(cmd -> {
                            cmd.setex("player:session:" + uuid, 86400, sId);
                        });
                    }
                } else if ("disconnect".equalsIgnoreCase(action)) {
                    String existing = activeSessionIds.remove(player.getUniqueId());
                    if (existing == null && plugin.getRedisManager() != null && !plugin.getRedisManager().isClosed()) {
                        // Attempt fallback recovery from Redis in case proxy restarted while player was connected
                        try {
                            existing = plugin.getRedisManager().withCommands(cmd -> cmd.get("player:session:" + uuid));
                        } catch (Exception ignored) {}
                    }
                    sessionId = existing != null ? existing : ("sess_" + uuid.replace("-", "") + "_" + java.util.UUID.randomUUID().toString().replace("-", "").substring(0, 12));
                    if (plugin.getRedisManager() != null && !plugin.getRedisManager().isClosed()) {
                        plugin.getRedisManager().execute(cmd -> {
                            cmd.del("player:session:" + uuid);
                        });
                    }
                } else {
                    // server_switch or other intermediate actions
                    sessionId = activeSessionIds.computeIfAbsent(player.getUniqueId(), k -> {
                        String recovered = null;
                        if (plugin.getRedisManager() != null && !plugin.getRedisManager().isClosed()) {
                            try {
                                recovered = plugin.getRedisManager().withCommands(cmd -> cmd.get("player:session:" + uuid));
                            } catch (Exception ignored) {}
                        }
                        if (recovered != null) return recovered;
                        String fresh = "sess_" + uuid.replace("-", "") + "_" + java.util.UUID.randomUUID().toString().replace("-", "").substring(0, 12);
                        if (plugin.getRedisManager() != null && !plugin.getRedisManager().isClosed()) {
                            final String fId = fresh;
                            plugin.getRedisManager().execute(cmd -> cmd.setex("player:session:" + uuid, 86400, fId));
                        }
                        return fresh;
                    });
                }
                String eventId = "evt_" + java.util.UUID.randomUUID().toString().replace("-", "");

                // Strip trailing dynamic node IDs for canonical group
                String canonicalServer = server != null ? server.replaceAll("([\\d\\-]+|[0-9a-f]{4,8})$", "") : "lobby";
                if (canonicalServer == null || canonicalServer.isEmpty()) canonicalServer = server;

                String eventType = "server_switch".equalsIgnoreCase(action) ? "SERVER_SWITCH" : ("disconnect".equalsIgnoreCase(action) ? "DISCONNECT" : "LOGIN");

                // Debug log — proves to you exactly what is being sent and when
                plugin.debug("[SessionDebug] {} | player={} | server={} (canonical={}) | prev={} | time={} | uuid={} | type={} | session={} | eventId={}",
                    action.toUpperCase(),
                    username,
                    server,
                    canonicalServer,
                    previousServer != null ? previousServer : "none",
                    istTime,
                    uuid,
                    playerType,
                    sessionId,
                    eventId
                );

                JsonObject json = new JsonObject();
                // Complete unified event contract adhering to Phase A2
                json.addProperty("event_id", eventId);
                json.addProperty("version", "v1");
                json.addProperty("event_type", eventType);
                json.addProperty("action", action);
                json.addProperty("type", eventType);
                json.addProperty("timestamp", nowEpochMs);
                json.addProperty("proxy_id", plugin.getProxyId());
                json.addProperty("session_id", sessionId);
                json.addProperty("player_uuid", uuid);
                json.addProperty("uuid", uuid);
                json.addProperty("username", username);
                json.addProperty("player", username);
                json.addProperty("minecraft_username", username);
                json.addProperty("ip_address", rawIp);
                json.addProperty("player_type", playerType);
                json.addProperty("protocol_version", protocolVersion);
                json.addProperty("client_version", clientVersion);
                json.addProperty("client_brand", clientBrand);
                json.addProperty("server", server);
                json.addProperty("server_name", server);
                json.addProperty("canonical_server", canonicalServer);
                if (previousServer != null) {
                    json.addProperty("previous_server", previousServer);
                }
                if (reason != null) {
                    json.addProperty("disconnect_reason", reason);
                    json.addProperty("reason", reason);
                }
                json.addProperty("event_time_ist", istTime);

                if (plugin.isShuttingDown()) return;

                if (plugin.getRedisManager() != null && !plugin.getRedisManager().isClosed() && plugin.getRedisManager().getRedisClient() != null) {
                    String payloadStr = json.toString();
                    plugin.getRedisManager().execute(cmd -> {
                        // 1. Increment Churn Counter if disconnect
                        if ("disconnect".equalsIgnoreCase(action) && reason != null) {
                            cmd.hincrby("analytics:churn_reasons", reason, 1);
                        }
                        // 2. Publish to durable Redis Stream with safe bounded payload (trimming managed by consumer progress)
                        try {
                            java.util.Map<String, String> streamBody = new java.util.HashMap<>();
                            streamBody.put("event_id", eventId);
                            streamBody.put("version", "v1");
                            streamBody.put("event_type", eventType);
                            streamBody.put("timestamp", String.valueOf(nowEpochMs));
                            streamBody.put("proxy_id", plugin.getProxyId());
                            streamBody.put("session_id", sessionId);
                            streamBody.put("player_uuid", uuid);
                            streamBody.put("username", username);
                            streamBody.put("payload", payloadStr);

                            // Safe append without aggressive arbitrary trimming that could drop unacked messages
                            cmd.xadd("bharatmc:stream:sessions:v1", streamBody);
                        } catch (Throwable streamErr) {
                            plugin.getLogger().warn("[PlayerTracking] Failed to write to stream bharatmc:stream:sessions:v1: " + streamErr.getMessage());
                        }

                        // 3. Publish the Event via Pub/Sub so backend and sync modules know they joined/switched/left (realtime notification)
                        cmd.publish("bharatmc:login:events", payloadStr);
                        cmd.publish("bharatsync:login:events", payloadStr);
                        // 4. Fast high-priority channel for routing state
                        if ("server_switch".equalsIgnoreCase(action) || "login".equalsIgnoreCase(action)) {
                            cmd.publish("bharatsync:routing_updates", payloadStr);
                        }
                    });

                    if ("disconnect".equalsIgnoreCase(action)) {
                        // Directive requirement: Explicit INFO log matching login logs
                        plugin.getLogger().info("[SessionDebug] Redis published disconnect for " + username);
                    } else {
                        plugin.debug("[SessionDebug] Redis published {} for {} on {} (1-2ms instant{})", action, username, server, reason != null ? " | reason=" + reason : "");
                    }
                } else if (!plugin.isShuttingDown()) {
                    plugin.getLogger().warn("[SessionDebug] ERROR sending {} for {}: RedisManager not available", action, username);
                }

                // Trigger immediate analytics update so proxy/server player counts sync instantly across the network
                if (!plugin.isShuttingDown() && plugin.getServerAnalyticsTask() != null) {
                    plugin.getServerAnalyticsTask().triggerImmediate();
                }

            } catch (Throwable e) {
                if (!plugin.isShuttingDown()) {
                    plugin.getLogger().error("[SessionDebug] ERROR sending " + action + " for " + username + ": " + e.getMessage(), e);
                }
            }
        }).schedule();
    }

    /**
     * Generates a unique session ID from UUID + IST login timestamp.
     * Format: first 16 chars of sha1(uuid:istTime)
     */
    private String generateSessionId(String uuid, String istTime) {
        try {
            String raw = uuid + ":" + istTime;
            MessageDigest digest = MessageDigest.getInstance("SHA-1");
            byte[] hash = digest.digest(raw.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : hash) sb.append(String.format("%02x", b));
            return sb.substring(0, 16); // 16-char hex prefix — short, unique
        } catch (Exception e) {
            return uuid.replace("-", "").substring(0, 16);
        }
    }
}

