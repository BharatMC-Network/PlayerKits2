package com.sryel.bharatpolice.commands;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.model.PlayerProfile;
import com.sryel.bharatcore.utils.CC;
import com.sryel.bharatpolice.BharatPolice;
import com.sryel.bharatpolice.manager.PoliceManager;
import org.bukkit.Color;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.LeatherArmorMeta;
import com.sryel.bharatcore.lib.lamp.annotation.Command;
import com.sryel.bharatcore.lib.lamp.annotation.Subcommand;
import com.sryel.bharatcore.lib.lamp.bukkit.annotation.CommandPermission;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Command({"cop", "police"})
public class PoliceCommand {

    private final BharatPolice plugin;
    private final PoliceManager policeManager;

    public PoliceCommand(BharatPolice plugin, PoliceManager policeManager) {
        this.plugin = plugin;
        this.policeManager = policeManager;
    }

    @Subcommand("apply")
    public void applyForCop(Player player) {
        if (player.hasPermission("bharatpolice.cop")) {
            CC.send(player, "&cYou are already a Police Officer!");
            return;
        }

        UUID uuid = player.getUniqueId();
        PlayerProfile profile = BharatCore.getInstance().getProfileManager().getProfile(uuid);
        if (profile == null) {
            CC.send(player, "&cYour profile is not loaded. Try again later.");
            return;
        }

        long minPlaytimeSeconds = plugin.getConfigManager().getMinPlaytimeHours() * 3600L;
        if (profile.getPlaytimeSeconds() < minPlaytimeSeconds) {
            CC.send(player, "&cYou need at least " + plugin.getConfigManager().getMinPlaytimeHours() + " hours of playtime to apply!");
            return;
        }

        int shardCost = plugin.getConfigManager().getShardCost();
        if (!profile.hasShards(shardCost)) {
            CC.send(player, "&cYou need " + shardCost + " Shards to pay the Police Academy fee.");
            return;
        }

        int cleanRecordDays = plugin.getConfigManager().getCleanRecordDays();
        long lastJailedAt = BharatCore.getInstance().getJailManager().getLastJailedAt(uuid);
        long daysSinceJail = TimeUnit.MILLISECONDS.toDays(System.currentTimeMillis() - lastJailedAt);
        
        if (lastJailedAt > 0 && daysSinceJail < cleanRecordDays) {
            CC.send(player, "&cYour criminal record is not clean! You must stay out of jail for " + cleanRecordDays + " days.");
            return;
        }

        // Passed all checks!
        profile.withdrawShards(shardCost);
        
        // Give permission permanently
        org.bukkit.Bukkit.dispatchCommand(org.bukkit.Bukkit.getConsoleSender(), "lp user " + player.getName() + " permission set bharatpolice.cop true");
        
        CC.send(player, "&a&lCongratulations! &aYou have passed the academy and are now a Police Officer. Use &e/cop duty &ato go on duty.");
    }

    @Subcommand("duty")
    @CommandPermission("bharatpolice.cop")
    public void toggleDuty(Player player) {
        boolean isOnDuty = policeManager.toggleDuty(player);
        if (isOnDuty) {
            CC.send(player, "&bYou are now ON DUTY. Protect and serve!");
            givePoliceLoadout(player);
        } else {
            CC.send(player, "&cYou are now OFF DUTY.");
            removePoliceLoadout(player);
        }
    }

    private void givePoliceLoadout(Player player) {
        // Save inventory first (This logic will be handled better in PoliceManager but for now here)
        policeManager.saveAndClearInventory(player);

        // Uniform
        player.getInventory().setHelmet(getColorArmor(Material.LEATHER_HELMET, Color.BLUE, "&b&lPolice Helmet"));
        player.getInventory().setChestplate(getColorArmor(Material.LEATHER_CHESTPLATE, Color.BLUE, "&b&lPolice Vest"));
        player.getInventory().setLeggings(getColorArmor(Material.LEATHER_LEGGINGS, Color.BLUE, "&b&lPolice Pants"));
        player.getInventory().setBoots(getColorArmor(Material.LEATHER_BOOTS, Color.BLUE, "&b&lPolice Boots"));
        
        // Loadout
        ItemStack stunBaton = new ItemStack(Material.STICK);
        ItemMeta meta = stunBaton.getItemMeta();
        meta.displayName(CC.parse("&b&lStun Baton"));
        meta.addEnchant(org.bukkit.enchantments.Enchantment.KNOCKBACK, 2, true);
        stunBaton.setItemMeta(meta);
        player.getInventory().addItem(stunBaton);

        ItemStack handcuffs = new ItemStack(Material.IRON_NUGGET);
        ItemMeta cuffMeta = handcuffs.getItemMeta();
        cuffMeta.displayName(CC.parse("&8&lHandcuffs"));
        cuffMeta.lore(java.util.List.of(CC.parse("&7Right-click a wanted criminal to arrest them.")));
        handcuffs.setItemMeta(cuffMeta);
        player.getInventory().addItem(handcuffs);

        ItemStack tracker = new ItemStack(Material.COMPASS);
        ItemMeta trackerMeta = tracker.getItemMeta();
        trackerMeta.displayName(CC.parse("&c&lPolice Tracker"));
        trackerMeta.lore(java.util.List.of(CC.parse("&7Use /track <player> to hunt criminals.")));
        tracker.setItemMeta(trackerMeta);
        player.getInventory().addItem(tracker);
    }

    private void removePoliceLoadout(Player player) {
        player.getInventory().clear();
        policeManager.restoreInventory(player);
        CC.send(player, "&7Your Police Loadout has been returned to the station.");
    }

    private ItemStack getColorArmor(Material material, Color color, String name) {
        ItemStack item = new ItemStack(material);
        LeatherArmorMeta meta = (LeatherArmorMeta) item.getItemMeta();
        meta.setColor(color);
        meta.displayName(CC.parse(name));
        item.setItemMeta(meta);
        return item;
    }

    @Subcommand("reload")
    @CommandPermission("bharatpolice.admin")
    public void reloadConfig(Player player) {
        plugin.getConfigManager().reloadConfig();
        CC.send(player, "&aBharatPolice configuration has been reloaded!");
    }
}
