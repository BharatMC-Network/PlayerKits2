package com.sryel.bharatcore.gui;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import com.sryel.bharatcore.utils.ItemBuilder;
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

public class ChatColorMenu implements BaseMenu {
    private final Player player;
    private final String type; // "colors" or "gradients"
    private final boolean showAll;
    private final Inventory inventory;
    private final NamespacedKey colorKey;

    public ChatColorMenu(Player player, String type) {
        this(player, type, !hasAnyUnlocks(player));
    }

    public ChatColorMenu(Player player, String type, boolean showAll) {
        this.player = player;
        this.type = type;
        this.showAll = showAll;
        this.colorKey = new NamespacedKey(BharatCore.getInstance(), "chat_color_id");
        
        YamlConfiguration cfg = BharatCore.getInstance().getConfigManager().chatColorMenuConfig;
        String titleKey = cfg.getString("title", "<dark_gray>ChatColor Selector");
        int size = cfg.getInt("size", 54);
        
        this.inventory = Bukkit.createInventory(this, size, CC.parseMixed(titleKey));
        populateItems();
    }

    @Override
    public Inventory getInventory() {
        return inventory;
    }

    private static boolean hasAnyUnlocks(Player player) {
        YamlConfiguration cfg = BharatCore.getInstance().getConfigManager().chatColorMenuConfig;
        
        ConfigurationSection solidSec = cfg.getConfigurationSection("solid-colors");
        if (solidSec != null) {
            for (String colorId : solidSec.getKeys(false)) {
                ConfigurationSection itemCfg = solidSec.getConfigurationSection(colorId);
                if (itemCfg != null && itemCfg.getInt("price", -1) == 0) return true;
                boolean unlocked = BharatCore.getInstance().getChatColorManager().hasUnlocked(player.getUniqueId(), colorId);
                boolean hasPerm = player.hasPermission("bharatcore.chatcolor.solid." + colorId);
                if (unlocked || hasPerm) return true;
            }
        }
        
        ConfigurationSection gradSec = cfg.getConfigurationSection("gradients");
        if (gradSec != null) {
            for (String colorId : gradSec.getKeys(false)) {
                ConfigurationSection itemCfg = gradSec.getConfigurationSection(colorId);
                if (itemCfg != null && itemCfg.getInt("price", -1) == 0) return true;
                boolean unlocked = BharatCore.getInstance().getChatColorManager().hasUnlocked(player.getUniqueId(), colorId);
                boolean hasPerm = player.hasPermission("bharatcore.chatcolor.gradient." + colorId);
                if (unlocked || hasPerm) return true;
            }
        }
        
        return false;
    }

