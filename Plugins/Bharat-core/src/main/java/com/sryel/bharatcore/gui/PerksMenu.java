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

public class PerksMenu implements BaseMenu {
    private final Player player;
    private int page;
    private final boolean showAll;
    private final YamlConfiguration config;
    private Inventory inventory;
    private final NamespacedKey perkKey;

    public PerksMenu(Player player, int page) {
        this(player, page, !hasAnyUnlocks(player));
    }

    public PerksMenu(Player player, int page, boolean showAll) {
        this.player = player;
        this.page = page;
        this.showAll = showAll;
        this.config = BharatCore.getInstance().getConfigManager().perksMenuConfig;
        this.perkKey = new NamespacedKey(BharatCore.getInstance(), "perk_id");
    }

    private static boolean hasAnyUnlocks(Player player) {
        YamlConfiguration cfg = BharatCore.getInstance().getConfigManager().perksMenuConfig;
        ConfigurationSection section = cfg.getConfigurationSection("perks");
        if (section == null) return false;
        
        for (String perkId : section.getKeys(false)) {
            ConfigurationSection node = section.getConfigurationSection(perkId);
            if (node == null) continue;
            
            if (node.getInt("price", -1) == 0) return true;

            String customPerm = node.getString("permission");
            if ((customPerm != null && !customPerm.isEmpty() && player.hasPermission(customPerm)) 
                    || player.hasPermission("bharatcore.perks." + perkId) 
                    || player.hasPermission("bharatcore.perks.*")) {
                return true;
            }
        }
        return false;
    }

    @Override
    public Inventory getInventory() {
        return inventory;
    }

    private boolean hasPermission(Player player, String perkId, ConfigurationSection perkNode) {
        if (perkNode != null && perkNode.getInt("price", -1) == 0) return true;
        String customPerm = perkNode.getString("permission");
        return (customPerm != null && !customPerm.isEmpty() && player.hasPermission(customPerm)) 
                || player.hasPermission("bharatcore.perks." + perkId) 
                || player.hasPermission("bharatcore.perks.*");
    }

