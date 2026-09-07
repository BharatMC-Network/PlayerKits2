package net.bharatmc.sync.redis;

import net.bharatmc.sync.BharatSync;
import net.bharatmc.sync.jobs.CommandJob;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import redis.clients.jedis.Jedis;
import redis.clients.jedis.JedisPool;
import redis.clients.jedis.JedisPoolConfig;
import redis.clients.jedis.JedisPubSub;

/**
 * BharatSync v5.0 Ultimate Redis Engine
 * Handles real-time command execution and network-wide broadcasts.
 * Zero-latency bridge between Web and Game.
 */
public class RedisSyncManager {

    private final BharatSync plugin;
    private JedisPool jedisPool;
    private volatile boolean enabled = false;
    private final String commandChannel;
    private final String broadcastChannel;
    private final String personalChannel;
    private Thread subscriberThread;
    private JedisPubSub currentPubSub;

    public RedisSyncManager(BharatSync plugin) {
        this.plugin = plugin;
        // Use exact server name from config (no lowercase) to match backend
        this.commandChannel = "bharatsync:commands:" + plugin.getConfigManager().getServerName();
        this.broadcastChannel = "bharatmc:global:broadcast";
        this.personalChannel = "bharatmc:global:personal";
        initialize();
    }

    private void initialize() {
        String host = plugin.getConfigManager() != null ? plugin.getConfigManager().getRedisHost() : plugin.getConfig().getString("redis.host", "157.15.98.189");
        int port = plugin.getConfigManager() != null ? plugin.getConfigManager().getRedisPort() : plugin.getConfig().getInt("redis.port", 6379);
        String password = plugin.getConfigManager() != null ? plugin.getConfigManager().getRedisPassword() : plugin.getConfig().getString("redis.password", "BharatMC_Redis@2580");
        boolean configEnabled = plugin.getConfig().getBoolean("redis.enabled", true);

        if (!configEnabled) {
            plugin.getLogger().info("ℹ️ Redis sync is disabled in config.yml");
            return;
        }

        try {
            JedisPoolConfig poolConfig = new JedisPoolConfig();
            poolConfig.setMaxTotal(10);
            poolConfig.setMinIdle(2);
            
            if (password == null || password.isEmpty()) {
                jedisPool = new JedisPool(poolConfig, host, port, 5000);
            } else {
                jedisPool = new JedisPool(poolConfig, host, port, 5000, password);
            }
            
            // Test connection
            boolean connected = false;
            try (Jedis jedis = jedisPool.getResource()) {
                if ("PONG".equalsIgnoreCase(jedis.ping())) {
                    connected = true;
                }
            } catch (Exception e) {
                plugin.getLogger().warning("⚠️ Redis test connection failed, will keep retrying in background: " + e.getMessage());
            }

            this.enabled = true;
            startListener();
            if (connected) {
                plugin.getLogger().info("✅ Redis Engine online. Listening to: " + commandChannel + ", " + broadcastChannel + ", " + personalChannel);
            } else {
                plugin.getLogger().info("⚡ Redis Engine initialized in reconnect-loop mode. Listening to: " + commandChannel + ", " + broadcastChannel + ", " + personalChannel);
            }
        } catch (Exception e) {
            plugin.getLogger().severe("❌ Critical error during Redis initialization: " + e.getMessage());
            this.enabled = false;
        }
    }

    private void startListener() {
        subscriberThread = new Thread(() -> {
            long reconnectDelay = 5_000L; // Start with 5 seconds
            final long maxDelay = 60_000L; // Cap at 60 seconds
            boolean lastAttemptFailed = false;

            while (enabled && !jedisPool.isClosed()) {
                try (Jedis jedis = jedisPool.getResource()) {
                    if (lastAttemptFailed) {
                        plugin.getLogger().info("✅ Redis subscriber reconnected successfully.");
                        lastAttemptFailed = false;
                        reconnectDelay = 5_000L; // Reset backoff on success
                    } else {
                        plugin.getLogger().info("📡 Redis Subscriber started...");
                    }
                    
                    currentPubSub = new JedisPubSub() {
                        @Override
                        public void onMessage(String channel, String message) {
                            handleMessage(channel, message);
                        }
                    };
                    jedis.subscribe(currentPubSub, commandChannel, broadcastChannel, personalChannel);
                } catch (Exception e) {
                    if (enabled) {
                        String msg = e.getMessage() != null ? e.getMessage() : e.getClass().getSimpleName();
                        if (!lastAttemptFailed) {
                            // Only log on first failure; suppress repeated identical messages
                            plugin.getLogger().warning("🔄 Redis subscriber lost connection: " + msg
                                    + ". Will retry with backoff (" + (reconnectDelay / 1000) + "s, max 60s).");
                        }
                        lastAttemptFailed = true;
                        try { Thread.sleep(reconnectDelay); } catch (InterruptedException ignored) {}
                        // Exponential backoff, capped at maxDelay
                        reconnectDelay = Math.min(reconnectDelay * 2, maxDelay);
                    }
                }
            }
        }, "BharatSync-Redis-Subscriber");
        
        subscriberThread.setDaemon(true);
        subscriberThread.start();
    }

