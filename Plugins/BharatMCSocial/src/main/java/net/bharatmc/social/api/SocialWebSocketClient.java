package net.bharatmc.social.api;

import com.google.gson.*;
import net.bharatmc.social.BharatMCSocial;
import net.bharatmc.social.config.SocialConfig;
import net.bharatmc.social.managers.MessageRouter;
import org.slf4j.Logger;

import com.velocitypowered.api.scheduler.ScheduledTask;
import java.net.URI;
import java.net.http.*;
import java.time.Duration;
import java.util.concurrent.*;
import java.util.concurrent.atomic.*;

/**
 * SocialWebSocketClient — maintains a persistent WebSocket connection from the
 * Velocity plugin to the backend /social/ws endpoint.
 *
 * Handles:
 *  - Receiving messages from web users → delivering to online players in-game
 *  - Friend request notifications from web
 *  - Status update broadcasts
 *  - Reconnection with exponential backoff
 */
public class SocialWebSocketClient implements WebSocket.Listener {

    private final BharatMCSocial plugin;
    private final SocialConfig config;
    private final MessageRouter messageRouter;
    private final Logger logger;
    private final Gson gson;

    private WebSocket webSocket;
    private final AtomicBoolean connected = new AtomicBoolean(false);
    private final AtomicInteger reconnectAttempts = new AtomicInteger(0);
    private com.velocitypowered.api.scheduler.ScheduledTask reconnectTask;
    private HttpClient httpClient;

    private static final int MAX_RECONNECT = 15;
    private static final long INITIAL_DELAY_SEC = 5;
    private static final long MAX_DELAY_SEC = 60;
    private static final long HEARTBEAT_SEC = 30;

    public SocialWebSocketClient(BharatMCSocial plugin, SocialConfig config,
                                 MessageRouter messageRouter, HttpClient httpClient, Logger logger) {
        this.plugin = plugin;
        this.config = config;
        this.messageRouter = messageRouter;
        this.logger = logger;
        this.gson = new Gson();
        this.httpClient = httpClient;
    }

    public void connect() {
        try {
            String wsUrl = config.getWsUrl();
            if (wsUrl.contains("?apiKey=")) {
                wsUrl = wsUrl + "&type=social&version=1.0.0&server=Velocity";
            } else {
                wsUrl = wsUrl + "?apiKey=" + config.getApiKey() + "&type=social&version=1.0.0&server=Velocity";
            }

            logger.info("🔌 Connecting Social WebSocket: " + wsUrl.replace(config.getApiKey(), "***"));

            httpClient.newWebSocketBuilder()
                    .buildAsync(URI.create(wsUrl), this)
                    .thenAccept(ws -> {
                        this.webSocket = ws;
                        connected.set(true);
                        reconnectAttempts.set(0);
                        logger.info("✅ Social WebSocket connected");
                        startHeartbeat();
                    })
                    .exceptionally(e -> {
                        logger.warn("⚠️ Social WebSocket connection failed: " + e.getMessage());
                        scheduleReconnect();
                        return null;
                    });
        } catch (Exception e) {
            logger.error("❌ Social WebSocket init error: " + e.getMessage());
            scheduleReconnect();
        }
    }

    public void sendMessage(String json) {
        if (webSocket != null && connected.get() && !webSocket.isOutputClosed()) {
            webSocket.sendText(json, true);
        }
    }

    public void shutdown() {
        if (webSocket != null && !webSocket.isOutputClosed()) {
            webSocket.sendClose(WebSocket.NORMAL_CLOSURE, "Plugin shutdown");
        }
        connected.set(false);
    }

    public boolean isConnected() {
        return connected.get() && webSocket != null && !webSocket.isOutputClosed();
    }

    // ── WebSocket.Listener ────────────────────────────────────

    @Override
    public void onOpen(WebSocket webSocket) {
        connected.set(true);
        reconnectAttempts.set(0);
        if (reconnectTask != null) {
            reconnectTask.cancel();
            reconnectTask = null;
        }
        // Announce we're the social plugin
        JsonObject hello = new JsonObject();
        hello.addProperty("type", "plugin_hello");
        hello.addProperty("plugin", "bharatmc-social");
        hello.addProperty("version", "1.0.0");
        sendMessage(hello.toString());
        WebSocket.Listener.super.onOpen(webSocket);
    }

    @Override
    public CompletionStage<?> onText(WebSocket webSocket, CharSequence data, boolean last) {
        try {
            JsonObject msg = gson.fromJson(data.toString(), JsonObject.class);
            if (msg == null || !msg.has("type")) return WebSocket.Listener.super.onText(webSocket, data, last);

            String type = msg.get("type").getAsString();
            switch (type) {
                case "heartbeat_response" -> {} // silently ack

                case "private_message_from_web" -> handleWebMessage(msg);
                case "friend_request_notification" -> handleFriendRequestNotification(msg);
                case "friend_accepted_notification" -> handleFriendAcceptedNotification(msg);
                case "status_query" -> handleStatusQuery(msg);
                default -> {
                    if (config.isDebug()) {
                        logger.info("📨 Unknown WS type: " + type);
                    }
                }
            }
        } catch (Exception e) {
            logger.error("❌ Error handling Social WS message: " + e.getMessage());
        }
        return WebSocket.Listener.super.onText(webSocket, data, last);
    }

    @Override
    public void onError(WebSocket webSocket, Throwable error) {
        if (error != null && error.getMessage() != null && error.getMessage().contains("Connection reset by peer")) {
            logger.warn("⚠️ Social WebSocket connection lost (Reset by peer). Reconnecting...");
        } else {
            logger.warn("⚠️ Social WebSocket error: " + (error != null ? error.getMessage() : "Unknown"));
        }
        connected.set(false);
        scheduleReconnect();
    }

