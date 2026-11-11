package net.bharatmc.social.api;

import com.google.gson.*;
import net.bharatmc.social.config.SocialConfig;
import net.bharatmc.social.crypto.ECDHKeyManager.EncryptedMessage;
import org.slf4j.Logger;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.net.URI;
import java.net.http.*;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.*;
import java.util.concurrent.CompletableFuture;

/**
 * SocialApiClient — HTTP client for all /social/* API endpoints.
 *
 * Authentication: x-api-key + x-timestamp + x-signature (HMAC-SHA256)
 * Same security pattern as existing BharatMCStoreVelocity.
 */
public class SocialApiClient {

    private final SocialConfig config;
    private final Logger logger;
    private final HttpClient httpClient;
    private final Gson gson;

    public SocialApiClient(SocialConfig config, HttpClient httpClient, Logger logger) {
        this.config = config;
        this.logger = logger;
        this.gson = new GsonBuilder().create();
        this.httpClient = httpClient;
    }

    // ── Key Management ────────────────────────────────────────

    /**
     * Upload this player's game public key to the API.
     */
    public CompletableFuture<Boolean> uploadPublicKey(UUID uuid, String publicKeyBase64) {
        JsonObject body = new JsonObject();
        body.addProperty("uuid", uuid.toString());
        body.addProperty("game_public_key", publicKeyBase64);

        return post("/social/keys", body.toString())
                .thenApply(resp -> resp.statusCode() == 200 || resp.statusCode() == 201)
                .exceptionally(e -> {
                    logger.warn("⚠️ Failed to upload public key for " + uuid + ": " + e.getMessage());
                    return false;
                });
    }

    /**
     * Fetch a player's public key (game + web) for encrypting to them.
     * Returns JsonObject with game_public_key and web_public_key fields.
     */
    public CompletableFuture<JsonObject> fetchPublicKeys(UUID uuid) {
        return get("/social/keys/" + uuid)
                .thenApply(resp -> {
                    if (resp.statusCode() == 200) {
                        return gson.fromJson(resp.body(), JsonObject.class);
                    }
                    return null;
                })
                .exceptionally(e -> {
                    logger.warn("⚠️ Failed to fetch public keys for " + uuid + ": " + e.getMessage());
                    return null;
                });
    }

    // ── Messaging ─────────────────────────────────────────────

    /**
     * Store an encrypted private message.
     * Both game_ciphertext and web_ciphertext are stored so recipient can decrypt from either client.
     */
    public CompletableFuture<Boolean> sendEncryptedMessage(
            UUID senderUuid, String senderName,
            UUID receiverUuid, String receiverName,
            EncryptedMessage gameEncrypted,   // encrypted with recipient's GAME public key
            EncryptedMessage webEncrypted,    // encrypted with recipient's WEB public key (may be null if no web key)
            String serverContext
    ) {
        JsonObject body = new JsonObject();
        body.addProperty("sender_uuid", senderUuid.toString());
        body.addProperty("sender_name", senderName);
        body.addProperty("receiver_uuid", receiverUuid.toString());
        body.addProperty("receiver_name", receiverName);

        // Game-encrypted payload
        JsonObject gamePart = new JsonObject();
        gamePart.addProperty("ciphertext", gameEncrypted.ciphertext);
        gamePart.addProperty("iv", gameEncrypted.iv);
        gamePart.addProperty("auth_tag", gameEncrypted.authTag);
        body.add("game_payload", gamePart);

        // Web-encrypted payload (may be absent if player never logged into website)
        if (webEncrypted != null) {
            JsonObject webPart = new JsonObject();
            webPart.addProperty("ciphertext", webEncrypted.ciphertext);
            webPart.addProperty("iv", webEncrypted.iv);
            webPart.addProperty("auth_tag", webEncrypted.authTag);
            body.add("web_payload", webPart);
        }

        // Server context
        JsonObject ctx = new JsonObject();
        ctx.addProperty("server", serverContext);
        ctx.addProperty("timestamp", System.currentTimeMillis());
        body.add("context", ctx);

        return post("/social/message", body.toString())
                .thenApply(resp -> resp.statusCode() == 200 || resp.statusCode() == 201)
                .exceptionally(e -> {
                    logger.warn("⚠️ Failed to send message: " + e.getMessage());
                    return false;
                });
    }

