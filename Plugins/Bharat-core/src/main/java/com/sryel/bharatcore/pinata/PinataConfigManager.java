package com.sryel.bharatcore.pinata;

import com.sryel.bharatcore.BharatCore;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class PinataConfigManager {

    private final BharatCore plugin;
    private FileConfiguration config;
    private File configFile;

    public PinataConfigManager(BharatCore plugin) {
        this.plugin = plugin;
        saveDefaultConfig();
        reloadConfig();
    }

    public void reloadConfig() {
        if (configFile == null) {
            configFile = new File(plugin.getDataFolder(), "vote.yml");
            if (!configFile.exists()) {
                File legacy = new File(plugin.getDataFolder(), "pinata.yml");
                if (legacy.exists()) {
                    configFile = legacy;
                }
            }
        }
        config = YamlConfiguration.loadConfiguration(configFile);
    }

    public FileConfiguration getConfig() {
        if (config == null) {
            reloadConfig();
        }
        return config;
    }

    public void saveDefaultConfig() {
        if (configFile == null) {
            configFile = new File(plugin.getDataFolder(), "vote.yml");
            if (!configFile.exists()) {
                File legacy = new File(plugin.getDataFolder(), "pinata.yml");
                if (legacy.exists()) {
                    configFile = legacy;
                } else {
                    plugin.saveResource("vote.yml", false);
                }
            }
        }
    }

    public boolean isEnabled() {
        return getConfig().getBoolean("pinata.enabled", true);
    }

    public void toggleEnabled() {
        boolean current = isEnabled();
        getConfig().set("pinata.enabled", !current);
        saveConfig();
    }

    public int getRadius() {
        return getConfig().getInt("pinata.arena.radius", 0);
    }

    public void setRadius(int radius) {
        getConfig().set("pinata.arena.radius", radius);
        saveConfig();
    }

    public String getPinataName() {
        return ChatColor.translateAlternateColorCodes('&', getConfig().getString("pinata.name", "&d&lPARTY PIÑATA"));
    }

    public void setPos1(Location loc) {
        getConfig().set("pinata.arena.world", loc.getWorld().getName());
        getConfig().set("pinata.arena.pos1.x", loc.getBlockX());
        getConfig().set("pinata.arena.pos1.y", loc.getBlockY());
        getConfig().set("pinata.arena.pos1.z", loc.getBlockZ());
        saveConfig();
    }

    public void setPos2(Location loc) {
        getConfig().set("pinata.arena.world", loc.getWorld().getName());
        getConfig().set("pinata.arena.pos2.x", loc.getBlockX());
        getConfig().set("pinata.arena.pos2.y", loc.getBlockY());
        getConfig().set("pinata.arena.pos2.z", loc.getBlockZ());
        saveConfig();
    }

    public Location getPos1() {
        if (!getConfig().contains("pinata.arena.pos1.x")) return null;
        World world = Bukkit.getWorld(getConfig().getString("pinata.arena.world", "world"));
        if (world == null) return null;
        return new Location(world,
                getConfig().getInt("pinata.arena.pos1.x"),
                getConfig().getInt("pinata.arena.pos1.y"),
                getConfig().getInt("pinata.arena.pos1.z"));
    }

    public Location getPos2() {
        if (!getConfig().contains("pinata.arena.pos2.x")) return null;
        World world = Bukkit.getWorld(getConfig().getString("pinata.arena.world", "world"));
        if (world == null) return null;
        return new Location(world,
                getConfig().getInt("pinata.arena.pos2.x"),
                getConfig().getInt("pinata.arena.pos2.y"),
                getConfig().getInt("pinata.arena.pos2.z"));
    }

    private void saveConfig() {
        try {
            getConfig().save(configFile);
        } catch (IOException e) {
            plugin.getLogger().severe("Could not save pinata.yml: " + e.getMessage());
        }
    }

    public String getSpawnBroadcastMessage() {
        return ChatColor.translateAlternateColorCodes('&', getConfig().getString("pinata.broadcasts.spawn", "&d[Piñata] &fThe Party Piñata has spawned at the Arena!"));
    }

    public String getDeathBroadcastMessage(String killerName) {
        String msg = getConfig().getString("pinata.broadcasts.death", "&d[Piñata] &fThe Party Piñata was defeated by &e%killer%&f!");
        return ChatColor.translateAlternateColorCodes('&', msg.replace("%killer%", killerName));
    }

    public int getMaxHits() {
        return getConfig().getInt("pinata.max_hits", 500);
    }

    public String getHitSound() {
        return getConfig().getString("pinata.sounds.hit", "ENTITY_LLAMA_SPIT");
    }

    public float getHitVolume() {
        return (float) getConfig().getDouble("pinata.sounds.volume", 1.0);
    }

    public float getHitPitch() {
        return (float) getConfig().getDouble("pinata.sounds.pitch", 1.5);
    }

    public String getScrollName(String tier) {
        return ChatColor.translateAlternateColorCodes('&', getConfig().getString("pinata.scrolls." + tier + ".name", "&f&lQuest Scroll"));
    }

    public List<String> getQuests(String tier) {
        return getConfig().getStringList("pinata.quests." + tier);
    }

    public int getLootChance(String type) {
        if (type.equals("empty")) return getConfig().getInt("pinata.loot.empty_chance", 40);
        if (type.equals("quest_scroll")) return getConfig().getInt("pinata.loot.quest_scroll_chance", 20);
        return getConfig().getInt("pinata.loot." + type + ".chance", 0);
    }

    public int getLootCashMin() {
        return getConfig().getInt("pinata.loot.cash.min", 5000);
    }

    public int getLootCashMax() {
        return getConfig().getInt("pinata.loot.cash.max", 10000);
    }

    public List<Integer> getLootShardsAmounts() {
        return getConfig().getIntegerList("pinata.loot.shards.amounts");
    }

    public List<Integer> getLootCoinsAmounts() {
        return getConfig().getIntegerList("pinata.loot.coins.amounts");
    }
}
