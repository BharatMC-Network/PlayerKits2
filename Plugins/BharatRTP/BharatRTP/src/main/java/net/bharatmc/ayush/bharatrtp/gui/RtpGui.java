package net.bharatmc.ayush.bharatrtp.gui;

import net.bharatmc.ayush.bharatrtp.BharatRTP;
import net.bharatmc.ayush.bharatrtp.managers.Zone;
import net.bharatmc.ayush.bharatrtp.utils.ColorUtil;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.List;

public class RtpGui {
    private final BharatRTP plugin;

    public RtpGui(BharatRTP plugin) {
        this.plugin = plugin;
    }

    public void open(Player player) {
        if (com.sryel.bharatcore.utils.FloodgateUtil.isBedrockPlayer(player.getUniqueId())) {
            openBedrockSection(player, "rtp-gui", false);
            return;
        }
        openSection(player, "rtp-gui", false);
    }

    public void openQueueGui(Player player) {
        if (com.sryel.bharatcore.utils.FloodgateUtil.isBedrockPlayer(player.getUniqueId())) {
            openBedrockSection(player, "queue-gui", true);
            return;
        }
        openSection(player, "queue-gui", true);
    }

    public void openConfirmationGui(Player player, Zone zone) {
        ConfigurationSection config = plugin.getConfigManager().getGui().getConfigurationSection("confirmation-gui");
        if (config == null) return;

        if (com.sryel.bharatcore.utils.FloodgateUtil.isBedrockPlayer(player.getUniqueId())) {
            openBedrockConfirmation(player, zone, config);
            return;
        }

        String title = ColorUtil.color(config.getString("title", "&8RTP Queue - Confirmation"));
        int size = config.getInt("size", 27);
        Inventory inv = Bukkit.createInventory(null, size, title);

        // Filler
        ConfigurationSection filler = config.getConfigurationSection("filler");
        if (filler != null && filler.getBoolean("enabled", true)) {
            ItemStack fillerItem = createItem(filler, player, null, true);
            for (int i = 0; i < size; i++) inv.setItem(i, fillerItem);
        }

        // Confirm Button
        ConfigurationSection confirm = config.getConfigurationSection("confirm");
        if (confirm != null) {
            ItemStack item = createItem(confirm, player, zone, true);
            inv.setItem(confirm.getInt("slot", 11), item);
        }

        // Cancel Button
        ConfigurationSection cancel = config.getConfigurationSection("cancel");
        if (cancel != null) {
            ItemStack item = createItem(cancel, player, zone, true);
            inv.setItem(cancel.getInt("slot", 15), item);
        }

        player.openInventory(inv);
        playSound(player, "effects.gui-open-sound");
    }

    private void openBedrockConfirmation(Player player, Zone zone, ConfigurationSection config) {
        String title = ColorUtil.color(config.getString("title", "&8RTP Queue - Confirmation"));
        ConfigurationSection confirm = config.getConfigurationSection("confirm");
        ConfigurationSection cancel = config.getConfigurationSection("cancel");

        String confirmText = confirm != null ? ColorUtil.color(confirm.getString("name", "&aConfirm")) : "§aConfirm";
        String cancelText = cancel != null ? ColorUtil.color(cancel.getString("name", "&cCancel")) : "§cCancel";

        if (zone != null) {
            confirmText = confirmText.replace("%zone%", zone.id());
            cancelText = cancelText.replace("%zone%", zone.id());
        }

        org.geysermc.cumulus.form.ModalForm.Builder form = org.geysermc.cumulus.form.ModalForm.builder()
            .title(title)
            .content("§eAre you sure you want to teleport to " + (zone != null ? zone.id() : "this zone") + "?")
            .button1(confirmText)
            .button2(cancelText);

        form.validResultHandler((f, response) -> {
            if (response.clickedFirst()) {
                if (zone != null) {
                    player.closeInventory();
                    plugin.getMatchmakingManager().joinQueue(player, zone);
                }
            }
        });

        com.sryel.bharatcore.utils.FloodgateUtil.sendForm(player, form.build());
        playSound(player, "effects.gui-open-sound");
    }

