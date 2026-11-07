package net.bharatmc.social.managers;

import com.bharatmc.login.api.BharatLoginAPI;

import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.api.proxy.ProxyServer;
import net.bharatmc.social.BharatMCSocial;
import net.bharatmc.social.api.SocialApiClient;
import net.bharatmc.social.config.SocialConfig;
import net.bharatmc.social.crypto.ECDHKeyManager;
import net.bharatmc.social.crypto.ECDHKeyManager.EncryptedMessage;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.slf4j.Logger;

import java.util.*;
import java.util.concurrent.*;

/**
 * MessageRouter — core message routing engine.
 *
 * Responsibilities:
 *  - Encrypts outgoing /msg messages with both GAME and WEB public keys
 *  - Decrypts incoming messages for display in-game
 *  - Tracks "last sender" per player for /r replies
 *  - Enforces rate limits (per player)
 *  - Falls back to /mail for offline players
 *  - Sends formatted chat messages & action bars
 */
public class MessageRouter {

    private final BharatMCSocial plugin;
    private final ProxyServer server;
    private final SocialConfig config;
    private final SocialApiClient apiClient;
    private final ECDHKeyManager keyManager;
    private final Logger logger;

    // Last sender per player UUID (for /r command)
    private final Map<UUID, UUID> lastSenders = new ConcurrentHashMap<>();
    private final Map<UUID, String> lastSenderNames = new ConcurrentHashMap<>();

    // Rate limiting: uuid → last message timestamp
    private final Map<UUID, Long> lastMessageTime = new ConcurrentHashMap<>();

    // DND list (loaded from API on join, cached here)
    private final Set<UUID> dndPlayers = ConcurrentHashMap.newKeySet();

    // Toggle msg off list
    private final Set<UUID> msgDisabledPlayers = ConcurrentHashMap.newKeySet();

    // Purged tracker for warnings
    private final Set<UUID> purgedPlayers = ConcurrentHashMap.newKeySet();

    public MessageRouter(BharatMCSocial plugin) {
        this.plugin = plugin;
        this.server = plugin.getServer();
        this.config = plugin.getConfig();
        this.apiClient = plugin.getApiClient();
        this.keyManager = plugin.getKeyManager();
        this.logger = plugin.getLogger();
    }

