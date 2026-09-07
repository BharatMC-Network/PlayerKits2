package net.bharatmc.sync.managers;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.bharatmc.sync.BharatSync;
import redis.clients.jedis.Jedis;
import redis.clients.jedis.JedisPool;
import redis.clients.jedis.JedisPoolConfig;
import redis.clients.jedis.JedisPubSub;

import java.util.logging.Level;

/**
 * RedisManager handles real-time communication between the backend and game server.
 * Replaces legacy polling and file-based systems with instant Pub/Sub.
 */
public class RedisManager {

    private final BharatSync plugin;
    private JedisPool jedisPool;
    private Thread subscriberThread;
    private boolean enabled = false;

    // These can be overridden via config.yml later if you add keys.
    // Keeping sane defaults for unstable connections.
    private int connectTimeoutMs = 5000;
    private int soTimeoutMs = 10000;
    private long retryDelayMs = 5000;

    public RedisManager(BharatSync plugin) {
        this.plugin = plugin;
    }

    public void connect() {
        String host = plugin.getConfigManager() != null ? plugin.getConfigManager().getRedisHost() : plugin.getConfig().getString("redis.host", "157.15.98.189");
        int port = plugin.getConfigManager() != null ? plugin.getConfigManager().getRedisPort() : plugin.getConfig().getInt("redis.port", 6379);
        String password = plugin.getConfigManager() != null ? plugin.getConfigManager().getRedisPassword() : plugin.getConfig().getString("redis.password", "BharatMC_Redis@2580");
        this.enabled = plugin.getConfig().getBoolean("redis.enabled", true);

        if (!enabled) {
            plugin.getLogger().info("ℹ️ Redis sync is disabled in config.yml");
            return;
        }

        try {
            JedisPoolConfig poolConfig = new JedisPoolConfig();
            poolConfig.setMaxTotal(8);
            
            if (password == null || password.isEmpty()) {
                jedisPool = new JedisPool(poolConfig, host, port, 2000);
            } else {
                jedisPool = new JedisPool(poolConfig, host, port, 2000, password);
            }

            // Test connection
            try (Jedis jedis = jedisPool.getResource()) {
                jedis.ping();
                plugin.getLogger().info("✅ Successfully connected to Redis at " + host + ":" + port);
            }

            startSubscriber();
        } catch (Exception e) {
            plugin.getLogger().log(Level.SEVERE, "❌ Failed to connect to Redis: " + e.getMessage());
            enabled = false;
        }
    }

    private void startSubscriber() {
        String serverName = plugin.getConfigManager().getServerName();
        String commandChannel = "bharatsync:commands:" + serverName;
        String broadcastChannel = "bharatmc:global:broadcast";

        subscriberThread = new Thread(() -> {
            long attempt = 0;

            while (!Thread.currentThread().isInterrupted() && enabled) {
                attempt++;

                try {
                    if (!enabled || jedisPool == null) break;

                    // Create a dedicated Jedis connection for blocking subscribe.
                    // Using try-with-resources ensures proper close on disconnect,
                    // so the next loop can re-connect cleanly.
                    try (Jedis jedis = jedisPool.getResource()) {
                        plugin.getLogger().info(
                                "📡 [RedisSubscriber] (attempt #" + attempt + ") connected. Listening channels: " + commandChannel + ", " + broadcastChannel
                        );

                        jedis.subscribe(new JedisPubSub() {
                            @Override
                            public void onMessage(String channel, String message) {
                                handleIncomingMessage(channel, message);
                            }
                        }, commandChannel, broadcastChannel);
                    }
                } catch (Exception e) {
                    if (!enabled) break;

                    plugin.getLogger().warning(
                            "⚠️ [RedisSubscriber] subscriber lost connection (attempt #" + attempt + "). Retrying in " + (retryDelayMs / 1000) +
                                    "s... " + e.getMessage()
                    );

                    try {
                        Thread.sleep(retryDelayMs);
                    } catch (InterruptedException ignored) {
                        break;
                    }
                }
            }

            plugin.getLogger().info("🛑 [RedisSubscriber] stopped.");
        }, "BharatSync-Redis-Subscriber");

        subscriberThread.setDaemon(true);
        subscriberThread.start();
    }

