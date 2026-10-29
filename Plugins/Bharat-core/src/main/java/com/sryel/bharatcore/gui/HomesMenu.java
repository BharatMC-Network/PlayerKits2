package com.sryel.bharatcore.gui;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.manager.HomesManager;
import com.sryel.bharatcore.utils.CC;
import com.sryel.bharatcore.utils.ItemBuilder;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.NamespacedKey;

import java.util.*;

public class HomesMenu implements BaseMenu {
    private final Inventory inventory;
    private final Player viewer; private final Player target;
    private final int page;
    private final List<HomeSlot> allSlots;
    private final NamespacedKey homeKey;

    private static class HomeSlot {
        String name;
        boolean isSet;
        Location loc;
        boolean isLocked;
        
        HomeSlot(String name, boolean isSet, Location loc, boolean isLocked) {
            this.name = name;
            this.isSet = isSet;
            this.loc = loc;
            this.isLocked = isLocked;
        }
    }

    public HomesMenu(Player viewer, Player target, int page) {
        this.viewer = viewer; this.target = target;
        this.page = page;
        this.allSlots = new ArrayList<>();
        this.homeKey = new NamespacedKey(BharatCore.getInstance(), "home_name");
        
        HomesManager manager = BharatCore.getInstance().getHomesManager();
        Map<String, Location> currentHomes = manager.getHomes(target.getUniqueId());
        int maxHomes = manager.getMaxHomes(target);

        // 1. Add set homes (Sorted)
        List<String> sortedNames = new ArrayList<>(currentHomes.keySet());
        Collections.sort(sortedNames);
        for (String name : sortedNames) {
            allSlots.add(new HomeSlot(name, true, currentHomes.get(name), false));
        }

        // 2. Add empty slots up to limit (Capped for GUI stability)
        int emptyNeeded = Math.max(0, maxHomes - currentHomes.size());
        for (int i = 0; i < emptyNeeded; i++) {
            allSlots.add(new HomeSlot("None", false, null, false));
        }

        // 3. Add locked slots up to max absolute limit (100)
        int lockedNeeded = Math.max(0, 100 - allSlots.size());
        for (int i = 0; i < lockedNeeded; i++) {
            allSlots.add(new HomeSlot("Locked", false, null, true));
        }

        this.inventory = Bukkit.createInventory(this, 54, CC.parseMixed("<dark_gray>HOMES - PAGE " + page));
        populate();
    }