    /**
     * Handle a /msg command from a player.
     */
    public void routePrivateMessage(Player sender, String recipientName, String plaintext) {
        UUID senderUuid = sender.getUniqueId();
        String senderName = sender.getUsername();

        // Rate limit check
        if (isRateLimited(senderUuid)) {
            sendChat(sender, plugin.getLang().get("msg.rate-limited"));
            return;
        }

        // Self-message check
        if (senderName.equalsIgnoreCase(recipientName)) {
            sendChat(sender, plugin.getLang().get("msg.self"));
            return;
        }

        // Max length check
        if (plaintext.length() > config.getMaxMessageLength()) {
            sendChat(sender, plugin.getLang().raw("msg.max-length", "{max}", String.valueOf(config.getMaxMessageLength())));
            return;
        }

        // Find recipient — first check online players
        Optional<Player> onlineRecipient = server.getPlayer(recipientName);
        UUID recipientUuid;
        String recipientUuidStr;

        if (onlineRecipient.isPresent()) {
            recipientUuid = onlineRecipient.get().getUniqueId();
            recipientUuidStr = recipientUuid.toString();

            // Check DND
            if (dndPlayers.contains(recipientUuid)) {
                sendChat(sender, plugin.getLang().get("msg.dnd"));
                return;
            }
            // Check msg disabled
            if (msgDisabledPlayers.contains(recipientUuid)) {
                sendChat(sender, plugin.getLang().get("msg.disabled"));
                return;
            }
        } else {
            // Fast offline UUID resolution via shared BharatLogin API (No HTTP round-trip lag)
            UUID offlineUuid = null;
            if (BharatLoginAPI.isAvailable()) {
                offlineUuid = BharatLoginAPI.get().getPlayerUUID(recipientName);
            }
            if (offlineUuid != null) {
                final UUID destUuid = offlineUuid;
                EncryptedMessage channelPayload = keyManager.encryptChannel(senderUuid, destUuid, plaintext);
                if (channelPayload == null) channelPayload = createFallbackEncryption(plaintext);
                String serverContext = sender.getCurrentServer().map(s -> s.getServerInfo().getName()).orElse("Lobby");
                
                // Send real-time Web DM so the web user receives the message instantly
                apiClient.sendEncryptedMessage(senderUuid, senderName, destUuid, recipientName, channelPayload, channelPayload, serverContext);

                // Check if the recipient is online on the Website (separate Redis hash `network:web_online`)
                boolean isWebOnline = plugin.getRedisManager() != null
                        && plugin.getRedisManager().isPlayerWebOnline(recipientName, destUuid);

                if (isWebOnline) {
                    // Recipient is online on Website — delivered live, do NOT send offline mail
                    Component toSenderMsg = plugin.getLang().raw("msg.format-sent",
                        "{receiver}", recipientName + " §7[§aWeb§7]",
                        "{message}", plaintext);
                    sendChat(sender, toSenderMsg);
                } else {
                    // Recipient is offline in-game AND offline on Web (or check API fallback) — record in mail inbox
                    apiClient.sendMail(senderUuid, senderName, destUuid, plaintext)
                        .thenAccept(ok -> {
                            Component toSenderMsg = plugin.getLang().raw("msg.format-sent",
                                "{receiver}", recipientName,
                                "{message}", plaintext);
                            sendChat(sender, toSenderMsg);
                            sendChat(sender, plugin.getLang().raw("msg.offline-fallback", "{player}", recipientName));
                        });
                }

                // Track for /r
                lastSenders.put(destUuid, senderUuid);
                lastSenderNames.put(destUuid, senderName);
                lastSenders.put(senderUuid, destUuid);
                lastSenderNames.put(senderUuid, recipientName);
                lastMessageTime.put(senderUuid, System.currentTimeMillis());
                return;
            }

            // Fallback to API if not cached locally
            apiClient.resolvePlayer(recipientName).thenAccept(playerData -> {
                if (playerData == null || !playerData.has("uuid")) {
                    sendChat(sender, plugin.getLang().raw("general.no-player", "{player}", recipientName));
                    return;
                }
                UUID resolvedUuid = UUID.fromString(playerData.get("uuid").getAsString());
                EncryptedMessage channelPayload = keyManager.encryptChannel(senderUuid, resolvedUuid, plaintext);
                if (channelPayload == null) channelPayload = createFallbackEncryption(plaintext);
                String serverContext = sender.getCurrentServer().map(s -> s.getServerInfo().getName()).orElse("Lobby");

                // Always send encrypted DM so web conversations stay synced
                apiClient.sendEncryptedMessage(senderUuid, senderName, resolvedUuid, recipientName, channelPayload, channelPayload, serverContext);

                boolean isWebOnline = plugin.getRedisManager() != null
                        && plugin.getRedisManager().isPlayerWebOnline(recipientName, resolvedUuid);

                if (isWebOnline) {
                    Component toSenderMsg = plugin.getLang().raw("msg.format-sent",
                        "{receiver}", recipientName + " §7[§aWeb§7]",
                        "{message}", plaintext);
                    sendChat(sender, toSenderMsg);
                } else {
                    apiClient.sendMail(senderUuid, senderName, resolvedUuid, plaintext)
                        .thenAccept(ok -> {
                            if (ok) {
                                Component toSenderMsg = plugin.getLang().raw("msg.format-sent",
                                    "{receiver}", recipientName,
                                    "{message}", plaintext);
                                sendChat(sender, toSenderMsg);
                                sendChat(sender, plugin.getLang().raw("msg.offline-fallback", "{player}", recipientName));
                            } else {
                                sendChat(sender, plugin.getLang().raw("general.no-player", "{player}", recipientName));
                            }
                        });
                }

                lastSenders.put(resolvedUuid, senderUuid);
                lastSenderNames.put(resolvedUuid, senderName);
                lastSenders.put(senderUuid, resolvedUuid);
                lastSenderNames.put(senderUuid, recipientName);
                lastMessageTime.put(senderUuid, System.currentTimeMillis());
            });
            return;
        }

        final UUID finalRecipientUuid = recipientUuid;
        final Player finalRecipient = onlineRecipient.get();

        // Fetch recipient's public keys (game + web)
        apiClient.fetchPublicKeys(finalRecipientUuid).thenAccept(keys -> {
            boolean hasKeys = (keys != null);

            // Cache the game public key for ECDH if present
            if (hasKeys && keys.has("game_public_key") && !keys.get("game_public_key").isJsonNull()) {
                keyManager.cacheRemotePublicKey(finalRecipientUuid, keys.get("game_public_key").getAsString());
            }

            // Encrypt with Standard Channel AES-256-GCM key (shared seamlessly with Web & In-Game)
            EncryptedMessage channelEnc = keyManager.encryptChannel(senderUuid, finalRecipientUuid, plaintext);
            EncryptedMessage gameEncrypted = channelEnc != null ? channelEnc : (hasKeys ? keyManager.encrypt(senderUuid, finalRecipientUuid, plaintext) : null);
            EncryptedMessage webEncrypted = channelEnc != null ? channelEnc : null;

            if (webEncrypted == null && hasKeys && keys.has("web_public_key") && !keys.get("web_public_key").isJsonNull()) {
                UUID tempWebUuid = UUID.nameUUIDFromBytes(("web:" + finalRecipientUuid).getBytes());
                keyManager.cacheRemotePublicKey(tempWebUuid, keys.get("web_public_key").getAsString());
                webEncrypted = keyManager.encrypt(senderUuid, tempWebUuid, plaintext);
            }

            // Get sender's current server context
            String serverContext = sender.getCurrentServer()
                    .map(s -> s.getServerInfo().getName())
                    .orElse("Lobby");

            // Ensure we have valid payload for persistence even if keys are absent
            EncryptedMessage effectiveGameEnc = (gameEncrypted != null) ? gameEncrypted : createFallbackEncryption(plaintext);
            // If webEncrypted is null, supply fallback plaintext base64 so web dashboard can display it
            EncryptedMessage effectiveWebEnc = (webEncrypted != null) ? webEncrypted : createFallbackEncryption(plaintext);

            // 1. Buffer directly into Redis (Fast, in-memory, zero DB lag)
            if (plugin.getRedisManager() != null) {
                try {
                    com.google.gson.JsonObject redisObj = new com.google.gson.JsonObject();
                    redisObj.addProperty("sender_uuid", senderUuid.toString());
                    redisObj.addProperty("sender_name", senderName);
                    redisObj.addProperty("receiver_uuid", finalRecipientUuid.toString());
                    redisObj.addProperty("receiver_name", recipientName);

                    com.google.gson.JsonObject gPay = new com.google.gson.JsonObject();
                    gPay.addProperty("ciphertext", effectiveGameEnc.ciphertext);
                    gPay.addProperty("iv", effectiveGameEnc.iv);
                    gPay.addProperty("auth_tag", effectiveGameEnc.authTag);
                    redisObj.add("game_payload", gPay);

                    com.google.gson.JsonObject wPay = new com.google.gson.JsonObject();
                    wPay.addProperty("ciphertext", effectiveWebEnc.ciphertext);
                    wPay.addProperty("iv", effectiveWebEnc.iv);
                    wPay.addProperty("auth_tag", effectiveWebEnc.authTag);
                    redisObj.add("web_payload", wPay);

                    com.google.gson.JsonObject ctxObj = new com.google.gson.JsonObject();
                    ctxObj.addProperty("server", serverContext);
                    ctxObj.addProperty("timestamp", System.currentTimeMillis());
                    redisObj.add("context", ctxObj);
                    plugin.getRedisManager().bufferSocialMessage(redisObj.toString(), senderUuid, finalRecipientUuid);
                } catch (Exception ex) {
                    logger.warn("[MessageRouter] Redis buffering failed: {}", ex.getMessage());
                }
            }

            // 2. Also forward to API for persistent delivery to Postgres social_messages
            apiClient.sendEncryptedMessage(
                senderUuid, senderName,
                finalRecipientUuid, recipientName,
                effectiveGameEnc,
                effectiveWebEnc,
                serverContext
            );

            // Show message to sender
            Component toSenderMsg = plugin.getLang().raw("msg.format-sent",
                "{receiver}", recipientName,
                "{message}", plaintext);
            sendChat(sender, toSenderMsg);

            // Deliver to recipient in-game
            if (gameEncrypted != null) {
                // Ensure recipient has sender's public key cached
                String senderPubKey = keyManager.getPublicKeyBase64(senderUuid);
                if (senderPubKey != null) {
                    keyManager.cacheRemotePublicKey(senderUuid, senderPubKey);
                }

                String decrypted = keyManager.decrypt(
                    finalRecipientUuid, senderUuid,
                    gameEncrypted.ciphertext, gameEncrypted.iv, gameEncrypted.authTag
                );

                Component displayMsg = plugin.getLang().raw("msg.format-receive",
                    "{sender}", senderName,
                    "{receiver}", recipientName,
                    "{message}", decrypted != null ? decrypted : "(encrypted)");

                sendChat(finalRecipient, displayMsg);
                if (isPurged(senderUuid)) {
                    sendChat(finalRecipient, Component.text(" "));
                    sendChat(finalRecipient, Component.text("          §c§lWARNING: §7This user (" + senderName + ") was previously purged or unregistered."));
                    sendChat(finalRecipient, Component.text(" "));
                } else {
                    sendActionBar(finalRecipient, plugin.getLang().raw("msg.received-notify", "{sender}", senderName));
                }
            } else {
                // Fallback unencrypted in-game display
                Component toRecipient = plugin.getLang().raw("msg.format-receive",
                    "{sender}", senderName, "{receiver}", recipientName, "{message}", plaintext);
                sendChat(finalRecipient, toRecipient);
                if (isPurged(senderUuid)) {
                    sendChat(finalRecipient, Component.text(" "));
                    sendChat(finalRecipient, Component.text("          §c§lWARNING: §7This user (" + senderName + ") was previously purged or unregistered."));
                    sendChat(finalRecipient, Component.text(" "));
                } else {
                    sendActionBar(finalRecipient, plugin.getLang().raw("msg.received-notify", "{sender}", senderName));
                }
            }

            // Track for /r
            lastSenders.put(finalRecipientUuid, senderUuid);
            lastSenderNames.put(finalRecipientUuid, senderName);
            lastSenders.put(senderUuid, finalRecipientUuid);
            lastSenderNames.put(senderUuid, recipientName);

            // Update rate limit
            lastMessageTime.put(senderUuid, System.currentTimeMillis());

        }).exceptionally(e -> {
            logger.error("❌ Error routing message: " + e.getMessage());
            sendChat(sender, plugin.getLang().get("general.error"));
            return null;
        });
    }

