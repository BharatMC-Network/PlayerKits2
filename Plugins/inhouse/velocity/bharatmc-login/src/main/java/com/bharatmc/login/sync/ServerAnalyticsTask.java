package com.bharatmc.login.sync;

import com.bharatmc.login.BharatLogin;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.velocitypowered.api.proxy.server.RegisteredServer;
import com.velocitypowered.api.proxy.server.ServerPing;
import java.time.ZonedDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeUnit;

public class ServerAnalyticsTask {

    private final BharatLogin plugin;
    private final java.util.concurrent.ConcurrentLinkedQueue<JsonObject> recentAnomalies = new java.util.concurrent.ConcurrentLinkedQueue<>();
    private final java.util.Map<String, Long> lastAlertTimestamps = new java.util.concurrent.ConcurrentHashMap<>();
    private static final long DEBOUNCE_INTERVAL_MS = 30_000L;
    private com.velocitypowered.api.scheduler.ScheduledTask heartbeatTask;
    private volatile boolean stopped = false;

    public ServerAnalyticsTask(BharatLogin plugin) {
        this.plugin = plugin;
    }

    /**
     * Publishes a real-time operational alert to Redis ('bharatsync:server_alerts')
     * and queues it into recentAnomalies to be included in the next 'bharatsync:server_analytics' heartbeat.
     */
    public void recordAlert(String alertType, String severity, JsonObject details) {
        if (stopped || (plugin != null && plugin.isShuttingDown())) return;
        if (plugin == null || plugin.getRedisManager() == null || plugin.getRedisManager().isClosed() || plugin.getRedisManager().getRedisClient() == null) return;

        // Debounce by alert_type (30s) to prevent spamming
        long now = System.currentTimeMillis();
        Long last = lastAlertTimestamps.get(alertType);
        if (last != null && (now - last) < DEBOUNCE_INTERVAL_MS) {
            return;
        }
        lastAlertTimestamps.put(alertType, now);

        JsonObject alertObj = new JsonObject();
        alertObj.addProperty("timestamp", now);
        alertObj.addProperty("node", "Proxy-1");
        alertObj.addProperty("alert_type", alertType);
        alertObj.addProperty("severity", severity);
        alertObj.add("details", details);

        // Add to buffer for heartbeat analytics payload
        recentAnomalies.add(alertObj);

        // Keep buffer bounded
        while (recentAnomalies.size() > 50) {
            recentAnomalies.poll();
        }

        // Publish immediate real-time event to dedicated channel
        plugin.getRedisManager().execute(cmd -> {
            cmd.publish("bharatsync:server_alerts", alertObj.toString());
        });

        plugin.getLogger().warn("[Telemetry Alert] {} [{}]: {}", alertType, severity, details);
    }

    public synchronized void start() {
        if (stopped || (plugin != null && plugin.isShuttingDown())) return;
        // Read interval from config (analytics.heartbeat-interval), default 5s
        java.util.Map<String, Object> analyticsCfg = (java.util.Map<String, Object>) plugin.getConfig().get("analytics");
        int intervalSeconds = analyticsCfg != null
            ? ((Number) analyticsCfg.getOrDefault("heartbeat-interval", 5)).intValue()
            : 5;
        plugin.debug("[ServerAnalyticsTask] Scheduled to run every {} seconds!", intervalSeconds);
        this.heartbeatTask = plugin.getServer().getScheduler()
            .buildTask(plugin, this::pushAnalytics)
            .repeat(intervalSeconds, TimeUnit.SECONDS)
            .schedule();
    }

    public synchronized void shutdown() {
        this.stopped = true;
        if (heartbeatTask != null) {
            try {
                heartbeatTask.cancel();
            } catch (Exception ignored) {}
            heartbeatTask = null;
        }

        if (plugin == null || plugin.getRedisManager() == null || plugin.getRedisManager().isClosed() || plugin.getRedisManager().getRedisClient() == null) return;
        try {
            JsonObject payload = new JsonObject();
            JsonObject proxyObj = new JsonObject();
            proxyObj.addProperty("isOnline", false);
            proxyObj.addProperty("playerCount", 0);
            payload.add("proxy", proxyObj);
            payload.add("servers", new JsonArray());
            payload.addProperty("timestamp", System.currentTimeMillis());

            plugin.getRedisManager().execute(cmd -> {
                cmd.publish("bharatsync:server_analytics", payload.toString());
            });
        } catch (Exception ignored) {}
    }

