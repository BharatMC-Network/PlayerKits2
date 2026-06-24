package net.bharatmc.bmctools.items;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import net.bharatmc.bmctools.BMCToolsPlugin;
import net.bharatmc.bmctools.util.Chat;
import net.bharatmc.bmctools.util.EnchantLoreFormatter;
import net.bharatmc.bmctools.util.TimeUtil;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.inventory.meta.Damageable;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;

public final class CustomItemService {
    private final BMCToolsPlugin plugin;
    private final NamespacedKey typeKey;
    private final NamespacedKey idKey;
    private final NamespacedKey createdKey;
    private final NamespacedKey expiresKey;
    private final NamespacedKey durationKey;
    private final NamespacedKey pearlPedalKey;
    private final NamespacedKey pearlDurabilityKey;
    private final NamespacedKey pearlMaxDurabilityKey;
    private final NamespacedKey pearlInfiniteKey;

    public CustomItemService(BMCToolsPlugin plugin) {
        this.plugin = plugin;
        this.typeKey = new NamespacedKey(plugin, "tool_type");
        this.idKey = new NamespacedKey(plugin, "unique_id");
        this.createdKey = new NamespacedKey(plugin, "created_at");
        this.expiresKey = new NamespacedKey(plugin, "expires_at");
        this.durationKey = new NamespacedKey(plugin, "duration_text");
        this.pearlPedalKey = new NamespacedKey(plugin, "pearl_pedal");
        this.pearlDurabilityKey = new NamespacedKey(plugin, "pearl_durability");
        this.pearlMaxDurabilityKey = new NamespacedKey(plugin, "pearl_max_durability");
        this.pearlInfiniteKey = new NamespacedKey(plugin, "pearl_infinite");
    }

    public ItemStack createTool(ToolType type, long expiresAt, String durationText) {
        long now = System.currentTimeMillis();
        ItemStack item = new ItemStack(material(type), 1);
        ItemMeta meta = item.getItemMeta();
        if (meta == null) {
            return item;
        }

        PersistentDataContainer container = meta.getPersistentDataContainer();
        container.set(typeKey, PersistentDataType.STRING, type.name());
        container.set(idKey, PersistentDataType.STRING, UUID.randomUUID().toString());
        container.set(createdKey, PersistentDataType.LONG, now);
        container.set(expiresKey, PersistentDataType.LONG, expiresAt);
        container.set(durationKey, PersistentDataType.STRING, durationText == null ? "Permanent" : durationText);
        if (type == ToolType.INFINITE_PEARL) {
            container.set(pearlPedalKey, PersistentDataType.BYTE, (byte) 1);
            container.set(pearlInfiniteKey, PersistentDataType.BYTE,
                    (byte) (plugin.getConfig().getBoolean("Infinite_Pearl.Infinite_Mode", true) ? 1 : 0));
            int maxDurability = Math.max(1, plugin.getConfig().getInt("Infinite_Pearl.Custom_Durability", 250));
            container.set(pearlMaxDurabilityKey, PersistentDataType.INTEGER, maxDurability);
            container.set(pearlDurabilityKey, PersistentDataType.INTEGER, maxDurability);
            if (plugin.getConfig().isInt("Infinite_Pearl.Custom_Model_Data")) {
                meta.setCustomModelData(plugin.getConfig().getInt("Infinite_Pearl.Custom_Model_Data"));
            }
        }

        meta.addItemFlags(ItemFlag.HIDE_ATTRIBUTES, ItemFlag.HIDE_ENCHANTS, ItemFlag.HIDE_UNBREAKABLE);
        item.setItemMeta(meta);
        applyConfiguredEnchantments(item, type);
        refreshLore(item);
        return item;
    }

    public ToolType getToolType(ItemStack item) {
        if (item == null || item.getType() == Material.AIR || !item.hasItemMeta()) {
            return null;
        }
        ItemMeta meta = item.getItemMeta();
        if (meta == null) {
            return null;
        }
        String value = meta.getPersistentDataContainer().get(typeKey, PersistentDataType.STRING);
        if (value == null) {
            return null;
        }
        try {
            return ToolType.valueOf(value);
        } catch (IllegalArgumentException ex) {
            return null;
        }
    }

