package net.bharatmc.social.redis;

import com.bharatmc.login.api.BharatLoginAPI;
import io.lettuce.core.api.sync.RedisCommands;
import net.bharatmc.social.config.SocialConfig;
import org.slf4j.Logger;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.function.Function;

/**
 * SocialRedisManager — Uses shared Redis pool from BharatLoginAPI.
 * Zero duplicate pools, zero ClassLoader LinkageErrors.
 */
public class SocialRedisManager {

    private final Logger logger;
    private final SocialConfig config;
    private volatile boolean closed = false;

    public SocialRedisManager(SocialConfig config, Logger logger) {
        this.config = config;
        this.logger = logger;
    }

    public void connect() {
        if (!BharatLoginAPI.isAvailable()) {
            logger.warn("[SocialRedisManager] ⚠️ BharatLoginAPI not yet initialized; Redis commands will wait until ready.");
            return;
        }
        logger.info("[SocialRedisManager] ⚡ Connected to Redis via shared BharatLogin connection pool.");
    }

    public void ensureConsumerGroupExists() {
        if (!BharatLoginAPI.isAvailable()) return;
        try {
            withConnection(cmds -> {
                try {
                    cmds.xgroupCreate(
                            io.lettuce.core.XReadArgs.StreamOffset.from(config.getRedisStreamKey(), "0"),
                            config.getRedisConsumerGroup(),
                            io.lettuce.core.XGroupCreateArgs.Builder.mkstream()
                    );
                    logger.info("[SocialRedisManager] ✅ Consumer group '{}' created on '{}'",
                            config.getRedisConsumerGroup(), config.getRedisStreamKey());
                } catch (Exception e) {
                    if (e.getMessage() != null && e.getMessage().contains("BUSYGROUP")) {
                        logger.info("[SocialRedisManager] ℹ️ Consumer group '{}' already exists",
                                config.getRedisConsumerGroup());
                    } else {
                        logger.warn("[SocialRedisManager] ❌ Failed to create consumer group: {}", e.getMessage());
                    }
                }
                return null;
            });
        } catch (Exception ignored) {}
    }

    /**
     * Executes Redis commands on the shared BharatLogin connection pool.
     */
    public <T> T withConnection(Function<RedisCommands<String, String>, T> action) {
        if (closed) throw new IllegalStateException("SocialRedisManager is closed");
        if (!BharatLoginAPI.isAvailable()) {
            throw new IllegalStateException("BharatLoginAPI is not available");
        }
        return BharatLoginAPI.get().withRedis(action);
    }

    /**
     * Buffers a social message to Redis Streams and pending queue.
     */
    public void bufferSocialMessage(String jsonPayload, UUID senderUuid, UUID receiverUuid) {
        if (closed || !BharatLoginAPI.isAvailable()) return;
        try {
            withConnection(cmds -> {
                Map<String, String> streamBody = new HashMap<>();
                streamBody.put("event_id", UUID.randomUUID().toString());
                streamBody.put("event_type", "DM_SENT");
                streamBody.put("event_version", "1.0");
                streamBody.put("source_uuid", senderUuid.toString());
                streamBody.put("target_uuid", receiverUuid.toString());
                java.util.List<String> uuids = new java.util.ArrayList<>();
                uuids.add(senderUuid.toString());
                uuids.add(receiverUuid.toString());
                java.util.Collections.sort(uuids);
                streamBody.put("conversation_id", String.join(":", uuids));
                streamBody.put("created_at", String.valueOf(System.currentTimeMillis()));
                streamBody.put("payload", jsonPayload);
                cmds.xadd(config.getRedisStreamKey(), streamBody);
                cmds.rpush("bmc:social:pending_flush", jsonPayload);
                return null;
            });
        } catch (Exception e) {
            logger.warn("[SocialRedisManager] Buffer social message error: {}", e.getMessage());
        }
    }

    /**
     * Checks if a player is currently online on the BharatMC Website (within 15 minutes).
     * Reads from separate Redis hashes (`network:web_online` / `network:web_online_uuid`)
     * so game and web presence never overwrite each other.
     */
    public boolean isPlayerWebOnline(String username, UUID uuid) {
        if (closed || !BharatLoginAPI.isAvailable()) return false;
        try {
            return Boolean.TRUE.equals(withConnection(cmds -> {
                long cutoffMs = System.currentTimeMillis() - (15L * 60L * 1000L);
                if (username != null && !username.isEmpty()) {
                    String tsStr = cmds.hget("network:web_online", username.toLowerCase());
                    if (tsStr != null) {
                        try {
                            if (Long.parseLong(tsStr) >= cutoffMs) return true;
                        } catch (NumberFormatException ignored) {}
                    }
                }
                if (uuid != null) {
                    String tsStr = cmds.hget("network:web_online_uuid", uuid.toString().toLowerCase());
                    if (tsStr != null) {
                        try {
                            if (Long.parseLong(tsStr) >= cutoffMs) return true;
                        } catch (NumberFormatException ignored) {}
                    }
                }
                return false;
            }));
        } catch (Exception e) {
            return false;
        }
    }

    public void shutdown() {
        closed = true;
        logger.info("[SocialRedisManager] Released (managed by BharatLogin)");
    }

    public boolean isClosed() {
        return closed;
    }
}
