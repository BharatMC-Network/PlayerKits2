package com.sryel.bharatcore.gui;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import com.sryel.bharatcore.utils.ItemBuilder;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.NamespacedKey;

import java.util.ArrayList;
import java.util.List;

public class TagsMenu implements BaseMenu {
    private final Player player;
    private int page;
    private final boolean showAll;
    private final YamlConfiguration config;
    private Inventory inventory;
    private final NamespacedKey tagKey;

    public TagsMenu(Player player, int page) {
        this(player, page, !hasAnyUnlocks(player));
    }

    public TagsMenu(Player player, int page, boolean showAll) {
        this.player = player;
        this.page = page;
        this.showAll = showAll;
        this.config = BharatCore.getInstance().getConfigManager().tagsMenuConfig;
        this.tagKey = new NamespacedKey(BharatCore.getInstance(), "tag_id");
    }

    private static boolean hasAnyUnlocks(Player player) {
        YamlConfiguration cfg = BharatCore.getInstance().getConfigManager().tagsMenuConfig;
        ConfigurationSection section = cfg.getConfigurationSection("tags");
        if (section == null) return false;
        
        for (String tagId : section.getKeys(false)) {
            ConfigurationSection node = section.getConfigurationSection(tagId);
            if (node == null) continue;
            
            if (node.getInt("price", -1) == 0) return true;
            
            String customPerm = node.getString("permission");
            if ((customPerm != null && !customPerm.isEmpty() && player.hasPermission(customPerm)) 
                    || player.hasPermission("bharatcore.tag." + tagId) 
                    || player.hasPermission("bharatcore.tag.*")) {
                return true;
            }
        }
        return false;
    }

    @Override
    public Inventory getInventory() {
        return inventory;
    }

    private boolean hasPermission(Player player, String tagId, ConfigurationSection tagNode) {
        if (tagNode != null && tagNode.getInt("price", -1) == 0) return true;
        String customPerm = tagNode.getString("permission");
        return (customPerm != null && !customPerm.isEmpty() && player.hasPermission(customPerm)) 
                || player.hasPermission("bharatcore.tag." + tagId) 
                || player.hasPermission("bharatcore.tag.*");
    }

