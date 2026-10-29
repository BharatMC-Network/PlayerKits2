package net.bharatmc.sync.velocity.listeners;

import net.bharatmc.sync.velocity.jobs.CommandJobManager;
import com.velocitypowered.api.event.Subscribe;

import com.velocitypowered.api.event.player.ServerPostConnectEvent;
import com.velocitypowered.api.event.connection.PluginMessageEvent;
import com.velocitypowered.api.proxy.ServerConnection;

/**
 * Server Switch Listener for Velocity Plugin
 * Checks for pending commands when a player joins or switches servers
 */
public class ServerSwitchListener {

    private final net.bharatmc.sync.velocity.BharatSyncVelocity plugin;
    private final CommandJobManager jobManager;

    public ServerSwitchListener(net.bharatmc.sync.velocity.BharatSyncVelocity plugin, CommandJobManager jobManager) {
        this.plugin = plugin;
        this.jobManager = jobManager;
    }

    @Subscribe
    public void onServerPostConnect(ServerPostConnectEvent event) {
        com.velocitypowered.api.proxy.Player player = event.getPlayer();
        String playerName = player.getUsername();
        String newServer = player.getCurrentServer().isPresent()
                ? player.getCurrentServer().get().getServerInfo().getName()
                : "unknown";

        // If this is their first connection (after authenticating in limbo or direct join)
        if (event.getPreviousServer() == null) {
            plugin.getDebugLogger().debug("Player " + playerName + " connected to backend server (authenticated).");

            // Fetch role directly from bharatmc-login API
            try {
                java.util.concurrent.CompletableFuture.runAsync(() -> {
                    String role = com.bharatmc.login.api.BharatLoginAPI.get().getRole(playerName);
                    if (role != null) {
                        plugin.getDebugLogger().debug("Fetched web role for " + playerName + ": " + role);
                        
                        // Send plugin message to sync role
                        player.getCurrentServer().ifPresent(serverConnection -> {
                            com.google.common.io.ByteArrayDataOutput out = com.google.common.io.ByteStreams.newDataOutput();
                            out.writeUTF("SyncRole");
                            out.writeUTF(player.getUniqueId().toString());
                            out.writeUTF(role);
                            serverConnection.sendPluginMessage(plugin.getChannelIdentifier(), out.toByteArray());
                        });
                    }
                });
            } catch (Exception | NoClassDefFoundError ignored) {
                // Ignore if API not available
            }
        }

        // Enhanced server switch handling for wrong server scenarios
        if (jobManager != null) {
            jobManager.onServerSwitch(playerName, newServer);
        }
    }

    @Subscribe
    public void onPluginMessage(PluginMessageEvent event) {
        if (!event.getIdentifier().equals(plugin.getChannelIdentifier())) return;

        if (event.getSource() instanceof ServerConnection serverConn) {
            event.setResult(PluginMessageEvent.ForwardResult.handled());
            serverConn.sendPluginMessage(plugin.getChannelIdentifier(), event.getData());
        }
    }
}
