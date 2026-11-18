package net.bharatmc.bharatgems;

import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;

import java.lang.reflect.Method;
import java.util.logging.Level;

/**
 * Factory and verifier for authentic BharatGems items.
 * Uses PersistentDataContainer with key 'bharatgems:gem_type'.
 */
public class GemItemFactory {

    private final BharatGems plugin;
    private final NamespacedKey gemTypeKey;
    private static Method glintOverrideMethod;
    private static boolean glintMethodChecked = false;

    public GemItemFactory(BharatGems plugin) {
        this.plugin = plugin;
        this.gemTypeKey = new NamespacedKey(plugin, "gem_type");
    }

    public NamespacedKey getGemTypeKey() {
        return gemTypeKey;
    }

    /**
     * Creates an authentic BharatGem ItemStack based on configuration.
     *
     * @param type   GemType to create
     * @param amount number of items (clamped between 1 and 64)
     * @return constructed ItemStack
     */
    public ItemStack createGem(GemType type, int amount) {
        if (type == null) {
            throw new IllegalArgumentException("GemType cannot be null");
        }
        int clampedAmount = Math.max(1, Math.min(64, amount));
        GemManager.GemConfig config = plugin.getGemManager().getGemConfig(type);

        Material material = config != null ? config.getMaterial() : Material.AMETHYST_SHARD;
        ItemStack item = new ItemStack(material, clampedAmount);
        ItemMeta meta = item.getItemMeta();
        if (meta == null) {
            return item;
        }

        // Apply display name and lore with non-italic Adventure components
        if (config != null) {
            meta.displayName(ColorUtil.toComponent(config.getDisplayName()));
            meta.lore(ColorUtil.toComponentList(config.getLore()));

            // Set CustomModelData for resource pack integration
            if (config.getCustomModelData() > 0) {
                meta.setCustomModelData(config.getCustomModelData());
            }

            // Apply Enchantment Glow if enabled (Default: true)
            if (config.isEnchantmentGlint()) {
                applyEnchantmentGlint(meta);
            }
        }

        // Apply clean item flags to prevent vanilla stat/tooltip pollution
        meta.addItemFlags(
                ItemFlag.HIDE_ENCHANTS,
                ItemFlag.HIDE_ATTRIBUTES
        );
        try {
            // Paper/Bukkit 1.20.5+ hides additional components/tooltips
            ItemFlag hideAdditional = ItemFlag.valueOf("HIDE_ADDITIONAL_TOOLTIP");
            meta.addItemFlags(hideAdditional);
        } catch (IllegalArgumentException ignored) {
            // Older versions do not have this flag
        }

        // SECURE PERSISTENT DATA CONTAINER
        // Key: bharatgems:gem_type -> Value: internal id (speed, strength, fire_res, regeneration)
        meta.getPersistentDataContainer().set(gemTypeKey, PersistentDataType.STRING, type.getId());

        item.setItemMeta(meta);
        return item;
    }

    /**
     * Applies the purple enchantment glint without requiring a real enchantment.
     * Prefers modern Paper/Bukkit 1.20.5+ ItemMeta#setEnchantmentGlintOverride(Boolean).
     * Falls back to dummy enchantment + ItemFlag.HIDE_ENCHANTS if unsupported.
     */
    public void applyEnchantmentGlint(ItemMeta meta) {
        if (meta == null) {
            return;
        }

        // Check for setEnchantmentGlintOverride (Paper / Spigot 1.20.5+)
        if (!glintMethodChecked) {
            try {
                glintOverrideMethod = ItemMeta.class.getMethod("setEnchantmentGlintOverride", Boolean.class);
            } catch (NoSuchMethodException e) {
                glintOverrideMethod = null;
            }
            glintMethodChecked = true;
        }

        if (glintOverrideMethod != null) {
            try {
                glintOverrideMethod.invoke(meta, Boolean.TRUE);
                return;
            } catch (Exception e) {
                plugin.getLogger().log(Level.WARNING, "Failed to invoke setEnchantmentGlintOverride, falling back to dummy enchant", e);
            }
        }

        // Fallback for older Spigot/Paper environments:
        // Add safe unbreaking / aqua affinity enchant and hide it
        try {
            meta.addEnchant(Enchantment.UNBREAKING, 1, true);
        } catch (Throwable t) {
            try {
                // If UNBREAKING is not directly available, try first available enchant
                Enchantment anyEnchant = Enchantment.values().length > 0 ? Enchantment.values()[0] : null;
                if (anyEnchant != null) {
                    meta.addEnchant(anyEnchant, 1, true);
                }
            } catch (Throwable ignored) {
            }
        }
        meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
    }

    /**
     * Checks if the given ItemStack is an authentic BharatGem.
     * ONLY checks the PersistentDataContainer key 'bharatgems:gem_type'.
     * Display names, lore, and materials are ignored for authenticity verification.
     *
     * @param item ItemStack to inspect
     * @return true if authentic, false otherwise
     */
    public boolean isGem(ItemStack item) {
        return getGemType(item) != null;
    }

    /**
     * Extracts the GemType from an authentic BharatGem ItemStack.
     *
     * @param item ItemStack to inspect
     * @return GemType if authentic, null otherwise
     */
    public GemType getGemType(ItemStack item) {
        if (item == null || item.getType().isAir() || !item.hasItemMeta()) {
            return null;
        }
        ItemMeta meta = item.getItemMeta();
        if (meta == null) {
            return null;
        }
        PersistentDataContainer pdc = meta.getPersistentDataContainer();
        if (!pdc.has(gemTypeKey, PersistentDataType.STRING)) {
            return null;
        }
        String id = pdc.get(gemTypeKey, PersistentDataType.STRING);
        return GemType.fromId(id);
    }
}