    private void populate() {
        inventory.clear();
        
        // Filler (Background) for navigation row
        ItemStack filler = new ItemBuilder(Material.GRAY_STAINED_GLASS_PANE).name(" ").build();
        for (int i = 45; i < 54; i++) inventory.setItem(i, filler);

        // Define valid home slots (Exact 45 slots for full grid)
        int[] slots = new int[45];
        for (int i = 0; i < 45; i++) {
            slots[i] = i;
        }

        // Navigation Row (Row 6)
        HomesManager manager = BharatCore.getInstance().getHomesManager();
        int current = manager.getHomes(target.getUniqueId()).size();
        int max = manager.getMaxHomes(target);

        // --- SPAWN BUTTON (Slot 45) ---
        inventory.setItem(45, new ItemBuilder(Material.BEACON)
            .name("<#FBFF00><bold>SPAWN")
            .lore(
                "<gray>Teleport to the server spawn.",
                "",
                "<#FBFF00>Click to teleport!"
            ).build());

        inventory.setItem(53, new ItemBuilder(Material.BOOK)
            .name("<#00FBFF><bold>HOME STATISTICS")
            .lore(
                "<gray>Total Set: <white>" + current + " / " + max,
                "<gray>Available: <white>" + (max - current),
                "",
                "<gray>Rank: <white>" + (viewer.hasPermission("group.mvp") ? "<#FBFF00>MVP" : "<gray>Member"),
                "",
                "<#FBFF00>Click to view shop!"
            ).build());

        inventory.setItem(49, new ItemBuilder(Material.BARRIER).name("<#FF4B4B><bold>CLOSE MENU").build());
        
        if (page > 1) {
            inventory.setItem(48, new ItemBuilder(Material.ARROW).name("<#F6D01B>Previous Page").build());
        }
        
        int itemsPerPage = slots.length;
        int maxPages = (int) Math.ceil((double) allSlots.size() / itemsPerPage);
        if (page < maxPages) {
            inventory.setItem(50, new ItemBuilder(Material.ARROW).name("<#F6D01B>Next Page").build());
        }

        // Display homes
        int start = (page - 1) * itemsPerPage;
        for (int i = 0; i < itemsPerPage; i++) {
            int slotIdx = start + i;
            if (slotIdx >= allSlots.size()) break;

            HomeSlot slot = allSlots.get(slotIdx);
            ItemStack item;

            if (slot.isLocked) {
                item = new ItemBuilder(Material.GRAY_BED)
                    .name("<#FF4B4B>Locked Slot")
                    .lore(
                        "<gray>You have reached your home limit.",
                        "",
                        "<#FF4B4B>Upgrade your rank to unlock!"
                    ).build();
            } else if (slot.isSet) {
                item = new ItemBuilder(Material.RED_BED)
                    .name("<#FF4B4B><bold>" + slot.name.toUpperCase())
                    .lore(
                        "<gray>World: <white>" + slot.loc.getWorld().getName(),
                        "<gray>Coords: <white>" + slot.loc.getBlockX() + ", " + slot.loc.getBlockY() + ", " + slot.loc.getBlockZ(),
                        "",
                        "<#7AFB00>Left-Click to Teleport",
                        "<#FF4B4B>Right-Click to Delete",
                        "<gray>---------------------------"
                    ).build();
                
                ItemMeta meta = item.getItemMeta();
                meta.getPersistentDataContainer().set(homeKey, PersistentDataType.STRING, slot.name);
                item.setItemMeta(meta);
            } else {
                item = new ItemBuilder(Material.LIGHT_GRAY_BED)
                    .name("<#666666>Empty Home Slot")
                    .lore(
                        "<gray>No home set here.",
                        "",
                        "<#00FBFF>Left-Click to set home!",
                        "<gray>Right-Click to delete slot."
                    ).build();
            }
            inventory.setItem(slots[i], item);
        }
    }

    @Override
    public Inventory getInventory() { return inventory; }

    @Override
    public void onClick(InventoryClickEvent event) {
        event.setCancelled(true);
        int slot = event.getSlot();
        
        if (slot == 49) {
            viewer.closeInventory();
            return;
        }

        if (slot == 45) {
            viewer.closeInventory();
            viewer.performCommand("spawn");
            return;
        }

        if (slot == 48 && page > 1) {
            new HomesMenu(viewer, target, page - 1).open();
            viewer.playSound(viewer.getLocation(), Sound.UI_BUTTON_CLICK, 1f, 1f);
            return;
        }

        if (slot == 50) {
            HomesManager manager = BharatCore.getInstance().getHomesManager();
            int maxPages = (int) Math.ceil((double) allSlots.size() / 45.0);
            if (page < maxPages) {
                new HomesMenu(viewer, target, page + 1).open();
                viewer.playSound(viewer.getLocation(), Sound.UI_BUTTON_CLICK, 1f, 1f);
            }
            return;
        }

        ItemStack clicked = event.getCurrentItem();
        if (clicked == null || clicked.getType() == Material.AIR || clicked.getType() == Material.GRAY_STAINED_GLASS_PANE) return;

        // --- Handle Set Homes ---
        if (clicked.getType() == Material.RED_BED) {
            ItemMeta meta = clicked.getItemMeta();
            String name = meta.getPersistentDataContainer().get(homeKey, PersistentDataType.STRING);
            if (name == null) return;

            if (event.isRightClick()) {
                viewer.closeInventory();
                
                String confirmTitle = "DELETE HOME: " + name;
                String confirmText = "Are you sure you want to delete this home?";
                com.sryel.bharatcore.utils.DialogManager.showConfirmationDialog(viewer, confirmTitle, confirmText, () -> {
                    BharatCore.getInstance().getHomesManager().deleteHome(target.getUniqueId(), name);
                    CC.send(viewer, "<#FF4B4B>✔ Home '<white>" + name + "<#FF4B4B>' deleted successfully.");
                    viewer.playSound(viewer.getLocation(), Sound.ENTITY_ITEM_BREAK, 1f, 1f);
                    com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> {
                        viewer.openInventory(new HomesMenu(viewer, target, page).getInventory());
                    });
                }, () -> {
                    com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> {
                        viewer.openInventory(new HomesMenu(viewer, target, page).getInventory());
                    });
                });
                return;
            }

