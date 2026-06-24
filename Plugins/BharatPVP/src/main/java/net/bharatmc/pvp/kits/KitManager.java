package net.bharatmc.pvp.kits;

import net.bharatmc.pvp.BharatPVP;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.PotionMeta;
import org.bukkit.potion.PotionData;
import org.bukkit.potion.PotionType;

public class KitManager {

    private final BharatPVP plugin;
    private final java.util.Map<String, net.bharatmc.pvp.database.DatabaseManager.ServerKitData> kitCache = new java.util.concurrent.ConcurrentHashMap<>();

    public KitManager(BharatPVP plugin) {
        this.plugin = plugin;
        loadKits();
    }

    public void loadKits() {
        plugin.getServer().getAsyncScheduler().runNow(plugin, task -> {
            java.util.Map<String, net.bharatmc.pvp.database.DatabaseManager.ServerKitData> newCache = new java.util.concurrent.ConcurrentHashMap<>();
            try (java.sql.Connection conn = plugin.getDatabaseManager().getConnection();
                 java.sql.PreparedStatement ps = conn.prepareStatement("SELECT name FROM server_kits")) {
                java.sql.ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    String name = rs.getString("name");
                    net.bharatmc.pvp.database.DatabaseManager.ServerKitData data = plugin.getDatabaseManager().loadServerKit(name);
                    if (data != null) newCache.put(name.toLowerCase(), data);
                }
                
                // Swap the cache reference in one atomic operation
                kitCache.clear();
                kitCache.putAll(newCache);
                
                plugin.getLogger().info("✔ [KitManager] Synchronized " + kitCache.size() + " server kits.");
            } catch (java.sql.SQLException e) {
                e.printStackTrace();
            }
        });
    }

    public java.util.List<String> getKits() {
        return new java.util.ArrayList<>(kitCache.keySet());
    }

    public net.bharatmc.pvp.database.DatabaseManager.ServerKitData getKitData(String name) {
        return kitCache.get(name.toLowerCase());
    }

    /**
     * Instantly applies the strict gamemode-specific loadout to the player in an Arena.
     */
    public void applyKit(Player player, String mode) {
        // Hard wipe inventory just in case
        player.getInventory().clear();
        player.getInventory().setArmorContents(null);
        player.getActivePotionEffects().forEach(effect -> player.removePotionEffect(effect.getType()));
        
        // Attempt to load CUSTOM layout first
        net.bharatmc.pvp.ranking.PlayerProfile profile = plugin.getRankingManager().getProfile(player.getUniqueId());
        if (profile != null && profile.getCustomLayout(mode) != null) {
            try {
                String encoded = profile.getCustomLayout(mode);
                byte[] decoded = java.util.Base64.getDecoder().decode(encoded);
                java.io.ByteArrayInputStream bais = new java.io.ByteArrayInputStream(decoded);
                org.bukkit.util.io.BukkitObjectInputStream bois = new org.bukkit.util.io.BukkitObjectInputStream(bais);

                int size = bois.readInt();
                ItemStack[] items = new ItemStack[size];
                for (int i = 0; i < size; i++) {
                    items[i] = (ItemStack) bois.readObject();
                }
                
                // Usually the custom layout covers the 36 inventory slots
                player.getInventory().setContents(items);
                // Apply the default armor for that mode if the custom layout doesn't include it (standard approach)
                applyDefaultArmor(player, mode); 
                
                applyTrims(player);
                return; 
            } catch (Exception e) {
                plugin.getLogger().warning("Failed to load custom kit for " + player.getName() + ": " + e.getMessage());
            }
        }

        // 2. Attempt to load DEFAULT from Database (Cloud Kits)
        net.bharatmc.pvp.database.DatabaseManager.ServerKitData dbKit = getKitData(mode);
        if (dbKit != null) {
            ItemStack[] items = deserializeItems(dbKit.data());
            if (items != null) {
                player.getInventory().setContents(items);
                if (dbKit.trimsAllowed()) applyTrims(player);
                return;
            }
        }

        // 3. Attempt to load DEFAULT from config (Deprecated, keeping for back-compat)
        String configPath = "kits." + mode.toLowerCase();
        if (plugin.getConfig().contains(configPath)) {
            String encoded = plugin.getConfig().getString(configPath);
            ItemStack[] items = deserializeItems(encoded);
            if (items != null) {
                player.getInventory().setContents(items);
                applyTrims(player);
                return;
            }
        }

        // 3. Fallback to Legacy Hardcoded Kits
        switch (mode.toLowerCase()) {
            case "nodebuff":
                applyNodebuff(player);
                break;
            case "sumo":
                applySumo(player);
                break;
            case "ffa":
                applyFFA(player);
                break;
            case "axe_pvp":
                applyAxePvp(player);
                break;
            case "classic":
                applyClassic(player);
                break;
            default:
                plugin.getLogger().warning("Invalid Kit requested: " + mode);
        }
        
        applyTrims(player);
    }

    private void applyDefaultArmor(Player player, String mode) {
        switch (mode.toLowerCase()) {
            case "nodebuff":
                player.getInventory().setHelmet(createUnbreakable(Material.DIAMOND_HELMET));
                player.getInventory().setChestplate(createUnbreakable(Material.DIAMOND_CHESTPLATE));
                player.getInventory().setLeggings(createUnbreakable(Material.DIAMOND_LEGGINGS));
                player.getInventory().setBoots(createUnbreakable(Material.DIAMOND_BOOTS));
                break;
            case "classic":
            case "axe_pvp":
            case "ffa":
                player.getInventory().setHelmet(createUnbreakable(Material.IRON_HELMET));
                player.getInventory().setChestplate(createUnbreakable(Material.IRON_CHESTPLATE));
                player.getInventory().setLeggings(createUnbreakable(Material.IRON_LEGGINGS));
                player.getInventory().setBoots(createUnbreakable(Material.IRON_BOOTS));
                break;
        }
    }

    private void applyNodebuff(Player player) {
        applyDefaultArmor(player, "nodebuff");

        // Offensive items
        ItemStack sword = createUnbreakable(Material.DIAMOND_SWORD);
        sword.addEnchantment(Enchantment.SHARPNESS, 2);
        sword.addEnchantment(Enchantment.FIRE_ASPECT, 2); // Classic Nodebuff
        
        player.getInventory().setItem(0, sword);
        player.getInventory().setItem(1, new ItemStack(Material.ENDER_PEARL, 16));

        // Fill inventory with Instant Health II Splash Potions
        ItemStack healingPotion = new ItemStack(Material.SPLASH_POTION);
        PotionMeta meta = (PotionMeta) healingPotion.getItemMeta();
        meta.setBasePotionType(PotionType.STRONG_HEALING);
        healingPotion.setItemMeta(meta);

        for (int i = 0; i < 36; i++) {
            if (player.getInventory().getItem(i) == null) {
                player.getInventory().setItem(i, healingPotion);
            }
        }
        
        player.updateInventory();
    }

    private void applySumo(Player player) {
        // Sumo has absolutely zero items, relying solely on mechanics and knockback.
        // In 1.21.11, some networks give a knockback stick, but traditional Sumo uses fists.
        // We will grant temporary saturation so they don't lose sprint ability.
        player.setSaturation(20f);
    }
    
    private void applyFFA(Player player) {
        // FFA mode gives standard Iron Gear
        player.getInventory().setHelmet(createUnbreakable(Material.IRON_HELMET));
        player.getInventory().setChestplate(createUnbreakable(Material.IRON_CHESTPLATE));
        player.getInventory().setLeggings(createUnbreakable(Material.IRON_LEGGINGS));
        player.getInventory().setBoots(createUnbreakable(Material.IRON_BOOTS));

        player.getInventory().setItem(0, createUnbreakable(Material.IRON_SWORD));
        player.getInventory().setItem(1, new ItemStack(Material.BOW));
        player.getInventory().setItem(2, new ItemStack(Material.ARROW, 32));
        player.getInventory().setItem(8, new ItemStack(Material.GOLDEN_APPLE, 5));
    }

    private void applyAxePvp(Player player) {
        // Modern Axe & Shield PvP
        player.getInventory().setHelmet(createUnbreakable(Material.IRON_HELMET));
        player.getInventory().setChestplate(createUnbreakable(Material.IRON_CHESTPLATE));
        player.getInventory().setLeggings(createUnbreakable(Material.IRON_LEGGINGS));
        player.getInventory().setBoots(createUnbreakable(Material.IRON_BOOTS));

        player.getInventory().setItemInOffHand(createUnbreakable(Material.SHIELD));
        player.getInventory().setItem(0, createUnbreakable(Material.DIAMOND_AXE));
        player.getInventory().setItem(1, new ItemStack(Material.COOKED_BEEF, 16));
        player.getInventory().setItem(2, new ItemStack(Material.GOLDEN_APPLE, 3));
    }

    private void applyClassic(Player player) {
        // Vanilla standard sword combat
        player.getInventory().setHelmet(createUnbreakable(Material.IRON_HELMET));
        player.getInventory().setChestplate(createUnbreakable(Material.IRON_CHESTPLATE));
        player.getInventory().setLeggings(createUnbreakable(Material.IRON_LEGGINGS));
        player.getInventory().setBoots(createUnbreakable(Material.IRON_BOOTS));

        player.getInventory().setItem(0, createUnbreakable(Material.IRON_SWORD));
        player.getInventory().setItem(1, new ItemStack(Material.FISHING_ROD));
        player.getInventory().setItem(2, new ItemStack(Material.BOW));
        player.getInventory().setItem(3, new ItemStack(Material.ARROW, 16));
        player.getInventory().setItem(8, new ItemStack(Material.COOKED_BEEF, 8));
    }

    private void applyTrims(Player player) {
        net.bharatmc.pvp.ranking.PlayerProfile profile = plugin.getRankingManager().getProfile(player.getUniqueId());
        if (profile == null) return;

        ItemStack[] armor = player.getInventory().getArmorContents();
        for (int i = 0; i < armor.length; i++) {
            ItemStack piece = armor[i];
            if (piece == null || piece.getType() == Material.AIR) continue;

            String slotName = "";
            if (piece.getType().name().endsWith("_HELMET")) slotName = "HELMET";
            else if (piece.getType().name().endsWith("_CHESTPLATE")) slotName = "CHESTPLATE";
            else if (piece.getType().name().endsWith("_LEGGINGS")) slotName = "LEGGINGS";
            else if (piece.getType().name().endsWith("_BOOTS")) slotName = "BOOTS";

            if (!slotName.isEmpty()) {
                String trimData = profile.getArmorTrim(slotName);
                if (trimData != null && trimData.contains(":")) {
                    String[] split = trimData.split(":");
                    String patternName = split[0].toLowerCase();
                    String matName = split[1].toLowerCase();

                    // Security: Verify they still mathematically own the rank/permission!
                    if (!player.hasPermission("bharatpvp.trim.pattern." + patternName) || 
                        !player.hasPermission("bharatpvp.trim.material." + matName)) {
                        
                        profile.setArmorTrim(slotName, null); // Scrub the expired trim from their database
                        player.sendMessage("§cYour armor trim on your " + slotName + " was automatically unequipped because your rank expired!");
                        continue;
                    }

                    try {
                        org.bukkit.Registry<org.bukkit.inventory.meta.trim.TrimPattern> patternRegistry = org.bukkit.Registry.TRIM_PATTERN;
                        org.bukkit.Registry<org.bukkit.inventory.meta.trim.TrimMaterial> materialRegistry = org.bukkit.Registry.TRIM_MATERIAL;
                        
                        org.bukkit.inventory.meta.trim.TrimPattern pattern = patternRegistry.get(org.bukkit.NamespacedKey.minecraft(patternName));
                        org.bukkit.inventory.meta.trim.TrimMaterial material = materialRegistry.get(org.bukkit.NamespacedKey.minecraft(matName));
                        
                        if (pattern != null && material != null) {
                            if (piece.getItemMeta() instanceof org.bukkit.inventory.meta.ArmorMeta meta) {
                                meta.setTrim(new org.bukkit.inventory.meta.trim.ArmorTrim(material, pattern));
                                piece.setItemMeta(meta);
                            }
                        }
                    } catch (Exception e) {
                        plugin.getLogger().warning("Failed to parse Trim for " + player.getName() + " on " + slotName);
                    }
                }
            }
        }
    }

    public String serializeItems(ItemStack[] items) {
        try {
            java.io.ByteArrayOutputStream outputStream = new java.io.ByteArrayOutputStream();
            org.bukkit.util.io.BukkitObjectOutputStream dataOutput = new org.bukkit.util.io.BukkitObjectOutputStream(outputStream);

            dataOutput.writeInt(items.length);
            for (ItemStack item : items) {
                dataOutput.writeObject(item);
            }

            dataOutput.close();
            return java.util.Base64.getEncoder().encodeToString(outputStream.toByteArray());
        } catch (Exception e) {
            return null;
        }
    }

    public ItemStack[] deserializeItems(String data) {
        try {
            byte[] decoded = java.util.Base64.getDecoder().decode(data);
            java.io.ByteArrayInputStream inputStream = new java.io.ByteArrayInputStream(decoded);
            org.bukkit.util.io.BukkitObjectInputStream dataInput = new org.bukkit.util.io.BukkitObjectInputStream(inputStream);

            int size = dataInput.readInt();
            ItemStack[] items = new ItemStack[size];
            for (int i = 0; i < size; i++) {
                items[i] = (ItemStack) dataInput.readObject();
            }

            dataInput.close();
            return items;
        } catch (Exception e) {
            return null;
        }
    }

    private ItemStack createUnbreakable(Material mat) {
        ItemStack item = new ItemStack(mat);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.setUnbreakable(true);
            item.setItemMeta(meta);
        }
        return item;
    }
}