    private void openSection(Player player, String sectionName, boolean isQueueGui) {
        ConfigurationSection guiConfig = plugin.getConfigManager().getGui().getConfigurationSection(sectionName);
        if (guiConfig == null) return;

        String title = ColorUtil.color(guiConfig.getString("title", "&8» &bSelect Realm"));
        int size = guiConfig.getInt("size", 27);
        Inventory inv = Bukkit.createInventory(null, size, title);

        ConfigurationSection filler = guiConfig.getConfigurationSection("filler");
        if (filler != null && filler.getBoolean("enabled", true)) {
            ItemStack fillerItem = createItem(filler, player, null, isQueueGui);
            for (int i = 0; i < size; i++) inv.setItem(i, fillerItem);
        }

        ConfigurationSection items = guiConfig.getConfigurationSection("items");
        if (items != null) {
            for (String key : items.getKeys(false)) {
                ConfigurationSection itemConfig = items.getConfigurationSection(key);
                if (itemConfig != null) {
                    int slot = itemConfig.getInt("slot");
                    String zoneId = itemConfig.getString("zone");
                    Zone zone = plugin.getZoneManager().getZone(zoneId);
                    inv.setItem(slot, createItem(itemConfig, player, zone, isQueueGui));
                }
            }
        }

        ConfigurationSection closeBtn = guiConfig.getConfigurationSection("close-button");
        if (closeBtn != null && closeBtn.getBoolean("enabled", true)) {
            inv.setItem(closeBtn.getInt("slot", 26), createItem(closeBtn, player, null, isQueueGui));
        }

        player.openInventory(inv);
        playSound(player, "effects.gui-open-sound");
    }

    private void openBedrockSection(Player player, String sectionName, boolean isQueueGui) {
        ConfigurationSection guiConfig = plugin.getConfigManager().getGui().getConfigurationSection(sectionName);
        if (guiConfig == null) return;

        String title = ColorUtil.color(guiConfig.getString("title", "&8» &bSelect Realm"));
        
        org.geysermc.cumulus.form.SimpleForm.Builder form = org.geysermc.cumulus.form.SimpleForm.builder()
            .title(title)
            .content("Select a teleportation option:");

        ConfigurationSection items = guiConfig.getConfigurationSection("items");
        List<Zone> buttonZones = new ArrayList<>();
        
        if (items != null) {
            for (String key : items.getKeys(false)) {
                ConfigurationSection itemConfig = items.getConfigurationSection(key);
                if (itemConfig != null) {
                    String zoneId = itemConfig.getString("zone");
                    Zone zone = plugin.getZoneManager().getZone(zoneId);
                    if (zone != null) {
                        String name = itemConfig.getString("name", "");
                        name = name.replace("%zone%", zone.id());
                        
                        String btnText = ColorUtil.color(name);
                        form.button(btnText);
                        buttonZones.add(zone);
                    }
                }
            }
        }

        form.validResultHandler((f, response) -> {
            int index = response.clickedButtonId();
            if (index >= 0 && index < buttonZones.size()) {
                Zone clickedZone = buttonZones.get(index);
                player.closeInventory();
                
                boolean enabled = isQueueGui ? clickedZone.queueEnabled() : clickedZone.rtpEnabled();
                if (enabled || player.hasPermission("bharatrtp.bypass." + clickedZone.id())) {
                    if (isQueueGui) {
                        openConfirmationGui(player, clickedZone);
                    } else {
                        processBedrockTeleport(player, clickedZone);
                    }
                } else {
                    player.sendMessage(ColorUtil.color("&cThis zone is locked."));
                }
            }
        });

        com.sryel.bharatcore.utils.FloodgateUtil.sendForm(player, form.build());
        playSound(player, "effects.gui-open-sound");
    }

