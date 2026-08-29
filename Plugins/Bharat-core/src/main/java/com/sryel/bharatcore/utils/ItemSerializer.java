package com.sryel.bharatcore.utils;

import org.bukkit.Bukkit;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.util.io.BukkitObjectInputStream;
import org.bukkit.util.io.BukkitObjectOutputStream;
import org.yaml.snakeyaml.external.biz.base64Coder.Base64Coder;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

public class ItemSerializer {

    public static String inventoryToBase64(Inventory inventory) {
        try {
            byte[] bytes = ItemStack.serializeItemsAsBytes(inventory.getContents());
            return "V2:" + java.util.Base64.getEncoder().encodeToString(bytes);
        } catch (Throwable t) { // Catch NoSuchMethodError just in case
            // Fallback to legacy if method doesn't exist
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
                e.printStackTrace();
                return "";
            }
        }
    }

    public static void base64ToInventory(String data, Inventory inventory) {
        if (data == null || data.isEmpty()) return;
        try {
            if (data.startsWith("V2:")) {
                byte[] decoded = java.util.Base64.getDecoder().decode(data.substring(3));
                ItemStack[] items = ItemStack.deserializeItemsFromBytes(decoded);
                inventory.setContents(items);
                return;
            }

            // Legacy decode
            ByteArrayInputStream inputStream = new ByteArrayInputStream(Base64Coder.decodeLines(data));
            BukkitObjectInputStream dataInput = new BukkitObjectInputStream(inputStream);
            
            int size = dataInput.readInt();
            
            for (int i = 0; i < size; i++) {
                if (i < inventory.getSize()) {
                    inventory.setItem(i, (ItemStack) dataInput.readObject());
                } else {
                    dataInput.readObject(); // Burn extraneous items if sizes mismatch somehow
                }
            }
            dataInput.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static String itemToBase64(ItemStack item) {
        if (item == null || item.getType() == org.bukkit.Material.AIR) return "";
        try {
            byte[] bytes = ItemStack.serializeItemsAsBytes(new ItemStack[]{item});
            return "V2:" + java.util.Base64.getEncoder().encodeToString(bytes);
        } catch (Throwable t) {
            try {
                ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
                BukkitObjectOutputStream dataOutput = new BukkitObjectOutputStream(outputStream);
                dataOutput.writeObject(item);
                dataOutput.close();
                return Base64Coder.encodeLines(outputStream.toByteArray());
            } catch (Exception e) {
                e.printStackTrace();
                return "";
            }
        }
    }

    public static ItemStack base64ToItem(String data) {
        if (data == null || data.isEmpty()) return new ItemStack(org.bukkit.Material.AIR);
        try {
            if (data.startsWith("V2:")) {
                byte[] decoded = java.util.Base64.getDecoder().decode(data.substring(3));
                ItemStack[] items = ItemStack.deserializeItemsFromBytes(decoded);
                return items.length > 0 ? items[0] : new ItemStack(org.bukkit.Material.AIR);
            }
            ByteArrayInputStream inputStream = new ByteArrayInputStream(Base64Coder.decodeLines(data));
            BukkitObjectInputStream dataInput = new BukkitObjectInputStream(inputStream);
            ItemStack item = (ItemStack) dataInput.readObject();
            dataInput.close();
            return item != null ? item : new ItemStack(org.bukkit.Material.AIR);
        } catch (Exception e) {
            e.printStackTrace();
            return new ItemStack(org.bukkit.Material.AIR);
        }
    }
}
