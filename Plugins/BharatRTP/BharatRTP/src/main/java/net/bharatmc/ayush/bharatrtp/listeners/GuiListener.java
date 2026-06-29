package net.bharatmc.ayush.bharatrtp.listeners;

import net.bharatmc.ayush.bharatrtp.BharatRTP;
import net.bharatmc.ayush.bharatrtp.managers.Zone;
import net.bharatmc.ayush.bharatrtp.utils.ColorUtil;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.InventoryView;

import java.util.Map;

public class GuiListener implements Listener {
    private final BharatRTP plugin;

    public GuiListener(BharatRTP plugin) {
        this.plugin = plugin;
    }

    private final Map<java.util.UUID, String> pendingQueueZones = new java.util.HashMap<>();

    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        if (!(event.getWhoClicked() instanceof Player player)) return;
        if (event.getCurrentItem() == null) return;

        InventoryView view = event.getView();
        String currentTitle = view.getTitle();

        String rtpTitle = getGuiTitle("rtp-gui", "&8» &bSelect Realm");
        String queueTitle = getGuiTitle("queue-gui", "&8RTP Queue Selection");
        String confirmTitle = getGuiTitle("confirmation-gui", "&8RTP Queue - Confirmation");

        if (currentTitle.equals(rtpTitle)) {
            event.setCancelled(true);
            handleRtpGuiClick(player, event.getSlot());
        } else if (currentTitle.equals(queueTitle)) {
            event.setCancelled(true);
            handleQueueGuiClick(player, event.getSlot());
        } else if (currentTitle.equals(confirmTitle)) {
            event.setCancelled(true);
            handleConfirmGuiClick(player, event.getSlot());
        }
    }

    private String getGuiTitle(String section, String def) {
        ConfigurationSection config = plugin.getConfigManager().getGui().getConfigurationSection(section);
        if (config == null) return ColorUtil.color(def);
        return ColorUtil.color(config.getString("title", def));
    }

    private void handleRtpGuiClick(Player player, int slot) {
        ConfigurationSection items = plugin.getConfigManager().getGui().getConfigurationSection("rtp-gui.items");
        if (items == null) return;

        for (String key : items.getKeys(false)) {
            ConfigurationSection itemConfig = items.getConfigurationSection(key);
            if (itemConfig != null && itemConfig.getInt("slot") == slot) {
                String zoneId = itemConfig.getString("zone");
                Zone zone = plugin.getZoneManager().getZone(zoneId);
                
                if (zone == null) {
                    plugin.getMessageUtil().sendMessage(player, "invalid-zone");
                    return;
                }

                if (!zone.rtpEnabled() && !player.hasPermission("bharatrtp.bypass." + zoneId)) {
                    plugin.getMessageUtil().sendMessage(player, "zone-disabled");
                    player.closeInventory();
                    return;
                }

                String sound = plugin.getConfigManager().getConfig().getString("effects.gui-click-sound");
                if (sound != null && !sound.isEmpty()) {
                    try { player.playSound(player.getLocation(), org.bukkit.Sound.valueOf(sound), 1f, 1f); } catch (Exception ignored) {}
                }

                player.closeInventory();
                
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

                // 1. Check custom radius range
                int[] radiusRange = plugin.getTeleportManager().getRadiusRange(player, zone);
                boolean isCustomRadius = (radiusRange[0] != zone.minRadius() || radiusRange[1] != zone.maxRadius());

                // Try pre-cached location first if they use the default zone radius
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
                return;
            }
        }
    }



    private void handleQueueGuiClick(Player player, int slot) {
        ConfigurationSection closeBtn = plugin.getConfigManager().getGui().getConfigurationSection("queue-gui.close-button");
        if (closeBtn != null && closeBtn.getBoolean("enabled", true) && slot == closeBtn.getInt("slot", 26)) {
            player.closeInventory();
            return;
        }

        ConfigurationSection items = plugin.getConfigManager().getGui().getConfigurationSection("queue-gui.items");
        if (items == null) return;

        for (String key : items.getKeys(false)) {
            ConfigurationSection itemConfig = items.getConfigurationSection(key);
            if (itemConfig != null && itemConfig.getInt("slot") == slot) {
                String zoneId = itemConfig.getString("zone");
                Zone zone = plugin.getZoneManager().getZone(zoneId);
                
                if (zone == null) {
                    plugin.getMessageUtil().sendMessage(player, "invalid-zone");
                    return;
                }

                if (!zone.queueEnabled() && !player.hasPermission("bharatrtp.bypass." + zoneId)) {
                    plugin.getMessageUtil().sendMessage(player, "zone-disabled");
                    player.closeInventory();
                    return;
                }

                pendingQueueZones.put(player.getUniqueId(), zoneId);
                plugin.getGuiManager().openConfirmationGui(player, zone);
                return;
            }
        }
    }

    private void handleConfirmGuiClick(Player player, int slot) {
        ConfigurationSection confirm = plugin.getConfigManager().getGui().getConfigurationSection("confirmation-gui.confirm");
        ConfigurationSection cancel = plugin.getConfigManager().getGui().getConfigurationSection("confirmation-gui.cancel");

        if (confirm != null && slot == confirm.getInt("slot", 11)) {
            String zoneId = pendingQueueZones.remove(player.getUniqueId());
            player.closeInventory();
            
            if (zoneId != null) {
                Zone zone = plugin.getZoneManager().getZone(zoneId);
                if (zone != null) {
                    plugin.getMatchmakingManager().joinQueue(player, zone);
                }
            }
        } else if (cancel != null && slot == cancel.getInt("slot", 15)) {
            pendingQueueZones.remove(player.getUniqueId());
            plugin.getGuiManager().openQueueGui(player); // Go back to Queue GUI
        }
    }
}