    /**
     * Handle /r (reply) command.
     */
    public void routeReply(Player sender, String message) {
        UUID lastSenderUuid = lastSenders.get(sender.getUniqueId());
        String lastSenderName = lastSenderNames.get(sender.getUniqueId());

        if (lastSenderUuid == null || lastSenderName == null) {
            sendChat(sender, plugin.getLang().get("msg.no-reply"));
            return;
        }

        routePrivateMessage(sender, lastSenderName, message);
    }

    /**
     * Decrypt and show a message to a player (called by WS bridge for web→game).
     */
    public void deliverDecryptedMessageToPlayer(Player recipient, UUID senderUuid, String senderName,
                                                 String ciphertext, String iv, String authTag,
                                                 String serverContext) {
        String decrypted = null;
        if (senderUuid != null) {
            decrypted = keyManager.decrypt(recipient.getUniqueId(), senderUuid, ciphertext, iv, authTag);
        }

        Component msg = LegacyComponentSerializer.legacyAmpersand().deserialize(
            "&8[&eWeb&8] &7" + senderName + " &f→ &7" + recipient.getUsername() + "&8: &f" + (decrypted != null ? decrypted : "(encrypted)")
        );

        sendChat(recipient, msg);
        if (senderUuid != null && isPurged(senderUuid)) {
            sendChat(recipient, Component.text(" "));
            sendChat(recipient, Component.text("          §c§lWARNING: §7This user (" + senderName + ") was previously purged or unregistered."));
            sendChat(recipient, Component.text(" "));
        } else {
            Component notify = plugin.getLang().has("msg.received-notify")
                ? plugin.getLang().raw("msg.received-notify", "{sender}", senderName)
                : LegacyComponentSerializer.legacyAmpersand().deserialize("&bNew message from &f" + senderName);
            sendActionBar(recipient, notify);
        }

        if (senderUuid != null) {
            lastSenders.put(recipient.getUniqueId(), senderUuid);
            lastSenderNames.put(recipient.getUniqueId(), senderName);
        }
    }

