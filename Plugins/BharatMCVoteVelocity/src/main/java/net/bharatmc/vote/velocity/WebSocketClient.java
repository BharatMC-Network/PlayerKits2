package net.bharatmc.vote.velocity;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import org.slf4j.Logger;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.WebSocket;
import java.time.Duration;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * WebSocket Client for BharatMCVoteVelocity Plugin
 * Connects to backend WebSocket server to report status
 */
public class WebSocketClient implements WebSocket.Listener {

    private final BharatMCVoteVelocity plugin;
    private final Logger logger;
    private final Gson gson;

    private WebSocket webSocket;
    private final AtomicBoolean isConnected;
    private final AtomicInteger reconnectAttempts;
    private HttpClient httpClient;

    private String backendUrl;
    private String apiKey;
    private boolean debug;

    private static final int MAX_RECONNECT_ATTEMPTS = 10;
    private static final long INITIAL_RECONNECT_DELAY_SECONDS = 5;
    private static final long MAX_RECONNECT_DELAY_SECONDS = 60;
    private static final long HEARTBEAT_INTERVAL_SECONDS = 30;
    private static final int CONNECTION_TIMEOUT_SECONDS = 30;

    private StringBuilder messageBuffer;

    public WebSocketClient(BharatMCVoteVelocity plugin, Logger logger, HttpClient httpClient, String backendUrl, String apiKey,
            boolean debug) {
        this.plugin = plugin;
        this.logger = logger;
        this.backendUrl = backendUrl;
        this.apiKey = apiKey;
        this.debug = debug;
        this.gson = new Gson();
        this.isConnected = new AtomicBoolean(false);
        this.reconnectAttempts = new AtomicInteger(0);
        this.messageBuffer = new StringBuilder();

        this.httpClient = httpClient;
    }

    /**
     * Initialize WebSocket connection
     */
    public void initialize() {
        connect();
        startHeartbeat();
    }

    /**
     * Connect to WebSocket server
     */
    private void connect() {
        try {
            // Convert HTTP URL to WebSocket URL
            String wsUrl = backendUrl.replace("http://", "ws://").replace("https://", "wss://");

            // Remove trailing slashes
            wsUrl = wsUrl.replaceAll("/+$", "");

            // Add WebSocket path with vote plugin type
            wsUrl += "/ws?apiKey=" + apiKey + "&server=velocity-vote&type=velocity-vote";

            if (debug) {
                String maskedUrl = wsUrl.replace(apiKey, "***");
                logger.info("[BharatMCVoteVelocity] Connecting to WebSocket: {}", maskedUrl);
            }

            URI wsUri = URI.create(wsUrl);

            CompletableFuture<WebSocket> wsFuture = httpClient.newWebSocketBuilder()
                    .buildAsync(wsUri, this);

            wsFuture.thenAccept(ws -> {
                this.webSocket = ws;
                isConnected.set(true);
                reconnectAttempts.set(0);
                logger.info("[BharatMCVoteVelocity] ✅ WebSocket connected successfully");

                // Send initial status
                sendStatus();
            }).exceptionally(throwable -> {
                logger.warn("[BharatMCVoteVelocity] ❌ WebSocket connection failed: {}", throwable.getMessage());
                scheduleReconnect();
                return null;
            });

        } catch (Exception e) {
            logger.error("[BharatMCVoteVelocity] ❌ Error initializing WebSocket: {}", e.getMessage());
            scheduleReconnect();
        }
    }

    /**
     * Schedule reconnection attempt with exponential backoff
     */
    private void scheduleReconnect() {
        if (reconnectAttempts.get() >= MAX_RECONNECT_ATTEMPTS) {
            logger.warn("[BharatMCVoteVelocity] Max reconnection attempts reached. WebSocket disabled.");
            return;
        }

        int attempts = reconnectAttempts.incrementAndGet();

        // Exponential backoff
        long delaySeconds = Math.min(
                INITIAL_RECONNECT_DELAY_SECONDS * (long) Math.pow(2, Math.min(attempts - 1, 4)),
                MAX_RECONNECT_DELAY_SECONDS);

        if (debug) {
            logger.info("[BharatMCVoteVelocity] 🔄 Scheduling WebSocket reconnect attempt {}/{} in {} seconds",
                    attempts, MAX_RECONNECT_ATTEMPTS, delaySeconds);
        }

        plugin.getProxy().getScheduler()
                .buildTask(plugin, this::connect)
                .delay(delaySeconds, TimeUnit.SECONDS)
                .schedule();
    }

