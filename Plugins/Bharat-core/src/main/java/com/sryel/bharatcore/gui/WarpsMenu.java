package com.sryel.bharatcore.gui;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import com.sryel.bharatcore.utils.ItemBuilder;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

import java.util.ArrayList;
import java.util.List;

public class WarpsMenu implements BaseMenu {

    private final Inventory inventory;
    private final Player owner;
    private final NamespacedKey warpKey;

    public WarpsMenu(Player owner) {
        this.owner = owner;
        this.warpKey = new NamespacedKey(BharatCore.getInstance(), "warp_name");
        
        YamlConfiguration cfg = BharatCore.getInstance().getConfigManager().warpsMenuConfig;
        String title = cfg.getString("menu_title", cfg.getString("menu-title", "<dark_gray>SERVER WARPS"));
        
        // Support 'size' (slots) or 'rows'
        int size = cfg.getInt("size", cfg.getInt("rows", 3) * 9);
        if (size % 9 != 0) size = 27; // Safety fallback
        
        this.inventory = Bukkit.createInventory(this, size, CC.parseMixed(title));
        populate();
    }

    private void populate() {
        YamlConfiguration cfg = BharatCore.getInstance().getConfigManager().warpsMenuConfig;

        // ── 1. Fill entire inventory with filler ─────────────────────────────
        String fillerPath = cfg.contains("items.filler") ? "items.filler" : "filler";
        Material fillerMat = Material.matchMaterial(cfg.getString(fillerPath + ".material", "GRAY_STAINED_GLASS_PANE"));
        if (fillerMat == null) fillerMat = Material.GRAY_STAINED_GLASS_PANE;

        ItemStack filler = new ItemBuilder(fillerMat)
                .name(cfg.getString(fillerPath + ".display_name", cfg.getString(fillerPath + ".name", " ")))
                .build();

        for (int i = 0; i < inventory.getSize(); i++) {
            inventory.setItem(i, filler);
        }

        // ── 2. Default warp item settings ────────────────────────────────────
        Material defMat = Material.matchMaterial(cfg.getString("default-warp-item.material", "ENDER_EYE"));
        if (defMat == null) defMat = Material.ENDER_EYE;
        String defName = cfg.getString("default-warp-item.display_name",
                cfg.getString("default-warp-item.name", "<#0C7FEC><bold>{name}"));
        List<String> defLore = cfg.getStringList("default-warp-item.lore");
        if (defLore.isEmpty()) {
            defLore.add("");
            defLore.add(" <gray>» <white>Click to teleport");
            defLore.add("");
        }

        // ── 3. Build a lookup map: configKey(lowercase) → config path ────────
        // Only includes non-filler keys from the items section.
        // Used to look up custom appearance for a given warp name.
        java.util.Map<String, String> configItemPaths = new java.util.LinkedHashMap<>();
        if (cfg.getConfigurationSection("items") != null) {
            String fillerKey = fillerPath.contains(".") ? fillerPath.substring(fillerPath.indexOf('.') + 1) : fillerPath;
            for (String key : cfg.getConfigurationSection("items").getKeys(false)) {
                if (key.equalsIgnoreCase(fillerKey)) continue; // Skip filler
                configItemPaths.put(key.toLowerCase(), "items." + key);
            }
        }

        // ── 4. Iterate ACTUAL warps (warpsManager is the ground truth) ───────
        // For each warp, use its configured appearance if available, else default.
        // This ensures: no ghost icons (config-only) and no duplicates.
        List<String> warpNames = new ArrayList<>(BharatCore.getInstance().getWarpsManager().getWarpNames());

        // Track which explicit slots are already used (from config items with slot defined)
        java.util.Set<Integer> usedSlots = new java.util.HashSet<>();

        // Pass 1: Place warps that have an explicitly configured slot
        java.util.List<String> unslottedWarps = new java.util.ArrayList<>();
        for (String warpName : warpNames) {
            String cfgPath = configItemPaths.get(warpName.toLowerCase());
            if (cfgPath != null) {
                int slot = cfg.getInt(cfgPath + ".slot", -1);
                if (slot >= 0 && slot < inventory.getSize()) {
                    placeWarpItem(cfg, warpName, cfgPath, defLore, slot);
                    usedSlots.add(slot);
                } else {
                    unslottedWarps.add(warpName); // Has config but no explicit slot
                }
            } else {
                unslottedWarps.add(warpName); // No config at all
            }
        }

        // Pass 2: Place remaining warps in fallback slots
        final Material fillerMatFinal = fillerMat;
        int[] fallbackSlots = {10, 11, 12, 13, 14, 15, 16, 19, 20, 21, 22, 23, 24, 25};
        int fallbackIdx = 0;

        for (String warpName : unslottedWarps) {
            // Find next available fallback slot
            int slot = -1;
            while (fallbackIdx < fallbackSlots.length) {
                int potential = fallbackSlots[fallbackIdx++];
                if (!usedSlots.contains(potential) && potential < inventory.getSize()
                        && (inventory.getItem(potential) == null
                        || inventory.getItem(potential).getType() == fillerMatFinal)) {
                    slot = potential;
                    usedSlots.add(potential);
                    break;
                }
            }
            if (slot == -1) break; // No more fallback slots

            String cfgPath = configItemPaths.get(warpName.toLowerCase());
            if (cfgPath != null) {
                placeWarpItem(cfg, warpName, cfgPath, defLore, slot);
            } else {
                // Use default appearance
                ItemStack item = new ItemBuilder(defMat)
                        .name(defName.replace("{name}", warpName))
                        .lore(defLore.stream().map(s -> s.replace("{name}", warpName)).toArray(String[]::new))
                        .build();
                ItemMeta meta = item.getItemMeta();
                if (meta != null) {
                    meta.getPersistentDataContainer().set(warpKey, PersistentDataType.STRING, warpName);
                    item.setItemMeta(meta);
                }
                inventory.setItem(slot, item);
            }
        }
    }

