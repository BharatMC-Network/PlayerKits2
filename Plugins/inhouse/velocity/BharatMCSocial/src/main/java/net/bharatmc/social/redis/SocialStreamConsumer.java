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
 * Uses shared Redis connection via SocialRedisManager.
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

    // ── Metrics ──────────────────────────────────────────────────────────────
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

    private void consumeLoop() {
        Consumer<String> consumer = Consumer.from(config.getRedisConsumerGroup(), config.getRedisProxyId());
        String streamKey = config.getRedisStreamKey();

        // Wait quietly for BharatLoginAPI to become available (startup race with bharatmc-login).
        // BharatMCSocial starts after bharatmc-login per @Dependency, but the API provider
        // may not be set until bharatmc-login's onProxyInitialize fully completes.
        waitForLoginApi();

        if (shutdownSignaled.get()) return;

        // Ensure consumer group exists now that the API is ready
        redisManager.ensureConsumerGroupExists();

        while (!shutdownSignaled.get()) {
            try {
                redisManager.withConnection(cmds -> {
                    List<StreamMessage<String, String>> messages = cmds.xreadgroup(
                            consumer,
                            XReadArgs.Builder
                                    .count(config.getRedisBatchSize())
                                    .block(config.getRedisBlockMs()),
                            XReadArgs.StreamOffset.lastConsumed(streamKey)
                    );

                    if (messages != null && !messages.isEmpty()) {
                        for (StreamMessage<String, String> msg : messages) {
                            processMessage(cmds, streamKey, msg);
                        }
                    }
                    return null;
                });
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

    private void processMessage(RedisCommands<String, String> cmds, String streamKey,
                                 StreamMessage<String, String> msg) {
        totalReceived.incrementAndGet();

        SocialEventEnvelope env = SocialEventEnvelope.parse(msg.getId(), msg.getBody());
        if (env == null) {
            totalParseErrors.incrementAndGet();
            logger.warn("[SocialStreamConsumer] ⚠️ Invalid envelope, entry={} — ACKing to avoid PEL leak", msg.getId());
            ack(cmds, streamKey, msg.getId());
            return;
        }

        if (config.isDebug()) {
            logger.info("[SocialStreamConsumer] 📨 Received: {}", env);
        }

        if (FOUNDATION_EVENT_TYPE.equals(env.eventType)) {
            ack(cmds, streamKey, msg.getId());
            totalAcked.incrementAndGet();
            if (config.isDebug()) {
                logger.info("[SocialStreamConsumer] ✅ ACKed FOUNDATION_PING entry {}", msg.getId());
            }
        } else if ("DM_SENT".equalsIgnoreCase(env.eventType)) {
            ack(cmds, streamKey, msg.getId());
            totalAcked.incrementAndGet();
            handleDmDelivery(env, msg.getBody());
        } else if ("DISCORD_LINKED".equalsIgnoreCase(env.eventType)) {
            ack(cmds, streamKey, msg.getId());
            totalAcked.incrementAndGet();
            handleDiscordLinkedNotification(env, msg.getBody());
        } else {
            totalNonFoundation.incrementAndGet();
        }
    }

    private void handleDmDelivery(SocialEventEnvelope env, java.util.Map<String, String> body) {
        try {
            if (env.targetUuid == null) return;
            java.util.UUID targetUuid = java.util.UUID.fromString(env.targetUuid);
            java.util.Optional<com.velocitypowered.api.proxy.Player> recipientOpt = plugin.getServer().getPlayer(targetUuid);
            if (recipientOpt.isEmpty()) return; // Player is not connected to this proxy

            com.velocitypowered.api.proxy.Player recipient = recipientOpt.get();
            java.util.UUID sourceUuid = null;
            if (env.sourceUuid != null) {
                try { sourceUuid = java.util.UUID.fromString(env.sourceUuid); } catch (Exception ignored) {}
            }

            String senderName = body.getOrDefault("sender_name", "Someone");
            String ciphertext = body.get("game_ciphertext");
            String iv = body.get("game_iv");
            String authTag = body.get("game_auth_tag");

            if (ciphertext == null && body.containsKey("payload")) {
                try {
                    com.google.gson.JsonObject pJson = com.google.gson.JsonParser.parseString(body.get("payload")).getAsJsonObject();
                    if (pJson.has("sender_name")) senderName = pJson.get("sender_name").getAsString();
                    if (pJson.has("game_payload")) {
                        com.google.gson.JsonObject gp = pJson.getAsJsonObject("game_payload");
                        ciphertext = gp.has("ciphertext") ? gp.get("ciphertext").getAsString() : null;
                        iv = gp.has("iv") ? gp.get("iv").getAsString() : null;
                        authTag = gp.has("auth_tag") ? gp.get("auth_tag").getAsString() : null;
                    }
                } catch (Exception ignored) {}
            }

            if (ciphertext != null && iv != null && authTag != null) {
                plugin.getMessageRouter().deliverDecryptedMessageToPlayer(
                        recipient, sourceUuid, senderName, ciphertext, iv, authTag, "§7[§eWeb§7]"
                );
                logger.info("[SocialStreamConsumer] 💬 Delivered web message to {} in-game from {}", recipient.getUsername(), senderName);
            }
        } catch (Exception ex) {
            logger.error("[SocialStreamConsumer] Failed to deliver incoming DM: {}", ex.getMessage());
        }
    }

    private void handleDiscordLinkedNotification(SocialEventEnvelope env, java.util.Map<String, String> body) {
        try {
            com.velocitypowered.api.proxy.Player player = null;

            // 1. Try finding online player by UUID if provided
            if (env.targetUuid != null && !env.targetUuid.isBlank()) {
                try {
                    java.util.UUID u = java.util.UUID.fromString(env.targetUuid);
                    player = plugin.getServer().getPlayer(u).orElse(null);
                } catch (Exception ignored) {}
            }

            // 2. Fall back to finding online player by username
            if (player == null) {
                String username = body.get("username");
                if (username != null && !username.isBlank()) {
                    player = plugin.getServer().getPlayer(username).orElse(null);
                }
            }

            // If player is not connected to this proxy instance, nothing to display here
            if (player == null) return;

            String discordTag = body.getOrDefault("discord_username", "Discord");
            if (discordTag.isBlank()) {
                discordTag = "Discord";
            }

            net.kyori.adventure.text.Component message = net.kyori.adventure.text.Component.text()
                .append(net.kyori.adventure.text.Component.text("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n", net.kyori.adventure.text.format.NamedTextColor.DARK_GRAY))
                .append(net.kyori.adventure.text.Component.text("           BHARATMC DISCORD LINK\n\n", net.kyori.adventure.text.format.NamedTextColor.GOLD, net.kyori.adventure.text.format.TextDecoration.BOLD))
                .append(net.kyori.adventure.text.Component.text("✅ Your account was successfully linked to ", net.kyori.adventure.text.format.NamedTextColor.GREEN))
                .append(net.kyori.adventure.text.Component.text(discordTag, net.kyori.adventure.text.format.NamedTextColor.AQUA, net.kyori.adventure.text.format.TextDecoration.BOLD))
                .append(net.kyori.adventure.text.Component.text("!\n", net.kyori.adventure.text.format.NamedTextColor.GREEN))
                .append(net.kyori.adventure.text.Component.text("You now have access to verified member perks and Discord sync.", net.kyori.adventure.text.format.NamedTextColor.GRAY))
                .append(net.kyori.adventure.text.Component.text("\n━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━\n", net.kyori.adventure.text.format.NamedTextColor.DARK_GRAY))
                .build();

            player.sendMessage(message);
            logger.info("[SocialStreamConsumer] 🔗 Sent in-game link success notification to {}", player.getUsername());
        } catch (Exception ex) {
            logger.error("[SocialStreamConsumer] Failed to deliver link notification: {}", ex.getMessage());
        }
    }

    /**
     * Waits quietly for BharatLoginAPI to become available, up to 30 seconds.
     * This resolves the startup race where BharatMCSocial's stream consumer thread
     * fires before BharatLogin finishes calling BharatLoginAPI.setProvider().
     */
    private void waitForLoginApi() {
        long deadline = System.currentTimeMillis() + 30_000L;
        int waited = 0;
        while (!com.bharatmc.login.api.BharatLoginAPI.isAvailable() && !shutdownSignaled.get()) {
            if (System.currentTimeMillis() > deadline) {
                logger.error("[SocialStreamConsumer] ❌ BharatLoginAPI still not available after 30s — aborting consumer.");
                shutdownSignaled.set(true);
                running.set(false);
                return;
            }
            if (waited == 0) {
                logger.info("[SocialStreamConsumer] ⏳ Waiting for BharatLoginAPI to become ready...");
            }
            waited++;
            try { Thread.sleep(250); } catch (InterruptedException ie) {
                Thread.currentThread().interrupt();
                return;
            }
        }
        if (com.bharatmc.login.api.BharatLoginAPI.isAvailable()) {
            logger.info("[SocialStreamConsumer] ✅ BharatLoginAPI ready. Starting stream consumption.");
        }
    }

    private void ack(RedisCommands<String, String> cmds, String streamKey, String messageId) {
        try {
            cmds.xack(streamKey, config.getRedisConsumerGroup(), messageId);
        } catch (Exception e) {
            logger.error("[SocialStreamConsumer] ❌ Failed to ACK message {}: {}", messageId, e.getMessage());
        }
    }

    public long getTotalReceived() { return totalReceived.get(); }
    public long getTotalAcked() { return totalAcked.get(); }
    public long getTotalParseErrors() { return totalParseErrors.get(); }
    public long getTotalNonFoundation() { return totalNonFoundation.get(); }
}