    public void sendActionBarAndChat(Player player, Component msg) {
        sendChat(player, msg);
        sendActionBar(player, msg);
    }

    public void sendChat(Player player, Component msg) {
        player.sendMessage(msg);
    }

    public void sendActionBar(Player player, Component msg) {
        player.sendActionBar(msg);
    }

    // DND / toggle management (called by commands)

    public boolean isDnd(UUID uuid)          { return dndPlayers.contains(uuid); }
    public void setDnd(UUID uuid, boolean on) {
        if (on) dndPlayers.add(uuid); else dndPlayers.remove(uuid);
    }

    public boolean isMsgDisabled(UUID uuid)            { return msgDisabledPlayers.contains(uuid); }
    public void setMsgDisabled(UUID uuid, boolean off) {
        if (off) msgDisabledPlayers.add(uuid); else msgDisabledPlayers.remove(uuid);
    }

    public boolean isPurged(UUID uuid)                 { return purgedPlayers.contains(uuid); }
    public void setPurged(UUID uuid, boolean purged)   {
        if (purged) purgedPlayers.add(uuid); else purgedPlayers.remove(uuid);
    }

    public Optional<UUID> getLastSender(UUID uuid) {
        return Optional.ofNullable(lastSenders.get(uuid));
    }

    public void cleanup(UUID uuid) {
        lastSenders.remove(uuid);
        lastSenderNames.remove(uuid);
        lastMessageTime.remove(uuid);
        dndPlayers.remove(uuid);
        msgDisabledPlayers.remove(uuid);
        purgedPlayers.remove(uuid);
    }

