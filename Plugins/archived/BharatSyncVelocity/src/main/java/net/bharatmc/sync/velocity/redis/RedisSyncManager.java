package net.bharatmc.sync.velocity.redis;

import net.bharatmc.sync.velocity.BharatSyncVelocity;
import net.bharatmc.sync.velocity.jobs.CommandJob;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.bharatmc.login.BharatLogin;
import com.bharatmc.login.libs.lettuce.core.pubsub.StatefulRedisPubSubConnection;
import com.bharatmc.login.libs.lettuce.core.pubsub.RedisPubSubAdapter;
import org.slf4j.Logger;

public class RedisSyncManager {

    private final BharatSyncVelocity plugin;
    private final Logger logger;
    private boolean enabled = false;
    private final String channelName;
    private StatefulRedisPubSubConnection<String, String> pubSubConn;

    public RedisSyncManager(BharatSyncVelocity plugin) {
        this.plugin = plugin;
        this.logger = plugin.getLogger();
        this.channelName = "bharatsync:commands:" + plugin.getConfigManager().getServerName().toLowerCase();
        initialize();
    }

    private void initialize() {
        if (!plugin.getConfigManager().isRedisEnabled()) {
            return;
        }
        
        try {
            BharatLogin loginPlugin = BharatLogin.getInstance();
            if (loginPlugin != null && loginPlugin.getRedisManager() != null && loginPlugin.getRedisManager().getRedisClient() != null) {
                this.enabled = true;
                startListener();
                logger.info("⚡ Shared Redis Sync enabled for Velocity on channel: " + channelName);
            } else {
                logger.warn("⚠️ BharatLogin RedisManager is not available. Real-time sync disabled.");
                this.enabled = false;
            }
        } catch (Exception e) {
            logger.error("❌ Critical error during Velocity Redis initialization: " + e.getMessage());
            this.enabled = false;
        }
    }

    private void startListener() {
        try {
            BharatLogin loginPlugin = BharatLogin.getInstance();
            pubSubConn = loginPlugin.getRedisManager().getRedisClient().connectPubSub();
            pubSubConn.addListener(new RedisPubSubAdapter<String, String>() {
                @Override
                public void message(String channel, String message) {
                    if (channel.equals("bharatsync:broadcasts")) {
                        processBroadcastMessage(message);
                    } else {
                        processRedisMessage(message);
                    }
                }
            });
            pubSubConn.async().subscribe(channelName, "bharatsync:broadcasts");
        } catch (Exception e) {
            logger.error("❌ Failed to start Redis listener: " + e.getMessage());
            this.enabled = false;
        }
    }

    private void processBroadcastMessage(String message) {
        try {
            JsonObject json = JsonParser.parseString(message).getAsJsonObject();
            String type = json.has("type") ? json.get("type").getAsString() : "unknown";
            
            if (plugin.getJobManager() != null) {
                plugin.getJobManager().processBroadcastEvent(type, json);
                logger.info("📢 Real-time Redis broadcast received: " + type);
            }
        } catch (Exception e) {
            logger.error("❌ Failed to process Velocity Redis broadcast: " + e.getMessage());
        }
    }

    private void processRedisMessage(String message) {
        try {
            if (plugin.getJobManager() != null) {
                logger.info("⚡ [Redis] Received command execution trigger. Fetching pending jobs...");
                plugin.getJobManager().fetchAndProcessJobs();
            }
        } catch (Exception e) {
            logger.error("❌ Failed to process Velocity Redis message: " + e.getMessage());
        }
    }

    public void sendDeliveryConfirmation(String jobId, String status, String playerName) {
        if (!enabled) return;
        
        try {
            BharatLogin loginPlugin = BharatLogin.getInstance();
            if (loginPlugin != null && loginPlugin.getRedisManager() != null) {
                JsonObject response = new JsonObject();
                response.addProperty("jobId", jobId);
                response.addProperty("status", status);
                response.addProperty("player", playerName);
                response.addProperty("server", plugin.getConfigManager().getServerName());
                response.addProperty("timestamp", System.currentTimeMillis());
                
                loginPlugin.getRedisManager().execute(cmd -> cmd.publish("bharatsync:delivery_updates", response.toString()));
            }
        } catch (Exception e) {
            logger.error("❌ Failed to send Velocity Redis delivery confirmation: " + e.getMessage());
        }
    }

    public void shutdown() {
        this.enabled = false;
        if (pubSubConn != null) {
            pubSubConn.close();
        }
    }
}