    public void triggerImmediate() {
        if (stopped || (plugin != null && plugin.isShuttingDown())) return;
        plugin.getServer().getScheduler().buildTask(plugin, this::pushAnalytics).schedule();
    }

    private void pushAnalytics() {
        if (stopped || (plugin != null && plugin.isShuttingDown())) return;
        if (plugin == null || plugin.getRedisManager() == null || plugin.getRedisManager().isClosed() || plugin.getRedisManager().getRedisClient() == null) return;

        try {
            JsonArray serversArray = new JsonArray();

            List<RegisteredServer> targetServers = new java.util.ArrayList<>();
            String limboName = plugin.getLimboServerName();
            for (RegisteredServer s : plugin.getServer().getAllServers()) {
                String sName = s.getServerInfo().getName();
                if (limboName.equalsIgnoreCase(sName)) {
                    continue; // Skip virtual limbo holding server
                }
                targetServers.add(s);
            }

            // Launch pings in parallel across all servers with a tight 600ms timeout
            java.util.Map<String, CompletableFuture<ServerPing>> pingFutures = new java.util.HashMap<>();
            for (RegisteredServer s : targetServers) {
                try {
                    pingFutures.put(s.getServerInfo().getName(), s.ping());
                } catch (Throwable ignored) {}
            }

            // Await all pings concurrently with a maximum total budget of 600ms
            for (Map.Entry<String, CompletableFuture<ServerPing>> entry : pingFutures.entrySet()) {
                try {
                    entry.getValue().get(600, TimeUnit.MILLISECONDS);
                } catch (Throwable ignored) {}
            }

            for (RegisteredServer server : targetServers) {
                if (stopped || (plugin != null && plugin.isShuttingDown())) return;
                JsonObject serverObj = new JsonObject();
                String serverName = server.getServerInfo().getName();
                String canonicalGroup = serverName.replaceAll("([\\d\\-]+|[0-9a-f]{4,8})$", "");
                if (canonicalGroup.isEmpty()) canonicalGroup = serverName;

                serverObj.addProperty("name", serverName);
                serverObj.addProperty("canonicalName", canonicalGroup);
                serverObj.addProperty("playerCount", server.getPlayersConnected().size());

                JsonArray serverPlayers = new JsonArray();
                for (com.velocitypowered.api.proxy.Player p : server.getPlayersConnected()) {
                    JsonObject pObj = new JsonObject();
                    pObj.addProperty("username", p.getUsername());
                    pObj.addProperty("uuid", p.getUniqueId().toString());
                    boolean isBedrock = com.bharatmc.login.util.AuthUtils.isBedrockPlayer(plugin.getServer(), p);
                    boolean isPremium = p.isOnlineMode();
                    String pType = isBedrock ? "Bedrock" : (isPremium ? "Java" : "Cracked");
                    pObj.addProperty("playerType", pType);
                    serverPlayers.add(pObj);
                }
                serverObj.add("players", serverPlayers);
                
                CompletableFuture<ServerPing> future = pingFutures.get(serverName);
                if (future != null && future.isDone() && !future.isCompletedExceptionally()) {
                    try {
                        ServerPing ping = future.getNow(null);
                        serverObj.addProperty("isOnline", true);
                        serverObj.addProperty("maxPlayers", ping != null && ping.getPlayers().isPresent() ? ping.getPlayers().get().getMax() : 100);
                    } catch (Throwable e) {
                        serverObj.addProperty("isOnline", server.getPlayersConnected().size() > 0);
                        serverObj.addProperty("maxPlayers", 100);
                    }
                } else {
                    // If players are actively connected, server is definitely online even if ping timed out
                    boolean hasPlayers = server.getPlayersConnected().size() > 0;
                    serverObj.addProperty("isOnline", hasPlayers);
                    serverObj.addProperty("maxPlayers", 100);
                }

                serversArray.add(serverObj);
            }

            if (stopped || (plugin != null && plugin.isShuttingDown())) return;
            if (plugin.getRedisManager() == null || plugin.getRedisManager().isClosed()) return;

            // Read timezone from config (analytics.timezone), default Asia/Kolkata
            java.util.Map<String, Object> analyticsCfg = (java.util.Map<String, Object>) plugin.getConfig().get("analytics");
            String tzId = analyticsCfg != null
                ? (String) analyticsCfg.getOrDefault("timezone", "Asia/Kolkata")
                : "Asia/Kolkata";
            ZoneId zone;
            try {
                zone = ZoneId.of(tzId);
            } catch (Exception e) {
                plugin.debug("[Analytics] Invalid timezone '{}' in config, falling back to Asia/Kolkata", tzId);
                zone = ZoneId.of("Asia/Kolkata");
            }

            // Build IST timestamp using configured timezone
            String istTimestamp = ZonedDateTime.now(zone)
                .format(DateTimeFormatter.ISO_OFFSET_DATE_TIME);

            JsonObject payload = new JsonObject();
            JsonObject proxyObj = new JsonObject();
            proxyObj.addProperty("id", plugin.getProxyId());
            proxyObj.addProperty("isOnline", true);
            proxyObj.addProperty("playerCount", plugin.getServer().getPlayerCount());
            proxyObj.addProperty("timestamp_ist", istTimestamp);
            
            // Proxy Hardware Health (JVM RAM tracking)
            long ramUsedMb = (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) / 1048576;
            long ramMaxMb = Runtime.getRuntime().maxMemory() / 1048576;
            proxyObj.addProperty("ram_used_mb", ramUsedMb);
            proxyObj.addProperty("ram_max_mb", ramMaxMb);
            
            JsonArray onlinePlayers = new JsonArray();
            for (com.velocitypowered.api.proxy.Player p : plugin.getServer().getAllPlayers()) {
                onlinePlayers.add(p.getUsername());
            }
            proxyObj.add("onlinePlayers", onlinePlayers);
            
            payload.add("proxy", proxyObj);
            payload.add("servers", serversArray);

            JsonArray anomaliesArray = new JsonArray();
            JsonObject anomaly;
            while ((anomaly = recentAnomalies.poll()) != null) {
                anomaliesArray.add(anomaly);
            }
            payload.add("anomalies", anomaliesArray);

            payload.addProperty("timestamp", System.currentTimeMillis());
            payload.addProperty("timestamp_ist", istTimestamp);

            if (stopped || (plugin != null && plugin.isShuttingDown())) return;
            if (plugin.getRedisManager() == null || plugin.getRedisManager().isClosed()) return;

            int totalOnline = plugin.getServer().getPlayerCount();
            int maxPlayers = plugin.getServer().getConfiguration().getShowMaxPlayers();

            plugin.debug("[BharatLogin-Analytics] Heartbeat sent | players={} | max={} | servers={} | anomalies={} | time={}",
                totalOnline,
                maxPlayers,
                serversArray.size(),
                anomaliesArray.size(),
                istTimestamp
            );

            plugin.getRedisManager().execute(cmd -> {
                cmd.publish("bharatsync:server_analytics", payload.toString());
                cmd.hset("cluster:proxies:online", plugin.getProxyId(), String.valueOf(totalOnline));
                cmd.hset("cluster:proxies:max", plugin.getProxyId(), String.valueOf(maxPlayers));
                cmd.hset("cluster:proxies:heartbeat", plugin.getProxyId(), String.valueOf(System.currentTimeMillis()));
            });
        } catch (Throwable t) {
            if (stopped || (plugin != null && plugin.isShuttingDown())) {
                return;
            }
            if (plugin != null && plugin.getLogger() != null) {
                plugin.getLogger().error("[ServerAnalyticsTask] Exception in pushAnalytics", t);
            }
        }
    }
}
