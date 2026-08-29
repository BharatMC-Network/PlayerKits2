package com.sryel.bharatcore.utils;

import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;

import java.util.Arrays;
import java.util.List;

public class ItemBuilder {
    private final ItemStack item;
    private final ItemMeta meta;

    public ItemBuilder(Material material) {
        this.item = new ItemStack(material);
        this.meta = item.getItemMeta();
    }

    public ItemBuilder(ItemStack item) {
        this.item = item.clone();
        this.meta = this.item.getItemMeta();
    }

    public ItemBuilder name(String name) {
        if (meta != null) {
            meta.displayName(CC.parseMixed(name).decoration(net.kyori.adventure.text.format.TextDecoration.ITALIC, false));
        }
        return this;
    }

    public ItemBuilder lore(String... lore) {
        return lore(Arrays.asList(lore));
    }

    public ItemBuilder lore(List<String> lore) {
        if (meta != null) {
            List<Component> components = lore.stream()
                    .map(line -> CC.parseMixed(line).decoration(net.kyori.adventure.text.format.TextDecoration.ITALIC, false))
                    .toList();
            meta.lore(components);
        }
        return this;
    }

    public ItemBuilder glow(boolean glow) {
        if (meta != null && glow) {
            meta.addEnchant(Enchantment.UNBREAKING, 1, true);
            meta.addItemFlags(ItemFlag.HIDE_ENCHANTS);
        }
        return this;
    }

    public ItemBuilder glow() {
        return glow(true);
    }

    public ItemBuilder model(int data) {
        if (meta != null) {
            meta.setCustomModelData(data);
        }
        return this;
    }

    public ItemBuilder skullOwner(org.bukkit.entity.Player player) {
        if (meta instanceof SkullMeta skull) {
            com.sryel.bharatcore.BharatCore.getInstance().getCacheManager().cacheProfile(player.getUniqueId(), player.getPlayerProfile());
            skull.setPlayerProfile(player.getPlayerProfile());
        }
        return this;
    }

    public ItemBuilder skullOwner(java.util.UUID uuid) {
        if (meta instanceof SkullMeta skull) {
            com.destroystokyo.paper.profile.PlayerProfile cached = com.sryel.bharatcore.BharatCore.getInstance().getCacheManager().getCachedProfile(uuid);
            if (cached != null) {
                skull.setPlayerProfile(cached);
            } else {
                skull.setOwningPlayer(org.bukkit.Bukkit.getOfflinePlayer(uuid));
            }
        }
        return this;
    }

    public <T, Z> ItemBuilder persistentData(String key, org.bukkit.persistence.PersistentDataType<T, Z> type, Z value) {
        if (meta != null) {
            meta.getPersistentDataContainer().set(new org.bukkit.NamespacedKey(com.sryel.bharatcore.BharatCore.getInstance(), key), type, value);
        }
        return this;
    }

    public ItemStack build() {
        item.setItemMeta(meta);
        return item;
    }
}
