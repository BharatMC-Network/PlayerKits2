package com.sryel.bharatcore.manager;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.SchedulerUtil;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.permissions.Permission;
import org.bukkit.permissions.PermissionDefault;
import org.bukkit.configuration.ConfigurationSection;


public class ChatColorManager {

    private final BharatCore plugin;

    public ChatColorManager(BharatCore plugin) {
        this.plugin = plugin;
        discoverPermissions();
    }

    public String getEquipped(UUID uuid) {
        com.sryel.bharatcore.model.PlayerProfile profile = plugin.getProfileManager().getProfile(uuid);
        return profile != null ? profile.getEquippedChatColor() : null;
    }

    public void equip(UUID uuid, String colorId) {
        com.sryel.bharatcore.model.PlayerProfile profile = plugin.getProfileManager().getProfile(uuid);
        if (profile != null) {
            profile.setEquippedChatColor(colorId);
        }
    }

    public void unequip(UUID uuid) {
        com.sryel.bharatcore.model.PlayerProfile profile = plugin.getProfileManager().getProfile(uuid);
        if (profile != null) {
            profile.setEquippedChatColor(null);
        }
    }

    public boolean hasUnlocked(UUID uuid, String colorId) {
        com.sryel.bharatcore.model.PlayerProfile profile = plugin.getProfileManager().getProfile(uuid);
        return profile != null && profile.getUnlockedChatColors().contains(colorId);
    }

    public void unlockColor(UUID uuid, String colorId) {
        com.sryel.bharatcore.model.PlayerProfile profile = plugin.getProfileManager().getProfile(uuid);
        if (profile != null && !profile.getUnlockedChatColors().contains(colorId)) {
            profile.addUnlockedChatColor(colorId);
            plugin.getProfileManager().saveProfile(profile);
        }
    }

    private void discoverPermissions() {
        YamlConfiguration cfg = plugin.getConfigManager().chatColorMenuConfig;
        if (cfg == null) return;

        registerFromSection(cfg.getConfigurationSection("solid-colors"), "bharatcore.chatcolor.solid.");
        registerFromSection(cfg.getConfigurationSection("gradients"), "bharatcore.chatcolor.gradient.");
    }

    private void registerFromSection(ConfigurationSection section, String prefix) {
        if (section == null) return;
        for (String id : section.getKeys(false)) {
            String perm = prefix + id;
            if (Bukkit.getPluginManager().getPermission(perm) == null) {
                Bukkit.getPluginManager().addPermission(new Permission(perm, PermissionDefault.OP));
            }
        }
    }
}
