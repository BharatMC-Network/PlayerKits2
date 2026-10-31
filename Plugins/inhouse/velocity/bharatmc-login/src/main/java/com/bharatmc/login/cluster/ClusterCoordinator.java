package com.bharatmc.login.cluster;

import com.bharatmc.login.BharatLogin;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.api.scheduler.ScheduledTask;
import io.lettuce.core.pubsub.RedisPubSubAdapter;
import io.lettuce.core.pubsub.StatefulRedisPubSubConnection;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.slf4j.Logger;

import java.util.concurrent.TimeUnit;

/**
 * Enterprise-grade Cluster Coordinator for multi-proxy Velocity topologies.
 * 
 * Responsibilities:
 * 1. Proxy Lease Lock: Prevents duplicate proxy IDs from running simultaneously (10s auto-expiry lease).
 * 2. Cross-Proxy Kick PubSub Bus: Listens to 'bharatmc:proxy:cluster' to gracefully disconnect players
 *    when they reconnect through a different proxy or when an admin executes a network-wide kick.
 * 3. Continuous Heartbeat: Renews the proxy's active lease every 3 seconds.
 */
public class ClusterCoordinator {

    public static final String CLUSTER_CHANNEL = "bharatmc:proxy:cluster";
    private static final long LEASE_TTL_SECONDS = 10L;
    private static final long HEARTBEAT_INTERVAL_SECONDS = 3L;

    private final BharatLogin plugin;
    private final Logger logger;
    private final String proxyId;

    private StatefulRedisPubSubConnection<String, String> pubSubConnection;
    private ScheduledTask heartbeatTask;
    private volatile boolean running = false;

    public ClusterCoordinator(BharatLogin plugin) {
        this.plugin = plugin;
        this.logger = plugin.getLogger();
        this.proxyId = plugin.getProxyId();
    }

    /**
     * Attempts to acquire the proxy identity lease atomically.
     * Returns true if successfully claimed, or false if another active proxy is already holding this ID.
     */
    public boolean acquireLease() {
        if (plugin.getRedisManager() == null || plugin.getRedisManager().isClosed()) {
            logger.error("[Cluster] Cannot acquire proxy lease: RedisManager is unavailable.");
            return false;
        }

        String leaseKey = "proxy:lease:" + proxyId;
        String leaseValue = System.currentTimeMillis() + ":" + ProcessHandle.current().pid();

        // Atomic claim: SET key val NX EX 10
        String result = plugin.getRedisManager().withCommands(cmd -> 
            cmd.set(leaseKey, leaseValue, io.lettuce.core.SetArgs.Builder.nx().ex(LEASE_TTL_SECONDS))
        );

        if ("OK".equalsIgnoreCase(result)) {
            logger.info("[Cluster] Successfully acquired proxy lease for identity '{}' (TTL: {}s).", proxyId, LEASE_TTL_SECONDS);
            return true;
        }

        // Check who currently holds the lease
        String currentOwner = plugin.getRedisManager().withCommands(cmd -> cmd.get(leaseKey));
        logger.error("===============================================================================");
        logger.error("[Cluster] FATAL: DUPLICATE PROXY ID DETECTED!");
        logger.error("[Cluster] Proxy identity '{}' is ALREADY RUNNING on the network!", proxyId);
        logger.error("[Cluster] Current Active Lease: {}", currentOwner);
        logger.error("[Cluster] Set a unique proxy ID in config.yml or use -Dbharatmc.proxy_id=<unique-id>.");
        logger.error("===============================================================================");
        return false;
    }

    /**
     * Starts background heartbeat renewal and cross-proxy PubSub listener.
     */
    public void start() {
        if (running) return;
        this.running = true;

        startHeartbeat();
        startPubSubListener();
    }

    private void startHeartbeat() {
        String leaseKey = "proxy:lease:" + proxyId;
        String leaseValue = System.currentTimeMillis() + ":" + ProcessHandle.current().pid();

        this.heartbeatTask = plugin.getServer().getScheduler()
                .buildTask(plugin, () -> {
                    if (!running || plugin.isShuttingDown() || plugin.getRedisManager() == null || plugin.getRedisManager().isClosed()) {
                        return;
                    }
                    try {
                        plugin.getRedisManager().execute(cmd -> {
                            cmd.setex(leaseKey, LEASE_TTL_SECONDS, leaseValue);
                            // Also update proxy registry hash for dashboard visibility
                            cmd.hset("cluster:proxies:heartbeat", proxyId, String.valueOf(System.currentTimeMillis()));
                        });
                    } catch (Throwable t) {
                        logger.warn("[Cluster] Failed to renew proxy lease for '{}': {}", proxyId, t.getMessage());
                    }
                })
                .repeat(HEARTBEAT_INTERVAL_SECONDS, TimeUnit.SECONDS)
                .schedule();
    }

