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


public class TagsManager {
    private final BharatCore plugin;


    public TagsManager(BharatCore plugin) {
        this.plugin = plugin;
        discoverPermissions();
    }


    public void equip(UUID uuid, String tagId) {
        com.sryel.bharatcore.model.PlayerProfile profile = plugin.getProfileManager().getProfile(uuid);
        if (profile != null) {
            profile.setEquippedTag(tagId);
        }
    }

    public void unequip(UUID uuid) {
        com.sryel.bharatcore.model.PlayerProfile profile = plugin.getProfileManager().getProfile(uuid);
        if (profile != null) {
            profile.setEquippedTag(null);
        }
    }

    public String getEquipped(UUID uuid) {
        com.sryel.bharatcore.model.PlayerProfile profile = plugin.getProfileManager().getProfile(uuid);
        return profile != null ? profile.getEquippedTag() : null;
    }

    private void discoverPermissions() {
        YamlConfiguration cfg = plugin.getConfigManager().tagsMenuConfig;
        if (cfg == null) return;

        ConfigurationSection section = cfg.getConfigurationSection("tags");
        if (section == null) return;

        for (String id : section.getKeys(false)) {
            String perm = "bharatcore.tag." + id;
            if (Bukkit.getPluginManager().getPermission(perm) == null) {
                Bukkit.getPluginManager().addPermission(new Permission(perm, PermissionDefault.OP));
            }
        }
    }
}
