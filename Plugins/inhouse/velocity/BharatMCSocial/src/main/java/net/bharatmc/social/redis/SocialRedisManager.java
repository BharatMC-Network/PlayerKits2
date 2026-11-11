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

    public static class LinkCodeResult {
        public final boolean success;
        public final boolean alreadyLinked;
        public final String code;
        public final int expiresInSeconds;
        public final String discordUsername;
        public final String message;

        public LinkCodeResult(boolean success, boolean alreadyLinked, String code, int expiresInSeconds, String discordUsername, String message) {
            this.success = success;
            this.alreadyLinked = alreadyLinked;
            this.code = code;
            this.expiresInSeconds = expiresInSeconds;
            this.discordUsername = discordUsername;
            this.message = message;
        }
    }

    /**
     * Generates or retrieves an active Discord link OTP directly via Redis (sub-millisecond latency).
     * Eliminates HTTP 502/Cloudflare outages from blocking in-game /link commands.
     */
    public LinkCodeResult generateLinkCodeDirect(String username, UUID uuid) {
        if (closed || !BharatLoginAPI.isAvailable()) {
            return new LinkCodeResult(false, false, null, 0, null, "Redis pool unavailable");
        }

        try {
            return withConnection(cmds -> {
                String userLower = username.toLowerCase();
                String cacheKeyPlayer = "bmc:link:cache:player:" + userLower;
                String cacheKeyUuid = uuid != null ? "bmc:link:cache:uuid:" + uuid.toString().toLowerCase() : null;

                // 1. Check if user is cached as linked
                String cachedJson = cmds.get(cacheKeyPlayer);
                if (cachedJson == null && cacheKeyUuid != null) {
                    cachedJson = cmds.get(cacheKeyUuid);
                }

                if (cachedJson != null && !cachedJson.contains("\"__notFound\":true")) {
                    try {
                        com.google.gson.JsonObject obj = com.google.gson.JsonParser.parseString(cachedJson).getAsJsonObject();
                        if (obj.has("discord_id") && !obj.get("discord_id").isJsonNull() && !obj.get("discord_id").getAsString().isEmpty()) {
                            String dTag = obj.has("discord_username") && !obj.get("discord_username").isJsonNull()
                                    ? obj.get("discord_username").getAsString()
                                    : obj.get("discord_id").getAsString();
                            return new LinkCodeResult(true, true, null, 0, dTag, "Account already linked");
                        }
                    } catch (Exception ignored) {}
                }

                // 2. Check if an active link OTP already exists in Redis for this player
                String existingCode = cmds.get("bmc:link:user:" + userLower);
                if (existingCode != null && !existingCode.isEmpty()) {
                    Long ttl = cmds.ttl("bmc:link:code:" + existingCode);
                    if (ttl != null && ttl > 0) {
                        return new LinkCodeResult(true, false, existingCode, ttl.intValue(), null, "Existing code retrieved");
                    } else {
                        // Orphaned or expired reverse mapping - clean it up
                        cmds.del("bmc:link:user:" + userLower);
                    }
                }

                // 3. Generate a new secure 6-character OTP (e.g. BMC-4K9W2M) using cryptographically secure RNG
                final String chars = "23456789ABCDEFGHJKLMNPQRSTUVWXYZ";
                StringBuilder sb = new StringBuilder("BMC-");
                java.security.SecureRandom rng = new java.security.SecureRandom();
                for (int i = 0; i < 6; i++) {
                    sb.append(chars.charAt(rng.nextInt(chars.length())));
                }
                String newCode = sb.toString();
                int expirySeconds = 300;

                com.google.gson.JsonObject payload = new com.google.gson.JsonObject();
                payload.addProperty("username", username);
                payload.addProperty("uuid", uuid != null ? uuid.toString() : null);
                payload.addProperty("createdAt", System.currentTimeMillis());

                // Atomic store using Redis transaction (MULTI/EXEC) to prevent orphaned reverse keys
                try {
                    cmds.multi();
                    cmds.setex("bmc:link:code:" + newCode, expirySeconds, payload.toString());
                    cmds.setex("bmc:link:user:" + userLower, expirySeconds, newCode);
                    cmds.exec();
                } catch (Exception mEx) {
                    // Fallback to sequential setex if cluster/proxy limits MULTI
                    cmds.setex("bmc:link:code:" + newCode, expirySeconds, payload.toString());
                    cmds.setex("bmc:link:user:" + userLower, expirySeconds, newCode);
                }

                // Publish generation event for audit/staff visibility
                try {
                    com.google.gson.JsonObject evt = new com.google.gson.JsonObject();
                    evt.addProperty("type", "CODE_GENERATED");
                    evt.addProperty("username", username);
                    evt.addProperty("uuid", uuid != null ? uuid.toString() : null);
                    evt.addProperty("code", newCode);
                    evt.addProperty("timestamp", new java.text.SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'").format(new java.util.Date()));
                    cmds.publish("bmc:discord:link_events", evt.toString());
                } catch (Exception ignored) {}

                return new LinkCodeResult(true, false, newCode, expirySeconds, null, "Generated link code");
            });
        } catch (Exception e) {
            logger.warn("[SocialRedisManager] Direct link code generation error: {}", e.getMessage());
            return new LinkCodeResult(false, false, null, 0, null, e.getMessage());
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