    /**
     * Send a plain mail (offline message — not E2E encrypted by design,
     * since sender and receiver may not have exchanged keys yet).
     */
    public CompletableFuture<Boolean> sendMail(UUID senderUuid, String senderName,
                                               UUID receiverUuid, String message) {
        JsonObject body = new JsonObject();
        body.addProperty("sender_uuid", senderUuid.toString());
        body.addProperty("sender_name", senderName);
        body.addProperty("receiver_uuid", receiverUuid.toString());
        body.addProperty("message", message);

        return post("/social/mail", body.toString())
                .thenApply(resp -> resp.statusCode() == 200 || resp.statusCode() == 201)
                .exceptionally(e -> false);
    }

    /**
     * Fetch unread mail count for a player on login.
     */
    public CompletableFuture<Integer> getUnreadMailCount(UUID uuid) {
        return get("/social/mail/unread/" + uuid)
                .thenApply(resp -> {
                    if (resp.statusCode() == 200) {
                        JsonObject obj = gson.fromJson(resp.body(), JsonObject.class);
                        return obj.has("count") ? obj.get("count").getAsInt() : 0;
                    }
                    return 0;
                })
                .exceptionally(e -> 0);
    }

    // ── Friend System ─────────────────────────────────────────

    public CompletableFuture<Boolean> sendFriendRequest(UUID from, String fromName, UUID to) {
        JsonObject body = new JsonObject();
        body.addProperty("requester_uuid", from.toString());
        body.addProperty("requester_name", fromName);
        body.addProperty("receiver_uuid", to.toString());
        return post("/social/friends/request", body.toString())
                .thenApply(resp -> resp.statusCode() == 200 || resp.statusCode() == 201)
                .exceptionally(e -> false);
    }

    public CompletableFuture<Boolean> acceptFriendRequest(UUID acceptorUuid, UUID requesterUuid) {
        JsonObject body = new JsonObject();
        body.addProperty("acceptor_uuid", acceptorUuid.toString());
        body.addProperty("requester_uuid", requesterUuid.toString());
        return post("/social/friends/accept", body.toString())
                .thenApply(resp -> resp.statusCode() == 200)
                .exceptionally(e -> false);
    }

    public CompletableFuture<Boolean> declineFriendRequest(UUID declinerUuid, UUID requesterUuid) {
        JsonObject body = new JsonObject();
        body.addProperty("decliner_uuid", declinerUuid.toString());
        body.addProperty("requester_uuid", requesterUuid.toString());
        return post("/social/friends/decline", body.toString())
                .thenApply(resp -> resp.statusCode() == 200)
                .exceptionally(e -> false);
    }

    public CompletableFuture<Boolean> removeFriend(UUID uuid, UUID friendUuid) {
        return delete("/social/friends/" + uuid + "/" + friendUuid)
                .thenApply(resp -> resp.statusCode() == 200)
                .exceptionally(e -> false);
    }

    public CompletableFuture<JsonArray> getFriendList(UUID uuid) {
        return get("/social/friends/" + uuid)
                .thenApply(resp -> {
                    if (resp.statusCode() == 200) {
                        JsonObject obj = gson.fromJson(resp.body(), JsonObject.class);
                        return obj.has("friends") ? obj.get("friends").getAsJsonArray() : new JsonArray();
                    }
                    return new JsonArray();
                })
                .exceptionally(e -> new JsonArray());
    }

    public CompletableFuture<JsonArray> getPendingRequests(UUID uuid) {
        return get("/social/friends/requests/" + uuid)
                .thenApply(resp -> {
                    if (resp.statusCode() == 200) {
                        JsonObject obj = gson.fromJson(resp.body(), JsonObject.class);
                        return obj.has("requests") ? obj.get("requests").getAsJsonArray() : new JsonArray();
                    }
                    return new JsonArray();
                })
                .exceptionally(e -> new JsonArray());
    }

    // ── Ignore / Block ────────────────────────────────────────

    public CompletableFuture<Boolean> blockPlayer(UUID uuid, UUID targetUuid) {
        JsonObject body = new JsonObject();
        body.addProperty("uuid", uuid.toString());
        body.addProperty("target_uuid", targetUuid.toString());
        return post("/social/block", body.toString())
                .thenApply(resp -> resp.statusCode() == 200)
                .exceptionally(e -> false);
    }

    public CompletableFuture<Boolean> unblockPlayer(UUID uuid, UUID targetUuid) {
        return delete("/social/block/" + uuid + "/" + targetUuid)
                .thenApply(resp -> resp.statusCode() == 200)
                .exceptionally(e -> false);
    }