    public void open() {
        if (com.sryel.bharatcore.utils.FloodgateUtil.isBedrockPlayer(player.getUniqueId())) {
            openBedrockForm();
            return;
        }

        ConfigurationSection perksSection = config.getConfigurationSection("perks");
        List<String> rawPerks = perksSection != null ? new ArrayList<>(perksSection.getKeys(false)) : new ArrayList<>();
        List<String> filteredPerks = new ArrayList<>();

        for (String perkId : rawPerks) {
            ConfigurationSection perkNode = perksSection.getConfigurationSection(perkId);
            if (perkNode == null) continue;
            if (showAll || hasPermission(player, perkId, perkNode)) {
                filteredPerks.add(perkId);
            }
        }
        
        List<Integer> perkSlots = config.getIntegerList("perk-slots");
        if (perkSlots.isEmpty()) perkSlots.add(10);
        
        int perksPerPage = perkSlots.size();
        int maxPage = (int) Math.ceil((double) filteredPerks.size() / perksPerPage);
        if (maxPage == 0) maxPage = 1;

        if (page < 1) page = 1;
        if (page > maxPage) page = maxPage;

        String titleRaw = config.getString("title", "<dark_gray>Perks Selector");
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

        // Filter Toggle Button
        int toggleSlot = config.getInt("toggle-button.slot", 46);
        if (showAll) {
            inventory.setItem(toggleSlot, new ItemBuilder(Material.GRAY_DYE)
                    .name("<warning><bold>SHOW UNLOCKED PERKS")
                    .lore("<gray>Current: <white>Showing All", "<warning>Click to show only unlocked perks!").build());
        } else {
            inventory.setItem(toggleSlot, new ItemBuilder(Material.LIME_DYE)
                    .name("<success><bold>SHOW ALL PERKS")
                    .lore("<gray>Current: <white>Unlocked Only", "<warning>Click to show all perks!").build());
        }

        // Populate Items for this page
        int startIndex = (page - 1) * perksPerPage;

        for (int i = 0; i < perksPerPage; i++) {
            int dataIndex = startIndex + i;
            if (dataIndex >= filteredPerks.size()) break;

            String perkId = filteredPerks.get(dataIndex);
            ConfigurationSection perkNode = perksSection.getConfigurationSection(perkId);
            if (perkNode == null) continue;

            Material mat = Material.matchMaterial(perkNode.getString("material", "CHEST"));
            boolean hasPerm = hasPermission(player, perkId, perkNode);

            List<String> lore = new ArrayList<>();
            String displayName = perkNode.getString("name", perkId + " Perk");
            lore.add("<gray>Category: <white>Perk");
            lore.add("<gray>Identifier: <white>" + perkId);
            lore.add("");
            lore.addAll(perkNode.getStringList("lore"));

            List<String> statusLines = new ArrayList<>();
            if (hasPerm) {
                for (String line : config.getStringList("status-lores.unlocked")) {
                    statusLines.add(line);
                }
            } else {
                int price = perkNode.getInt("price", 0);
                for (String line : config.getStringList("status-lores.locked")) {
                    statusLines.add(line.replace("{price}", String.valueOf(price)));
                }
            }
            
            lore.addAll(statusLines);

            ItemStack item = new ItemBuilder(mat != null ? mat : Material.CHEST)
                .name(displayName)
                .lore(lore.toArray(new String[0]))
                .build();
            
            ItemMeta meta = item.getItemMeta();
            if (meta != null) {
                meta.getPersistentDataContainer().set(perkKey, PersistentDataType.STRING, perkId);
                item.setItemMeta(meta);
            }

            inventory.setItem(perkSlots.get(i), item);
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

        if (slot == config.getInt("toggle-button.slot", 46)) {
            com.sryel.bharatcore.utils.SchedulerUtil.runSync(() -> {
                new PerksMenu(player, 1, !showAll).open();
            });
            player.playSound(player.getLocation(), Sound.UI_BUTTON_CLICK, 1f, 1f);
            return;
        }

        if (slot == config.getInt("prev-page.slot", 48)) {
            if (page > 1) {
                com.sryel.bharatcore.utils.SchedulerUtil.runSync(() -> {
                    new PerksMenu(player, page - 1, showAll).open();
                });
                player.playSound(player.getLocation(), Sound.UI_BUTTON_CLICK, 1f, 1f);
            }
            return;
        }

        if (slot == config.getInt("next-page.slot", 50)) {
            ConfigurationSection perksSection = config.getConfigurationSection("perks");
            List<String> rawPerks = perksSection != null ? new ArrayList<>(perksSection.getKeys(false)) : new ArrayList<>();
            List<String> filteredPerks = new ArrayList<>();

            for (String perkId : rawPerks) {
                ConfigurationSection perkNode = perksSection.getConfigurationSection(perkId);
                if (perkNode == null) continue;
                if (showAll || hasPermission(player, perkId, perkNode)) {
                    filteredPerks.add(perkId);
                }
            }

            int perksPerPage = config.getIntegerList("perk-slots").size();
            int maxPage = (int) Math.ceil((double) filteredPerks.size() / perksPerPage);

            if (page < maxPage) {
                com.sryel.bharatcore.utils.SchedulerUtil.runSync(() -> {
                    new PerksMenu(player, page + 1, showAll).open();
                });
                player.playSound(player.getLocation(), Sound.UI_BUTTON_CLICK, 1f, 1f);
            }
            return;
        }

        ItemStack item = event.getCurrentItem();
        if (item == null || !item.hasItemMeta()) return;
        
        String perkId = item.getItemMeta().getPersistentDataContainer().get(perkKey, PersistentDataType.STRING);
        if (perkId == null) return;

        ConfigurationSection perkNode = config.getConfigurationSection("perks." + perkId);
        if (perkNode == null) return;

        if (hasPermission(player, perkId, perkNode)) {
            // Player already owns it! Execute the click commands to run/toggle the perk
            List<String> clickCommands = perkNode.getStringList("click-commands");
            if (!clickCommands.isEmpty()) {
                player.closeInventory();
                BharatCore.getInstance().getCoinShopManager().executeCommands(player, clickCommands);
            } else {
                CC.send(player, "<success>You have already unlocked the " + perkNode.getString("name", perkId) + " perk!");
                player.playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_PLING, 1f, 1f);
            }
        } else {
            // Purchase flow
            if (perkNode.contains("price") && BharatCore.getInstance().isModuleEnabled("coinshop")) {
                String permission = perkNode.getString("permission");
                if (permission == null || permission.isEmpty()) {
                    permission = "bharatcore.perks." + perkId;
                }
                int price = perkNode.getInt("price");
                String displayName = perkNode.getString("name", perkId + " Perk");
                Material mat = Material.matchMaterial(perkNode.getString("material", "CHEST"));
                if (mat == null) mat = Material.CHEST;
                
                List<String> commands = perkNode.getStringList("commands");
                
                com.sryel.bharatcore.coinshop.CoinShopItem shopItem = new com.sryel.bharatcore.coinshop.CoinShopItem(
                    perkId,
                    displayName,
                    mat.name(),
                    permission,
                    price,
                    new java.util.ArrayList<>(),
                    commands,
                    null
                );
                
                player.closeInventory();
                BharatCore.getInstance().getCoinShopManager().purchase(player, shopItem, () -> {
                    com.sryel.bharatcore.utils.SchedulerUtil.runSync(this::open);
                });
            } else {
                CC.send(player, "<error>You do not have permission to use this perk!");
                player.playSound(player.getLocation(), Sound.ENTITY_VILLAGER_NO, 1f, 1f);
            }
        }
    }

