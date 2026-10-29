package com.sryel.bharatcore.gui;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import com.sryel.bharatcore.utils.ItemBuilder;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.Sound;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

public class GlowMenu implements BaseMenu {
    private final Player player;
    private final boolean showAll;
    private final Inventory inventory;
    private final YamlConfiguration config;
    private final NamespacedKey colorKey;

    public GlowMenu(Player player) {
        this(player, !hasAnyUnlocks(player));
    }

    public GlowMenu(Player player, boolean showAll) {
        this.player = player;
        this.showAll = showAll;
        this.config = BharatCore.getInstance().getConfigManager().glowMenuConfig;
        this.colorKey = new NamespacedKey(BharatCore.getInstance(), "glow_color");
        
        String title = config.getString("title", "<dark_gray>Glow Selector");
        int size = config.getInt("size", 36);
        this.inventory = Bukkit.createInventory(this, size, CC.parseMixed(title));
        
        setup();
    }

    private void setup() {
        // Filler
        Material fillerMat = Material.matchMaterial(config.getString("filler.material", "GRAY_STAINED_GLASS_PANE"));
        ItemStack filler = new ItemBuilder(fillerMat != null ? fillerMat : Material.GRAY_STAINED_GLASS_PANE)
                .name(config.getString("filler.name", " ")).build();
        
        for (int i = 0; i < inventory.getSize(); i++) inventory.setItem(i, filler);

        // Filter Toggle Button
        int toggleSlot = config.getInt("toggle-button.slot", 27);
        if (showAll) {
            inventory.setItem(toggleSlot, new ItemBuilder(Material.GRAY_DYE)
                    .name("<warning><bold>SHOW UNLOCKED ONLY")
                    .lore("<gray>Current: <white>Showing All", "<warning>Click to hide locked glows!").build());
        } else {
            inventory.setItem(toggleSlot, new ItemBuilder(Material.LIME_DYE)
                    .name("<success><bold>SHOW ALL GLOWS")
                    .lore("<gray>Current: <white>Unlocked Only", "<warning>Click to show all glows!").build());
        }

        // Colors
        ConfigurationSection colorsSection = config.getConfigurationSection("colors");
        if (colorsSection != null) {
            String currentActive = BharatCore.getInstance().getGlowManager().getGlowColor(player.getUniqueId());

            for (String colorId : colorsSection.getKeys(false)) {
                ConfigurationSection node = colorsSection.getConfigurationSection(colorId);
                if (node == null) continue;

                boolean hasPerm = player.hasPermission("bharatcore.glow.color." + colorId) || player.hasPermission("bharatcore.glow.color.*");
                if (node.getInt("price", -1) == 0) hasPerm = true;
                if (!showAll && !hasPerm) continue;

                int slot = node.getInt("slot", -1);
                if (slot < 0 || slot >= inventory.getSize()) continue;

                Material mat = Material.matchMaterial(node.getString("material", "WHITE_STAINED_GLASS"));
                String displayName = node.getString("display-name", colorId);
                
                boolean isCurrent = colorId.equalsIgnoreCase(currentActive);

                ItemBuilder builder = new ItemBuilder(mat != null ? mat : Material.WHITE_STAINED_GLASS)
                        .name(displayName);

                if (isCurrent) {
                    builder.lore(config.getString("status-lores.currently-selected", "<success>✔ Currently selected"));
                    builder.glow();
                } else if (hasPerm) {
                    builder.lore(config.getString("status-lores.click-to-select", "<gray>Left-Click to select this color!"));
                } else {
                    java.util.List<String> l = new java.util.ArrayList<>(config.getStringList("status-lores.locked"));
                    if (node.contains("price")) {
                        int price = node.getInt("price");
                        for (int j = 0; j < l.size(); j++) {
                            l.set(j, l.get(j).replace("{price}", String.valueOf(price)));
                        }
                    }
                    builder.lore(l);
                }

                ItemStack item = builder.build();
                ItemMeta meta = item.getItemMeta();
                if (meta != null) {
                    meta.getPersistentDataContainer().set(colorKey, PersistentDataType.STRING, colorId);
                    item.setItemMeta(meta);
                }

                inventory.setItem(slot, item);
            }
        }

        // Disable button
        if (config.contains("disable-button")) {
            int dlSlot = config.getInt("disable-button.slot", 31);
            if (dlSlot >= 0 && dlSlot < inventory.getSize()) {
                Material dlMat = Material.matchMaterial(config.getString("disable-button.material", "BARRIER"));
                inventory.setItem(dlSlot, new ItemBuilder(dlMat != null ? dlMat : Material.BARRIER)
                        .name(config.getString("disable-button.name", "<error><bold>DISABLE GLOW"))
                        .lore(config.getStringList("disable-button.lore").toArray(new String[0]))
                        .build());
            }
        }
    }