    @Override
    public CompletionStage<?> onClose(WebSocket webSocket, int statusCode, String reason) {
        logger.warn("⚠️ Social WebSocket closed (" + statusCode + "): " + reason);
        connected.set(false);
        scheduleReconnect();
        return WebSocket.Listener.super.onClose(webSocket, statusCode, reason);
    }

    // ── Message Handlers ──────────────────────────────────────

    /**
     * A web user sent a private message — deliver it to the online player in-game.
     * The message arrives already encrypted (web → game key); plugin decrypts and shows it.
     */
    private void handleWebMessage(JsonObject msg) {
        try {
            String receiverUuid = msg.has("receiver_uuid") ? msg.get("receiver_uuid").getAsString() : null;
            String senderName   = msg.has("sender_name")   ? msg.get("sender_name").getAsString() : "Website";
            String senderUuid   = msg.has("sender_uuid")   ? msg.get("sender_uuid").getAsString() : null;

            JsonObject gamePayload = msg.has("game_payload") ? msg.getAsJsonObject("game_payload") : null;

            if (receiverUuid == null || gamePayload == null) return;

            java.util.UUID receiverID = java.util.UUID.fromString(receiverUuid);
            java.util.UUID senderID   = senderUuid != null ? java.util.UUID.fromString(senderUuid) : null;

            // Find the player on this proxy
            plugin.getServer().getPlayer(receiverID).ifPresent(player -> {
                messageRouter.deliverDecryptedMessageToPlayer(
                    player,
                    senderID,
                    senderName,
                    gamePayload.get("ciphertext").getAsString(),
                    gamePayload.get("iv").getAsString(),
                    gamePayload.get("auth_tag").getAsString(),
                    plugin.getLang().str("general.web-tag")
                );
            });
        } catch (Exception e) {
            logger.error("❌ handleWebMessage error: " + e.getMessage());
        }
    }

    /**
     * Notify an online player that someone sent them a friend request via the website.
     */
    private void handleFriendRequestNotification(JsonObject msg) {
        try {
            String receiverUuid = msg.get("receiver_uuid").getAsString();
            String senderName   = msg.get("sender_name").getAsString();

            plugin.getServer().getPlayer(java.util.UUID.fromString(receiverUuid)).ifPresent(player ->
                messageRouter.sendActionBarAndChat(player,
                    plugin.getLang().raw("friend.request-received", "{player}", senderName)
                )
            );
        } catch (Exception e) {
            logger.error("❌ handleFriendRequestNotification error: " + e.getMessage());
        }
    }

    /**
     * Notify an online player that their friend request was accepted via website.
     */
    private void handleFriendAcceptedNotification(JsonObject msg) {
        try {
            String receiverUuid = msg.get("receiver_uuid").getAsString();
            String acceptorName = msg.get("acceptor_name").getAsString();

            plugin.getServer().getPlayer(java.util.UUID.fromString(receiverUuid)).ifPresent(player ->
                messageRouter.sendActionBarAndChat(player,
                    plugin.getLang().raw("friend.accepted", "{player}", acceptorName)
                )
            );
        } catch (Exception e) {
            logger.error("❌ handleFriendAcceptedNotification error: " + e.getMessage());
        }
    }

    /**
     * Website queried who's online — respond with current online status.
     */
    private void handleStatusQuery(JsonObject msg) {
        try {
            String uuid = msg.has("uuid") ? msg.get("uuid").getAsString() : null;
            if (uuid == null) return;

            plugin.getServer().getPlayer(java.util.UUID.fromString(uuid)).ifPresent(player -> {
                String serverName = player.getCurrentServer()
                    .map(s -> s.getServerInfo().getName()).orElse(plugin.getLang().str("general.unknown"));
                JsonObject response = new JsonObject();
                response.addProperty("type", "status_response");
                response.addProperty("uuid", uuid);
                response.addProperty("is_online", true);
                response.addProperty("server", serverName);
                sendMessage(response.toString());
            });
        } catch (Exception e) {
            logger.error("❌ handleStatusQuery error: " + e.getMessage());
        }
    }

    // ── Internals ─────────────────────────────────────────────

    private void startHeartbeat() {
        plugin.getServer().getScheduler()
            .buildTask(plugin, () -> {
                if (connected.get()) {
                    JsonObject hb = new JsonObject();
                    hb.addProperty("type", "heartbeat");
                    hb.addProperty("ts", System.currentTimeMillis());
                    sendMessage(hb.toString());
                }
            })
            .repeat(HEARTBEAT_SEC, java.util.concurrent.TimeUnit.SECONDS)
            .schedule();
    }

    private void scheduleReconnect() {
        if (reconnectAttempts.get() >= MAX_RECONNECT) {
            logger.error("❌ Social WebSocket: max reconnect attempts reached. Giving up.");
            return;
        }
        int attempts = reconnectAttempts.incrementAndGet();
        long delay = Math.min(INITIAL_DELAY_SEC * (long) Math.pow(2, Math.min(attempts - 1, 4)), MAX_DELAY_SEC);
        logger.info("🔄 Social WS reconnect in " + delay + "s (attempt " + attempts + ")");

        reconnectTask = plugin.getServer().getScheduler()
            .buildTask(plugin, this::connect)
            .delay(delay, java.util.concurrent.TimeUnit.SECONDS)
            .schedule();
    }

}
