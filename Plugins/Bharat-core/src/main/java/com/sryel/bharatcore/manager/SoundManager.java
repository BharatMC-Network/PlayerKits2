package com.sryel.bharatcore.manager;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import org.bukkit.Location;
import org.bukkit.Sound;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;

/**
 * High-performance, centralized sound manager for BharatCore.
 * Supports hot-reloading, global disable toggle, and per-event sound tuning.
 */
public class SoundManager {

    public static class SoundEntry {
        private final boolean enabled;
        private final Sound sound;
        private final String rawSoundName;
        private final float volume;
        private final float pitch;

        public SoundEntry(boolean enabled, Sound sound, String rawSoundName, float volume, float pitch) {
            this.enabled = enabled;
            this.sound = sound;
            this.rawSoundName = rawSoundName;
            this.volume = volume;
            this.pitch = pitch;
        }

        public boolean isEnabled() {
            return enabled;
        }

        public Sound getSound() {
            return sound;
        }

        public String getRawSoundName() {
            return rawSoundName;
        }

        public float getVolume() {
            return volume;
        }

        public float getPitch() {
            return pitch;
        }
    }

    private static final Map<String, SoundEntry> CACHE = new ConcurrentHashMap<>();
    private static boolean globalEnabled = true;
    private static File configFile;
    private static FileConfiguration config;

    /**
     * Initializes or reloads the sounds.yml configuration.
     */
    public static void init(BharatCore plugin) {
        CACHE.clear();
        try {
            if (configFile == null) {
                configFile = new File(plugin.getDataFolder(), "sounds.yml");
            }

            if (!configFile.exists()) {
                plugin.saveResource("sounds.yml", false);
            }

            config = YamlConfiguration.loadConfiguration(configFile);

            // Merge defaults from jar if new keys were added
            InputStream defStream = plugin.getResource("sounds.yml");
            if (defStream != null) {
                try (InputStreamReader reader = new InputStreamReader(defStream, StandardCharsets.UTF_8)) {
                    YamlConfiguration defConfig = YamlConfiguration.loadConfiguration(reader);
                    config.setDefaults(defConfig);
                }
            }

            globalEnabled = config.getBoolean("enabled", true);
            cacheCategory("", config);

            plugin.getLogger().info("[SoundManager] Loaded " + CACHE.size() + " sound entries. Global sounds enabled: " + globalEnabled);
        } catch (Exception e) {
            plugin.getLogger().log(Level.SEVERE, "[SoundManager] Failed to load sounds.yml", e);
        }
    }

    private static void cacheCategory(String prefix, ConfigurationSection section) {
        if (section == null) return;

        for (String key : section.getKeys(false)) {
            if ("enabled".equals(key) && prefix.isEmpty()) {
                continue;
            }

            String fullPath = prefix.isEmpty() ? key : prefix + "." + key;
            if (section.isConfigurationSection(key)) {
                ConfigurationSection sub = section.getConfigurationSection(key);
                if (sub != null && sub.contains("sound")) {
                    boolean enabled = sub.getBoolean("enabled", true);
                    String soundName = sub.getString("sound", "");
                    float volume = (float) sub.getDouble("volume", 1.0);
                    float pitch = (float) sub.getDouble("pitch", 1.0);

                    Sound parsedSound = CC.getSound(soundName, null);
                    CACHE.put(fullPath.toLowerCase(), new SoundEntry(enabled, parsedSound, soundName, volume, pitch));
                } else {
                    cacheCategory(fullPath, sub);
                }
            }
        }
    }

    /**
     * Dispatches a sound event by its configuration path (e.g., "chat.mention", "gui.click").
     */
    public static void play(Player player, String path) {
        if (!globalEnabled || player == null || !player.isOnline()) return;

        SoundEntry entry = CACHE.get(path.toLowerCase());
        if (entry == null || !entry.isEnabled()) return;

        Location loc = player.getLocation();
        if (entry.getSound() != null) {
            player.playSound(loc, entry.getSound(), entry.getVolume(), entry.getPitch());
        } else if (entry.getRawSoundName() != null && !entry.getRawSoundName().isEmpty()) {
            player.playSound(loc, entry.getRawSoundName(), entry.getVolume(), entry.getPitch());
        }
    }

    /**
     * Plays a sound event to a player at a specific location.
     */
    public static void play(Player player, Location loc, String path) {
        if (!globalEnabled || player == null || !player.isOnline()) return;

        SoundEntry entry = CACHE.get(path.toLowerCase());
        if (entry == null || !entry.isEnabled()) return;

        Location targetLoc = (loc != null) ? loc : player.getLocation();
        if (entry.getSound() != null) {
            player.playSound(targetLoc, entry.getSound(), entry.getVolume(), entry.getPitch());
        } else if (entry.getRawSoundName() != null && !entry.getRawSoundName().isEmpty()) {
            player.playSound(targetLoc, entry.getRawSoundName(), entry.getVolume(), entry.getPitch());
        }
    }

    /**
     * Broadcasts a sound event to all players within world or server.
     */
    public static void broadcast(String path) {
        if (!globalEnabled) return;
        SoundEntry entry = CACHE.get(path.toLowerCase());
        if (entry == null || !entry.isEnabled()) return;

        for (Player p : org.bukkit.Bukkit.getOnlinePlayers()) {
            play(p, path);
        }
    }

    public static boolean isGlobalEnabled() {
        return globalEnabled;
    }
}
