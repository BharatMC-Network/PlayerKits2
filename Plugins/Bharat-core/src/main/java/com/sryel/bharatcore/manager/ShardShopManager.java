package com.sryel.bharatcore.manager;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.sql.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class ShardShopManager {

    private final BharatCore plugin;
    private final Map<Integer, ShopItem> shopItems = new ConcurrentHashMap<>();

    public ShardShopManager(BharatCore plugin) {
        this.plugin = plugin;
        loadShopData();
    }

    public void loadShopData() {
        plugin.getDatabaseManager().getExecutor().execute(() -> {
            try (Connection con = plugin.getDatabaseManager().getConnection();
                 PreparedStatement ps = con.prepareStatement("SELECT * FROM bharat_shard_shop")) {
                ResultSet rs = ps.executeQuery();
                shopItems.clear();
                while (rs.next()) {
                    int slot = rs.getInt("slot");
                    String material = rs.getString("material");
                    double price = rs.getDouble("price");
                    String commands = rs.getString("commands");
                    String displayName = rs.getString("display_name");
                    
                    shopItems.put(slot, new ShopItem(slot, Material.valueOf(material), price, commands, displayName));
                }
            } catch (SQLException e) {
                plugin.getLogger().severe("Error loading shard shop: " + e.getMessage());
            }
        });
    }

    public Map<Integer, ShopItem> getShopItems() {
        return shopItems;
    }

    public void openShop(Player player) {
        int size = plugin.getConfig().getInt("shards-settings.shop-size", 27);
        Inventory inv = Bukkit.createInventory(null, size, CC.toLegacy(CC.parseMixed("<#FFE474><bold>Shard Shop")));


        shopItems.forEach((slot, item) -> {
            if (slot < size) {
                inv.setItem(slot, item.getDisplayItem());
            }
        });

        player.openInventory(inv);
    }

    public void handlePurchase(Player player, int slot) {
        ShopItem item = shopItems.get(slot);
        if (item == null) return;

        double balance = plugin.getShardsManager().getShards(player.getUniqueId());
        if (balance < item.price) {
            CC.send(player, "<error>✗ You don't have enough Shards! Need: <white>" + plugin.getShardsManager().format(item.price));
            return;
        }

        plugin.getShardsManager().takeShards(player.getUniqueId(), item.price);
        
        // Execute commands
        if (item.commands != null && !item.commands.isEmpty()) {
            for (String cmd : item.commands.split(";")) {
                com.sryel.bharatcore.utils.CommandUtil.dispatchConsole("Shard Shop Purchase (" + player.getName() + ")", cmd.replace("{player}", player.getName()));
            }
        }
        
        CC.send(player, "<#7AFB00>✔ Purchased <white>" + (item.displayName != null ? item.displayName : item.material.name()) + " <#7AFB00>for <white>" + item.price + " Shards!");
    }

    public static class ShopItem {
        private final int slot;
        private final Material material;
        private final double price;
        private final String commands;
        private final String displayName;

        public ShopItem(int slot, Material material, double price, String commands, String displayName) {
            this.slot = slot;
            this.material = material;
            this.price = price;
            this.commands = commands;
            this.displayName = displayName;
        }

        public ItemStack getDisplayItem() {
            ItemStack is = new ItemStack(material);
            ItemMeta meta = is.getItemMeta();
            if (meta != null) {
                meta.setDisplayName(CC.toLegacy(CC.parseMixed(displayName != null ? displayName : "<warning>" + material.name())));
                List<String> lore = new ArrayList<>();
                lore.add("");
                lore.add(CC.toLegacy(CC.parseMixed("<gray>Price: <#FFE474>" + price + " Shards")));
                lore.add("");
                lore.add(CC.toLegacy(CC.parseMixed("<#7AFB00>Click to purchase!")));
                meta.setLore(lore);
                is.setItemMeta(meta);
            }
            return is;
        }
    }
}