    /**
     * Start heartbeat to keep connection alive
     */
    private void startHeartbeat() {
        plugin.getProxy().getScheduler()
                .buildTask(plugin, () -> {
                    if (isConnected.get() && webSocket != null && !webSocket.isOutputClosed()) {
                        try {
                            JsonObject heartbeat = new JsonObject();
                            heartbeat.addProperty("type", "heartbeat");
                            heartbeat.addProperty("pluginType", "velocity-vote");
                            heartbeat.addProperty("timestamp", System.currentTimeMillis());
                            sendMessage(heartbeat.toString());
                        } catch (Exception e) {
                            if (debug) {
                                logger.warn("[BharatMCVoteVelocity] ⚠️ Error sending heartbeat: {}", e.getMessage());
                            }
                        }
                    }
                })
                .repeat(HEARTBEAT_INTERVAL_SECONDS, TimeUnit.SECONDS)
                .schedule();
    }

    /**
     * Send current status to backend
     */
    public void sendStatus() {
        if (!isConnected.get() || webSocket == null)
            return;

        try {
            JsonObject status = new JsonObject();
            status.addProperty("type", "status");
            status.addProperty("pluginType", "velocity-vote");
            status.addProperty("pluginName", "BharatMCVoteVelocity");
            status.addProperty("pluginVersion", "1.0.0");
            status.addProperty("server", "velocity-vote");
            status.addProperty("connected", true);
            status.addProperty("timestamp", System.currentTimeMillis());

            // Add player count
            int playerCount = plugin.getProxy().getPlayerCount();
            status.addProperty("playerCount", playerCount);

            sendMessage(status.toString());

            if (debug) {
                logger.info("[BharatMCVoteVelocity] 📤 Sent status to backend");
            }
        } catch (Exception e) {
            logger.warn("[BharatMCVoteVelocity] ⚠️ Error sending status: {}", e.getMessage());
        }
    }

    /**
     * Send message via WebSocket
     */
    public void sendMessage(String message) {
        if (webSocket != null && isConnected.get() && !webSocket.isOutputClosed()) {
            webSocket.sendText(message, true);
        }
    }

    /**
     * Check if connected
     */
    public boolean isConnected() {
        return isConnected.get();
    }

    /**
     * Shutdown WebSocket connection
     */
    public void shutdown() {
        isConnected.set(false);
        if (webSocket != null) {
            try {
                webSocket.sendClose(WebSocket.NORMAL_CLOSURE, "Plugin shutdown");
            } catch (Exception ignored) {
            }
        }
    }

    // WebSocket.Listener implementation

    @Override
    public void onOpen(WebSocket webSocket) {
        logger.info("[BharatMCVoteVelocity] 🔌 WebSocket connection opened");
        webSocket.request(1);
    }

    @Override
    public CompletionStage<?> onText(WebSocket webSocket, CharSequence data, boolean last) {
        messageBuffer.append(data);

        if (last) {
            String message = messageBuffer.toString();
            messageBuffer.setLength(0); // Clear buffer without creating new object

            try {
                handleMessage(message);
            } catch (Exception e) {
                if (debug) {
                    logger.warn("[BharatMCVoteVelocity] ⚠️ Error handling WebSocket message: {}", e.getMessage());
                }
            }
        }

        webSocket.request(1);
        return null;
    }

    @Override
    public CompletionStage<?> onClose(WebSocket webSocket, int statusCode, String reason) {
        logger.info("[BharatMCVoteVelocity] 🔌 WebSocket closed: {} - {}", statusCode, reason);
        isConnected.set(false);

        if (statusCode != WebSocket.NORMAL_CLOSURE) {
            scheduleReconnect();
        }

        return null;
    }

    @Override
    public void onError(WebSocket webSocket, Throwable error) {
        logger.warn("[BharatMCVoteVelocity] ❌ WebSocket error: {}", error.getMessage());
        isConnected.set(false);
        scheduleReconnect();
    }

