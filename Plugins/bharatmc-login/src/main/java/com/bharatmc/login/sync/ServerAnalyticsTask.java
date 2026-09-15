package com.bharatmc.login.sync;

import com.bharatmc.login.BharatLogin;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.velocitypowered.api.proxy.server.RegisteredServer;
import com.velocitypowered.api.proxy.server.ServerPing;
import java.time.ZonedDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.TimeUnit;

public class ServerAnalyticsTask {

    private final BharatLogin plugin;
    private final java.util.concurrent.ConcurrentLinkedQueue<JsonObject> recentAnomalies = new java.util.concurrent.ConcurrentLinkedQueue<>();
    private final java.util.Map<String, Long> lastAlertTimestamps = new java.util.concurrent.ConcurrentHashMap<>();
    private static final long DEBOUNCE_INTERVAL_MS = 30_000L;

    public ServerAnalyticsTask(BharatLogin plugin) {
        this.plugin = plugin;
    }

    /**
     * Publishes a real-time operational alert to Redis ('bharatsync:server_alerts')
     * and queues it into recentAnomalies to be included in the next 'bharatsync:server_analytics' heartbeat.
     */
    public void recordAlert(String alertType, String severity, JsonObject details) {
        if (plugin.getRedisManager() == null || plugin.getRedisManager().getRedisClient() == null) return;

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

    public void start() {
        // Read interval from config (analytics.heartbeat-interval), default 5s
        java.util.Map<String, Object> analyticsCfg = (java.util.Map<String, Object>) plugin.getConfig().get("analytics");
        int intervalSeconds = analyticsCfg != null
            ? ((Number) analyticsCfg.getOrDefault("heartbeat-interval", 5)).intValue()
            : 5;
        plugin.debug("[ServerAnalyticsTask] Scheduled to run every {} seconds!", intervalSeconds);
        plugin.getServer().getScheduler()
            .buildTask(plugin, this::pushAnalytics)
            .repeat(intervalSeconds, TimeUnit.SECONDS)
            .schedule();
    }

    public void shutdown() {
        if (plugin.getRedisManager() == null || plugin.getRedisManager().getRedisClient() == null) return;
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
        plugin.getServer().getScheduler().buildTask(plugin, this::pushAnalytics).schedule();
    }

    private void pushAnalytics() {
        if (plugin.getRedisManager() == null || plugin.getRedisManager().getRedisClient() == null) return;

        try {
            JsonArray serversArray = new JsonArray();

            for (RegisteredServer server : plugin.getServer().getAllServers()) {
                JsonObject serverObj = new JsonObject();
                String serverName = server.getServerInfo().getName();
                serverObj.addProperty("name", serverName);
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
                
                try {
                    // Perform a ping to check if it's truly online and get max players
                    ServerPing ping = server.ping().get(2, TimeUnit.SECONDS);
                    serverObj.addProperty("isOnline", true);
                    serverObj.addProperty("maxPlayers", ping.getPlayers().map(ServerPing.Players::getMax).orElse(100));
                } catch (Exception e) {
                    // If ping fails or times out, it's offline
                    serverObj.addProperty("isOnline", false);
                    serverObj.addProperty("maxPlayers", 100);
                }

                serversArray.add(serverObj);
            }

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

            plugin.debug("[BharatLogin-Analytics] Heartbeat sent | players={} | servers={} | anomalies={} | time={}",
                plugin.getServer().getPlayerCount(),
                serversArray.size(),
                anomaliesArray.size(),
                istTimestamp
            );

            plugin.getRedisManager().execute(cmd -> {
                cmd.publish("bharatsync:server_analytics", payload.toString());
            });
        } catch (Throwable t) {
            System.err.println("[ServerAnalyticsTask] Exception in pushAnalytics:");
            t.printStackTrace();
        }
    }
}
