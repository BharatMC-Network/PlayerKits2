package com.sryel.bharatcore.listeners;

import com.sryel.bharatcore.BharatCore;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class BungeeChannelListener implements Listener {

    private final BharatCore plugin;
    private final Map<UUID, Location> pendingTeleports = new ConcurrentHashMap<>();

    public BungeeChannelListener(BharatCore plugin) {
        this.plugin = plugin;
        plugin.getServer().getMessenger().registerOutgoingPluginChannel(plugin, "BungeeCord");
    }

    public void addPendingTeleport(UUID uuid, Location loc) {
        pendingTeleports.put(uuid, loc);
    }

    public void connectOther(String playerName, String serverName) {
        // Send a BungeeCord ConnectOther message
        // This must be sent via an online player on this server, any player will do.
        Player messenger = Bukkit.getOnlinePlayers().stream().findAny().orElse(null);
        if (messenger == null) {
            plugin.getLogger().warning("Cannot send ConnectOther for " + playerName + " because no players are online on this server to carry the payload.");
            return;
        }

        try (ByteArrayOutputStream b = new ByteArrayOutputStream(); DataOutputStream out = new DataOutputStream(b)) {
            out.writeUTF("ConnectOther");
            out.writeUTF(playerName);
            out.writeUTF(serverName);
            messenger.sendPluginMessage(plugin, "BungeeCord", b.toByteArray());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent e) {
        Player p = e.getPlayer();
        Location pendingLoc = pendingTeleports.remove(p.getUniqueId());
        if (pendingLoc != null) {
            // Teleport them slightly after they join so they don't get stuck
            com.sryel.bharatcore.utils.SchedulerUtil.runEntityDelayed(p, () -> {
                if (p.isOnline()) {
                    p.teleport(pendingLoc);
                    com.sryel.bharatcore.utils.CC.send(p, "<success>Cross-server teleport completed!");
                    p.playSound(p.getLocation(), org.bukkit.Sound.ENTITY_ENDERMAN_TELEPORT, 1f, 1f);
                }
            }, 10L);
        }
    }
}