    public void open() {
        if (com.sryel.bharatcore.utils.FloodgateUtil.isBedrockPlayer(player.getUniqueId())) {
            openBedrockForm();
            return;
        }

        ConfigurationSection tagsSection = config.getConfigurationSection("tags");
        List<String> rawTags = tagsSection != null ? new ArrayList<>(tagsSection.getKeys(false)) : new ArrayList<>();
        List<String> filteredTags = new ArrayList<>();

        for (String tagId : rawTags) {
            ConfigurationSection tagNode = tagsSection.getConfigurationSection(tagId);
            if (tagNode == null) continue;
            if (showAll || hasPermission(player, tagId, tagNode)) {
                filteredTags.add(tagId);
            }
        }
        
        List<Integer> tagSlots = config.getIntegerList("tag-slots");
        if (tagSlots.isEmpty()) tagSlots.add(10);
        
        int tagsPerPage = tagSlots.size();
        int maxPage = (int) Math.ceil((double) filteredTags.size() / tagsPerPage);
        if (maxPage == 0) maxPage = 1;

        if (page < 1) page = 1;
        if (page > maxPage) page = maxPage;

        String titleRaw = config.getString("title", "<dark_gray>Tags Selector");
        titleRaw = titleRaw.replace("{page}", String.valueOf(page)).replace("{max_page}", String.valueOf(maxPage));

        this.inventory = Bukkit.createInventory(this, config.getInt("size", 54), CC.parseMixed(titleRaw));

        // Glass filler
        Material fillerMat = Material.matchMaterial(config.getString("filler.material", "BLACK_STAINED_GLASS_PANE"));
        ItemStack fillerItem = new ItemBuilder(fillerMat != null ? fillerMat : Material.BLACK_STAINED_GLASS_PANE)
                .name(config.getString("filler.name", " ")).build();

        for (int slot : config.getIntegerList("filler.slots")) {
            if (slot >= 0 && slot < inventory.getSize()) {
                inventory.setItem(slot, fillerItem);
            }
        }

        // Navigation & Controls
        if (page > 1 && config.contains("prev-page")) {
            inventory.setItem(config.getInt("prev-page.slot", 48), 
                new ItemBuilder(Material.matchMaterial(config.getString("prev-page.material", "ARROW")))
                .name(config.getString("prev-page.name", "<error>Previous Page")).build());
        }

        if (page < maxPage && config.contains("next-page")) {
            inventory.setItem(config.getInt("next-page.slot", 50), 
                new ItemBuilder(Material.matchMaterial(config.getString("next-page.material", "ARROW")))
                .name(config.getString("next-page.name", "<success>Next Page")).build());
        }

        if (config.contains("close-button")) {
            inventory.setItem(config.getInt("close-button.slot", 49), 
                new ItemBuilder(Material.matchMaterial(config.getString("close-button.material", "BARRIER")))
                .name(config.getString("close-button.name", "<error>Close")).build());
        }

        if (config.contains("reset-button")) {
            inventory.setItem(config.getInt("reset-button.slot", 45), 
                new ItemBuilder(Material.matchMaterial(config.getString("reset-button.material", "CAULDRON")))
                .name(config.getString("reset-button.name", "<error><bold>CLEAR TAG"))
                .lore(config.getStringList("reset-button.lore").toArray(new String[0])).build());
        }

        // Filter Toggle Button
        int toggleSlot = config.getInt("toggle-button.slot", 46);
        if (showAll) {
            inventory.setItem(toggleSlot, new ItemBuilder(Material.GRAY_DYE)
                    .name("<warning><bold>SHOW UNLOCKED TAGS")
                    .lore("<gray>Current: <white>Showing All", "<warning>Click to show only unlocked tags!").build());
        } else {
            inventory.setItem(toggleSlot, new ItemBuilder(Material.LIME_DYE)
                    .name("<success><bold>SHOW ALL TAGS")
                    .lore("<gray>Current: <white>Unlocked Only", "<warning>Click to show all tags!").build());
        }

        // Populate Items for this page
        int startIndex = (page - 1) * tagsPerPage;
        String equippedTagId = BharatCore.getInstance().getTagsManager().getEquipped(player.getUniqueId());

        for (int i = 0; i < tagsPerPage; i++) {
            int dataIndex = startIndex + i;
            if (dataIndex >= filteredTags.size()) break;

            String tagId = filteredTags.get(dataIndex);
            ConfigurationSection tagNode = tagsSection.getConfigurationSection(tagId);
            if (tagNode == null) continue;

            Material mat = Material.matchMaterial(tagNode.getString("display-material", "NAME_TAG"));
            String tagString = tagNode.getString("tag-string", "");
            
            boolean hasPerm = hasPermission(player, tagId, tagNode);
            boolean isEquipped = tagId.equals(equippedTagId);

            List<String> lore = new ArrayList<>();
            String displayName = tagNode.getString("name", tagId + " Tag");
            lore.add("<gray>Cosmetic: " + displayName);
            lore.add("<gray>Identifier: <white>" + tagId);
            lore.add("");
            lore.addAll(tagNode.getStringList("lore"));

            List<String> statusLines;
            if (isEquipped) {
                statusLines = config.getStringList("status-lores.equipped");
            } else if (hasPerm) {
                statusLines = config.getStringList("status-lores.unlocked");
            } else {
                statusLines = new ArrayList<>(config.getStringList("status-lores.locked"));
                if (tagNode.contains("price")) {
                    int price = tagNode.getInt("price");
                    for (int j = 0; j < statusLines.size(); j++) {
                        statusLines.set(j, statusLines.get(j).replace("{price}", String.valueOf(price)));
                    }
                }
            }
            
            lore.addAll(statusLines);

            ItemStack item = new ItemBuilder(mat != null ? mat : Material.NAME_TAG)
                .name(tagString)
                .lore(lore.toArray(new String[0]))
                .build();
            
            ItemMeta meta = item.getItemMeta();
            if (meta != null) {
                meta.getPersistentDataContainer().set(tagKey, PersistentDataType.STRING, tagId);
                item.setItemMeta(meta);
            }

            inventory.setItem(tagSlots.get(i), item);
        }

        player.openInventory(inventory);
    }