            Location loc = BharatCore.getInstance().getHomesManager().getHome(target.getUniqueId(), name);
            if (loc != null) {
                viewer.closeInventory();
                BharatCore.getInstance().getHomesManager().teleportWithDelay(viewer, loc);
            }
            return;
        }

        // --- Handle Locked Slots ---
        if (clicked.getType() == Material.GRAY_BED) {
            CC.send(viewer, "<error>You need to upgrade your rank to unlock this home slot!");
            viewer.playSound(viewer.getLocation(), org.bukkit.Sound.ENTITY_VILLAGER_NO, 1f, 1f);
        }

        // --- Handle Empty Slots ---
        if (clicked.getType() == Material.LIGHT_GRAY_BED) {
            if (event.isLeftClick()) {
                HomesManager manager = BharatCore.getInstance().getHomesManager();
                int nextNum = manager.getHomes(target.getUniqueId()).size() + 1;
                String defaultName = "home" + nextNum;
                
                viewer.closeInventory();
                
                com.sryel.bharatcore.utils.DialogManager.showTextInput(viewer, "Set Home", "Enter home name:", defaultName, (input) -> {
                    viewer.performCommand("sethome " + input);
                    viewer.playSound(viewer.getLocation(), org.bukkit.Sound.ENTITY_PLAYER_LEVELUP, 1f, 1.2f);
                }, () -> {
                    com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> {
                        viewer.openInventory(new HomesMenu(viewer, target, page).getInventory());
                    });
                });
            }
        }
    }

    public void open() {
        if (com.sryel.bharatcore.utils.FloodgateUtil.isBedrockPlayer(viewer.getUniqueId())) {
            openBedrockForm();
            return;
        }
        if (com.sryel.bharatcore.utils.DialogManager.isNativeSupported(viewer)) {
            openNativeDialog();
            return;
        }
        viewer.openInventory(inventory);
    }

    private void openNativeDialog() {
        HomesManager manager = BharatCore.getInstance().getHomesManager();
        int current = manager.getHomes(target.getUniqueId()).size();
        int max = manager.getMaxHomes(target);

        String title = "Homes";
        String rankDisplay = "Member";
        if (org.bukkit.Bukkit.getPluginManager().getPlugin("PlaceholderAPI") != null) {
            rankDisplay = me.clip.placeholderapi.PlaceholderAPI.setPlaceholders(target, "%vault_rank%");
            if (rankDisplay == null || rankDisplay.isEmpty() || rankDisplay.equals("%vault_rank%")) {
                rankDisplay = me.clip.placeholderapi.PlaceholderAPI.setPlaceholders(target, "%luckperms_primary_group_name%");
            }
        }
        String body = "Manage your homes.\nTotal Set: " + current + " / " + max + "\nRank: " + rankDisplay;

        List<com.sryel.bharatcore.utils.DialogManager.ButtonData> buttons = new ArrayList<>();
        Map<String, Runnable> actions = new HashMap<>();

        buttons.add(new com.sryel.bharatcore.utils.DialogManager.ButtonData("spawn", "  ✨ Teleport to Spawn  ", net.kyori.adventure.text.format.NamedTextColor.YELLOW));
        actions.put("spawn", () -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> {
            viewer.performCommand("spawn");
            viewer.playSound(viewer.getLocation(), Sound.ENTITY_ENDERMAN_TELEPORT, 1f, 1f);
        }));

        for (HomeSlot slot : allSlots) {
            if (slot.isLocked) {
                buttons.add(new com.sryel.bharatcore.utils.DialogManager.ButtonData("lock_" + slot.hashCode(), "  🔒 Locked Slot  ", net.kyori.adventure.text.format.NamedTextColor.DARK_RED));
                actions.put("lock_" + slot.hashCode(), () -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> {
                    CC.send(viewer, "<error>You need to upgrade your rank to unlock this home slot!");
                    viewer.playSound(viewer.getLocation(), org.bukkit.Sound.ENTITY_VILLAGER_NO, 1f, 1f);
                }));
            } else if (slot.isSet) {
                String btnId = "home_" + java.util.UUID.randomUUID().toString();
                buttons.add(new com.sryel.bharatcore.utils.DialogManager.ButtonData(btnId, "  🏡 " + slot.name.toUpperCase() + "  ", net.kyori.adventure.text.format.NamedTextColor.GREEN));
                actions.put(btnId, () -> {
                    // Open sub-menu for this home
                    List<com.sryel.bharatcore.utils.DialogManager.ButtonData> subButtons = new ArrayList<>();
                    Map<String, Runnable> subActions = new HashMap<>();
                    
                    subButtons.add(new com.sryel.bharatcore.utils.DialogManager.ButtonData("tp", "  ⚡ Teleport  ", net.kyori.adventure.text.format.NamedTextColor.GREEN));
                    subActions.put("tp", () -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> {
                        Location loc = manager.getHome(target.getUniqueId(), slot.name);
                        if (loc != null) manager.teleportWithDelay(viewer, loc);
                    }));

                    subButtons.add(new com.sryel.bharatcore.utils.DialogManager.ButtonData("del", "  🗑 Delete  ", net.kyori.adventure.text.format.NamedTextColor.RED));
                    subActions.put("del", () -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> {
                        viewer.performCommand("delhome " + slot.name);
                        viewer.playSound(viewer.getLocation(), Sound.BLOCK_NOTE_BLOCK_BASS, 1f, 0.5f);
                    }));

                    subButtons.add(new com.sryel.bharatcore.utils.DialogManager.ButtonData("back", "  ◀ Back  ", net.kyori.adventure.text.format.NamedTextColor.GRAY));
                    subActions.put("back", () -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> openNativeDialog()));

                    com.sryel.bharatcore.utils.DialogManager.showButtonList(viewer, "Home: " + slot.name, "What would you like to do with this home?", subButtons, (subClickedId) -> {
                        Runnable action = subActions.get(subClickedId);
                        if (action != null) action.run();
                    }, () -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, this::openNativeDialog));
                });
            } else {
                String btnId = "new_" + slot.hashCode();
                buttons.add(new com.sryel.bharatcore.utils.DialogManager.ButtonData(btnId, "  ➕ Empty Slot  ", net.kyori.adventure.text.format.NamedTextColor.GRAY));
                actions.put(btnId, () -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> {
                    int nextNum = manager.getHomes(target.getUniqueId()).size() + 1;
                    String defaultName = "home" + nextNum;
                    
                    com.sryel.bharatcore.utils.DialogManager.showTextInput(viewer, "Set Home", "Enter home name:", defaultName, (input) -> {
                        viewer.performCommand("sethome " + input);
                        viewer.playSound(viewer.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 1f, 1.2f);
                    }, () -> {
                        com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, this::openNativeDialog);
                    });
                }));
            }
        }

        com.sryel.bharatcore.utils.DialogManager.showButtonList(viewer, title, body, buttons, (clickedId) -> {
            Runnable action = actions.get(clickedId);
            if (action != null) action.run();
        }, () -> {});
    }

    private void openBedrockForm() {
        HomesManager manager = BharatCore.getInstance().getHomesManager();
        int current = manager.getHomes(target.getUniqueId()).size();
        int max = manager.getMaxHomes(target);

        String rankDisplay = "Member";
        if (org.bukkit.Bukkit.getPluginManager().getPlugin("PlaceholderAPI") != null) {
            rankDisplay = me.clip.placeholderapi.PlaceholderAPI.setPlaceholders(target, "%vault_rank%");
            if (rankDisplay == null || rankDisplay.isEmpty() || rankDisplay.equals("%vault_rank%")) {
                rankDisplay = me.clip.placeholderapi.PlaceholderAPI.setPlaceholders(target, "%luckperms_primary_group_name%");
            }
        }

        org.geysermc.cumulus.form.SimpleForm.Builder form = org.geysermc.cumulus.form.SimpleForm.builder()
            .title(CC.toBedrock("Homes"))
            .content(CC.toBedrock("Manage your homes.\nTotal Set: " + current + " / " + max + "\nRank: " + rankDisplay));

        List<Runnable> actions = new ArrayList<>();

        form.button(CC.toBedrock("<warning>Teleport to Spawn"));
        actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> {
            viewer.performCommand("spawn");
            viewer.playSound(viewer.getLocation(), Sound.ENTITY_ENDERMAN_TELEPORT, 1f, 1f);
        }));

        for (HomeSlot slot : allSlots) {
            if (slot.isLocked) {
                form.button(CC.toBedrock("<dark_red>Locked Slot\n<neutral>Upgrade rank to unlock"));
                actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> {
                    CC.send(viewer, "<error>You need to upgrade your rank to unlock this home slot!");
                    viewer.playSound(viewer.getLocation(), org.bukkit.Sound.ENTITY_VILLAGER_NO, 1f, 1f);
                }));
            } else if (slot.isSet) {
                form.button(CC.toBedrock("<error>" + slot.name.toUpperCase() + "\n<neutral>" + slot.loc.getWorld().getName() + " (" + slot.loc.getBlockX() + ", " + slot.loc.getBlockY() + ", " + slot.loc.getBlockZ() + ")"));
                actions.add(() -> {
                    // Open a sub-menu for this home
                    org.geysermc.cumulus.form.SimpleForm.Builder subForm = org.geysermc.cumulus.form.SimpleForm.builder()
                        .title(CC.toBedrock("Home: " + slot.name))
                        .content(CC.toBedrock("What would you like to do with this home?"));
                    
                    List<Runnable> subActions = new ArrayList<>();
                    
                    subForm.button(CC.toBedrock("<success>Teleport"));
                    subActions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> {
                        Location loc = manager.getHome(target.getUniqueId(), slot.name);
                        if (loc != null) manager.teleportWithDelay(viewer, loc);
                    }));

                    subForm.button(CC.toBedrock("<error>Delete Home"));
                    subActions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> {
                        manager.deleteHome(target.getUniqueId(), slot.name);
                        CC.send(viewer, "<#FF4B4B>✔ Home '<white>" + slot.name + "<#FF4B4B>' deleted successfully.");
                        viewer.playSound(viewer.getLocation(), Sound.ENTITY_ITEM_BREAK, 1f, 1f);
                    }));

                    subForm.button(CC.toBedrock("<neutral>Back"));
                    subActions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> openBedrockForm()));

                    subForm.validResultHandler((f, response) -> {
                        int index = response.clickedButtonId();
                        if (index >= 0 && index < subActions.size()) {
                            subActions.get(index).run();
                        }
                    });

                    com.sryel.bharatcore.utils.FloodgateUtil.sendForm(viewer, subForm.build());
                });
            } else {
                form.button(CC.toBedrock("<neutral>Empty Home Slot\n<neutral>Click to set home"));
                actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, () -> {
                    int nextNum = manager.getHomes(target.getUniqueId()).size() + 1;
                    String defaultName = "home" + nextNum;
                    
                    com.sryel.bharatcore.utils.DialogManager.showTextInput(viewer, "Set Home", "Enter home name:", defaultName, (input) -> {
                        viewer.performCommand("sethome " + input);
                        viewer.playSound(viewer.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 1f, 1.2f);
                    }, () -> {
                        com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(viewer, this::openBedrockForm);
                    });
                }));
            }
        }

        form.validResultHandler((f, response) -> {
            int index = response.clickedButtonId();
            if (index >= 0 && index < actions.size()) {
                actions.get(index).run();
            }
        });

        com.sryel.bharatcore.utils.FloodgateUtil.sendForm(viewer, form.build());
    }
}