    // ── Private ───────────────────────────────────────────────

    private boolean isRateLimited(UUID uuid) {
        long now = System.currentTimeMillis();
        long last = lastMessageTime.getOrDefault(uuid, 0L);
        long minInterval = 1000L / config.getRateLimitPerSecond();
        return (now - last) < minInterval;
    }

    private void deliverUnencryptedMessage(Player sender, Player recipient,
                                           String senderName, String recipientName, String plaintext) {
        Component toSender = plugin.getLang().raw("msg.format-sent",
            "{receiver}", recipientName, "{message}", plaintext);
        Component toRecipient = plugin.getLang().raw("msg.format-receive",
            "{sender}", senderName, "{receiver}", recipientName, "{message}", plaintext);
        sendChat(sender, toSender);
        sendChat(recipient, toRecipient);
        if (isPurged(sender.getUniqueId())) {
            sendChat(recipient, Component.text(" "));
            sendChat(recipient, Component.text("          §c§lWARNING: §7This user (" + senderName + ") was previously purged or unregistered."));
            sendChat(recipient, Component.text(" "));
        } else {
            sendActionBar(recipient, plugin.getLang().raw("msg.received-notify", "{sender}", senderName));
        }
    }

    private EncryptedMessage createFallbackEncryption(String plaintext) {
        // No-op fallback — returns plaintext as "ciphertext" (used only when no keys)
        String encoded = Base64.getEncoder().encodeToString(plaintext.getBytes());
        return new EncryptedMessage(encoded, "AAAAAAAAAAAAAAAA", "AAAAAAAAAAAAAAAA");
    }
}
