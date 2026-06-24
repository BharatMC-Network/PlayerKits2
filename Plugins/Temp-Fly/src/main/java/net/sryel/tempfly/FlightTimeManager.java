package net.sryel.tempfly;

import org.bukkit.Bukkit;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.permissions.PermissionAttachmentInfo;

import java.io.File;
import java.io.IOException;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class FlightTimeManager {

    private final TempFly plugin;
    private final File file;
    private FileConfiguration data;

    private boolean limitsEnabled;
    private int defaultLimit;
    private String resetMode;
    private String resetTimeStr;
    private ZoneId timezone;

    // UUID -> Seconds used TODAY
    private final Map<UUID, Long> dailyUsage = new HashMap<>();
    // UUID -> Timestamp of first flight (for rolling-24h) or last reset date (for daily-at)
    private final Map<UUID, String> lastResetMark = new HashMap<>();

    public FlightTimeManager(TempFly plugin) {
        this.plugin = plugin;
        this.file = new File(plugin.getDataFolder(), "flytime.yml");
    }

    public void load() {
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        data = YamlConfiguration.loadConfiguration(file);
        
        // Load settings from main config
        limitsEnabled = plugin.getConfig().getBoolean("flight-time-limits.enabled", true);
        defaultLimit = plugin.getConfig().getInt("flight-time-limits.default-limit", 1800);
        resetMode = plugin.getConfig().getString("flight-time-limits.reset-mode", "daily-at");
        resetTimeStr = plugin.getConfig().getString("flight-time-limits.reset-time", "00:00");
        
        String tzStr = plugin.getConfig().getString("flight-time-limits.reset-timezone", "Asia/Kolkata");
        try {
            timezone = ZoneId.of(tzStr);
        } catch (Exception e) {
            plugin.getLogger().warning("Invalid timezone: " + tzStr + ". Falling back to UTC.");
            timezone = ZoneId.of("UTC");
        }

        // Load data from file
        dailyUsage.clear();
        lastResetMark.clear();
        if (data.getConfigurationSection("players") != null) {
            for (String key : data.getConfigurationSection("players").getKeys(false)) {
                UUID uuid = UUID.fromString(key);
                dailyUsage.put(uuid, data.getLong("players." + key + ".usage"));
                lastResetMark.put(uuid, data.getString("players." + key + ".reset-mark"));
            }
        }
    }

    public void shutdown() {
        save();
    }

    public void save() {
        for (Map.Entry<UUID, Long> entry : dailyUsage.entrySet()) {
            String key = entry.getKey().toString();
            data.set("players." + key + ".usage", entry.getValue());
            data.set("players." + key + ".reset-mark", lastResetMark.get(entry.getKey()));
        }
        try {
            data.save(file);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void onPlayerQuit(Player p) {
        save();
    }

    private void checkReset(Player p) {
        UUID uuid = p.getUniqueId();
        ZonedDateTime now = ZonedDateTime.now(timezone);
        String currentMark;

        if (resetMode.equalsIgnoreCase("daily-at")) {
            // Mark is the "date" of the last reset the player experienced
            // If they haven't reset today, and it's past the reset time, reset.
            LocalTime resetTime = LocalTime.parse(resetTimeStr);
            ZonedDateTime lastResetTime = now.with(resetTime);
            if (now.isBefore(lastResetTime)) {
                lastResetTime = lastResetTime.minusDays(1);
            }
            currentMark = lastResetTime.toLocalDate().toString();
            
            String savedMark = lastResetMark.get(uuid);
            if (savedMark == null || !savedMark.equals(currentMark)) {
                resetPlayer(uuid);
                lastResetMark.put(uuid, currentMark);
            }
        } else {
            // rolling-24h
            // Mark is the timestamp of the first flight of the 24h cycle
            String savedMark = lastResetMark.get(uuid);
            if (savedMark == null) {
                lastResetMark.put(uuid, now.toString());
            } else {
                ZonedDateTime firstFlight = ZonedDateTime.parse(savedMark);
                if (now.isAfter(firstFlight.plusHours(24))) {
                    resetPlayer(uuid);
                    lastResetMark.put(uuid, now.toString());
                }
            }
        }
    }

    public void resetPlayer(UUID uuid) {
        dailyUsage.put(uuid, 0L);
    }

    public void resetAll() {
        dailyUsage.clear();
        lastResetMark.clear();
        save();
    }

    public boolean hasTimeRemaining(Player p) {
        if (!limitsEnabled || p.hasPermission("tempfly.time.unlimited") || p.hasPermission("tempfly.admin"))
            return true;
        checkReset(p);
        return getRemainingSeconds(p) > 0;
    }

    public long getRemainingSeconds(Player p) {
        int limit = getLimit(p);
        if (limit < 0) return Long.MAX_VALUE;
        
        long used = dailyUsage.getOrDefault(p.getUniqueId(), 0L);
        return Math.max(0, limit - used);
    }

    public long getElapsedSeconds(UUID uuid) {
        return dailyUsage.getOrDefault(uuid, 0L);
    }

    public int getLimit(Player p) {
        if (p.hasPermission("tempfly.time.unlimited") || p.hasPermission("tempfly.admin"))
            return -1;
        
        int max = -1;
        boolean found = false;
        for (PermissionAttachmentInfo pai : p.getEffectivePermissions()) {
            String perm = pai.getPermission().toLowerCase();
            if (perm.startsWith("tempfly.time.")) {
                try {
                    String val = perm.replace("tempfly.time.", "");
                    int limit = Integer.parseInt(val);
                    if (limit > max) max = limit;
                    found = true;
                } catch (NumberFormatException ignored) {}
            }
        }
        return found ? max : defaultLimit;
    }

    public void addTime(UUID uuid, long seconds) {
        long current = dailyUsage.getOrDefault(uuid, 0L);
        // "Adding time" in a daily limit context means reducing the "used" amount
        dailyUsage.put(uuid, Math.max(0, current - seconds));
    }

    public void tick(Player p) {
        UUID uuid = p.getUniqueId();
        dailyUsage.put(uuid, dailyUsage.getOrDefault(uuid, 0L) + 1);
    }

    public void onFlightStart(Player p) {
        checkReset(p);
    }

    public void onFlightStop(Player p) {
        // Nothing needed here now
    }

    public boolean isLimitsEnabled() {
        return limitsEnabled;
    }
}