    public void requestEventSync() {
        if (!enabled || jedisPool == null) return;
        plugin.getFoliaLib().getImpl().runAsync((task) -> {
            try (Jedis jedis = jedisPool.getResource()) {
                JsonObject obj = new JsonObject();
                obj.addProperty("type", "EVENT_SYNC_REQUEST");
                obj.addProperty("server", plugin.getConfigManager().getServerName());
                jedis.publish("bharatmc:global:commands", obj.toString());
                plugin.getLogger().info("Sent EVENT_SYNC_REQUEST to backend.");
            } catch (Exception e) {
                plugin.getLogger().warning("Failed to request event sync from Redis: " + e.getMessage());
            }
        });
    }

    public void requestVoteStatus(String playerName) {
        if (!enabled || jedisPool == null) return;
        plugin.getFoliaLib().getImpl().runAsync((task) -> {
            try (Jedis jedis = jedisPool.getResource()) {
                JsonObject obj = new JsonObject();
                obj.addProperty("type", "VOTE_STATUS_REQUEST");
                obj.addProperty("player", playerName);
                obj.addProperty("server", plugin.getConfigManager().getServerName());
                jedis.publish("bharatmc:global:commands", obj.toString());
                if (plugin.getConfigManager().isDebugMode()) {
                    plugin.getLogger().info("Sent VOTE_STATUS_REQUEST to backend for " + playerName);
                }
            } catch (Exception e) {
                plugin.getLogger().warning("Failed to request vote status from Redis: " + e.getMessage());
            }
        });
    }

    private void handleMessage(String channel, String message) {
        try {
            JsonObject data = new JsonParser().parse(message).getAsJsonObject();

            // 1. Handle Global Broadcasts
            if (channel.equals(broadcastChannel)) {
                if (data.has("message") || data.has("type")) {
                    String chatMsg = data.has("message") && !data.get("message").isJsonNull() ? data.get("message").getAsString() : null;
                    String subType = data.has("subType") && !data.get("subType").isJsonNull() ? data.get("subType").getAsString() : "";
                    String typeStr = data.has("type") && !data.get("type").isJsonNull() ? data.get("type").getAsString() : "";
                    
                    plugin.getServer().getScheduler().runTask(plugin, () -> {
                        String coloredMsg = chatMsg != null ? org.bukkit.ChatColor.translateAlternateColorCodes('&', chatMsg) : null;
                        
                        if ("order_fail".equalsIgnoreCase(subType)) {
                            // Send only to staff members / ops
                            for (org.bukkit.entity.Player player : plugin.getServer().getOnlinePlayers()) {
                                if (player.hasPermission("bharatsync.staff") || player.hasPermission("bmc.admin.broadcast") || player.isOp()) {
                                    if (coloredMsg != null) player.sendMessage(coloredMsg);
                                }
                            }
                            // Also log to console
                            if (coloredMsg != null) plugin.getServer().getConsoleSender().sendMessage(coloredMsg);
                        } else if ("VOTE_PARTY_REWARDS".equalsIgnoreCase(typeStr)) {
                            // Check if this server is in the target list
                            boolean shouldExecute = false;
                            String serverName = plugin.getConfigManager().getServerName();
                            if (data.has("target_servers") && !data.get("target_servers").isJsonNull()) {
                                com.google.gson.JsonArray targets = data.getAsJsonArray("target_servers");
                                for (com.google.gson.JsonElement el : targets) {
                                    if (serverName.equalsIgnoreCase(el.getAsString())) {
                                        shouldExecute = true;
                                        break;
                                    }
                                }
                            } else {
                                // Default true if no targets specified
                                shouldExecute = true;
                            }

                            if (shouldExecute && data.has("commands")) {
                                com.google.gson.JsonArray cmds = data.getAsJsonArray("commands");
                                for (com.google.gson.JsonElement cmdEl : cmds) {
                                    String cmdStr = cmdEl.getAsString();
                                    // If command requires player targeting
                                    if (cmdStr.contains("{player}") || cmdStr.contains("%player%")) {
                                        for (org.bukkit.entity.Player p : plugin.getServer().getOnlinePlayers()) {
                                            String pCmd = cmdStr.replace("{player}", p.getName()).replace("%player%", p.getName());
                                            plugin.getServer().dispatchCommand(plugin.getServer().getConsoleSender(), pCmd);
                                        }
                                    } else {
                                        // Generic command (e.g., crate key giveall vote 1, or pinata start)
                                        plugin.getServer().dispatchCommand(plugin.getServer().getConsoleSender(), cmdStr);
                                    }
                                }
                            }
                        } else if ("personal_message".equalsIgnoreCase(subType)) {
                            // Backward compatibility: If an older node sends a personal message on the global broadcast channel
                            if (data.has("targetPlayer") && coloredMsg != null) {
                                String targetName = data.get("targetPlayer").getAsString();
                                org.bukkit.entity.Player p = net.bharatmc.sync.util.PlayerUtil.getPlayerWithVariations(targetName);
                                if (p != null && p.isOnline()) {
                                    p.sendMessage(coloredMsg);
                                }
                            }
                        } else {
                            // Standard global broadcast for everything else
                            if (chatMsg != null) {
                                plugin.getServer().broadcastMessage(coloredMsg);
                            }
                        }
                    });
                }
            } 
            
            // 1.5 Handle Personal Messages
            else if (channel.equals(personalChannel)) {
                String chatMsg = data.has("message") && !data.get("message").isJsonNull() ? data.get("message").getAsString() : null;
                if (data.has("targetPlayer") && chatMsg != null) {
                    String targetName = data.get("targetPlayer").getAsString();
                    String coloredMsg = org.bukkit.ChatColor.translateAlternateColorCodes('&', chatMsg);
                    plugin.getServer().getScheduler().runTask(plugin, () -> {
                        org.bukkit.entity.Player p = net.bharatmc.sync.util.PlayerUtil.getPlayerWithVariations(targetName);
                        if (p != null && p.isOnline()) {
                            p.sendMessage(coloredMsg);
                        }
                    });
                }
            }
            
            // 2. Handle Instant Commands and Responses
            else if (channel.equals(commandChannel)) {
                if (data.has("type") && data.get("type").getAsString().equals("VOTE_STATUS_RESPONSE")) {
                    String player = data.has("player") ? data.get("player").getAsString() : null;
                    if (player != null && data.has("data")) {
                        JsonObject statusData = data.getAsJsonObject("data");
                        org.bukkit.entity.Player p = net.bharatmc.sync.util.PlayerUtil.getPlayerWithVariations(player);
                        if (p != null) {
                            plugin.getVoteReminderManager().triggerReminder(p, statusData);
                        }
                    }
                    return;
                }

                CommandJob job = new CommandJob(data);
                plugin.getLogger().info("⚡ [Redis] Incoming reward for: " + job.getPlayer());
                
                plugin.getServer().getScheduler().runTask(plugin, () -> {
                    boolean success = plugin.getJobManager().processCommandJob(job);
                    if (success) {
                        // Already covered by handleExecutionSuccess, but keeping it here for instant delivery commands just in case
                        sendDeliveryConfirmation(job.getId(), job.getPlayer(), "SUCCESS");
                    }
                });
            }
        } catch (Exception e) {
            plugin.getLogger().warning("❌ Error processing Redis message: " + e.getMessage());
        }
    }

