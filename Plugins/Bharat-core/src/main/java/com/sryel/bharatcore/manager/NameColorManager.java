package com.sryel.bharatcore.manager;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.SchedulerUtil;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.permissions.Permission;
import org.bukkit.permissions.PermissionDefault;
import org.bukkit.configuration.ConfigurationSection;


public class NameColorManager {
    private final BharatCore plugin;


    public NameColorManager(BharatCore plugin) {
        this.plugin = plugin;
        discoverPermissions();
    }


    public void equip(UUID uuid, String colorId) {
        com.sryel.bharatcore.model.PlayerProfile profile = plugin.getProfileManager().getProfile(uuid);
        if (profile != null) {
            profile.setEquippedNameColor(colorId);
        }
    }

    public void unequip(UUID uuid) {
        com.sryel.bharatcore.model.PlayerProfile profile = plugin.getProfileManager().getProfile(uuid);
        if (profile != null) {
            profile.setEquippedNameColor(null);
        }
    }

    public String getEquipped(UUID uuid) {
        com.sryel.bharatcore.model.PlayerProfile profile = plugin.getProfileManager().getProfile(uuid);
        return profile != null ? profile.getEquippedNameColor() : null;
    }

    private void discoverPermissions() {
        YamlConfiguration cfg = plugin.getConfigManager().nameColorMenuConfig;
        if (cfg == null) return;

        ConfigurationSection section = cfg.getConfigurationSection("name-colors");
        if (section == null) return;

        for (String id : section.getKeys(false)) {
            String perm = "bharatcore.namecolor." + id;
            if (Bukkit.getPluginManager().getPermission(perm) == null) {
                Bukkit.getPluginManager().addPermission(new Permission(perm, PermissionDefault.OP));
            }
        }
    }
}