    @Override
    public void onClick(InventoryClickEvent event) {
        int slot = event.getSlot();

        if (slot == config.getInt("close-button.slot", 49)) {
            player.closeInventory();
            return;
        }

        if (slot == config.getInt("reset-button.slot", 45)) {
            BharatCore.getInstance().getTagsManager().unequip(player.getUniqueId());
            com.sryel.bharatcore.listeners.JoinLeaveListener.updateTabName(player);
            CC.send(player, "<error>You have unequipped your tag!");
            com.sryel.bharatcore.manager.SoundManager.play(player, "gui.close");
            com.sryel.bharatcore.utils.SchedulerUtil.runSync(this::open);
            return;
        }

        if (slot == config.getInt("toggle-button.slot", 46)) {
            com.sryel.bharatcore.utils.SchedulerUtil.runSync(() -> {
                new TagsMenu(player, 1, !showAll).open();
            });
            com.sryel.bharatcore.manager.SoundManager.play(player, "gui.click");
            return;
        }

        if (slot == config.getInt("prev-page.slot", 48)) {
            if (page > 1) {
                com.sryel.bharatcore.utils.SchedulerUtil.runSync(() -> {
                    new TagsMenu(player, page - 1, showAll).open();
                });
                com.sryel.bharatcore.manager.SoundManager.play(player, "gui.page-change");
            }
            return;
        }

        if (slot == config.getInt("next-page.slot", 50)) {
            ConfigurationSection tagsSection = config.getConfigurationSection("tags");
            List<String> rawTags = tagsSection != null ? new ArrayList<>(tagsSection.getKeys(false)) : new ArrayList<>();
            List<String> filteredTags = new ArrayList<>();

            for (String tagId : rawTags) {
                ConfigurationSection tagNode = tagsSection.getConfigurationSection(tagId);
                if (tagNode == null) continue;
                if (showAll || hasPermission(player, tagId, tagNode)) {
                    filteredTags.add(tagId);
                }
            }

            int tagsPerPage = config.getIntegerList("tag-slots").size();
            int maxPage = (int) Math.ceil((double) filteredTags.size() / tagsPerPage);

            if (page < maxPage) {
                com.sryel.bharatcore.utils.SchedulerUtil.runSync(() -> {
                    new TagsMenu(player, page + 1, showAll).open();
                });
                com.sryel.bharatcore.manager.SoundManager.play(player, "gui.page-change");
            }
            return;
        }

        ItemStack item = event.getCurrentItem();
        if (item == null || !item.hasItemMeta()) return;
        
        String tagId = item.getItemMeta().getPersistentDataContainer().get(tagKey, PersistentDataType.STRING);
        if (tagId == null) return;

        ConfigurationSection tagNode = config.getConfigurationSection("tags." + tagId);
        if (tagNode == null) return;

        if (hasPermission(player, tagId, tagNode)) {
            BharatCore.getInstance().getTagsManager().equip(player.getUniqueId(), tagId);
            com.sryel.bharatcore.listeners.JoinLeaveListener.updateTabName(player);
            CC.send(player, "<success>You have successfully equipped a new tag!");
            com.sryel.bharatcore.manager.SoundManager.play(player, "gui.success");
            com.sryel.bharatcore.utils.SchedulerUtil.runSync(this::open);
        } else {
            if (tagNode.contains("price") && BharatCore.getInstance().isModuleEnabled("coinshop")) {
                String permission = tagNode.getString("permission");
                if (permission == null || permission.isEmpty()) {
                    permission = "bharatcore.tag." + tagId;
                }
                int price = tagNode.getInt("price");
                String displayName = tagNode.getString("name", tagId + " Tag");
                Material mat = Material.matchMaterial(tagNode.getString("display-material", "NAME_TAG"));
                if (mat == null) mat = Material.NAME_TAG;
                
                com.sryel.bharatcore.coinshop.CoinShopItem shopItem = new com.sryel.bharatcore.coinshop.CoinShopItem(
                    tagId,
                    displayName,
                    mat.name(),
                    permission,
                    price,
                    new java.util.ArrayList<>(),
                    new java.util.ArrayList<>(),
                    null
                );
                
                player.closeInventory();
                BharatCore.getInstance().getCoinShopManager().purchase(player, shopItem, () -> {
                    com.sryel.bharatcore.utils.SchedulerUtil.runSync(this::open);
                });
            } else {
                CC.send(player, "<error>You do not have permission to equip this tag!");
                com.sryel.bharatcore.manager.SoundManager.play(player, "gui.denied");
            }
        }
    }

