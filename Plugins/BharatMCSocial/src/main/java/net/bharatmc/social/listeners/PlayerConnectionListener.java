package net.bharatmc.social.listeners;

import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.connection.DisconnectEvent;
import com.velocitypowered.api.event.connection.PostLoginEvent;
import com.velocitypowered.api.event.player.ServerConnectedEvent;
import com.velocitypowered.api.proxy.Player;
import net.bharatmc.social.BharatMCSocial;
import net.bharatmc.social.api.SocialApiClient;
import net.bharatmc.social.config.SocialConfig;
import net.bharatmc.social.crypto.ECDHKeyManager;
import net.bharatmc.social.managers.FriendManager;
import net.bharatmc.social.managers.MailManager;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.slf4j.Logger;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

/**
 * PlayerConnectionListener — handles join/switch/quit events.
 *
 * On join:
 *  1. Generate/load ECDH keypair for player
 *  2. Upload game public key to API
 *  3. Update online status in API
 *  4. Notify friends player is online
 *  5. Deliver unread mail notification
 *
 * On server switch:
 *  1. Update server context in API (real-time for friends list + website)
 *
 * On quit:
 *  1. Update offline status
 *  2. Evict keys from memory
 *  3. Notify friends player went offline
 */
public class PlayerConnectionListener {

    private final BharatMCSocial plugin;
    private final SocialApiClient apiClient;
    private final ECDHKeyManager keyManager;
    private final FriendManager friendManager;
    private final MailManager mailManager;
    private final SocialConfig config;
    private final Logger logger;

    public PlayerConnectionListener(BharatMCSocial plugin, SocialApiClient apiClient,
                                     ECDHKeyManager keyManager, FriendManager friendManager,
                                     MailManager mailManager, SocialConfig config, Logger logger) {
        this.plugin = plugin;
        this.apiClient = apiClient;
        this.keyManager = keyManager;
        this.friendManager = friendManager;
        this.mailManager = mailManager;
        this.config = config;
        this.logger = logger;
    }

    @Subscribe
    public void onPostLogin(PostLoginEvent event) {
        Player player = event.getPlayer();
        UUID uuid = player.getUniqueId();
        String username = player.getUsername();

        // Run async so we don't block network thread
        plugin.getServer().getScheduler()
            .buildTask(plugin, () -> {
                try {
                    // 1. Generate/load ECDH keypair
                    var kp = keyManager.getOrGenerateKeyPair(uuid);
                    if (kp == null) {
                        logger.warn("⚠️ Could not initialize keypair for " + username);
                        return;
                    }

                    // 2. Upload game public key to API (async)
                    String pubKeyB64 = keyManager.getPublicKeyBase64(uuid);
                    apiClient.uploadPublicKey(uuid, pubKeyB64).thenAccept(ok -> {
                        if (ok && config.isDebug()) {
                            logger.info("🔑 Uploaded public key for " + username);
                        }
                    });

                    // 3. Get current server (may not be set yet on PostLogin, so delay slightly)
                    plugin.getServer().getScheduler()
                        .buildTask(plugin, () -> {
                            String serverName = player.getCurrentServer()
                                .map(s -> s.getServerInfo().getName())
                                .orElse("Lobby");

                            // Update online status
                            apiClient.updateStatus(uuid, username, true, serverName);

                            // Notify friends via WebSocket broadcast
                            if (plugin.getWebSocketClient() != null && plugin.getWebSocketClient().isConnected()) {
                                com.google.gson.JsonObject statusEvent = new com.google.gson.JsonObject();
                                statusEvent.addProperty("type", "player_online");
                                statusEvent.addProperty("uuid", uuid.toString());
                                statusEvent.addProperty("username", username);
                                statusEvent.addProperty("server", serverName);
                                plugin.getWebSocketClient().sendMessage(statusEvent.toString());
                            }
                            
                            // Check if player was purged
                            apiClient.isPurged(uuid).thenAccept(purged -> {
                                if (purged) {
                                    plugin.getMessageRouter().setPurged(uuid, true);
                                }
                            });
                        })
                        .delay(1, TimeUnit.SECONDS)
                        .schedule();

                    // 4. Check unread mail (delayed 2s so player is fully loaded)
                    plugin.getServer().getScheduler()
                        .buildTask(plugin, () -> {
                            apiClient.getUnreadMailCount(uuid).thenAccept(count -> {
                                if (count > 0) {
                                    plugin.getServer().getPlayer(uuid).ifPresent(p ->
                                        p.sendMessage(plugin.getLang().raw("mail.unread-notify", "{count}", String.valueOf(count)))
                                    );
                                }
                            });
                        })
                        .delay(3, TimeUnit.SECONDS)
                        .schedule();

                } catch (Exception e) {
                    logger.error("❌ Error in PostLogin handler for " + username + ": " + e.getMessage());
                }
            })
            .schedule();
    }

    @Subscribe
    public void onServerSwitch(ServerConnectedEvent event) {
        Player player = event.getPlayer();
        UUID uuid = player.getUniqueId();
        String username = player.getUsername();
        String serverName = event.getServer().getServerInfo().getName();

        // Update server context in API (async)
        apiClient.updateStatus(uuid, username, true, serverName);

        // Broadcast server change to WS (updates website friend list + status in real-time)
        if (plugin.getWebSocketClient() != null && plugin.getWebSocketClient().isConnected()) {
            com.google.gson.JsonObject statusEvent = new com.google.gson.JsonObject();
            statusEvent.addProperty("type", "player_server_changed");
            statusEvent.addProperty("uuid", uuid.toString());
            statusEvent.addProperty("username", username);
            statusEvent.addProperty("server", serverName);
            plugin.getWebSocketClient().sendMessage(statusEvent.toString());
        }
    }

    @Subscribe
    public void onDisconnect(DisconnectEvent event) {
        Player player = event.getPlayer();
        UUID uuid = player.getUniqueId();
        String username = player.getUsername();

        // Update offline status
        apiClient.updateStatus(uuid, username, false, null);

        // Broadcast offline event
        if (plugin.getWebSocketClient() != null && plugin.getWebSocketClient().isConnected()) {
            com.google.gson.JsonObject offlineEvent = new com.google.gson.JsonObject();
            offlineEvent.addProperty("type", "player_offline");
            offlineEvent.addProperty("uuid", uuid.toString());
            offlineEvent.addProperty("username", username);
            plugin.getWebSocketClient().sendMessage(offlineEvent.toString());
        }

        // Evict keys from memory to free up RAM
        keyManager.evictFromCache(uuid);

        // Cleanup message router state
        plugin.getMessageRouter().cleanup(uuid);
    }
}
