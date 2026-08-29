package com.sryel.bharatpolice.manager;

import com.sryel.bharatpolice.BharatPolice;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.util.io.BukkitObjectInputStream;
import org.bukkit.util.io.BukkitObjectOutputStream;
import org.yaml.snakeyaml.external.biz.base64Coder.Base64Coder;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

public class PoliceManager {

    private final BharatPolice plugin;
    // Tracks players who are currently ON DUTY
    private final Set<UUID> onDutyCops = new HashSet<>();
    private final Map<UUID, String> savedInventories = new HashMap<>();

    public PoliceManager(BharatPolice plugin) {
        this.plugin = plugin;
    }

    /**
     * Checks if a player is currently an active Cop ON DUTY.
     */
    public boolean isOnDuty(Player player) {
        return onDutyCops.contains(player.getUniqueId());
    }

    /**
     * Toggles the Cop's duty status.
     * @return true if they are now on duty, false if off duty.
     */
    public boolean toggleDuty(Player player) {
        if (isOnDuty(player)) {
            onDutyCops.remove(player.getUniqueId());
            return false;
        } else {
            onDutyCops.add(player.getUniqueId());
            return true;
        }
    }

    public void saveAndClearInventory(Player player) {
        String base64 = toBase64(player.getInventory());
        savedInventories.put(player.getUniqueId(), base64);
        player.getInventory().clear();
    }

    public void restoreInventory(Player player) {
        String base64 = savedInventories.remove(player.getUniqueId());
        if (base64 != null && !base64.isEmpty()) {
            fromBase64(player, base64);
        }
    }

    private String toBase64(PlayerInventory inventory) {
        try {
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            BukkitObjectOutputStream dataOutput = new BukkitObjectOutputStream(outputStream);
            dataOutput.writeInt(inventory.getSize());
            for (int i = 0; i < inventory.getSize(); i++) {
                dataOutput.writeObject(inventory.getItem(i));
            }
            dataOutput.close();
            return Base64Coder.encodeLines(outputStream.toByteArray());
        } catch (Exception e) {
            return "";
        }
    }

    private void fromBase64(Player player, String data) {
        try {
            ByteArrayInputStream inputStream = new ByteArrayInputStream(Base64Coder.decodeLines(data));
            BukkitObjectInputStream dataInput = new BukkitObjectInputStream(inputStream);
            int size = dataInput.readInt();
            for (int i = 0; i < size; i++) {
                ItemStack item = (ItemStack) dataInput.readObject();
                if (item != null) player.getInventory().setItem(i, item);
            }
            dataInput.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