    /**
     * Places a warp item at the given slot using the config appearance.
     * Falls back to default material/name if config fields are missing.
     */
    private void placeWarpItem(YamlConfiguration cfg, String warpName, String cfgPath,
                                List<String> defLore, int slot) {
        Material mat = Material.matchMaterial(cfg.getString(cfgPath + ".material", "ENDER_EYE"));
        if (mat == null) mat = Material.ENDER_EYE;

        String itemName = cfg.getString(cfgPath + ".display_name",
                cfg.getString(cfgPath + ".name", "<#0C7FEC><bold>{name}"))
                .replace("{name}", warpName);

        List<String> itemLore = cfg.getStringList(cfgPath + ".lore");
        if (itemLore.isEmpty()) itemLore = defLore;

        ItemStack item = new ItemBuilder(mat)
                .name(itemName)
                .lore(itemLore.stream().map(s -> s.replace("{name}", warpName)).toArray(String[]::new))
                .build();

        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.getPersistentDataContainer().set(warpKey, PersistentDataType.STRING, warpName);
            item.setItemMeta(meta);
        }
        inventory.setItem(slot, item);
    }



    @Override
    public Inventory getInventory() {
        return inventory;
    }

    @Override
    public void onClick(InventoryClickEvent event) {
        ItemStack clicked = event.getCurrentItem();
        if (clicked == null || clicked.getType() == Material.AIR) return;

        ItemMeta meta = clicked.getItemMeta();
        if (meta == null) return;

        String warpName = meta.getPersistentDataContainer().get(warpKey, PersistentDataType.STRING);
        if (warpName != null) {
            Location loc = BharatCore.getInstance().getWarpsManager().getWarp(warpName);
            if (loc != null) {
                owner.closeInventory();
                BharatCore.getInstance().getWarpsManager().teleportWithDelay(owner, loc);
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
        org.geysermc.cumulus.form.SimpleForm.Builder form = org.geysermc.cumulus.form.SimpleForm.builder()
            .title(CC.toBedrock("Server Warps"))
            .content(CC.toBedrock("Select a warp to teleport."));

        List<String> warpNames = new ArrayList<>(BharatCore.getInstance().getWarpsManager().getWarpNames());
        java.util.List<Runnable> actions = new java.util.ArrayList<>();

        YamlConfiguration cfg = BharatCore.getInstance().getConfigManager().warpsMenuConfig;

        for (String warpName : warpNames) {
            String cfgPath = "items." + warpName.toLowerCase();
            if (!cfg.contains(cfgPath)) {
                cfgPath = null;
                if (cfg.getConfigurationSection("items") != null) {
                    for (String key : cfg.getConfigurationSection("items").getKeys(false)) {
                        if (key.equalsIgnoreCase(warpName)) {
                            cfgPath = "items." + key;
                            break;
                        }
                    }
                }
            }
            
            String displayName = warpName;
            if (cfgPath != null) {
                displayName = CC.stripAll(cfg.getString(cfgPath + ".display_name", cfg.getString(cfgPath + ".name", warpName)).replace("{name}", warpName));
            } else {
                displayName = CC.stripAll(cfg.getString("default-warp-item.display_name", cfg.getString("default-warp-item.name", warpName)).replace("{name}", warpName));
            }

            form.button(CC.toBedrock("<warning>" + displayName));
            actions.add(() -> com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(owner, () -> {
                Location loc = BharatCore.getInstance().getWarpsManager().getWarp(warpName);
                if (loc != null) {
                    BharatCore.getInstance().getWarpsManager().teleportWithDelay(owner, loc);
                }
            }));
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

