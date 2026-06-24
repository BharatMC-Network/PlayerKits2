package com.sryel.bharatcore.listeners;

import com.google.common.io.ByteArrayDataInput;
import com.google.common.io.ByteStreams;
import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.model.PlayerProfile;
import org.bukkit.entity.Player;
import org.bukkit.plugin.messaging.PluginMessageListener;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

public class SyncMessageListener implements PluginMessageListener {

    private final BharatCore plugin;

    public SyncMessageListener(BharatCore plugin) {
        this.plugin = plugin;
    }

    @Override
    public void onPluginMessageReceived(@NotNull String channel, @NotNull Player player, @NotNull byte[] message) {
        if (!channel.equals("bharatmc:store")) return;

        ByteArrayDataInput in = ByteStreams.newDataInput(message);
        String subChannel = in.readUTF();

        if (subChannel.equals("SyncRole")) {
            try {
                UUID uuid = UUID.fromString(in.readUTF());
                String role = in.readUTF();

                PlayerProfile profile = plugin.getProfileManager().getProfile(uuid);
                if (profile != null) {
                    profile.setWebRole(role);
                    plugin.getLogger().info("Synced web role '" + role + "' for player " + uuid);
                }
            } catch (Exception e) {
                plugin.getLogger().severe("Error parsing SyncRole message: " + e.getMessage());
            }
        }
    }
}
