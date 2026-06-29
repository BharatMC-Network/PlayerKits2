package net.bharatmc.ayush.bharatrtp.managers;

import net.bharatmc.ayush.bharatrtp.BharatRTP;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class CooldownManager {
    private final BharatRTP plugin;
    private final Map<UUID, Long> cooldowns = new ConcurrentHashMap<>();

    public CooldownManager(BharatRTP plugin) {
        this.plugin = plugin;
    }

    public void setCooldown(Player player) {
        long cooldownSeconds = getPlayerCooldown(player);
        if (cooldownSeconds > 0) {
            cooldowns.put(player.getUniqueId(), System.currentTimeMillis() + (cooldownSeconds * 1000));
        }
    }

    public boolean isOnCooldown(Player player) {
        if (!cooldowns.containsKey(player.getUniqueId())) return false;
        if (System.currentTimeMillis() > cooldowns.get(player.getUniqueId())) {
            cooldowns.remove(player.getUniqueId());
            return false;
        }
        return true;
    }

    public long getRemainingCooldown(Player player) {
        if (!isOnCooldown(player)) return 0;
        return (cooldowns.get(player.getUniqueId()) - System.currentTimeMillis()) / 1000;
    }

    private long getPlayerCooldown(Player player) {
        ConfigurationSection cdSection = plugin.getConfigManager().getConfig().getConfigurationSection("cooldowns");
        if (cdSection == null) return 60; // fallback

        // Check for custom group permissions (e.g., bharatrtp.cooldown.mvip)
        for (String group : cdSection.getKeys(false)) {
            if (group.equalsIgnoreCase("default")) continue;
            
            if (player.hasPermission("bharatrtp.cooldown." + group)) {
                return cdSection.getLong(group);
            }
        }
        
        // Fallback to default
        return cdSection.getLong("default", 60);
    }
}
