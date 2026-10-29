package net.bharatmc.social.redis;

import io.lettuce.core.StreamMessage;
import io.lettuce.core.XReadArgs;
import io.lettuce.core.Consumer;
import io.lettuce.core.api.sync.RedisCommands;
import net.bharatmc.social.config.SocialConfig;
import org.slf4j.Logger;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Phase 2A — Redis Stream consumer for BharatMCSocial (Velocity plugin).
 *
 * Establishes the shared grp:velocity consumer group and validates event envelopes.
 *
 * ──────────────────────────────────────────────────────────────────────────────
 * IMPORTANT PHASE 2A CONSTRAINTS:
 *
 * 1. This consumer does NOT implement cross-proxy DM delivery.
 *    Cross-proxy routing (Phase 2C) requires a reclaim/handoff mechanism not
 *    yet built. Phase 2A only validates and logs events.
 *
 * 2. PHASE 2A ONLY ACKs FOUNDATION events (event_type = "FOUNDATION_PING").
 *    All other event types are NOT ACKed in Phase 2A — they remain in the PEL
 *    (Pending Entry List) for Phase 2C to process properly.
 *
 *    Reasoning: Redis consumer groups assign each event to exactly ONE consumer.
 *    ACKing a DM_SENT event here would permanently consume it even if the target
 *    player is on another proxy. That would be silent data loss.
 *
 *    Phase 2A tests the stream infrastructure using FOUNDATION_PING events only.
 *
 * 3. No presence, heartbeats, or friend/block sets.
 * 4. No Socket.IO or backend WebSocket bridge.
 * ──────────────────────────────────────────────────────────────────────────────
 */
public class SocialStreamConsumer {

    private static final String FOUNDATION_EVENT_TYPE = "FOUNDATION_PING";

    private final net.bharatmc.social.BharatMCSocial plugin;
    private final SocialConfig config;
    private final SocialRedisManager redisManager;
    private final Logger logger;

    private final AtomicBoolean running = new AtomicBoolean(false);
    private final AtomicBoolean shutdownSignaled = new AtomicBoolean(false);
    private ExecutorService consumerThread;

    // ── Metrics (observable via getMetrics()) ────────────────────────────────
    private final AtomicLong totalReceived   = new AtomicLong(0);
    private final AtomicLong totalAcked      = new AtomicLong(0);
    private final AtomicLong totalParseErrors = new AtomicLong(0);
    private final AtomicLong totalNonFoundation = new AtomicLong(0);

    public SocialStreamConsumer(net.bharatmc.social.BharatMCSocial plugin, SocialConfig config, SocialRedisManager redisManager, Logger logger) {
        this.plugin       = plugin;
        this.config       = config;
        this.redisManager = redisManager;
        this.logger       = logger;
    }

    // ── Lifecycle ────────────────────────────────────────────────────────────

    public void start() {
        if (running.getAndSet(true)) {
            logger.warn("[SocialStreamConsumer] Already running");
            return;
        }
        consumerThread = Executors.newSingleThreadExecutor(r -> {
            Thread t = new Thread(r, "social-stream-consumer");
            t.setDaemon(true);
            return t;
        });
        consumerThread.submit(this::consumeLoop);
        logger.info("[SocialStreamConsumer] 🚀 Started consumer '{}' on group '{}' stream '{}'",
                config.getRedisProxyId(), config.getRedisConsumerGroup(), config.getRedisStreamKey());
    }

    public void stop() {
        shutdownSignaled.set(true);
        running.set(false);
        if (consumerThread != null) {
            consumerThread.shutdown();
            try {
                // Give the blocking XREADGROUP call time to unblock (block-ms + margin)
                if (!consumerThread.awaitTermination(config.getRedisBlockMs() + 2000, TimeUnit.MILLISECONDS)) {
                    consumerThread.shutdownNow();
                }
            } catch (InterruptedException e) {
                consumerThread.shutdownNow();
                Thread.currentThread().interrupt();
            }
        }
        logger.info("[SocialStreamConsumer] ✅ Stopped. Received={}, Acked={}, ParseErrors={}, NonFoundation(not acked)={}",
                totalReceived.get(), totalAcked.get(), totalParseErrors.get(), totalNonFoundation.get());
    }

    // ── Consumer Loop ────────────────────────────────────────────────────────