    public boolean isCustomTool(ItemStack item) {
        return getToolType(item) != null;
    }

    public boolean isExpired(ItemStack item) {
        Long expires = getExpiration(item);
        return expires != null && expires >= 0L && System.currentTimeMillis() >= expires;
    }

    public Long getExpiration(ItemStack item) {
        if (item == null || !item.hasItemMeta()) {
            return null;
        }
        ItemMeta meta = item.getItemMeta();
        if (meta == null) {
            return null;
        }
        return meta.getPersistentDataContainer().get(expiresKey, PersistentDataType.LONG);
    }

    public String getDurationText(ItemStack item) {
        if (item == null || !item.hasItemMeta()) {
            return "Permanent";
        }
        ItemMeta meta = item.getItemMeta();
        if (meta == null) {
            return "Permanent";
        }
        String duration = meta.getPersistentDataContainer().get(durationKey, PersistentDataType.STRING);
        return duration == null || duration.trim().isEmpty() ? "Permanent" : duration;
    }

    public boolean refreshLore(ItemStack item) {
        ToolType type = getToolType(item);
        if (type == null) {
            return false;
        }

        ItemMeta meta = item.getItemMeta();
        if (meta == null) {
            return false;
        }

        Long expiresAt = getExpiration(item);
        long now = System.currentTimeMillis();
        String expirationDate = formatExpirationDate(expiresAt == null ? -1L : expiresAt);
        String remaining = TimeUtil.formatRemaining(expiresAt == null ? -1L : expiresAt, now);
        String duration = getDurationText(item);
        String pearlDurability = "";
        if (type == ToolType.INFINITE_PEARL && meta.getPersistentDataContainer().has(pearlDurabilityKey, PersistentDataType.INTEGER)) {
            Integer current = meta.getPersistentDataContainer().get(pearlDurabilityKey, PersistentDataType.INTEGER);
            Integer max = meta.getPersistentDataContainer().get(pearlMaxDurabilityKey, PersistentDataType.INTEGER);
            pearlDurability = (current == null ? 0 : current) + "/" + (max == null ? 0 : max);
        }

        meta.setDisplayName(Chat.color(plugin.getConfig().getString(type.getConfigPath() + ".Name", type.name())));
        List<String> lore = new ArrayList<String>();
        List<String> template = plugin.getConfig().getStringList(type.getConfigPath() + ".Lore");
        List<String> enchantLines = EnchantLoreFormatter.format(item.getEnchantments(), plugin.getConfig().getString("Settings.Enchant_Lore_Format", "&b%enchant% %level%"));

        for (String rawLine : template) {
            String line = rawLine
                    .replace("%expiration_date%", expirationDate)
                    .replace("%remaining%", remaining)
                    .replace("%duration%", duration)
                    .replace("%pearl_durability%", pearlDurability);
            if (line.contains("%enchantments%")) {
                lore.addAll(enchantLines);
            } else {
                lore.add(Chat.color(line));
            }
        }
        meta.setLore(lore);
        item.setItemMeta(meta);
        return true;
    }

    public boolean consumeIfExpired(Player player, ItemStack item) {
        if (!isExpired(item)) {
            refreshLore(item);
            return false;
        }
        removeExactFromInventory(player, item);
        expireEffects(player);
        return true;
    }

    public void expireEffects(Player player) {
        player.playSound(player.getLocation(), Sound.ENTITY_ITEM_BREAK, 1.0F, 0.8F);
        player.spawnParticle(Particle.ITEM, player.getLocation().add(0.0D, 1.0D, 0.0D), 20, 0.35D, 0.35D, 0.35D, 0.02D, new ItemStack(Material.REDSTONE));
        player.sendMessage(message("Item_Expired"));
    }

    public String message(String key) {
        return Chat.color(plugin.getConfig().getString("Settings.Prefix", "") + plugin.getConfig().getString("Messages." + key, ""));
    }

    public String rawMessage(String key) {
        return Chat.color(plugin.getConfig().getString("Messages." + key, ""));
    }