    private void populateItems() {
        YamlConfiguration cfg = BharatCore.getInstance().getConfigManager().chatColorMenuConfig;

        // Load Fillers
        Material fMat = Material.matchMaterial(cfg.getString("filler.material", "BLACK_STAINED_GLASS_PANE"));
        ItemStack filler = new ItemBuilder(fMat != null ? fMat : Material.BLACK_STAINED_GLASS_PANE)
                .name(cfg.getString("filler.name", " ")).build();

        for (int s : cfg.getIntegerList("filler.slots")) {
            if (s >= 0 && s < inventory.getSize()) inventory.setItem(s, filler);
        }

        // Close Button
        inventory.setItem(cfg.getInt("close-button.slot", 31), 
            new ItemBuilder(Material.matchMaterial(cfg.getString("close-button.material", "BARRIER")))
            .name(cfg.getString("close-button.name", "<error><bold>CLOSE"))
            .lore(cfg.getStringList("close-button.lore").toArray(new String[0])).build());

        // Reset Button
        inventory.setItem(cfg.getInt("reset-button.slot", 30), 
            new ItemBuilder(Material.matchMaterial(cfg.getString("reset-button.material", "CAULDRON")))
            .name(cfg.getString("reset-button.name", "<error><bold>RESET COLOR"))
            .lore(cfg.getStringList("reset-button.lore").toArray(new String[0])).build());

        // Switch Button (Now visible in all modes)
        String switchPath = "switch-button";
        String switchName;
        String nextType;
        if (type.equals("all")) {
            switchName = "<warning><bold>VIEW SOLID COLORS";
            nextType = "colors";
        } else if (type.equals("colors")) {
            switchName = cfg.getString(switchPath + ".name_solid", "<gradient:#FFD700:#FFA500><bold>VIEW GRADIENTS");
            nextType = "gradients";
        } else {
            switchName = cfg.getString(switchPath + ".name_gradient", "<success><bold>VIEW ALL TYPES");
            nextType = "all";
        }
        
        inventory.setItem(cfg.getInt(switchPath + ".slot", 50), 
            new ItemBuilder(Material.matchMaterial(cfg.getString(switchPath + ".material", "PAINTING")))
            .name(switchName)
            .lore(cfg.getStringList(switchPath + ".lore").toArray(new String[0])).build());

        // Filter Toggle Button
        int toggleSlot = cfg.getInt("toggle-button.slot", 51);
        if (showAll) {
            inventory.setItem(toggleSlot, new ItemBuilder(Material.GRAY_DYE)
                    .name("<warning><bold>SHOW UNLOCKED ONLY")
                    .lore("<gray>Current: <white>Showing All " + (type.equals("colors") ? "Solid" : (type.equals("gradients") ? "Gradients" : "Types")), "<warning>Click to view all your unlocked colors!").build());
        } else {
            inventory.setItem(toggleSlot, new ItemBuilder(Material.LIME_DYE)
                    .name("<success><bold>SHOW ALL COLORS")
                    .lore("<gray>Current: <white>Unlocked " + (type.equals("colors") ? "Solid" : (type.equals("gradients") ? "Gradients" : "Types")), "<warning>Click to browse all locked & unlocked!").build());
        }

        String equippedColorId = BharatCore.getInstance().getChatColorManager().getEquipped(player.getUniqueId());

        if (!showAll || type.equals("all")) {
            // Unlocked mode OR All types mode: Show items combined sequentially in available slots
            List<Integer> availableSlots = new ArrayList<>();
            for (int i = 0; i < inventory.getSize(); i++) {
                if (!cfg.getIntegerList("filler.slots").contains(i) && 
                    i != cfg.getInt("close-button.slot", 31) && 
                    i != cfg.getInt("reset-button.slot", 30) && 
                    i != cfg.getInt("switch-button.slot", 50) && 
                    i != cfg.getInt("toggle-button.slot", 51)) {
                    availableSlots.add(i);
                }
            }

            int slotIndex = 0;
            for (String secName : new String[]{"solid-colors", "gradients"}) {
                if (type.equals("colors") && !secName.equals("solid-colors")) continue;
                if (type.equals("gradients") && !secName.equals("gradients")) continue;

                ConfigurationSection itemsSec = cfg.getConfigurationSection(secName);
                if (itemsSec == null) continue;
                String permPrefix = secName.equals("solid-colors") ? "solid." : "gradient.";

                for (String colorId : itemsSec.getKeys(false)) {
                    ConfigurationSection itemCfg = itemsSec.getConfigurationSection(colorId);
                    if (itemCfg == null) continue;

                    boolean unlocked = BharatCore.getInstance().getChatColorManager().hasUnlocked(player.getUniqueId(), colorId) || (itemCfg.getInt("price", -1) == 0);
                    boolean hasPerm = player.hasPermission("bharatcore.chatcolor." + permPrefix + colorId);
                    
                    if (!showAll && !unlocked && !hasPerm) continue;
                    if (slotIndex >= availableSlots.size()) break;

                    Material mat = Material.matchMaterial(itemCfg.getString("material", "NAME_TAG"));
                    List<String> lore = new ArrayList<>(itemCfg.getStringList("lore"));
                    
                    if (unlocked || hasPerm) {
                        lore.add("");
                        lore.add(" <dark_gray>- <gray>Status: <success>[UNLOCKED]");
                    } else {
                        List<String> statusLines = new ArrayList<>(cfg.getStringList("status-lores.locked"));
                        if (itemCfg.contains("price")) {
                            int price = itemCfg.getInt("price");
                            for (int j = 0; j < statusLines.size(); j++) {
                                statusLines.set(j, statusLines.get(j).replace("{price}", String.valueOf(price)));
                            }
                        }
                        lore.addAll(statusLines);
                    }
                    
                    if (colorId.equals(equippedColorId)) {
                        lore.add(" <dark_gray>- <gray>Equipped: <success>Yes");
                    }

                    ItemStack item = new ItemBuilder(mat != null ? mat : Material.NAME_TAG)
                            .name(itemCfg.getString("name", colorId))
                            .lore(lore.toArray(new String[0]))
                            .build();

                    ItemMeta meta = item.getItemMeta();
                    if (meta != null) {
                        meta.getPersistentDataContainer().set(colorKey, PersistentDataType.STRING, colorId);
                        item.setItemMeta(meta);
                    }

                    inventory.setItem(availableSlots.get(slotIndex++), item);
                }
            }
        } else {
            // Show All mode (specific type): Only show the specific type using configured slots
            String sectionName = type.equals("colors") ? "solid-colors" : "gradients";
            ConfigurationSection itemsSec = cfg.getConfigurationSection(sectionName);

            if (itemsSec != null) {
                for (String colorId : itemsSec.getKeys(false)) {
                    ConfigurationSection itemCfg = itemsSec.getConfigurationSection(colorId);
                    if (itemCfg == null) continue;

                    boolean unlocked = BharatCore.getInstance().getChatColorManager().hasUnlocked(player.getUniqueId(), colorId) || (itemCfg.getInt("price", -1) == 0);
                    boolean hasPerm = player.hasPermission("bharatcore.chatcolor." + (type.equals("colors") ? "solid." : "gradient.") + colorId);
                    
                    int slot = itemCfg.getInt("slot");
                    Material mat = Material.matchMaterial(itemCfg.getString("material", "NAME_TAG"));
                    
                    List<String> lore = new ArrayList<>(itemCfg.getStringList("lore"));
                    if (unlocked || hasPerm) {
                        lore.add("");
                        lore.add(" <dark_gray>- <gray>Status: <success>[UNLOCKED]");
                    } else {
                        List<String> statusLines = new ArrayList<>(cfg.getStringList("status-lores.locked"));
                        if (itemCfg.contains("price")) {
                            int price = itemCfg.getInt("price");
                            for (int j = 0; j < statusLines.size(); j++) {
                                statusLines.set(j, statusLines.get(j).replace("{price}", String.valueOf(price)));
                            }
                        }
                        lore.addAll(statusLines);
                    }
                    
                    if (colorId.equals(equippedColorId)) {
                        lore.add(" <dark_gray>- <gray>Equipped: <success>Yes");
                    }

                    ItemStack item = new ItemBuilder(mat != null ? mat : Material.NAME_TAG)
                            .name(itemCfg.getString("name", colorId))
                            .lore(lore.toArray(new String[0]))
                            .build();

                    ItemMeta meta = item.getItemMeta();
                    if (meta != null) {
                        meta.getPersistentDataContainer().set(colorKey, PersistentDataType.STRING, colorId);
                        item.setItemMeta(meta);
                    }

                    if (slot >= 0 && slot < inventory.getSize()) inventory.setItem(slot, item);
                }
            }
        }
    }