    private void processBedrockTeleport(Player player, Zone zone) {
        if (plugin.getCooldownManager().isOnCooldown(player)) {
            long remaining = plugin.getCooldownManager().getRemainingCooldown(player);
            java.util.Map<String, String> placeholders = new java.util.HashMap<>();
            placeholders.put("cooldown", String.valueOf(remaining));
            plugin.getMessageUtil().sendMessage(player, "cooldown", placeholders);
            return;
        }

        java.util.Map<String, String> placeholders = new java.util.HashMap<>();
        placeholders.put("zone", zone.id());
        plugin.getMessageUtil().sendMessage(player, "teleporting", placeholders);
        plugin.getMessageUtil().sendTitle(player, "rtp-click-title", "%zone%", zone.id());

        org.bukkit.World world = org.bukkit.Bukkit.getWorld(zone.targetWorld());
        if (world == null) {
            player.sendMessage("§cThe target world for this zone is not loaded!");
            return;
        }

        int[] radiusRange = plugin.getTeleportManager().getRadiusRange(player, zone);
        boolean isCustomRadius = (radiusRange[0] != zone.minRadius() || radiusRange[1] != zone.maxRadius());

        if (!isCustomRadius) {
            org.bukkit.Location cachedLoc = plugin.getCacheManager().getCachedLocation(zone);
            if (cachedLoc != null) {
                plugin.getTeleportManager().processTeleport(player, cachedLoc, zone);
                return;
            }
        }

        if (plugin.getConfigManager().getConfig().getBoolean("cancel-on-move", true)) {
            plugin.getMovementTracker().registerSearch(player);
        }

        int maxAttempts = plugin.getConfigManager().getConfig().getInt("queue.max-attempts", 50);

        net.bharatmc.ayush.bharatrtp.utils.LocationUtil.findSafeLocation(plugin, world, zone, radiusRange[0], radiusRange[1], maxAttempts).thenAccept(loc -> {
            boolean cancelled = false;
            if (plugin.getConfigManager().getConfig().getBoolean("cancel-on-move", true)) {
                cancelled = plugin.getMovementTracker().isCancelled(player);
                plugin.getMovementTracker().unregisterSearch(player);
            }
            if (cancelled) return;

            if (loc != null && player.isOnline()) {
                plugin.getTeleportManager().processTeleport(player, loc, zone);
            } else if (player.isOnline()) {
                java.util.Map<String, String> failPlaceholders = new java.util.HashMap<>();
                failPlaceholders.put("zone", zone.id());
                plugin.getMessageUtil().sendMessage(player, "teleport-failed", failPlaceholders);
            }
        });
    }

    private void playSound(Player player, String configPath) {
        String sound = plugin.getConfigManager().getConfig().getString(configPath);
        if (sound != null && !sound.isEmpty()) {
            try { player.playSound(player.getLocation(), org.bukkit.Sound.valueOf(sound), 1f, 1f); } catch (Exception ignored) {}
        }
    }

    private ItemStack createItem(ConfigurationSection config, Player player, Zone zone, boolean isQueueGui) {
        Material material = Material.STONE;
        try { material = Material.valueOf(config.getString("material", "STONE").toUpperCase()); } catch (Exception ignored) {}
        
        ItemStack item = new ItemStack(material);
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            String name = config.getString("name", "");
            if (zone != null) name = name.replace("%zone%", zone.id());
            meta.setDisplayName(ColorUtil.color(name));
            
            List<String> lore = new ArrayList<>();
            List<String> rawLore = config.getStringList("lore");
            
            String enabledStatus = plugin.getConfigManager().getGui().getString("status-formats.enabled", "&a✔ Click to Teleport");
            String disabledStatus = plugin.getConfigManager().getGui().getString("status-formats.disabled", "&c✕ Locked");

            for (String line : rawLore) {
                if (zone != null) {
                    line = line.replace("%zone%", zone.id());
                    line = line.replace("%queue_count%", String.valueOf(plugin.getZonePortalManager().getPlayerCountInZone(zone.id())));
                    
                    if (line.contains("%status%")) {
                        boolean enabled = isQueueGui ? zone.queueEnabled() : zone.rtpEnabled();
                        if (enabled || player.hasPermission("bharatrtp.bypass." + zone.id())) {
                            line = line.replace("%status%", enabledStatus);
                        } else {
                            line = line.replace("%status%", disabledStatus);
                        }
                    }
                }
                lore.add(ColorUtil.color(line));
            }
            meta.setLore(lore);
            item.setItemMeta(meta);
        }
        return item;
    }
}