    private void openBedrockForm() {
        org.geysermc.cumulus.form.SimpleForm.Builder form = org.geysermc.cumulus.form.SimpleForm.builder()
            .title(CC.toBedrock("Tags Selector"));

        ConfigurationSection tagsSection = config.getConfigurationSection("tags");
        List<String> rawTags = tagsSection != null ? new ArrayList<>(tagsSection.getKeys(false)) : new ArrayList<>();
        List<String> filteredTags = new ArrayList<>();

        for (String tagId : rawTags) {
            ConfigurationSection internTag = tagsSection.getConfigurationSection(tagId);
            if (internTag == null) continue;
            if (showAll || hasPermission(player, tagId, internTag)) {
                filteredTags.add(tagId);
            }
        }

        form.content(CC.toBedrock("Equip or purchase chat tags." + (showAll ? "\nShowing all tags." : "\nShowing unlocked tags.")));
        
        List<Runnable> actions = new ArrayList<>();

        form.button(CC.toBedrock("<error>[x] Clear Tag"));
        actions.add(() -> {
            com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(player, () -> {
                BharatCore.getInstance().getTagsManager().unequip(player.getUniqueId());
                com.sryel.bharatcore.listeners.JoinLeaveListener.updateTabName(player);
                CC.send(player, "<error>You have unequipped your tag!");
                player.playSound(player.getLocation(), Sound.ENTITY_ENDERMAN_TELEPORT, 1f, 1f);
            });
        });

        form.button(CC.toBedrock(showAll ? "<success>Show Unlocked Only" : "<warning>Show All Tags"));
        actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(player, () -> new TagsMenu(player, 1, !showAll).open()));

        String equippedTagId = BharatCore.getInstance().getTagsManager().getEquipped(player.getUniqueId());

        for (String tagId : filteredTags) {
            ConfigurationSection tagNode = tagsSection.getConfigurationSection(tagId);
            boolean hasPerm = hasPermission(player, tagId, tagNode);
            boolean isEquipped = tagId.equals(equippedTagId);

            String displayName = CC.stripAll(tagNode.getString("name", tagId + " Tag"));
            
            if (isEquipped) {
                form.button(CC.toBedrock("<success>[E] " + displayName + "\n<neutral>Equipped"));
            } else if (hasPerm) {
                form.button(CC.toBedrock("<success>[✔] " + displayName + "\n<neutral>Unlocked"));
            } else {
                int price = tagNode.getInt("price", 0);
                form.button(CC.toBedrock(displayName + "\n<primary>Price: " + price + " Coins"));
            }

            actions.add(() -> {
                if (hasPerm) {
                    com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(player, () -> {
                        BharatCore.getInstance().getTagsManager().equip(player.getUniqueId(), tagId);
                        com.sryel.bharatcore.listeners.JoinLeaveListener.updateTabName(player);
                        CC.send(player, "<success>You have successfully equipped a new tag!");
                        player.playSound(player.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 1f, 2f);
                        new TagsMenu(player, 1, showAll).open();
                    });
                } else {
                    if (tagNode.contains("price") && BharatCore.getInstance().isModuleEnabled("coinshop")) {
                        String permission = tagNode.getString("permission");
                        if (permission == null || permission.isEmpty()) {
                            permission = "bharatcore.tag." + tagId;
                        }
                        int price = tagNode.getInt("price");
                        Material mat = Material.matchMaterial(tagNode.getString("display-material", "NAME_TAG"));
                        if (mat == null) mat = Material.NAME_TAG;
                        
                        com.sryel.bharatcore.coinshop.CoinShopItem shopItem = new com.sryel.bharatcore.coinshop.CoinShopItem(
                            tagId,
                            tagNode.getString("name", tagId + " Tag"),
                            mat.name(),
                            permission,
                            price,
                            new java.util.ArrayList<>(),
                            new java.util.ArrayList<>(),
                            null
                        );
                        
                        com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(player, () -> {
                            player.closeInventory();
                            BharatCore.getInstance().getCoinShopManager().purchase(player, shopItem, () -> {
                                com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(player, () -> new TagsMenu(player, 1, showAll).open());
                            });
                        });
                    } else {
                        com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(player, () -> {
                            CC.send(player, "<error>You do not have permission to equip this tag!");
                            player.playSound(player.getLocation(), Sound.ENTITY_VILLAGER_NO, 1f, 1f);
                        });
                    }
                }
            });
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