    private void handleIncomingMessage(String channel, String message) {
        try {
            JsonObject data = new JsonParser().parse(message).getAsJsonObject();
            
            // Handle Global Broadcasts (Store Announcements)
            if (channel.equals("bharatmc:global:broadcast")) {
                String type = data.has("type") ? data.get("type").getAsString() : "unknown";
                if (type.equals("broadcast")) {
                    String chatMessage = data.get("message").getAsString();
                    plugin.getServer().getScheduler().runTask(plugin, () -> {
                        plugin.getServer().broadcastMessage(org.bukkit.ChatColor.translateAlternateColorCodes('&', chatMessage));
                    });
                } else if (type.equals("VOTE_PARTY_UPDATE") || type.equals("VOTE_PARTY_START") || type.equals("VOTE_PARTY_MILESTONE")) {
                    if (plugin.getComprehensivePlaceholderExpansion() != null) {
                        if (type.equals("VOTE_PARTY_UPDATE") && data.has("current") && data.has("target")) {
                            int current = data.get("current").getAsInt();
                            int target = data.get("target").getAsInt();
                            plugin.getComprehensivePlaceholderExpansion().injectVotePartyData(current, target);
                        } else {
                            plugin.getComprehensivePlaceholderExpansion().invalidateVotePartyCache();
                        }
                    }
                } else if (type.equals("VOTE_PARTY_REWARDS")) {
                    // Check if this server should execute the rewards
                    boolean shouldExecute = false;
                    String myServer = plugin.getConfigManager().getServerName();
                    
                    if (data.has("target_servers") && data.get("target_servers").isJsonArray()) {
                        com.google.gson.JsonArray targets = data.getAsJsonArray("target_servers");
                        if (targets.isEmpty()) {
                            shouldExecute = true; // Global
                        } else {
                            for (com.google.gson.JsonElement target : targets) {
                                String tStr = target.getAsString();
                                if (tStr.equalsIgnoreCase("global") || tStr.equalsIgnoreCase(myServer)) {
                                    shouldExecute = true;
                                    break;
                                }
                            }
                        }
                    } else {
                        shouldExecute = true; // Fallback to global
                    }
                    
                    if (shouldExecute && data.has("commands") && data.get("commands").isJsonArray()) {
                        plugin.getLogger().info("🎉 [VoteParty] Executing Vote Party rewards for all online players!");
                        com.google.gson.JsonArray commandsArray = data.getAsJsonArray("commands");
                        
                        plugin.getServer().getScheduler().runTask(plugin, () -> {
                            for (org.bukkit.entity.Player player : plugin.getServer().getOnlinePlayers()) {
                                for (com.google.gson.JsonElement cmdEl : commandsArray) {
                                    String cmdTemplate = cmdEl.getAsString();
                                    // Use the new executeInstantCommandForPlayer to utilize deep integrations (like checking inventory full)
                                    plugin.getJobManager().executeInstantCommandForPlayer(cmdTemplate, player, "voteparty");
                                }
                            }
                        });
                    }
                }
            } 
            
            // Handle Direct Commands (Instant Rewards) via Redis Trigger
            else if (channel.startsWith("bharatsync:commands:")) {
                plugin.getLogger().info("⚡ [Redis] Received command execution trigger. Fetching pending jobs...");
                
                // Immediately trigger HTTP fetch so jobs go through proper queued offline/online validation
                if (plugin.getJobManager() != null) {
                    plugin.getJobManager().fetchAndProcessJobs();
                }
            }
        } catch (Exception e) {
            plugin.getLogger().warning("❌ Failed to process Redis message: " + e.getMessage());
        }
    }

    public void shutdown() {
        enabled = false;
        if (subscriberThread != null) {
            subscriberThread.interrupt();
        }
        if (jedisPool != null) {
            jedisPool.close();
        }
    }
}