    public void open() {
        if (com.sryel.bharatcore.utils.FloodgateUtil.isBedrockPlayer(player.getUniqueId())) {
            openBedrockForm();
            return;
        }
        player.openInventory(inventory);
    }

    private void openBedrockForm() {
        org.geysermc.cumulus.form.SimpleForm.Builder form = org.geysermc.cumulus.form.SimpleForm.builder()
            .title(CC.toBedrock("Glow Selector"));

        form.content(CC.toBedrock("Equip or purchase player glow colors." + (showAll ? "\nShowing all glows." : "\nShowing unlocked glows.")));

        java.util.List<Runnable> actions = new java.util.ArrayList<>();

        form.button(CC.toBedrock("<error>[x] Disable Glow"));
        actions.add(() -> {
            com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(player, () -> {
                BharatCore.getInstance().getGlowManager().disableGlow(player);
                CC.send(player, "<dark_gray>» <gray>Your glow has been <error>disabled<gray>.");
                player.playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_BASS, 1f, 1f);
            });
        });

        form.button(CC.toBedrock(showAll ? "<success>Show Unlocked Only" : "<warning>Show All Glows"));
        actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(player, () -> new GlowMenu(player, !showAll).open()));

        ConfigurationSection colorsSection = config.getConfigurationSection("colors");
        if (colorsSection != null) {
            String currentActive = BharatCore.getInstance().getGlowManager().getGlowColor(player.getUniqueId());

            for (String colorId : colorsSection.getKeys(false)) {
                ConfigurationSection node = colorsSection.getConfigurationSection(colorId);
                if (node == null) continue;

                boolean hasPermTemp = player.hasPermission("bharatcore.glow.color." + colorId) || player.hasPermission("bharatcore.glow.color.*");
                if (node.getInt("price", -1) == 0) hasPermTemp = true;
                final boolean hasPerm = hasPermTemp;
                if (!showAll && !hasPerm) continue;

                String displayName = CC.stripAll(node.getString("display-name", colorId));
                boolean isCurrent = colorId.equalsIgnoreCase(currentActive);
                
                if (isCurrent) {
                    form.button(CC.toBedrock("<success>[E] " + displayName + "\n<neutral>Equipped"));
                } else if (hasPerm) {
                    form.button(CC.toBedrock("<success>[✔] " + displayName + "\n<neutral>Unlocked"));
                } else {
                    int price = node.getInt("price", 0);
                    form.button(CC.toBedrock(displayName + "\n<primary>Price: " + price + " Coins"));
                }

                actions.add(() -> {
                    if (hasPerm) {
                        com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(player, () -> {
                            BharatCore.getInstance().getGlowManager().enableGlow(player, colorId);
                            CC.send(player, "<dark_gray>» <gray>Glow color set to " + node.getString("display-name", colorId) + "<gray>.");
                            player.playSound(player.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1f, 1f);
                        });
                    } else {
                        if (node.contains("price") && BharatCore.getInstance().isModuleEnabled("coinshop")) {
                            int price = node.getInt("price");
                            Material mat = Material.matchMaterial(node.getString("material", "WHITE_STAINED_GLASS"));
                            if (mat == null) mat = Material.WHITE_STAINED_GLASS;
                            String permission = "bharatcore.glow.color." + colorId;
                            
                            com.sryel.bharatcore.coinshop.CoinShopItem shopItem = new com.sryel.bharatcore.coinshop.CoinShopItem(
                                colorId,
                                node.getString("display-name", colorId + " Glow"),
                                mat.name(),
                                permission,
                                price,
                                new java.util.ArrayList<>(),
                                new java.util.ArrayList<>(),
                                null
                            );
                            
                            com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(player, () -> {
                                BharatCore.getInstance().getCoinShopManager().purchase(player, shopItem, () -> {
                                    com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(player, () -> new GlowMenu(player, showAll).open());
                                });
                            });
                        } else {
                            com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(player, () -> {
                                CC.send(player, "<error>You don't have permission for this color!");
                                player.playSound(player.getLocation(), Sound.ENTITY_VILLAGER_NO, 1f, 1f);
                            });
                        }
                    }
                });
            }
        }

        form.validResultHandler((f, response) -> {
            int index = response.clickedButtonId();
            if (index >= 0 && index < actions.size()) {
                actions.get(index).run();
            }
        });

        com.sryel.bharatcore.utils.FloodgateUtil.sendForm(player, form.build());
    }

    @Override
    public Inventory getInventory() {
        return inventory;
    }

    private static boolean hasAnyUnlocks(Player player) {
        YamlConfiguration cfg = BharatCore.getInstance().getConfigManager().glowMenuConfig;
        ConfigurationSection section = cfg.getConfigurationSection("colors");
        if (section == null) return false;
        
        for (String colorId : section.getKeys(false)) {
            ConfigurationSection node = section.getConfigurationSection(colorId);
            if (node != null && node.getInt("price", -1) == 0) return true;
            if (player.hasPermission("bharatcore.glow.color." + colorId) || player.hasPermission("bharatcore.glow.color.*")) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void onClick(InventoryClickEvent event) {
        int slot = event.getSlot();

        if (slot == config.getInt("toggle-button.slot", 27)) {
            com.sryel.bharatcore.utils.SchedulerUtil.runSync(() -> {
                new GlowMenu(player, !showAll).open();
            });
            player.playSound(player.getLocation(), Sound.UI_BUTTON_CLICK, 1f, 1f);
            return;
        }

        if (slot == config.getInt("disable-button.slot", 31)) {
            BharatCore.getInstance().getGlowManager().disableGlow(player);
            player.closeInventory();
            CC.send(player, "<dark_gray>» <gray>Your glow has been <error>disabled<gray>.");
            player.playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_BASS, 1f, 1f);
            return;
        }

        ItemStack item = event.getCurrentItem();
        if (item == null || !item.hasItemMeta()) return;

        String color = item.getItemMeta().getPersistentDataContainer().get(colorKey, PersistentDataType.STRING);
        if (color == null) return;

        ConfigurationSection colorNode = config.getConfigurationSection("colors." + color);
        boolean isFree = colorNode != null && colorNode.getInt("price", -1) == 0;

        if (!player.hasPermission("bharatcore.glow.color." + color) && !player.hasPermission("bharatcore.glow.color.*") && !isFree) {
            if (colorNode != null && colorNode.contains("price") && BharatCore.getInstance().isModuleEnabled("coinshop")) {
                int price = colorNode.getInt("price");
                String displayName = colorNode.getString("display-name", color + " Glow");
                Material mat = Material.matchMaterial(colorNode.getString("material", "WHITE_STAINED_GLASS"));
                if (mat == null) mat = Material.WHITE_STAINED_GLASS;
                String permission = "bharatcore.glow.color." + color;
                
                com.sryel.bharatcore.coinshop.CoinShopItem shopItem = new com.sryel.bharatcore.coinshop.CoinShopItem(
                    color,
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
                CC.send(player, "<error>You don't have permission for this color!");
                player.playSound(player.getLocation(), Sound.ENTITY_VILLAGER_NO, 1f, 1f);
            }
            return;
        }

        BharatCore.getInstance().getGlowManager().enableGlow(player, color);
        player.closeInventory();
        
        ConfigurationSection colorsSection = config.getConfigurationSection("colors." + color);
        String name = colorsSection != null ? colorsSection.getString("display-name", color) : color;
        
        CC.send(player, "<dark_gray>» <gray>Glow color set to " + name + "<gray>.");
        player.playSound(player.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1f, 1f);
    }
}