    public CompletableFuture<JsonArray> getBlockList(UUID uuid) {
        return get("/social/block/" + uuid)
                .thenApply(resp -> {
                    if (resp.statusCode() == 200) {
                        JsonObject obj = gson.fromJson(resp.body(), JsonObject.class);
                        return obj.has("blocked") ? obj.get("blocked").getAsJsonArray() : new JsonArray();
                    }
                    return new JsonArray();
                })
                .exceptionally(e -> new JsonArray());
    }

    // ── Status ────────────────────────────────────────────────

    public CompletableFuture<JsonObject> getPlayerStatus(UUID uuid) {
        return get("/social/status/" + uuid)
                .thenApply(resp -> {
                    if (resp.statusCode() == 200) {
                        return gson.fromJson(resp.body(), JsonObject.class);
                    }
                    return null;
                })
                .exceptionally(e -> null);
    }

    public CompletableFuture<Boolean> updateStatus(UUID uuid, String username, boolean online, String server) {
        JsonObject body = new JsonObject();
        body.addProperty("uuid", uuid.toString());
        body.addProperty("username", username);
        body.addProperty("is_online", online);
        body.addProperty("server", server != null ? server : "");
        body.addProperty("last_seen", System.currentTimeMillis());
        return post("/social/status", body.toString())
                .thenApply(resp -> resp.statusCode() == 200)
                .exceptionally(e -> false);
    }

    // ── Reports ───────────────────────────────────────────────

    public CompletableFuture<Boolean> sendReport(UUID reporterUuid, String reporterName,
                                                  UUID targetUuid, String targetName,
                                                  String reason, String server) {
        JsonObject body = new JsonObject();
        body.addProperty("reporter_uuid", reporterUuid.toString());
        body.addProperty("reporter_name", reporterName);
        body.addProperty("target_uuid", targetUuid.toString());
        body.addProperty("target_name", targetName);
        body.addProperty("reason", reason);
        body.addProperty("server", server);
        body.addProperty("timestamp", System.currentTimeMillis());
        return post("/social/report", body.toString())
                .thenApply(resp -> resp.statusCode() == 200 || resp.statusCode() == 201)
                .exceptionally(e -> false);
    }

    // ── Purged Check ──────────────────────────────────────────

    public CompletableFuture<Boolean> isPurged(UUID uuid) {
        return get("/social/purged/" + uuid)
                .thenApply(resp -> {
                    if (resp.statusCode() == 200) {
                        JsonObject obj = gson.fromJson(resp.body(), JsonObject.class);
                        return obj.has("purged") && obj.get("purged").getAsBoolean();
                    }
                    return false;
                })
                .exceptionally(e -> false);
    }

    // ── Player Cache ──────────────────────────────────────────
    
    public CompletableFuture<List<String>> getAllPlayerNames() {
        return get("/social/players")
                .thenApply(resp -> {
                    if (resp.statusCode() == 200) {
                        JsonObject obj = gson.fromJson(resp.body(), JsonObject.class);
                        if (obj.has("players")) {
                            List<String> names = new ArrayList<>();
                            obj.get("players").getAsJsonArray().forEach(e -> names.add(e.getAsString()));
                            return names;
                        }
                    }
                    return new ArrayList<String>();
                })
                .exceptionally(e -> new ArrayList<>());
    }

    // ── Resolve IGN → UUID ────────────────────────────────────

    /**
     * Resolve a player's username to UUID via the existing /players API.
     */
    public CompletableFuture<JsonObject> resolvePlayer(String username) {
        return get("/players/lookup/" + username)
                .thenApply(resp -> {
                    if (resp.statusCode() == 200) {
                        return gson.fromJson(resp.body(), JsonObject.class);
                    }
                    return null;
                })
                .exceptionally(e -> null);
    }

    // ── HTTP Helpers ──────────────────────────────────────────

    private CompletableFuture<HttpResponse<String>> get(String path) {
        try {
            long timestamp = System.currentTimeMillis();
            HttpRequest req = HttpRequest.newBuilder()
                    .uri(URI.create(config.getApiBaseUrl() + path))
                    .header("Content-Type", "application/json")
                    .header("x-api-key", config.getApiKey())
                    .header("x-timestamp", String.valueOf(timestamp))
                    .header("x-signature", signRequest("", timestamp))
                    .GET()
                    .timeout(Duration.ofSeconds(config.getApiTimeoutSeconds()))
                    .build();
            return httpClient.sendAsync(req, HttpResponse.BodyHandlers.ofString());
        } catch (Exception e) {
            return CompletableFuture.failedFuture(e);
        }
    }

