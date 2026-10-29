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

public class NameColorMenu implements BaseMenu {
    private final Player player;
    private int page;
    private final boolean showAll;
    private final YamlConfiguration config;
    private Inventory inventory;
    private final NamespacedKey ncKey;

    public NameColorMenu(Player player, int page) {
        this(player, page, !hasAnyUnlocks(player));
    }

    public NameColorMenu(Player player, int page, boolean showAll) {
        this.player = player;
        this.page = page;
        this.showAll = showAll;
        this.config = BharatCore.getInstance().getConfigManager().nameColorMenuConfig;
        this.ncKey = new NamespacedKey(BharatCore.getInstance(), "nc_id");
    }

    private static boolean hasAnyUnlocks(Player player) {
        YamlConfiguration cfg = BharatCore.getInstance().getConfigManager().nameColorMenuConfig;
        ConfigurationSection section = cfg.getConfigurationSection("name-colors");
        if (section == null) return false;
        
        for (String colorId : section.getKeys(false)) {
            ConfigurationSection node = section.getConfigurationSection(colorId);
            if (node != null && node.getInt("price", -1) == 0) return true;
            if (player.hasPermission("bharatcore.namecolor." + colorId) || player.hasPermission("bharatcore.namecolor.*")) {
                return true;
            }
        }
        return false;
    }

    @Override
    public Inventory getInventory() {
        return inventory;
    }

    private boolean hasPermission(Player player, String colorId) {
        YamlConfiguration cfg = BharatCore.getInstance().getConfigManager().nameColorMenuConfig;
        ConfigurationSection node = cfg.getConfigurationSection("name-colors." + colorId);
        if (node != null && node.getInt("price", -1) == 0) return true;
        return player.hasPermission("bharatcore.namecolor." + colorId) || player.hasPermission("bharatcore.namecolor.*");
    }