    private void startPubSubListener() {
        try {
            if (plugin.getRedisManager() == null || plugin.getRedisManager().getRedisClient() == null) {
                return;
            }

            this.pubSubConnection = plugin.getRedisManager().getRedisClient().connectPubSub();
            this.pubSubConnection.addListener(new RedisPubSubAdapter<String, String>() {
                @Override
                public void message(String channel, String message) {
                    if (CLUSTER_CHANNEL.equals(channel)) {
                        handleClusterMessage(message);
                    }
                }
            });

            this.pubSubConnection.async().subscribe(CLUSTER_CHANNEL);
            logger.info("[Cluster] Subscribed to cluster cross-proxy control bus ('{}').", CLUSTER_CHANNEL);
        } catch (Throwable t) {
            logger.error("[Cluster] Failed to initialize cluster PubSub listener: {}", t.getMessage());
        }
    }

    /**
     * Handles incoming cluster control actions.
     */
    private void handleClusterMessage(String rawMessage) {
        if (!running || plugin.isShuttingDown() || rawMessage == null || rawMessage.isBlank()) return;

        try {
            JsonObject json = JsonParser.parseString(rawMessage).getAsJsonObject();
            String action = json.has("action") ? json.get("action").getAsString() : "";
            String targetProxy = json.has("target_proxy") ? json.get("target_proxy").getAsString() : "*";

            // If action is targeted to a specific proxy and it's not us, ignore
            if (!"*".equalsIgnoreCase(targetProxy) && !proxyId.equalsIgnoreCase(targetProxy)) {
                return;
            }

            switch (action.toUpperCase()) {
                case "DISCONNECT_PLAYER": {
                    String username = json.has("username") ? json.get("username").getAsString() : null;
                    String reason = json.has("reason") ? json.get("reason").getAsString() : "Connected from another location";
                    if (username != null) {
                        plugin.getServer().getPlayer(username).ifPresent(p -> {
                            logger.info("[Cluster] Gracefully disconnecting player '{}' via cluster kick instruction: {}", username, reason);
                            p.disconnect(LegacyComponentSerializer.legacyAmpersand().deserialize("&c" + reason));
                        });
                    }
                    break;
                }
                case "GLOBAL_KICK": {
                    String username = json.has("username") ? json.get("username").getAsString() : null;
                    String reason = json.has("reason") ? json.get("reason").getAsString() : "Kicked by an operator";
                    if (username != null) {
                        plugin.getServer().getPlayer(username).ifPresent(p -> {
                            logger.info("[Cluster] Global kick executed for player '{}': {}", username, reason);
                            p.disconnect(LegacyComponentSerializer.legacyAmpersand().deserialize("&c" + reason));
                        });
                    }
                    break;
                }
                default:
                    break;
            }
        } catch (Throwable t) {
            logger.warn("[Cluster] Malformed cluster message received: {}", rawMessage);
        }
    }

    /**
     * Broadcasts a cross-proxy player disconnect instruction to the cluster.
     */
    public void broadcastDisconnect(String targetProxy, String username, String reason) {
        if (plugin.getRedisManager() == null || plugin.getRedisManager().isClosed() || username == null) return;

        JsonObject obj = new JsonObject();
        obj.addProperty("action", "DISCONNECT_PLAYER");
        obj.addProperty("origin_proxy", proxyId);
        obj.addProperty("target_proxy", targetProxy != null ? targetProxy : "*");
        obj.addProperty("username", username);
        obj.addProperty("reason", reason != null ? reason : "Connected from another location");
        obj.addProperty("timestamp", System.currentTimeMillis());

        plugin.getRedisManager().execute(cmd -> cmd.publish(CLUSTER_CHANNEL, obj.toString()));
        logger.info("[Cluster] Broadcasted DISCONNECT_PLAYER for '{}' to target '{}'.", username, targetProxy);
    }

    /**
     * Shuts down lease and PubSub connections cleanly.
     */
    public void shutdown() {
        this.running = false;

        if (heartbeatTask != null) {
            try { heartbeatTask.cancel(); } catch (Exception ignored) {}
            heartbeatTask = null;
        }

        if (pubSubConnection != null) {
            try {
                pubSubConnection.close();
            } catch (Exception ignored) {}
            pubSubConnection = null;
        }

        // Cleanly release lease so a clean restart can immediately claim
        if (plugin.getRedisManager() != null && !plugin.getRedisManager().isClosed()) {
            try {
                String leaseKey = "proxy:lease:" + proxyId;
                plugin.getRedisManager().execute(cmd -> {
                    cmd.del(leaseKey);
                    cmd.hdel("cluster:proxies:heartbeat", proxyId);
                    cmd.hdel("cluster:proxies:online", proxyId);
                });
                logger.info("[Cluster] Released proxy lease for '{}'.", proxyId);
            } catch (Throwable ignored) {}
        }
    }
}