    @Override
    public void onClick(InventoryClickEvent event) {
        int slot = event.getSlot();
        YamlConfiguration cfg = BharatCore.getInstance().getConfigManager().chatColorMenuConfig;

        if (slot == cfg.getInt("close-button.slot", 31)) {
            player.closeInventory();
            return;
        }

        if (slot == cfg.getInt("reset-button.slot", 30)) {
            BharatCore.getInstance().getChatColorManager().unequip(player.getUniqueId());
            CC.send(player, "<success>Your chat color has been reset to default!");
            player.closeInventory();
            return;
        }

        if (slot == cfg.getInt("switch-button.slot", 50)) {
            String next;
            if (type.equals("all")) next = "colors";
            else if (type.equals("colors")) next = "gradients";
            else next = "all";
            com.sryel.bharatcore.utils.SchedulerUtil.runSync(() -> {
                new ChatColorMenu(player, next, showAll).open();
            });
            return;
        }

        if (slot == cfg.getInt("toggle-button.slot", 51)) {
            com.sryel.bharatcore.utils.SchedulerUtil.runSync(() -> {
                new ChatColorMenu(player, "all", !showAll).open();
            });
            return;
        }

        ItemStack item = event.getCurrentItem();
        if (item == null || !item.hasItemMeta()) return;

        String colorId = item.getItemMeta().getPersistentDataContainer().get(colorKey, PersistentDataType.STRING);
        if (colorId == null) return;

        ConfigurationSection colorNode = cfg.getConfigurationSection("solid-colors." + colorId);
        String realType = "colors";
        if (colorNode == null) {
            colorNode = cfg.getConfigurationSection("gradients." + colorId);
            realType = "gradients";
        }
        if (colorNode == null) return;

        boolean unlocked = BharatCore.getInstance().getChatColorManager().hasUnlocked(player.getUniqueId(), colorId);
        boolean hasPerm = player.hasPermission("bharatcore.chatcolor." + (realType.equals("colors") ? "solid." : "gradient.") + colorId);
        boolean isFree = colorNode.getInt("price", -1) == 0;

        if (!unlocked && !hasPerm && !isFree) {
            if (colorNode.contains("price") && BharatCore.getInstance().isModuleEnabled("coinshop")) {
                int price = colorNode.getInt("price");
                String displayName = colorNode.getString("name", colorId + " ChatColor");
                Material mat = Material.matchMaterial(colorNode.getString("material", "NAME_TAG"));
                if (mat == null) mat = Material.NAME_TAG;
                String permission = "bharatcore.chatcolor." + (realType.equals("colors") ? "solid." : "gradient.") + colorId;
                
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
                CC.send(player, "<error>You have not unlocked this chat color!");
            }
            return;
        }

        BharatCore.getInstance().getChatColorManager().equip(player.getUniqueId(), colorId);
        CC.send(player, "<success>Equipped Chat Color: " + colorId + "<success>!");
        player.closeInventory();
    }