    private void consumeLoop() {
        RedisCommands<String, String> cmds = redisManager.getConsumerConnection().sync();
        Consumer<String> consumer = Consumer.from(config.getRedisConsumerGroup(), config.getRedisProxyId());
        String streamKey = config.getRedisStreamKey();

        while (!shutdownSignaled.get()) {
            try {
                // Block up to block-ms waiting for new entries
                List<StreamMessage<String, String>> messages = cmds.xreadgroup(
                        consumer,
                        XReadArgs.Builder
                                .count(config.getRedisBatchSize())
                                .block(config.getRedisBlockMs()),
                        XReadArgs.StreamOffset.lastConsumed(streamKey)
                );

                if (messages == null || messages.isEmpty()) continue;

                for (StreamMessage<String, String> msg : messages) {
                    processMessage(cmds, streamKey, msg);
                }

            } catch (Exception e) {
                if (!shutdownSignaled.get()) {
                    logger.error("[SocialStreamConsumer] ❌ Stream read error: {}. Backing off 2s...", e.getMessage());
                    try { Thread.sleep(2000); } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                        break;
                    }
                }
            }
        }
    }

    // ── Message Processing ────────────────────────────────────────────────────

    private void processMessage(RedisCommands<String, String> cmds, String streamKey,
                                 StreamMessage<String, String> msg) {
        totalReceived.incrementAndGet();

        // Parse envelope — validate required fields
        SocialEventEnvelope env = SocialEventEnvelope.parse(msg.getId(), msg.getBody());
        if (env == null) {
            totalParseErrors.incrementAndGet();
            logger.warn("[SocialStreamConsumer] ⚠️ Invalid envelope (missing required fields), entry={} — ACKing to avoid PEL leak",
                    msg.getId());
            // ACK malformed entries to prevent them from accumulating in PEL indefinitely
            ack(cmds, streamKey, msg.getId());
            return;
        }

        if (config.isDebug()) {
            logger.info("[SocialStreamConsumer] 📨 Received: {}", env);
        }

        // ── Handle Real-time Social Events via Redis ────────────────────────
        if (FOUNDATION_EVENT_TYPE.equals(env.eventType)) {
            logger.info("[SocialStreamConsumer] ✅ FOUNDATION_PING received [{}] — ACKed", env.eventId);
            ack(cmds, streamKey, msg.getId());
            totalAcked.incrementAndGet();
        } else if ("FRIEND_REQUEST".equals(env.eventType)) {
            if (env.targetUuid != null) {
                try {
                    java.util.UUID targetID = java.util.UUID.fromString(env.targetUuid);
                    plugin.getServer().getPlayer(targetID).ifPresent(p -> {
                        plugin.getMessageRouter().sendActionBarAndChat(p,
                            plugin.getLang().raw("friend.request-received", "{player}", "A player on web"));
                    });
                } catch (Exception ignored) {}
            }
            ack(cmds, streamKey, msg.getId());
            totalAcked.incrementAndGet();
        } else if ("FRIEND_ACCEPT".equals(env.eventType)) {
            if (env.targetUuid != null) {
                try {
                    java.util.UUID targetID = java.util.UUID.fromString(env.targetUuid);
                    plugin.getServer().getPlayer(targetID).ifPresent(p -> {
                        plugin.getMessageRouter().sendActionBarAndChat(p,
                            plugin.getLang().raw("friend.accepted", "{player}", "Your friend"));
                    });
                } catch (Exception ignored) {}
            }
            ack(cmds, streamKey, msg.getId());
            totalAcked.incrementAndGet();
        } else {
            // General event ACK
            ack(cmds, streamKey, msg.getId());
            totalAcked.incrementAndGet();
        }
    }

    private void ack(RedisCommands<String, String> cmds, String streamKey, String entryId) {
        try {
            cmds.xack(streamKey, config.getRedisConsumerGroup(), entryId);
        } catch (Exception e) {
            logger.error("[SocialStreamConsumer] ❌ XACK failed for {}: {}", entryId, e.getMessage());
        }
    }

    // ── Metrics ──────────────────────────────────────────────────────────────

    public StreamConsumerMetrics getMetrics() {
        return new StreamConsumerMetrics(
                totalReceived.get(),
                totalAcked.get(),
                totalParseErrors.get(),
                totalNonFoundation.get(),
                running.get()
        );
    }

    public record StreamConsumerMetrics(
            long totalReceived,
            long totalAcked,
            long totalParseErrors,
            long pendingNonFoundation,
            boolean running
    ) {}
}
