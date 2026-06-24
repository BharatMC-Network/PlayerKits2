package com.sryel.bharatcore.gui;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.models.skills.StoredReward;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public class SkillsClaimMenu implements InventoryHolder {

    private final Inventory inventory;
    private final BharatCore plugin;
    private final Player player;
    private final List<StoredReward> rewards;

    public SkillsClaimMenu(BharatCore plugin, Player player) {
        this.plugin = plugin;
        this.player = player;
        this.rewards = plugin.getSkillRewardManager().getUnclaimedRewards(player);
        
        int size = Math.max(27, ((rewards.size() / 9) + 1) * 9);
        this.inventory = Bukkit.createInventory(this, size, com.sryel.bharatcore.utils.CC.translate("&8Skill Rewards"));
        populate();
    }

    private void populate() {
        if (rewards.isEmpty()) {
            ItemStack empty = new ItemStack(Material.BARRIER);
            ItemMeta meta = empty.getItemMeta();
            if (meta != null) {
                meta.setDisplayName(com.sryel.bharatcore.utils.CC.translate("&cNo Pending Rewards"));
                List<String> lore = new ArrayList<>();
                lore.add(com.sryel.bharatcore.utils.CC.translate("&7Level up your skills to"));
                lore.add(com.sryel.bharatcore.utils.CC.translate("&7earn powerful potion tokens!"));
                meta.setLore(lore);
                empty.setItemMeta(meta);
            }
            inventory.setItem(13, empty);
            return;
        }

        for (int i = 0; i < rewards.size(); i++) {
            StoredReward reward = rewards.get(i);
            ItemStack item = new ItemStack(Material.EXPERIENCE_BOTTLE);
            ItemMeta meta = item.getItemMeta();
            if (meta != null) {
                meta.setDisplayName(com.sryel.bharatcore.utils.CC.translate("&a&l" + reward.getCustomName()));
                List<String> lore = new ArrayList<>();
                lore.add(com.sryel.bharatcore.utils.CC.translate("&7Effect: &e" + reward.getEffectType() + " " + (reward.getAmplifier() + 1)));
                lore.add(com.sryel.bharatcore.utils.CC.translate("&7Duration: &e" + (reward.getDurationSeconds() / 60) + "m " + (reward.getDurationSeconds() % 60) + "s"));
                lore.add("");
                lore.add(com.sryel.bharatcore.utils.CC.translate("&bClick to activate instantly!"));
                meta.setLore(lore);
                item.setItemMeta(meta);
            }
            inventory.setItem(i, item);
        }
    }

    public void handleClick(InventoryClickEvent event) {
        event.setCancelled(true);
        if (rewards.isEmpty()) return;

        int slot = event.getRawSlot();
        if (slot >= 0 && slot < rewards.size()) {
            StoredReward reward = rewards.get(slot);
            
            PotionEffectType type = PotionEffectType.getByName(reward.getEffectType());
            if (type == null) {
                // Try modern registry fallback if needed, but getByName works for most standard legacy names in 1.21.
                player.sendMessage(com.sryel.bharatcore.utils.CC.translate("&cError: Invalid potion effect type."));
                return;
            }

            player.addPotionEffect(new PotionEffect(type, reward.getDurationSeconds() * 20, reward.getAmplifier()));
            plugin.getSkillRewardManager().removeReward(player, reward.getId());
            
            player.sendMessage(com.sryel.bharatcore.utils.CC.translate("&aActivated &e" + reward.getCustomName() + "&a!"));
            player.closeInventory();
        }
    }

    @NotNull
    @Override
    public Inventory getInventory() {
        return inventory;
    }
}
