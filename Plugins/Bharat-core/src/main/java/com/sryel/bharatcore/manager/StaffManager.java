package com.sryel.bharatcore.manager;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import com.sryel.bharatcore.utils.SchedulerUtil;
import org.bukkit.Bukkit;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

import java.io.File;
import java.io.IOException;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class StaffManager {

    private final BharatCore plugin;
    private final Set<UUID> vanishedPlayers = ConcurrentHashMap.newKeySet();
    private final String seeVanishPerm = "bharatcore.staff.seevanish";
    private final File dataFile;
    private final Object saveLock = new Object();

    public StaffManager(BharatCore plugin) {
        this.plugin = plugin;
        this.dataFile = new File(plugin.getDataFolder(), "data/vanish.yml");
        loadData();
        startVanishTask();
    }

    private void startVanishTask() {
        plugin.activeTasks.add(SchedulerUtil.runGlobalTimer(() -> {
            String abMsg = plugin.getConfig().getString("staff-settings.vanish-actionbar", "<color:#22deff>ＶＡＮＩＳＨＥＤ <color:#666666>• <gray>You are currently hidden");
            for (UUID uuid : vanishedPlayers) {
                Player p = Bukkit.getPlayer(uuid);
                if (p != null && p.isOnline()) {
                    p.sendActionBar(CC.parseMixed(abMsg));
                }
            }
        }, 100L, 40L)); // Every 2 seconds
    }

    private void loadData() {
        synchronized (saveLock) {
            if (!dataFile.exists()) {
                dataFile.getParentFile().mkdirs();
                try {
                    dataFile.createNewFile();
                } catch (IOException e) {
                    plugin.getLogger().warning("Could not create vanish.yml.");
                }
            }
            YamlConfiguration cfg = YamlConfiguration.loadConfiguration(dataFile);
            if (cfg.contains("vanished")) {
                for (String s : cfg.getStringList("vanished")) {
                    try {
                        vanishedPlayers.add(UUID.fromString(s));
                    } catch (IllegalArgumentException ignored) {}
                }
            }
        }
    }

    public void saveData() {
        // Asynchronous save to protect main thread performance
        SchedulerUtil.runAsync(() -> {
            synchronized (saveLock) {
                YamlConfiguration cfg = new YamlConfiguration();
                cfg.set("vanished", vanishedPlayers.stream().map(UUID::toString).toList());
                try {
                    cfg.save(dataFile);
                } catch (IOException e) {
                    plugin.getLogger().warning("Could not save vanish.yml.");
                }
            }
        });
    }

    public void saveDataSync() {
        synchronized (saveLock) {
            YamlConfiguration cfg = new YamlConfiguration();
            cfg.set("vanished", vanishedPlayers.stream().map(UUID::toString).toList());
            try {
                cfg.save(dataFile);
            } catch (IOException e) {
                plugin.getLogger().warning("Could not save vanish.yml.");
            }
        }
    }

    public void setVanishState(UUID uuid, boolean vanish) {
        if (vanish) {
            vanishedPlayers.add(uuid);
            Player player = Bukkit.getPlayer(uuid);
            if (player != null && player.isOnline()) {
                player.setMetadata("vanished", new org.bukkit.metadata.FixedMetadataValue(plugin, true));
                for (Player online : Bukkit.getOnlinePlayers()) {
                    if (!online.hasPermission(seeVanishPerm) && !online.equals(player)) {
                        online.hidePlayer(plugin, player);
                    }
                }
            }
        } else {
            vanishedPlayers.remove(uuid);
            Player player = Bukkit.getPlayer(uuid);
            if (player != null && player.isOnline()) {
                player.removeMetadata("vanished", plugin);
                for (Player online : Bukkit.getOnlinePlayers()) {
                    online.showPlayer(plugin, player);
                }
            }
        }
        saveData();
    }

    public void setVanish(Player player, boolean vanish) {
        setVanishState(player.getUniqueId(), vanish);
        if (plugin.getConfig().getBoolean("redis.enabled", false)) {
            plugin.getRedisManager().publishMessage("VANISH_SYNC", player.getUniqueId().toString() + ":" + vanish);
        }
    }

    public void handleJoin(Player joiner) {
        // 1. Hide already vanished players from the new person
        for (UUID uuid : vanishedPlayers) {
            Player vanished = Bukkit.getPlayer(uuid);
            if (vanished != null && vanished.isOnline() && !joiner.hasPermission(seeVanishPerm)) {
                joiner.hidePlayer(plugin, vanished);
            }
        }

        // 2. Handle persistent vanish or Auto-Vanish for the joiner
        // "before pushing everyone or old staff to vanish clear this everytime on ijoin"
        // This means we should only vanish them if they actually have permissions now.
        boolean autoVanish = plugin.getConfig().getBoolean("staff-settings.auto-vanish", true);
        boolean isStaff = joiner.hasPermission("bharatcore.staff.vanish") || joiner.hasPermission("bharatcore.admin");

        if (isStaff) {
            // Player is staff, ensure they are vanished if auto-vanish is on or they were already vanished
            if (autoVanish || vanishedPlayers.contains(joiner.getUniqueId())) {
                setVanish(joiner, true);
                String msg = plugin.getConfig().getString("staff-settings.vanish-enabled", "&bVANISH <primary>• <neutral>Vanish <success>Enabled <neutral>(Auto)");
                CC.send(joiner, msg);
            }
        } else {
            // Player is NOT staff, clear their vanish state if it was accidentally persisted
            if (vanishedPlayers.contains(joiner.getUniqueId())) {
                setVanish(joiner, false);
                plugin.getLogger().info("Cleared vanish state for non-staff player: " + joiner.getName());
            }
        }
    }

    public boolean isVanished(UUID uuid) {
        return vanishedPlayers.contains(uuid);
    }

    public void toggleVanish(Player player) {
        boolean newState = !isVanished(player.getUniqueId());
        setVanish(player, newState);
        String msgPath = newState ? "staff-settings.vanish-enabled" : "staff-settings.vanish-disabled";
        String def = newState ? "&bVANISH <primary>• <neutral>Vanish <success>Enabled" : "&bVANISH <primary>• <neutral>Vanish <error>Disabled";
        CC.send(player, plugin.getConfig().getString(msgPath, def));
    }
}