    /**
     * Handle incoming WebSocket message
     */
    private void handleMessage(String message) {
        try {
            JsonObject json = gson.fromJson(message, JsonObject.class);
            String type = json.has("type") ? json.get("type").getAsString() : "";

            switch (type) {
                case "ping":
                    // Respond with pong
                    JsonObject pong = new JsonObject();
                    pong.addProperty("type", "pong");
                    pong.addProperty("timestamp", System.currentTimeMillis());
                    sendMessage(pong.toString());
                    break;

                case "status_request":
                    // Backend requesting status update
                    sendStatus();
                    break;

                case "welcome":
                    if (debug) {
                        logger.info("[BharatMCVoteVelocity] 👋 Received welcome from backend");
                    }
                    break;

                case "vote_party_update":
                    if (json.has("data")) {
                        handleVotePartyUpdate(json.getAsJsonObject("data"));
                    }
                    break;

                case "vote_party_reached":
                    if (json.has("data")) {
                        handleVotePartyReached(json.getAsJsonObject("data"));
                    }
                    break;

                case "vote_received":
                    if (json.has("data")) {
                        handleVoteReceived(json.getAsJsonObject("data"));
                    }
                    break;

                default:
                    if (debug) {
                        logger.info("[BharatMCVoteVelocity] 📥 Received message type: {}", type);
                    }
                    break;
            }
        } catch (Exception e) {
            if (debug) {
                logger.warn("[BharatMCVoteVelocity] ⚠️ Failed to parse WebSocket message: {}", e.getMessage());
            }
        }
    }

    private void handleVotePartyUpdate(JsonObject data) {
        // Sync cache for placeholders
        if (data.has("current") && data.has("required")) {
            int current = data.get("current").getAsInt();
            int required = data.get("required").getAsInt();
            plugin.updateVotePartyCache(current, required);
        }

        // Broadcast fields: broadcast (string), title, actionbar
        if (data.has("broadcast") && !data.get("broadcast").isJsonNull()) {
            String msg = data.get("broadcast").getAsString();
            broadcastMessage(msg);
        }
        // Could handle bossbar here if needed, but chat/title is good for now
    }

    private void handleVotePartyReached(JsonObject data) {
        // Broadcast fields: message (array/string), title, actionbar
        if (data.has("message")) {
            if (data.get("message").isJsonArray()) {
                data.getAsJsonArray("message").forEach(element -> broadcastMessage(element.getAsString()));
            } else if (!data.get("message").isJsonNull()) {
                broadcastMessage(data.get("message").getAsString());
            }
        }

        if (data.has("title") && !data.get("title").isJsonNull()) {
            String titleData = data.get("title").getAsString(); // Format: Title;Subtitle
            String[] parts = titleData.split(";", 2);
            String title = parts[0];
            String subtitle = parts.length > 1 ? parts[1] : "";
            broadcastTitle(title, subtitle);
        }

        if (data.has("actionbar") && !data.get("actionbar").isJsonNull()) {
            broadcastActionBar(data.get("actionbar").getAsString());
        }
    }

    private void handleVoteReceived(JsonObject data) {
        String username = data.has("minecraft_username") ? data.get("minecraft_username").getAsString() : 
                         data.has("username") ? data.get("username").getAsString() : "Someone";
        String service = data.has("serviceName") ? data.get("serviceName").getAsString() : "Vote";

        // Format: &a&lVOTE: &e{player} &7just voted on &b{service}&7! &d/vote
        String message = "&a&lVOTE: &e" + username + " &7just voted on &b" + service + "&7! &d/vote";
        broadcastMessage(message);
    }

    private void broadcastMessage(String text) {
        if (text == null || text.isEmpty())
            return;
        var serializer = net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer.legacyAmpersand();
        net.kyori.adventure.text.Component component = serializer.deserialize(text);
        plugin.getProxy().sendMessage(component);
    }

    private void broadcastTitle(String title, String subtitle) {
        if (title == null)
            title = "";
        if (subtitle == null)
            subtitle = "";
        var serializer = net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer.legacyAmpersand();
        net.kyori.adventure.title.Title t = net.kyori.adventure.title.Title.title(
                serializer.deserialize(title),
                serializer.deserialize(subtitle),
                net.kyori.adventure.title.Title.Times.times(
                        java.time.Duration.ofMillis(500),
                        java.time.Duration.ofMillis(5000),
                        java.time.Duration.ofMillis(1000)));
        plugin.getProxy().getAllPlayers().forEach(p -> p.showTitle(t));
    }

    private void broadcastActionBar(String text) {
        if (text == null || text.isEmpty())
            return;
        var serializer = net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer.legacyAmpersand();
        net.kyori.adventure.text.Component component = serializer.deserialize(text);
        plugin.getProxy().getAllPlayers().forEach(p -> p.sendActionBar(component));
    }
}
