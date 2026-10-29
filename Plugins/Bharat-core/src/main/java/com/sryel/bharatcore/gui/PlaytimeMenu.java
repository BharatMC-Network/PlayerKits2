package com.sryel.bharatcore.gui;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.model.PlayerProfile;
import com.sryel.bharatcore.utils.CC;
import com.sryel.bharatcore.utils.ItemBuilder;
import me.clip.placeholderapi.PlaceholderAPI;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class PlaytimeMenu implements BaseMenu {
    private final Player player;
    private final Inventory inventory;
    private final YamlConfiguration cfg;
    private final NamespacedKey itemKey;
    private final int page;

    public PlaytimeMenu(Player player, int page) {
        this.player = player;
        this.page = page;
        this.itemKey = new NamespacedKey(BharatCore.getInstance(), "playtime_level_id");
        this.cfg = BharatCore.getInstance().getConfigManager().playtimeRewardsConfig;

        if (this.cfg == null) {
            this.inventory = Bukkit.createInventory(this, 9, CC.parseMixed("<error>Config Not Found"));
            return;
        }

        String title = cfg.getString("menu-title", "<neutral>Playtime Rewards");
        int size = cfg.getInt("menu-size", 54);

        this.inventory = Bukkit.createInventory(this, size, CC.parseMixed(title + " (Page " + page + ")"));
        loadItems();
    }

    private void loadItems() {
        ConfigurationSection rewardsSec = cfg.getConfigurationSection("rewards");
        if (rewardsSec == null) return;

        PlayerProfile profile = BharatCore.getInstance().getProfileManager().getProfile(player.getUniqueId());
        if (profile == null) return;

        long playtimeHours = profile.getPlaytimeSeconds() / 3600;
        Set<String> keys = rewardsSec.getKeys(false);

        // Fill background with black stained glass
        ItemStack filler = new ItemBuilder(Material.BLACK_STAINED_GLASS_PANE).name(" ").build();
        for (int i = 0; i < inventory.getSize(); i++) {
            inventory.setItem(i, filler);
        }

        List<Integer> levels = new ArrayList<>();
        for (String key : keys) {
            try {
                levels.add(Integer.parseInt(key));
            } catch (NumberFormatException ignored) {}
        }
        levels.sort(Integer::compareTo);

        int maxItemsPerPage = 28;
        int totalPages = (int) Math.ceil((double) levels.size() / maxItemsPerPage);
        
        // Adjust page limits if out of bounds
        int currentPage = Math.max(1, Math.min(page, totalPages));

        int start = (currentPage - 1) * maxItemsPerPage;
        int end = Math.min(start + maxItemsPerPage, levels.size());

        int slot = 10;
        for (int i = start; i < end; i++) {
            int level = levels.get(i);
            ConfigurationSection reward = rewardsSec.getConfigurationSection(String.valueOf(level));
            if (reward == null) continue;

            int requiredHours = reward.getInt("hours", 0);
            double money = reward.getDouble("money", 0);
            double shards = reward.getDouble("shards", 0);
            int exp = reward.getInt("exp", 0);

            boolean isClaimed = profile.hasClaimedPlaytimeLevel(level);
            boolean isAvailable = !isClaimed && playtimeHours >= requiredHours;

            Material mat = isClaimed ? Material.MINECART : (isAvailable ? Material.CHEST : Material.RED_STAINED_GLASS_PANE);
            
            ItemBuilder builder = new ItemBuilder(mat);
            
            String statusColor = isClaimed ? "<success>" : (isAvailable ? "<warning>" : "<error>");
            String statusText = isClaimed ? "Claimed" : (isAvailable ? "Click to Claim" : "Locked");
            
            builder.name(statusColor + "&lLevel " + level + " <neutral>(" + requiredHours + " Hours)");
            
            List<String> lore = new ArrayList<>();
            lore.add("<neutral>Rewards:");
            if (money > 0) lore.add(" <neutral>- <success>" + BharatCore.getInstance().getEconomyManager().format(money));
            if (shards > 0) lore.add(" <neutral>- &d" + BharatCore.getInstance().getEconomyManager().formatNumber(shards) + " Shards");
            if (exp > 0) lore.add(" <neutral>- &b" + BharatCore.getInstance().getEconomyManager().formatNumber(exp) + " EXP Levels");
            
            java.util.List<String> customLore = reward.getStringList("custom-lore");
            for (String line : customLore) {
                lore.add(org.bukkit.ChatColor.translateAlternateColorCodes('&', line));
            }

            lore.add("");
            lore.add("<neutral>Status: " + statusColor + statusText);
            lore.add("<neutral>Your Playtime: <highlight>" + playtimeHours + " Hours");
            
            builder.lore(lore.toArray(new String[0]));
            
            ItemStack item = builder.build();
            ItemMeta meta = item.getItemMeta();
            if (meta != null) {
                meta.getPersistentDataContainer().set(itemKey, PersistentDataType.INTEGER, level);
                item.setItemMeta(meta);
            }

            if (slot >= inventory.getSize() - 9) break;
            
            if (slot % 9 == 8) slot += 2;
            
            inventory.setItem(slot++, item);
        }

        if (currentPage > 1) {
            ItemStack prev = new ItemBuilder(Material.ARROW).name("<success>Previous Page").build();
            inventory.setItem(45, prev);
        }

        if (currentPage < totalPages) {
            ItemStack next = new ItemBuilder(Material.ARROW).name("<success>Next Page").build();
            inventory.setItem(53, next);
        }
    }

    @Override
    public Inventory getInventory() {
        return inventory;
    }

    @Override
    public void onClick(InventoryClickEvent event) {
        event.setCancelled(true);
        if (cfg == null) return;
        ItemStack item = event.getCurrentItem();
        if (item == null || !item.hasItemMeta()) return;

        if (item.getType() == Material.ARROW) {
            String name = item.getItemMeta().getDisplayName();
            if (name.contains("Previous Page")) {
                new PlaytimeMenu(player, page - 1).open();
            } else if (name.contains("Next Page")) {
                new PlaytimeMenu(player, page + 1).open();
            }
            return;
        }

        Integer level = item.getItemMeta().getPersistentDataContainer().get(itemKey, PersistentDataType.INTEGER);
        if (level == null) return;

        ConfigurationSection rewardsSec = cfg.getConfigurationSection("rewards");
        if (rewardsSec == null) return;

        ConfigurationSection reward = rewardsSec.getConfigurationSection(String.valueOf(level));
        if (reward == null) return;

        PlayerProfile profile = BharatCore.getInstance().getProfileManager().getProfile(player.getUniqueId());
        if (profile == null) return;

        int requiredHours = reward.getInt("hours", 0);
        long playtimeHours = profile.getPlaytimeSeconds() / 3600;

        if (profile.hasClaimedPlaytimeLevel(level)) {
            CC.send(player, "<error>You have already claimed this reward!");
            return;
        }

        if (playtimeHours < requiredHours) {
            CC.send(player, "<error>You need " + requiredHours + " hours of playtime to claim this reward. You have " + playtimeHours + ".");
            return;
        }

        // Give Rewards
        double money = reward.getDouble("money", 0);
        double shards = reward.getDouble("shards", 0);
        int exp = reward.getInt("exp", 0);

        if (money > 0) {
            BharatCore.getInstance().getEconomyManager().deposit(player.getUniqueId(), money);
        }
        if (shards > 0) {
            profile.addShards(shards);
        }
        if (exp > 0) {
            player.giveExpLevels(exp);
        }

        java.util.List<String> commands = reward.getStringList("commands");
        for (String cmd : commands) {
            String finalCmd = cmd.replace("%player%", player.getName());
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), finalCmd);
        }

        profile.addClaimedPlaytimeLevel(level);
        BharatCore.getInstance().getProfileManager().saveProfile(profile);

        CC.send(player, "<success>Successfully claimed Level " + level + " Playtime Reward!");
        
        // Refresh Menu
        loadItems();
    }

    public void open() {
        if (com.sryel.bharatcore.utils.FloodgateUtil.isBedrockPlayer(player.getUniqueId())) {
            openBedrockForm();
            return;
        }
        player.openInventory(inventory);
    }

    private void openBedrockForm() {
        ConfigurationSection rewardsSec = cfg.getConfigurationSection("rewards");
        if (rewardsSec == null) return;

        PlayerProfile profile = BharatCore.getInstance().getProfileManager().getProfile(player.getUniqueId());
        if (profile == null) return;

        long playtimeHours = profile.getPlaytimeSeconds() / 3600;

        org.geysermc.cumulus.form.SimpleForm.Builder form = org.geysermc.cumulus.form.SimpleForm.builder()
            .title(CC.toBedrock("Playtime Rewards"))
            .content(CC.toBedrock("Your Playtime: <highlight>" + playtimeHours + " Hours</highlight>\nSelect a reward to claim:"));

        java.util.List<Runnable> actions = new ArrayList<>();

        Set<String> keys = rewardsSec.getKeys(false);
        List<Integer> levels = new ArrayList<>();
        for (String key : keys) {
            try {
                levels.add(Integer.parseInt(key));
            } catch (NumberFormatException ignored) {}
        }
        levels.sort(Integer::compareTo);

        for (int level : levels) {
            ConfigurationSection reward = rewardsSec.getConfigurationSection(String.valueOf(level));
            if (reward == null) continue;

            int requiredHours = reward.getInt("hours", 0);
            boolean isClaimed = profile.hasClaimedPlaytimeLevel(level);
            boolean isAvailable = !isClaimed && playtimeHours >= requiredHours;

            String statusColor = isClaimed ? "<success>" : (isAvailable ? "<warning>" : "<error>");
            String statusText = isClaimed ? "Claimed" : (isAvailable ? "Click to Claim" : "Locked");

            form.button(CC.toBedrock(statusColor + "Level " + level + "\n<neutral>" + requiredHours + " Hours - " + statusText));

            actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(player, () -> {
                if (isClaimed) {
                    CC.send(player, "<error>You have already claimed this reward!");
                    new PlaytimeMenu(player, page).open();
                    return;
                }

                if (!isAvailable) {
                    CC.send(player, "<error>You need " + requiredHours + " hours of playtime to claim this reward. You have " + playtimeHours + ".");
                    new PlaytimeMenu(player, page).open();
                    return;
                }

                double money = reward.getDouble("money", 0);
                double shards = reward.getDouble("shards", 0);
                int exp = reward.getInt("exp", 0);

                if (money > 0) {
                    BharatCore.getInstance().getEconomyManager().deposit(player.getUniqueId(), money);
                }
                if (shards > 0) {
                    profile.addShards(shards);
                }
                if (exp > 0) {
                    player.giveExpLevels(exp);
                }

                java.util.List<String> commands = reward.getStringList("commands");
                for (String cmd : commands) {
                    String finalCmd = cmd.replace("%player%", player.getName());
                    Bukkit.dispatchCommand(Bukkit.getConsoleSender(), finalCmd);
                }

                profile.addClaimedPlaytimeLevel(level);
                BharatCore.getInstance().getProfileManager().saveProfile(profile);

                CC.send(player, "<success>Successfully claimed Level " + level + " Playtime Reward!");
                new PlaytimeMenu(player, page).open();
            }));
        }

        form.validResultHandler((f, response) -> {
            int index = response.clickedButtonId();
            if (index >= 0 && index < actions.size()) {
                actions.get(index).run();
            }
        });

        com.sryel.bharatcore.utils.FloodgateUtil.sendForm(player, form.build());
    }
}
