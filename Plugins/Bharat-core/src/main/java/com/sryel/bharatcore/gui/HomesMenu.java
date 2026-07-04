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
    private final Player owner;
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

    public HomesMenu(Player owner, int page) {
        this.owner = owner;
        this.page = page;
        this.allSlots = new ArrayList<>();
        this.homeKey = new NamespacedKey(BharatCore.getInstance(), "home_name");
        
        HomesManager manager = BharatCore.getInstance().getHomesManager();
        Map<String, Location> currentHomes = manager.getHomes(owner.getUniqueId());
        int maxHomes = manager.getMaxHomes(owner);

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
        int current = manager.getHomes(owner.getUniqueId()).size();
        int max = manager.getMaxHomes(owner);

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
                "<gray>Rank: <white>" + (owner.hasPermission("group.mvp") ? "<#FBFF00>MVP" : "<gray>Member"),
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
            owner.closeInventory();
            return;
        }

        if (slot == 45) {
            owner.closeInventory();
            owner.performCommand("spawn");
            return;
        }

        if (slot == 48 && page > 1) {
            new HomesMenu(owner, page - 1).open();
            owner.playSound(owner.getLocation(), Sound.UI_BUTTON_CLICK, 1f, 1f);
            return;
        }

        if (slot == 50) {
            HomesManager manager = BharatCore.getInstance().getHomesManager();
            int maxPages = (int) Math.ceil((double) allSlots.size() / 45.0);
            if (page < maxPages) {
                new HomesMenu(owner, page + 1).open();
                owner.playSound(owner.getLocation(), Sound.UI_BUTTON_CLICK, 1f, 1f);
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
                owner.closeInventory();
                
                String confirmTitle = "DELETE HOME: " + name;
                String confirmText = "Are you sure you want to delete this home?";
                com.sryel.bharatcore.utils.DialogManager.showConfirmationDialog(owner, confirmTitle, confirmText, () -> {
                    BharatCore.getInstance().getHomesManager().deleteHome(owner.getUniqueId(), name);
                    CC.send(owner, "<#FF4B4B>✔ Home '<white>" + name + "<#FF4B4B>' deleted successfully.");
                    owner.playSound(owner.getLocation(), Sound.ENTITY_ITEM_BREAK, 1f, 1f);
                    com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(owner, () -> {
                        owner.openInventory(new HomesMenu(owner, page).getInventory());
                    });
                }, () -> {
                    com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(owner, () -> {
                        owner.openInventory(new HomesMenu(owner, page).getInventory());
                    });
                });
                return;
            }

            Location loc = BharatCore.getInstance().getHomesManager().getHome(owner.getUniqueId(), name);
            if (loc != null) {
                owner.closeInventory();
                BharatCore.getInstance().getHomesManager().teleportWithDelay(owner, loc);
            }
            return;
        }

        // --- Handle Locked Slots ---
        if (clicked.getType() == Material.GRAY_BED) {
            CC.send(owner, "<red>You need to upgrade your rank to unlock this home slot!");
            owner.playSound(owner.getLocation(), org.bukkit.Sound.ENTITY_VILLAGER_NO, 1f, 1f);
        }

        // --- Handle Empty Slots ---
        if (clicked.getType() == Material.LIGHT_GRAY_BED) {
            if (event.isLeftClick()) {
                HomesManager manager = BharatCore.getInstance().getHomesManager();
                int nextNum = manager.getHomes(owner.getUniqueId()).size() + 1;
                String defaultName = "home" + nextNum;
                
                owner.closeInventory();
                
                com.sryel.bharatcore.utils.DialogManager.showTextInput(owner, "Set Home", "Enter home name:", defaultName, (input) -> {
                    owner.performCommand("sethome " + input);
                    owner.playSound(owner.getLocation(), org.bukkit.Sound.ENTITY_PLAYER_LEVELUP, 1f, 1.2f);
                }, () -> {
                    com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(owner, () -> {
                        owner.openInventory(new HomesMenu(owner, page).getInventory());
                    });
                });
            }
        }
    }

    public void open() {
        if (com.sryel.bharatcore.utils.FloodgateUtil.isBedrockPlayer(owner.getUniqueId())) {
            openBedrockForm();
            return;
        }
        if (com.sryel.bharatcore.utils.DialogManager.isNativeSupported(owner)) {
            openNativeDialog();
            return;
        }
        owner.openInventory(inventory);
    }

    private void openNativeDialog() {
        HomesManager manager = BharatCore.getInstance().getHomesManager();
        int current = manager.getHomes(owner.getUniqueId()).size();
        int max = manager.getMaxHomes(owner);

        String title = "Homes";
        String body = "Manage your homes.\nTotal Set: " + current + " / " + max + "\nRank: " + (owner.hasPermission("group.mvp") ? "MVP" : "Member");

        List<com.sryel.bharatcore.utils.DialogManager.ButtonData> buttons = new ArrayList<>();
        Map<String, Runnable> actions = new HashMap<>();

        buttons.add(new com.sryel.bharatcore.utils.DialogManager.ButtonData("spawn", "  ✨ Teleport to Spawn  ", net.kyori.adventure.text.format.NamedTextColor.YELLOW));
        actions.put("spawn", () -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(owner, () -> {
            owner.performCommand("spawn");
            owner.playSound(owner.getLocation(), Sound.ENTITY_ENDERMAN_TELEPORT, 1f, 1f);
        }));

        for (HomeSlot slot : allSlots) {
            if (slot.isLocked) {
                buttons.add(new com.sryel.bharatcore.utils.DialogManager.ButtonData("lock_" + slot.hashCode(), "  🔒 Locked Slot  ", net.kyori.adventure.text.format.NamedTextColor.DARK_RED));
                actions.put("lock_" + slot.hashCode(), () -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(owner, () -> {
                    CC.send(owner, "<red>You need to upgrade your rank to unlock this home slot!");
                    owner.playSound(owner.getLocation(), org.bukkit.Sound.ENTITY_VILLAGER_NO, 1f, 1f);
                }));
            } else if (slot.isSet) {
                String btnId = "home_" + slot.name;
                buttons.add(new com.sryel.bharatcore.utils.DialogManager.ButtonData(btnId, "  🏡 " + slot.name.toUpperCase() + "  ", net.kyori.adventure.text.format.NamedTextColor.GREEN));
                actions.put(btnId, () -> {
                    // Open sub-menu for this home
                    List<com.sryel.bharatcore.utils.DialogManager.ButtonData> subButtons = new ArrayList<>();
                    Map<String, Runnable> subActions = new HashMap<>();
                    
                    subButtons.add(new com.sryel.bharatcore.utils.DialogManager.ButtonData("tp", "  ⚡ Teleport  ", net.kyori.adventure.text.format.NamedTextColor.GREEN));
                    subActions.put("tp", () -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(owner, () -> {
                        Location loc = manager.getHome(owner.getUniqueId(), slot.name);
                        if (loc != null) manager.teleportWithDelay(owner, loc);
                    }));

                    subButtons.add(new com.sryel.bharatcore.utils.DialogManager.ButtonData("del", "  🗑 Delete  ", net.kyori.adventure.text.format.NamedTextColor.RED));
                    subActions.put("del", () -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(owner, () -> {
                        owner.performCommand("delhome " + slot.name);
                        owner.playSound(owner.getLocation(), Sound.BLOCK_NOTE_BLOCK_BASS, 1f, 0.5f);
                    }));

                    subButtons.add(new com.sryel.bharatcore.utils.DialogManager.ButtonData("back", "  ◀ Back  ", net.kyori.adventure.text.format.NamedTextColor.GRAY));
                    subActions.put("back", () -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(owner, () -> openNativeDialog()));

                    com.sryel.bharatcore.utils.DialogManager.showButtonList(owner, "Home: " + slot.name, "What would you like to do with this home?", subButtons, (subClickedId) -> {
                        Runnable action = subActions.get(subClickedId);
                        if (action != null) action.run();
                    }, () -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(owner, this::openNativeDialog));
                });
            } else {
                String btnId = "new_" + slot.hashCode();
                buttons.add(new com.sryel.bharatcore.utils.DialogManager.ButtonData(btnId, "  ➕ Empty Slot  ", net.kyori.adventure.text.format.NamedTextColor.GRAY));
                actions.put(btnId, () -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(owner, () -> {
                    int nextNum = manager.getHomes(owner.getUniqueId()).size() + 1;
                    String defaultName = "home" + nextNum;
                    
                    com.sryel.bharatcore.utils.DialogManager.showTextInput(owner, "Set Home", "Enter home name:", defaultName, (input) -> {
                        owner.performCommand("sethome " + input);
                        owner.playSound(owner.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 1f, 1.2f);
                    }, () -> {
                        com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(owner, this::openNativeDialog);
                    });
                }));
            }
        }

        com.sryel.bharatcore.utils.DialogManager.showButtonList(owner, title, body, buttons, (clickedId) -> {
            Runnable action = actions.get(clickedId);
            if (action != null) action.run();
        }, () -> {});
    }

    private void openBedrockForm() {
        HomesManager manager = BharatCore.getInstance().getHomesManager();
        int current = manager.getHomes(owner.getUniqueId()).size();
        int max = manager.getMaxHomes(owner);

        org.geysermc.cumulus.form.SimpleForm.Builder form = org.geysermc.cumulus.form.SimpleForm.builder()
            .title("Homes")
            .content("Manage your homes.\nTotal Set: " + current + " / " + max + "\nRank: " + (owner.hasPermission("group.mvp") ? "MVP" : "Member"));

        List<Runnable> actions = new ArrayList<>();

        form.button("§eTeleport to Spawn");
        actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(owner, () -> {
            owner.performCommand("spawn");
            owner.playSound(owner.getLocation(), Sound.ENTITY_ENDERMAN_TELEPORT, 1f, 1f);
        }));

        for (HomeSlot slot : allSlots) {
            if (slot.isLocked) {
                form.button("§4Locked Slot\n§8Upgrade rank to unlock");
                actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(owner, () -> {
                    CC.send(owner, "<red>You need to upgrade your rank to unlock this home slot!");
                    owner.playSound(owner.getLocation(), org.bukkit.Sound.ENTITY_VILLAGER_NO, 1f, 1f);
                }));
            } else if (slot.isSet) {
                form.button("§c" + slot.name.toUpperCase() + "\n§8" + slot.loc.getWorld().getName() + " (" + slot.loc.getBlockX() + ", " + slot.loc.getBlockY() + ", " + slot.loc.getBlockZ() + ")");
                actions.add(() -> {
                    // Open a sub-menu for this home
                    org.geysermc.cumulus.form.SimpleForm.Builder subForm = org.geysermc.cumulus.form.SimpleForm.builder()
                        .title("Home: " + slot.name)
                        .content("What would you like to do with this home?");
                    
                    List<Runnable> subActions = new ArrayList<>();
                    
                    subForm.button("§aTeleport");
                    subActions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(owner, () -> {
                        Location loc = manager.getHome(owner.getUniqueId(), slot.name);
                        if (loc != null) manager.teleportWithDelay(owner, loc);
                    }));

                    subForm.button("§cDelete Home");
                    subActions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(owner, () -> {
                        manager.deleteHome(owner.getUniqueId(), slot.name);
                        CC.send(owner, "<#FF4B4B>✔ Home '<white>" + slot.name + "<#FF4B4B>' deleted successfully.");
                        owner.playSound(owner.getLocation(), Sound.ENTITY_ITEM_BREAK, 1f, 1f);
                    }));

                    subForm.button("§8Back");
                    subActions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(owner, () -> openBedrockForm()));

                    subForm.validResultHandler((f, response) -> {
                        int index = response.clickedButtonId();
                        if (index >= 0 && index < subActions.size()) {
                            subActions.get(index).run();
                        }
                    });

                    com.sryel.bharatcore.utils.FloodgateUtil.sendForm(owner, subForm.build());
                });
            } else {
                form.button("§8Empty Home Slot\n§7Click to set home");
                actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(owner, () -> {
                    int nextNum = manager.getHomes(owner.getUniqueId()).size() + 1;
                    String defaultName = "home" + nextNum;
                    
                    com.sryel.bharatcore.utils.DialogManager.showTextInput(owner, "Set Home", "Enter home name:", defaultName, (input) -> {
                        owner.performCommand("sethome " + input);
                        owner.playSound(owner.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 1f, 1.2f);
                    }, () -> {
                        com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(owner, this::openBedrockForm);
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

        com.sryel.bharatcore.utils.FloodgateUtil.sendForm(owner, form.build());
    }
}