    /**
     * Request a Discord link code for a player (/link)
     */
    public CompletableFuture<JsonObject> generateLinkCode(String username, UUID uuid) {
        JsonObject body = new JsonObject();
        body.addProperty("username", username);
        if (uuid != null) {
            body.addProperty("uuid", uuid.toString());
        }

        return post("/internal/link/generate-code", body.toString())
                .thenApply(resp -> {
                    if (resp.statusCode() == 200) {
                        return gson.fromJson(resp.body(), JsonObject.class);
                    }
                    JsonObject err = new JsonObject();
                    err.addProperty("success", false);
                    err.addProperty("message", "HTTP " + resp.statusCode() + ": " + resp.body());
                    return err;
                })
                .exceptionally(e -> {
                    JsonObject err = new JsonObject();
                    err.addProperty("success", false);
                    err.addProperty("message", e.getMessage());
                    return err;
                });
    }

    /**
     * Unlink a player's Discord account (/unlink in-game)
     */
    public CompletableFuture<JsonObject> unlinkAccount(String username) {
        JsonObject body = new JsonObject();
        body.addProperty("username", username);

        return post("/internal/link/unlink", body.toString())
                .thenApply(resp -> {
                    if (resp.statusCode() == 200) {
                        return gson.fromJson(resp.body(), JsonObject.class);
                    }
                    JsonObject err = new JsonObject();
                    err.addProperty("success", false);
                    err.addProperty("message", "HTTP " + resp.statusCode() + ": " + resp.body());
                    return err;
                })
                .exceptionally(e -> {
                    JsonObject err = new JsonObject();
                    err.addProperty("success", false);
                    err.addProperty("message", e.getMessage());
                    return err;
                });
    }

    private CompletableFuture<HttpResponse<String>> post(String path, String json) {
        try {
            long timestamp = System.currentTimeMillis();
            HttpRequest req = HttpRequest.newBuilder()
                    .uri(URI.create(config.getApiBaseUrl() + path))
                    .header("Content-Type", "application/json")
                    .header("x-api-key", config.getApiKey())
                    .header("x-timestamp", String.valueOf(timestamp))
                    .header("x-signature", signRequest(json, timestamp))
                    .POST(HttpRequest.BodyPublishers.ofString(json))
                    .timeout(Duration.ofSeconds(config.getApiTimeoutSeconds()))
                    .build();
            return httpClient.sendAsync(req, HttpResponse.BodyHandlers.ofString());
        } catch (Exception e) {
            return CompletableFuture.failedFuture(e);
        }
    }

    private CompletableFuture<HttpResponse<String>> delete(String path) {
        try {
            long timestamp = System.currentTimeMillis();
            HttpRequest req = HttpRequest.newBuilder()
                    .uri(URI.create(config.getApiBaseUrl() + path))
                    .header("Content-Type", "application/json")
                    .header("x-api-key", config.getApiKey())
                    .header("x-timestamp", String.valueOf(timestamp))
                    .header("x-signature", signRequest("", timestamp))
                    .DELETE()
                    .timeout(Duration.ofSeconds(config.getApiTimeoutSeconds()))
                    .build();
            return httpClient.sendAsync(req, HttpResponse.BodyHandlers.ofString());
        } catch (Exception e) {
            return CompletableFuture.failedFuture(e);
        }
    }

    /**
     * HMAC-SHA256 request signing — same pattern as existing store plugin.
     * Signature = HMAC-SHA256(body + "|" + timestamp, secret)
     */
    private String signRequest(String body, long timestamp) {
        try {
            String payload = (body != null ? body : "") + "|" + timestamp;
            Mac mac = Mac.getInstance("HmacSHA256");
            SecretKeySpec keySpec = new SecretKeySpec(
                config.getApiSecret().getBytes(StandardCharsets.UTF_8), "HmacSHA256"
            );
            mac.init(keySpec);
            byte[] hmac = mac.doFinal(payload.getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(hmac);
        } catch (Exception e) {
            logger.error("❌ HMAC signing failed: " + e.getMessage());
            return "";
        }
    }
}