    public void open() {
        if (com.sryel.bharatcore.utils.FloodgateUtil.isBedrockPlayer(player.getUniqueId())) {
            openBedrockForm();
            return;
        }
        player.openInventory(inventory);
    }

    private void openBedrockForm() {
        YamlConfiguration cfg = BharatCore.getInstance().getConfigManager().chatColorMenuConfig;
        org.geysermc.cumulus.form.SimpleForm.Builder form = org.geysermc.cumulus.form.SimpleForm.builder()
            .title("ChatColor Selector");

        String displayType = type.equals("colors") ? "Solid Colors" : (type.equals("gradients") ? "Gradients" : "All Types");
        form.content(CC.toBedrock("Equip or purchase chat colors.\nShowing: " + displayType + (showAll ? "\n(All colors)" : "\n(Unlocked only)")));
        
        List<Runnable> actions = new ArrayList<>();

        form.button(CC.toBedrock("<error>[x] Reset Color"));
        actions.add(() -> {
            com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(player, () -> {
                BharatCore.getInstance().getChatColorManager().unequip(player.getUniqueId());
                CC.send(player, "<success>Your chat color has been reset to default!");
            });
        });

        String next;
        if (type.equals("all")) next = "colors";
        else if (type.equals("colors")) next = "gradients";
        else next = "all";
        
        form.button(CC.toBedrock("<warning>Switch Type"));
        actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(player, () -> new ChatColorMenu(player, next, showAll).open()));

        form.button(CC.toBedrock(showAll ? "<success>Show Unlocked Only" : "<warning>Show All Colors"));
        actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(player, () -> new ChatColorMenu(player, "all", !showAll).open()));

        String equippedColorId = BharatCore.getInstance().getChatColorManager().getEquipped(player.getUniqueId());

        for (String secName : new String[]{"solid-colors", "gradients"}) {
            if (type.equals("colors") && !secName.equals("solid-colors")) continue;
            if (type.equals("gradients") && !secName.equals("gradients")) continue;

            ConfigurationSection itemsSec = cfg.getConfigurationSection(secName);
            if (itemsSec == null) continue;
            String permPrefix = secName.equals("solid-colors") ? "solid." : "gradient.";

            for (String colorId : itemsSec.getKeys(false)) {
                ConfigurationSection itemCfg = itemsSec.getConfigurationSection(colorId);
                if (itemCfg == null) continue;

                boolean unlocked = BharatCore.getInstance().getChatColorManager().hasUnlocked(player.getUniqueId(), colorId) || (itemCfg.getInt("price", -1) == 0);
                boolean hasPerm = player.hasPermission("bharatcore.chatcolor." + permPrefix + colorId);
                
                if (!showAll && !unlocked && !hasPerm) continue;

                String displayName = CC.stripAll(itemCfg.getString("name", colorId));
                
                if (colorId.equals(equippedColorId)) {
                    form.button(CC.toBedrock("<success>[E] " + displayName + "\n<neutral>Equipped"));
                } else if (unlocked || hasPerm) {
                    form.button(CC.toBedrock("<success>[✔] " + displayName + "\n<neutral>Unlocked"));
                } else {
                    int price = itemCfg.getInt("price", 0);
                    form.button(CC.toBedrock(displayName + "\n<primary>Price: " + price + " Coins"));
                }

                actions.add(() -> {
                    if (unlocked || hasPerm) {
                        com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(player, () -> {
                            BharatCore.getInstance().getChatColorManager().equip(player.getUniqueId(), colorId);
                            CC.send(player, "<success>Equipped Chat Color: " + colorId + "<success>!");
                        });
                    } else {
                        if (itemCfg.contains("price") && BharatCore.getInstance().isModuleEnabled("coinshop")) {
                            int price = itemCfg.getInt("price");
                            Material mat = Material.matchMaterial(itemCfg.getString("material", "NAME_TAG"));
                            if (mat == null) mat = Material.NAME_TAG;
                            String permission = "bharatcore.chatcolor." + permPrefix + colorId;
                            
                            com.sryel.bharatcore.coinshop.CoinShopItem shopItem = new com.sryel.bharatcore.coinshop.CoinShopItem(
                                colorId,
                                itemCfg.getString("name", colorId),
                                mat.name(),
                                permission,
                                price,
                                new java.util.ArrayList<>(),
                                new java.util.ArrayList<>(),
                                null
                            );
                            
                            com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(player, () -> {
                                BharatCore.getInstance().getCoinShopManager().purchase(player, shopItem, () -> {
                                    com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(player, () -> new ChatColorMenu(player, type, showAll).open());
                                });
                            });
                        } else {
                            com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(player, () -> {
                                CC.send(player, "<error>You have not unlocked this chat color!");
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
}
