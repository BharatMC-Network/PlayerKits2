package net.bharatmc.pvp.network;

import net.bharatmc.pvp.BharatPVP;
import org.bukkit.entity.Player;
import org.bukkit.plugin.messaging.PluginMessageListener;
import org.jetbrains.annotations.NotNull;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;

public class ProxyManager implements PluginMessageListener {

    private final BharatPVP plugin;
    private static final String CHANNEL = "BungeeCord";

    public ProxyManager(BharatPVP plugin) {
        this.plugin = plugin;
        
        // Register Outgoing & Incoming proxy messaging channels natively via Spigot
        plugin.getServer().getMessenger().registerOutgoingPluginChannel(plugin, CHANNEL);
        plugin.getServer().getMessenger().registerIncomingPluginChannel(plugin, CHANNEL, this);
    }

    /**
     * Forces the player to jump to a different backend server via the Bungee/Velocity proxy.
     */
    public void sendToServer(Player player, String targetServer) {
        try {
            ByteArrayOutputStream b = new ByteArrayOutputStream();
            DataOutputStream out = new DataOutputStream(b);
            
            // The "Connect" sub-channel tells BungeeCord to move the player globally
            out.writeUTF("Connect");
            out.writeUTF(targetServer);
            
            player.sendPluginMessage(plugin, CHANNEL, b.toByteArray());
            
            plugin.getLogger().info("Requested proxy bounce for " + player.getName() + " to " + targetServer);
        } catch (Exception e) {
            plugin.getLogger().warning("Failed to send player to server: " + e.getMessage());
        }
    }

    @Override
    public void onPluginMessageReceived(@NotNull String channel, @NotNull Player player, @NotNull byte[] message) {
        // We aren't currently querying Bungee for active counts, so this can stay empty for now.
        // If we want PlayerCounts later, this is where we read the Byte payload.
    }
}