    private void openBedrockForm() {
        org.geysermc.cumulus.form.SimpleForm.Builder form = org.geysermc.cumulus.form.SimpleForm.builder()
            .title("Perks Selector");

        ConfigurationSection perksSection = config.getConfigurationSection("perks");
        List<String> rawPerks = perksSection != null ? new ArrayList<>(perksSection.getKeys(false)) : new ArrayList<>();
        List<String> filteredPerks = new ArrayList<>();

        for (String perkId : rawPerks) {
            ConfigurationSection perkNode = perksSection.getConfigurationSection(perkId);
            if (perkNode == null) continue;
            if (showAll || hasPermission(player, perkId, perkNode)) {
                filteredPerks.add(perkId);
            }
        }

        form.content(CC.toBedrock("Equip or purchase player perks." + (showAll ? "\nShowing all perks." : "\nShowing unlocked perks.")));

        java.util.List<Runnable> actions = new java.util.ArrayList<>();

        form.button(CC.toBedrock(showAll ? "<success>Show Unlocked Only" : "<warning>Show All Perks"));
        actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(player, () -> new PerksMenu(player, 1, !showAll).open()));

        for (String perkId : filteredPerks) {
            ConfigurationSection perkNode = perksSection.getConfigurationSection(perkId);
            if (perkNode == null) continue;

            boolean hasPerm = hasPermission(player, perkId, perkNode);
            String displayName = CC.stripAll(perkNode.getString("name", perkId + " Perk"));

            if (hasPerm) {
                form.button(CC.toBedrock("<success>[✔] " + displayName + "\n<neutral>Unlocked"));
            } else {
                int price = perkNode.getInt("price", 0);
                form.button(CC.toBedrock(displayName + "\n<primary>Price: " + price + " Coins"));
            }

            actions.add(() -> {
                if (hasPerm) {
                    List<String> clickCommands = perkNode.getStringList("click-commands");
                    com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(player, () -> {
                        if (!clickCommands.isEmpty()) {
                            BharatCore.getInstance().getCoinShopManager().executeCommands(player, clickCommands);
                        } else {
                            CC.send(player, "<success>You have already unlocked the " + perkNode.getString("name", perkId) + " perk!");
                            player.playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_PLING, 1f, 1f);
                        }
                    });
                } else {
                    if (perkNode.contains("price") && BharatCore.getInstance().isModuleEnabled("coinshop")) {
                        String permission = perkNode.getString("permission");
                        if (permission == null || permission.isEmpty()) {
                            permission = "bharatcore.perks." + perkId;
                        }
                        int price = perkNode.getInt("price");
                        Material mat = Material.matchMaterial(perkNode.getString("material", "CHEST"));
                        if (mat == null) mat = Material.CHEST;
                        
                        List<String> commands = perkNode.getStringList("commands");
                        
                        com.sryel.bharatcore.coinshop.CoinShopItem shopItem = new com.sryel.bharatcore.coinshop.CoinShopItem(
                            perkId,
                            perkNode.getString("name", perkId + " Perk"),
                            mat.name(),
                            permission,
                            price,
                            new java.util.ArrayList<>(),
                            commands,
                            null
                        );
                        
                        com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(player, () -> {
                            BharatCore.getInstance().getCoinShopManager().purchase(player, shopItem, () -> {
                                com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(player, () -> new PerksMenu(player, 1, showAll).open());
                            });
                        });
                    } else {
                        com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(player, () -> {
                            CC.send(player, "<error>You do not have permission to use this perk!");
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