    public Material material(ToolType type) {
        String fallback;
        if (type == ToolType.HYPER_PICKAXE) {
            fallback = "DIAMOND_PICKAXE";
        } else if (type == ToolType.LUMBERJACK_AXE) {
            fallback = "DIAMOND_AXE";
        } else if (type == ToolType.CULTIVATOR_HOE) {
            fallback = "DIAMOND_HOE";
        } else {
            fallback = "ENDER_PEARL";
        }
        Material material = Material.matchMaterial(plugin.getConfig().getString(type.getConfigPath() + ".Material", fallback));
        return material == null ? Material.valueOf(fallback) : material;
    }

    public void damageTool(Player player, ItemStack tool, int amount) {
        if (tool == null || amount <= 0 || tool.getType().getMaxDurability() <= 0 || !tool.hasItemMeta()) {
            return;
        }
        ItemMeta meta = tool.getItemMeta();
        if (!(meta instanceof Damageable)) {
            return;
        }
        Damageable damageable = (Damageable) meta;
        int newDamage = damageable.getDamage() + amount;
        if (newDamage >= tool.getType().getMaxDurability()) {
            tool.setAmount(0);
            player.playSound(player.getLocation(), Sound.ENTITY_ITEM_BREAK, 1.0F, 1.0F);
            return;
        }
        damageable.setDamage(newDamage);
        tool.setItemMeta((ItemMeta) damageable);
    }

    private void removeExactFromInventory(Player player, ItemStack item) {
        PlayerInventory inventory = player.getInventory();
        for (int i = 0; i < inventory.getSize(); i++) {
            ItemStack current = inventory.getItem(i);
            if (current != null && current.isSimilar(item)) {
                inventory.setItem(i, null);
            }
        }
        if (inventory.getItemInOffHand() != null && inventory.getItemInOffHand().isSimilar(item)) {
            inventory.setItemInOffHand(null);
        }
        player.updateInventory();
    }

    private void applyConfiguredEnchantments(ItemStack item, ToolType type) {
        Map<Enchantment, Integer> enchants = configuredEnchantments(type);
        for (Map.Entry<Enchantment, Integer> entry : enchants.entrySet()) {
            item.addUnsafeEnchantment(entry.getKey(), entry.getValue());
        }
    }

    private Map<Enchantment, Integer> configuredEnchantments(ToolType type) {
        Map<Enchantment, Integer> enchants = new LinkedHashMap<Enchantment, Integer>();
        ConfigurationSection section = plugin.getConfig().getConfigurationSection(type.getConfigPath() + ".Enchantments");
        if (section == null) {
            return enchants;
        }
        for (String key : section.getKeys(false)) {
            Enchantment enchantment = enchantmentByName(key);
            if (enchantment != null) {
                enchants.put(enchantment, section.getInt(key, 1));
            } else {
                plugin.getLogger().warning("Unknown enchantment in config: " + key);
            }
        }
        return enchants;
    }

    private Enchantment enchantmentByName(String name) {
        String normalized = name == null ? "" : name.trim().toUpperCase(Locale.ROOT).replace(' ', '_').replace('-', '_');
        if ("EFFICIENCY".equals(normalized)) {
            normalized = "DIG_SPEED";
        } else if ("FORTUNE".equals(normalized)) {
            normalized = "LOOT_BONUS_BLOCKS";
        } else if ("UNBREAKING".equals(normalized)) {
            normalized = "DURABILITY";
        } else if ("SHARPNESS".equals(normalized)) {
            normalized = "DAMAGE_ALL";
        }
        Enchantment enchantment = Enchantment.getByName(normalized);
        if (enchantment != null) {
            return enchantment;
        }
        return Enchantment.getByKey(NamespacedKey.minecraft(normalized.toLowerCase(Locale.ROOT)));
    }

    private String formatExpirationDate(long expiresAt) {
        if (expiresAt < 0L) {
            return plugin.getConfig().getString("Settings.Permanent_Text", "Permanent");
        }
        String pattern = plugin.getConfig().getString("Settings.Expiration_Date_Format", "dd MMM yyyy, hh:mm a");
        return new SimpleDateFormat(pattern, Locale.ENGLISH).format(new Date(expiresAt));
    }
}
