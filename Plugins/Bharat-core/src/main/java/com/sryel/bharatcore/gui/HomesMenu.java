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
        
        HomeSlot(String name, boolean isSet, Location loc) {
            this.name = name;
            this.isSet = isSet;
            this.loc = loc;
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
            allSlots.add(new HomeSlot(name, true, currentHomes.get(name)));
        }

        // 2. Add empty slots up to limit (Capped for GUI stability)
        int emptyNeeded = Math.min(60, maxHomes - currentHomes.size());
        for (int i = 0; i < emptyNeeded; i++) {
            allSlots.add(new HomeSlot("None", false, null));
        }

        this.inventory = Bukkit.createInventory(this, 54, CC.parseMixed("<dark_gray>HOMES - PAGE " + page));
        populate();
    }

    private void populate() {
        inventory.clear();
        
        // Filler (Background)
        ItemStack filler = new ItemBuilder(Material.GRAY_STAINED_GLASS_PANE).name(" ").build();
        for (int i = 0; i < 54; i++) inventory.setItem(i, filler);

        // Define valid home slots (Exact 18 slots from markers)
        int[] slots = {
            12, 13, 14, 15, 16, 17,
            21, 22, 23, 24, 25, 26,
            30, 31, 32, 33, 34, 35
        };

        // Navigation Row (Row 6)
        HomesManager manager = BharatCore.getInstance().getHomesManager();
        int current = manager.getHomes(owner.getUniqueId()).size();
        int max = manager.getMaxHomes(owner);

        // --- SPAWN BUTTON (Slot 19) ---
        inventory.setItem(19, new ItemBuilder(Material.BEACON)
            .name("<#FBFF00><bold>SPAWN")
            .lore(
                "<gray>Teleport to the server spawn.",
                "",
                "<#FBFF00>Click to teleport!"
            ).build());

        inventory.setItem(45, new ItemBuilder(Material.BOOK)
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

            if (slot.isSet) {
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

        if (slot == 19) {
            owner.closeInventory();
            owner.performCommand("spawn");
            owner.playSound(owner.getLocation(), Sound.ENTITY_ENDERMAN_TELEPORT, 1f, 1f);
            return;
        }
        
        if (slot == 48 && page > 1) {
            new HomesMenu(owner, page - 1).open();
            owner.playSound(owner.getLocation(), Sound.UI_BUTTON_CLICK, 1f, 1f);
            return;
        }
        
        int itemsPerPage = 15;
        int maxPages = (int) Math.ceil((double) allSlots.size() / itemsPerPage);
        if (slot == 50 && page < maxPages) {
            new HomesMenu(owner, page + 1).open();
            owner.playSound(owner.getLocation(), Sound.UI_BUTTON_CLICK, 1f, 1f);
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

        // --- Handle Empty Slots ---
        if (clicked.getType() == Material.LIGHT_GRAY_BED) {
            if (event.isLeftClick()) {
                // Auto-set a home name (home1, home2, etc.)
                HomesManager manager = BharatCore.getInstance().getHomesManager();
                int nextNum = manager.getHomes(owner.getUniqueId()).size() + 1;
                String name = "home" + nextNum;
                
                owner.closeInventory();
                owner.performCommand("sethome " + name);
                owner.playSound(owner.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 1f, 1.2f);
            }
        }
    }

    public void open() {
        if (com.sryel.bharatcore.utils.FloodgateUtil.isBedrockPlayer(owner.getUniqueId())) {
            openBedrockForm();
            return;
        }
        owner.openInventory(inventory);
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
            if (slot.isSet) {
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
                    String name = "home" + nextNum;
                    owner.performCommand("sethome " + name);
                    owner.playSound(owner.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 1f, 1.2f);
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
