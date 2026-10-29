package com.sryel.bharatcore.bounty.util;

import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;

import java.util.ArrayList;
import java.util.List;

public final class Items {
    private Items() {
    }

    public static ItemStack item(Material material, String name, List<String> lore) {
        ItemStack stack = new ItemStack(material == null ? Material.BARRIER : material);
        ItemMeta meta = stack.getItemMeta();
        if (meta != null) {
            meta.setDisplayName(Text.color(name));
            List<String> colored = new ArrayList<>();
            for (String line : lore) {
                colored.add(Text.color(line));
            }
            meta.setLore(colored);
            stack.setItemMeta(meta);
        }
        return stack;
    }

    public static ItemStack head(OfflinePlayer player, String name, List<String> lore) {
        ItemStack stack = new ItemStack(Material.PLAYER_HEAD);
        ItemMeta raw = stack.getItemMeta();
        if (raw instanceof SkullMeta meta) {
            meta.setOwningPlayer(player);
            meta.setDisplayName(Text.color(name));
            List<String> colored = new ArrayList<>();
            for (String line : lore) {
                colored.add(Text.color(line));
            }
            meta.setLore(colored);
            stack.setItemMeta(meta);
        }
        return stack;
    }
}
