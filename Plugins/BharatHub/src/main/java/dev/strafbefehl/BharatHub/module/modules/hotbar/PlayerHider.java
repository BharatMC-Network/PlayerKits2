package dev.strafbefehl.BharatHub.module.modules.hotbar;

import dev.strafbefehl.BharatHub.DeluxeHubPlugin;
import dev.strafbefehl.BharatHub.config.ConfigType;
import dev.strafbefehl.BharatHub.module.Module;
import dev.strafbefehl.BharatHub.module.ModuleType;
import dev.strafbefehl.BharatHub.utility.ItemStackBuilder;
import dev.strafbefehl.BharatHub.utility.NamespacedKeys;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

/**
 * Ultra-Lean Player Hider module.
 * - Uses modern hidePlayer API
 * - Persistent toggle state
 */
public class PlayerHider extends Module {

    private final Set<UUID> hidingPlayers = new HashSet<>();
    private ItemStack showItem;
    private ItemStack hideItem;
    private int slot;
    private int cooldown;

    public PlayerHider(DeluxeHubPlugin plugin) {
        super(plugin, ModuleType.PLAYER_HIDER);
    }

    @Override
    public void onEnable() {
        ConfigurationSection config = getPlugin().getConfigManager().getFile(ConfigType.SETTINGS).getConfig().getConfigurationSection("player_hider");
        if (config == null) return;

        slot = config.getInt("slot", 8);
        cooldown = config.getInt("cooldown", 3);
        
        ConfigurationSection showSection = config.getConfigurationSection("show_item");
        if (showSection != null) {
            showItem = ItemStackBuilder.getItemStack(showSection)
                    .addNamespacedKey(NamespacedKeys.Keys.PLAYER_HIDER.get(), PersistentDataType.BOOLEAN, true)
                    .addNamespacedKey(NamespacedKeys.Keys.PLAYER_HIDER_STATE.get(), PersistentDataType.BOOLEAN, true)
                    .build();
        }

        ConfigurationSection hideSection = config.getConfigurationSection("hide_item");
        if (hideSection != null) {
            hideItem = ItemStackBuilder.getItemStack(hideSection)
                    .addNamespacedKey(NamespacedKeys.Keys.PLAYER_HIDER.get(), PersistentDataType.BOOLEAN, true)
                    .addNamespacedKey(NamespacedKeys.Keys.PLAYER_HIDER_STATE.get(), PersistentDataType.BOOLEAN, false)
                    .build();
        }
    }

    @Override
    public void onDisable() {
        hidingPlayers.clear();
    }

    public void toggle(Player player) {
        UUID uuid = player.getUniqueId();
        
        // Add cooldown to prevent spam
        if (!tryCooldown(uuid, dev.strafbefehl.BharatHub.cooldown.CooldownType.PLAYER_HIDER, cooldown * 1000L)) {
            player.sendMessage("§c§lVisibility §8» §7Please wait §b" + getCooldown(uuid, dev.strafbefehl.BharatHub.cooldown.CooldownType.PLAYER_HIDER) + "s §7before toggling again.");
            return;
        }

        if (hidingPlayers.contains(uuid)) {
            // Show players
            hidingPlayers.remove(uuid);
            for (Player other : Bukkit.getOnlinePlayers()) {
                player.showPlayer(getPlugin(), other);
            }
            player.getInventory().setItem(slot, showItem);
            player.sendMessage("§a§lVisibility §8» §fPlayers are now §avisible§f.");
            player.playSound(player.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1f, 1f);
        } else {
            // Hide players
            hidingPlayers.add(uuid);
            for (Player other : Bukkit.getOnlinePlayers()) {
                player.hidePlayer(getPlugin(), other);
            }
            player.getInventory().setItem(slot, hideItem);
            player.sendMessage("§a§lVisibility §8» §fPlayers are now §chidden§f.");
            player.playSound(player.getLocation(), Sound.ENTITY_CHICKEN_EGG, 1f, 1f);
        }
    }

    @EventHandler
    public void onInteract(PlayerInteractEvent event) {
        ItemStack item = event.getItem();
        if (item == null || !item.hasItemMeta()) return;

        if (item.getItemMeta().getPersistentDataContainer().has(NamespacedKeys.Keys.PLAYER_HIDER.get(), PersistentDataType.BOOLEAN)) {
            event.setCancelled(true);
            toggle(event.getPlayer());
        }
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        Player joined = event.getPlayer();
        
        // Hide joined player for everyone who has hider enabled
        for (UUID uuid : hidingPlayers) {
            Player hider = Bukkit.getPlayer(uuid);
            if (hider != null) {
                hider.hidePlayer(getPlugin(), joined);
            }
        }

        // Give the item (Delayed to allow other plugins to give items)
        Bukkit.getScheduler().runTaskLater(getPlugin(), () -> {
            if (joined.isOnline()) {
                joined.getInventory().setItem(slot, showItem);
            }
        }, 1L);
    }

    public boolean isHiding(UUID uuid) {
        return hidingPlayers.contains(uuid);
    }

    public void giveItem(Player player) {
        if (player.isOnline()) {
            player.getInventory().setItem(slot, isHiding(player.getUniqueId()) ? hideItem : showItem);
        }
    }
}