    public void open() {
        if (com.sryel.bharatcore.utils.FloodgateUtil.isBedrockPlayer(player.getUniqueId())) {
            openBedrockForm();
            return;
        }

        ConfigurationSection colorsSection = config.getConfigurationSection("name-colors");
        List<String> rawColors = colorsSection != null ? new ArrayList<>(colorsSection.getKeys(false)) : new ArrayList<>();
        List<String> filteredColors = new ArrayList<>();

        for (String colorId : rawColors) {
            if (showAll || hasPermission(player, colorId)) {
                filteredColors.add(colorId);
            }
        }
        
        List<Integer> colorSlots = config.getIntegerList("color-slots");
        if (colorSlots.isEmpty()) colorSlots.add(10); 
        
        int perPage = colorSlots.size();
        int maxPage = (int) Math.ceil((double) filteredColors.size() / perPage);
        if (maxPage == 0) maxPage = 1;

        if (page < 1) page = 1;
        if (page > maxPage) page = maxPage;

        String titleRaw = config.getString("title", "<dark_gray>Name Color Selector");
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

        // Navigation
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
                .name(config.getString("reset-button.name", "<error><bold>CLEAR NAME COLOR"))
                .lore(config.getStringList("reset-button.lore").toArray(new String[0])).build());
        }

        // Filter Toggle Button
        int toggleSlot = config.getInt("toggle-button.slot", 46);
        if (showAll) {
            inventory.setItem(toggleSlot, new ItemBuilder(Material.GRAY_DYE)
                    .name("<warning><bold>SHOW UNLOCKED COLORS")
                    .lore("<gray>Current: <white>Showing All", "<warning>Click to show only unlocked colors!").build());
        } else {
            inventory.setItem(toggleSlot, new ItemBuilder(Material.LIME_DYE)
                    .name("<success><bold>SHOW ALL COLORS")
                    .lore("<gray>Current: <white>Unlocked Only", "<warning>Click to show all colors!").build());
        }

        // Populate
        int startIndex = (page - 1) * perPage;
        String equippedId = BharatCore.getInstance().getNameColorManager().getEquipped(player.getUniqueId());

        for (int i = 0; i < perPage; i++) {
            int dataIndex = startIndex + i;
            if (dataIndex >= filteredColors.size()) break;

            String colorId = filteredColors.get(dataIndex);
            ConfigurationSection colorNode = colorsSection.getConfigurationSection(colorId);
            if (colorNode == null) continue;

            Material mat = Material.matchMaterial(colorNode.getString("display-material", "NAME_TAG"));
            String tagString = colorNode.getString("tag-string", "");
            
            boolean hasPerm = hasPermission(player, colorId);
            boolean isEquipped = colorId.equals(equippedId);

            List<String> lore = new ArrayList<>(colorNode.getStringList("lore"));
            List<String> statusLines;
            if (isEquipped) {
                statusLines = config.getStringList("status-lores.equipped");
            } else if (hasPerm) {
                statusLines = config.getStringList("status-lores.unlocked");
            } else {
                statusLines = new ArrayList<>(config.getStringList("status-lores.locked"));
                if (colorNode.contains("price")) {
                    int price = colorNode.getInt("price");
                    for (int j = 0; j < statusLines.size(); j++) {
                        statusLines.set(j, statusLines.get(j).replace("{price}", String.valueOf(price)));
                    }
                }
            }
            
            lore.addAll(statusLines);

            ItemStack item = new ItemBuilder(mat != null ? mat : Material.NAME_TAG)
                .name(colorNode.getString("name", tagString + player.getName()))
                .lore(lore.toArray(new String[0]))
                .build();
            
            ItemMeta meta = item.getItemMeta();
            if (meta != null) {
                meta.getPersistentDataContainer().set(ncKey, PersistentDataType.STRING, colorId);
                item.setItemMeta(meta);
            }

            inventory.setItem(colorSlots.get(i), item);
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
            BharatCore.getInstance().getNameColorManager().unequip(player.getUniqueId());
            com.sryel.bharatcore.listeners.JoinLeaveListener.updateTabName(player);
            CC.send(player, "<error>You have unequipped your Name Color!");
            com.sryel.bharatcore.manager.SoundManager.play(player, "gui.close");
            com.sryel.bharatcore.utils.SchedulerUtil.runSync(this::open);
            return;
        }

        if (slot == config.getInt("toggle-button.slot", 46)) {
            com.sryel.bharatcore.utils.SchedulerUtil.runSync(() -> {
                new NameColorMenu(player, 1, !showAll).open();
            });
            com.sryel.bharatcore.manager.SoundManager.play(player, "gui.click");
            return;
        }

        if (slot == config.getInt("prev-page.slot", 48)) {
            if (page > 1) {
                com.sryel.bharatcore.utils.SchedulerUtil.runSync(() -> {
                    new NameColorMenu(player, page - 1, showAll).open();
                });
                com.sryel.bharatcore.manager.SoundManager.play(player, "gui.page-change");
            }
            return;
        }

        if (slot == config.getInt("next-page.slot", 50)) {
            ConfigurationSection colorSection = config.getConfigurationSection("name-colors");
            List<String> rawColors = colorSection != null ? new ArrayList<>(colorSection.getKeys(false)) : new ArrayList<>();
            List<String> filteredColors = new ArrayList<>();
            for (String colorId : rawColors) {
                if (showAll || hasPermission(player, colorId)) {
                    filteredColors.add(colorId);
                }
            }

            int perPage = config.getIntegerList("color-slots").size();
            int maxPage = (int) Math.ceil((double) filteredColors.size() / perPage);

            if (page < maxPage) {
                com.sryel.bharatcore.utils.SchedulerUtil.runSync(() -> {
                    new NameColorMenu(player, page + 1, showAll).open();
                });
                com.sryel.bharatcore.manager.SoundManager.play(player, "gui.page-change");
            }
            return;
        }

        ItemStack item = event.getCurrentItem();
        if (item == null || !item.hasItemMeta()) return;
        
        String colorId = item.getItemMeta().getPersistentDataContainer().get(ncKey, PersistentDataType.STRING);
        if (colorId == null) return;

        if (hasPermission(player, colorId)) {
            BharatCore.getInstance().getNameColorManager().equip(player.getUniqueId(), colorId);
            com.sryel.bharatcore.listeners.JoinLeaveListener.updateTabName(player);
            CC.send(player, "<success>You have successfully equipped a new name color!");
            com.sryel.bharatcore.manager.SoundManager.play(player, "gui.success");
            com.sryel.bharatcore.utils.SchedulerUtil.runSync(this::open);
        } else {
            ConfigurationSection colorsSection = config.getConfigurationSection("name-colors");
            ConfigurationSection colorNode = colorsSection != null ? colorsSection.getConfigurationSection(colorId) : null;
            if (colorNode != null && colorNode.contains("price") && BharatCore.getInstance().isModuleEnabled("coinshop")) {
                int price = colorNode.getInt("price");
                String displayName = colorNode.getString("name", colorId + " NameColor");
                Material mat = Material.matchMaterial(colorNode.getString("display-material", "NAME_TAG"));
                if (mat == null) mat = Material.NAME_TAG;
                String permission = "bharatcore.namecolor." + colorId;
                
                com.sryel.bharatcore.coinshop.CoinShopItem shopItem = new com.sryel.bharatcore.coinshop.CoinShopItem(
                    colorId,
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
                CC.send(player, "<error>You do not have permission to equip this name color!");
                com.sryel.bharatcore.manager.SoundManager.play(player, "gui.denied");
            }
        }
    }

    private void openBedrockForm() {
        org.geysermc.cumulus.form.SimpleForm.Builder form = org.geysermc.cumulus.form.SimpleForm.builder()
            .title("Name Color Selector");

        ConfigurationSection colorsSection = config.getConfigurationSection("name-colors");
        List<String> rawColors = colorsSection != null ? new ArrayList<>(colorsSection.getKeys(false)) : new ArrayList<>();
        List<String> filteredColors = new ArrayList<>();

        for (String colorId : rawColors) {
            if (showAll || hasPermission(player, colorId)) {
                filteredColors.add(colorId);
            }
        }

        form.content(CC.toBedrock("Equip or purchase name colors." + (showAll ? "\nShowing all colors." : "\nShowing unlocked colors.")));
        
        List<Runnable> actions = new ArrayList<>();

        form.button(CC.toBedrock("<error>[x] Clear Name Color"));
        actions.add(() -> {
            com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(player, () -> {
                BharatCore.getInstance().getNameColorManager().unequip(player.getUniqueId());
                com.sryel.bharatcore.listeners.JoinLeaveListener.updateTabName(player);
                CC.send(player, "<error>You have unequipped your Name Color!");
                player.playSound(player.getLocation(), Sound.ENTITY_ENDERMAN_TELEPORT, 1f, 1f);
            });
        });

        form.button(CC.toBedrock(showAll ? "<success>Show Unlocked Only" : "<warning>Show All Colors"));
        actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(player, () -> new NameColorMenu(player, 1, !showAll).open()));

        String equippedId = BharatCore.getInstance().getNameColorManager().getEquipped(player.getUniqueId());

        for (String colorId : filteredColors) {
            ConfigurationSection colorNode = colorsSection.getConfigurationSection(colorId);
            if (colorNode == null) continue;

            boolean hasPerm = hasPermission(player, colorId);
            boolean isEquipped = colorId.equals(equippedId);

            String tagString = colorNode.getString("tag-string", "");
            String displayName = CC.stripAll(colorNode.getString("name", tagString + player.getName()));
            
            if (isEquipped) {
                form.button(CC.toBedrock("<success>[E] " + displayName + "\n<neutral>Equipped"));
            } else if (hasPerm) {
                form.button(CC.toBedrock("<success>[✔] " + displayName + "\n<neutral>Unlocked"));
            } else {
                int price = colorNode.getInt("price", 0);
                form.button(CC.toBedrock(displayName + "\n<primary>Price: " + price + " Coins"));
            }

            actions.add(() -> {
                if (hasPerm) {
                    com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(player, () -> {
                        BharatCore.getInstance().getNameColorManager().equip(player.getUniqueId(), colorId);
                        com.sryel.bharatcore.listeners.JoinLeaveListener.updateTabName(player);
                        CC.send(player, "<success>You have successfully equipped a new name color!");
                        player.playSound(player.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 1f, 2f);
                        new NameColorMenu(player, 1, showAll).open();
                    });
                } else {
                    if (colorNode.contains("price") && BharatCore.getInstance().isModuleEnabled("coinshop")) {
                        int price = colorNode.getInt("price");
                        Material mat = Material.matchMaterial(colorNode.getString("display-material", "NAME_TAG"));
                        if (mat == null) mat = Material.NAME_TAG;
                        String permission = "bharatcore.namecolor." + colorId;
                        
                        com.sryel.bharatcore.coinshop.CoinShopItem shopItem = new com.sryel.bharatcore.coinshop.CoinShopItem(
                            colorId,
                            colorNode.getString("name", colorId + " NameColor"),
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
                                com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(player, () -> new NameColorMenu(player, 1, showAll).open());
                            });
                        });
                    } else {
                        com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(player, () -> {
                            CC.send(player, "<error>You do not have permission to equip this name color!");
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