    public void sendDeliveryConfirmation(String jobId, String playerName, String status) {
        if (!enabled || jedisPool == null) return;
        
        plugin.getServer().getScheduler().runTaskAsynchronously(plugin, () -> {
            try (Jedis jedis = jedisPool.getResource()) {
                JsonObject response = new JsonObject();
                response.addProperty("jobId", jobId);
                response.addProperty("player", playerName);
                response.addProperty("server", plugin.getConfigManager().getServerName());
                response.addProperty("timestamp", System.currentTimeMillis());
                response.addProperty("status", status);
                
                jedis.publish("bharatsync:delivery_updates", response.toString());
            } catch (Exception e) {
                plugin.getLogger().warning("❌ Redis confirmation failed: " + e.getMessage());
            }
        });
    }

    public void sendGlobalBroadcast(String message) {
        if (!enabled || jedisPool == null) return;
        
        plugin.getServer().getScheduler().runTaskAsynchronously(plugin, () -> {
            try (Jedis jedis = jedisPool.getResource()) {
                JsonObject response = new JsonObject();
                response.addProperty("message", message);
                response.addProperty("subType", "broadcast");
                
                jedis.publish(broadcastChannel, response.toString());
            } catch (Exception e) {
                plugin.getLogger().warning("❌ Redis global broadcast failed: " + e.getMessage());
            }
        });
    }

    public void sendPersonalMessageAcrossNetwork(String playerName, String message) {
        if (!enabled || jedisPool == null) return;
        
        plugin.getServer().getScheduler().runTaskAsynchronously(plugin, () -> {
            try (Jedis jedis = jedisPool.getResource()) {
                JsonObject response = new JsonObject();
                response.addProperty("message", message);
                response.addProperty("subType", "personal_message");
                response.addProperty("targetPlayer", playerName);
                
                jedis.publish(personalChannel, response.toString());
            } catch (Exception e) {
                plugin.getLogger().warning("❌ Redis personal message failed: " + e.getMessage());
            }
        });
    }


    public void shutdown() {
        this.enabled = false;
        if (currentPubSub != null && currentPubSub.isSubscribed()) {
            try {
                currentPubSub.unsubscribe();
            } catch (Exception ignored) {}
        }
        if (subscriberThread != null) subscriberThread.interrupt();
        if (jedisPool != null) jedisPool.close();
        plugin.getLogger().info("🔴 Redis Engine shut down.");
    }
}






