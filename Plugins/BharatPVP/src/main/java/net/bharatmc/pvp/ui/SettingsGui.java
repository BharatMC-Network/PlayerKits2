package net.bharatmc.pvp.ui;

import net.bharatmc.pvp.BharatPVP;
import net.bharatmc.pvp.ranking.PlayerProfile;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.Collections;

public class SettingsGui {

    public static void open(Player player) {
        Inventory inv = Bukkit.createInventory(null, 27, "§8Settings & Audio Control");
        
        PlayerProfile profile = BharatPVP.getInstance().getRankingManager().getProfile(player.getUniqueId());
        if (profile == null) return;

        // Sound Toggle
        boolean sounds = profile.getSetting("SOUNDS");
        inv.setItem(11, createItem(
                sounds ? Material.JUKEBOX : Material.NOTE_BLOCK,
                "§6§lMinecraft Sounds",
                "§7Status: " + (sounds ? "§a§lENABLED" : "§c§lDISABLED"),
                "",
                "§eClick to " + (sounds ? "Disable" : "Enable")
        ));

        // Scoreboard Toggle
        boolean sb = profile.getSetting("SCOREBOARD");
        inv.setItem(13, createItem(
                Material.PAINTING,
                "§b§lMatch Scoreboard",
                "§7Status: " + (sb ? "§a§lVISIBLE" : "§c§lHIDDEN"),
                "",
                "§eClick to toggle"
        ));

        // Kill Messages Toggle (RANK GATED)
        boolean killMsg = profile.getSetting("KILL_MESSAGES");
        boolean hasRank = player.hasPermission("bharatpvp.rank.mvp");
        inv.setItem(15, createItem(
                Material.SKELETON_SKULL,
                "§c§lKill Messages",
                "§7Status: " + (killMsg ? "§a§lENABLED" : "§c§lDISABLED"),
                "",
                hasRank ? "§eClick to toggle global alerts" : "§c§lRequires [MVP] Rank to toggle!"
        ));

        // Back button
        inv.setItem(26, createItem(Material.BARRIER, "§c§lClose Settings", "§7Exit the settings menu."));

        player.openInventory(inv);
    }

    private static ItemStack createItem(Material m, String name, String... lore) {
        ItemStack item = new ItemStack(m);
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(name);
        java.util.List<String> list = new java.util.ArrayList<>();
        Collections.addAll(list, lore);
        meta.setLore(list);
        item.setItemMeta(meta);
        return item;
    }
}
