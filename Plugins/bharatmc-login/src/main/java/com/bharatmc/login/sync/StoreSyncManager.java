package com.bharatmc.login.sync;

import com.bharatmc.login.BharatLogin;
import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.api.proxy.server.RegisteredServer;
import io.lettuce.core.pubsub.RedisPubSubAdapter;
import io.lettuce.core.pubsub.StatefulRedisPubSubConnection;
import io.lettuce.core.pubsub.api.async.RedisPubSubAsyncCommands;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.common.io.ByteArrayDataOutput;
import com.google.common.io.ByteStreams;

import java.util.Optional;
import java.util.Collection;

public class StoreSyncManager {

    private final BharatLogin plugin;
    private StatefulRedisPubSubConnection<String, String> pubSubConn;
    private static final String CHANNEL = "bharatsync:command_updates";
    private static final String AUTH_EVENTS_CHANNEL = "bharatmc:auth:events";
    private static final String PLUGIN_MESSAGE_CHANNEL = "bharatmc:store";

    public StoreSyncManager(BharatLogin plugin) {
        this.plugin = plugin;
    }

    public void start() {
        if (plugin.getRedisManager() == null || plugin.getRedisManager().getRedisClient() == null) {
            plugin.getLogger().error("Cannot start StoreSyncManager: Redis is not connected.");
            return;
        }

        try {
            this.pubSubConn = plugin.getRedisManager().getRedisClient().connectPubSub();
            this.pubSubConn.addListener(new RedisPubSubAdapter<String, String>() {
                @Override
                public void message(String channel, String message) {
                    if (CHANNEL.equals(channel)) {
                        handleCommandUpdate(message);
                    } else if (AUTH_EVENTS_CHANNEL.equals(channel)) {
                        handleAuthEvent(message);
                    }
                }
            });

            RedisPubSubAsyncCommands<String, String> async = pubSubConn.async();
            async.subscribe(CHANNEL, AUTH_EVENTS_CHANNEL);
            plugin.getLogger().info("Subscribed to Redis channels: " + CHANNEL + ", " + AUTH_EVENTS_CHANNEL);

            // Register event listener for incoming plugin messages
            plugin.getServer().getEventManager().register(plugin, this);

        } catch (Exception e) {
            plugin.getLogger().error("Failed to subscribe to StoreSyncManager Redis channel", e);
        }
    }

    public void stop() {
        if (pubSubConn != null) {
            pubSubConn.close();
            pubSubConn = null;
        }
        plugin.getServer().getEventManager().unregisterListener(plugin, this);
    }

    @com.velocitypowered.api.event.Subscribe
    public void onPluginMessage(com.velocitypowered.api.event.connection.PluginMessageEvent event) {
        if (!event.getIdentifier().equals(plugin.getStoreChannelIdentifier())) return;

        try {
            com.google.common.io.ByteArrayDataInput in = ByteStreams.newDataInput(event.getData());
            String type = in.readUTF();

            if (type.equals("COMMAND_RESULT")) {
                int commandId = in.readInt();
                boolean success = in.readBoolean();
                
                JsonObject payload = new JsonObject();
                payload.addProperty("id", commandId);
                payload.addProperty("success", success);
                
                plugin.getRedisManager().getRedisClient().connect().async().publish("bharatsync:command_results", payload.toString());
            }
        } catch (Exception e) {
            plugin.getLogger().error("Failed to parse store plugin message", e);
        }
    }

    private void handleCommandUpdate(String message) {
        try {
            JsonObject json = JsonParser.parseString(message).getAsJsonObject();
            int id = json.has("id") ? json.get("id").getAsInt() : 0;
            String command = json.has("command") ? json.get("command").getAsString() : null;
            String serverName = json.has("server") ? json.get("server").getAsString() : null;
            String playerName = json.has("player") ? json.get("player").getAsString() : null;

            if (command == null || id == 0) return;

            plugin.getLogger().info("Received Store Command [ID: " + id + "] for " + playerName + " on " + serverName + ": " + command);

            // Forward to spigot via Plugin Messaging
            if (serverName != null && !serverName.isEmpty() && !serverName.equalsIgnoreCase("global")) {
                sendPluginMessageToServer(serverName, "EXECUTE_COMMAND", id, command);
            } else {
                // If global, route to all servers
                for (RegisteredServer server : plugin.getServer().getAllServers()) {
                    sendPluginMessageToServer(server.getServerInfo().getName(), "EXECUTE_COMMAND", id, command);
                }
            }

        } catch (Exception e) {
            plugin.getLogger().error("Error parsing StoreSync command update: " + message, e);
        }
    }

    private void sendPluginMessageToServer(String serverName, String type, int id, String data) {
        var targetServer = plugin.getServer().getServer(serverName);
        if (!targetServer.isPresent()) {
            plugin.getLogger().warn("Target server not found for store command: " + serverName);
            return;
        }

        var players = targetServer.get().getPlayersConnected();
        if (players.isEmpty()) {
            plugin.getLogger().warn("No players online on " + serverName + " to carry plugin message.");
            return; // Backend plugin can fetch from redis/api or wait until a player joins.
        }

        try {
            ByteArrayDataOutput out = ByteStreams.newDataOutput();
            out.writeUTF(type);
            out.writeInt(id);
            out.writeUTF(data);

            Player carrier = players.iterator().next();
            carrier.sendPluginMessage(plugin.getStoreChannelIdentifier(), out.toByteArray());
            plugin.getLogger().info("Routed store command to " + serverName + " via player " + carrier.getUsername());
        } catch (Exception e) {
            plugin.getLogger().error("Failed to send plugin message to " + serverName, e);
        }
    }

    private void handleAuthEvent(String message) {
        try {
            JsonObject json = JsonParser.parseString(message).getAsJsonObject();
            String action = json.has("action") ? json.get("action").getAsString() : "";
            if ("force_logout".equalsIgnoreCase(action) || "revoke_session".equalsIgnoreCase(action)) {
                String username = json.has("username") ? json.get("username").getAsString() : null;
                if (username == null || username.isBlank()) return;

                plugin.getLogger().info("[ForceLogout] Received session revocation for " + username);

                // Execute on main proxy thread/scheduler
                plugin.getServer().getScheduler().buildTask(plugin, () -> {
                    plugin.getPlayer(username).ifPresent(player -> {
                        plugin.getLogger().info("[ForceLogout] Disconnecting " + player.getUsername() + " due to revoked session.");
                        player.disconnect(com.bharatmc.login.util.AuthUtils.color(
                            "§c§l[BharatMC Security]\n\n§eYour active session was revoked by an administrator.\n§7Please rejoin to log in again."
                        ));
                    });
                }).schedule();
            }
        } catch (Exception e) {
            plugin.getLogger().error("Error handling auth event: " + message, e);
        }
    }
}
