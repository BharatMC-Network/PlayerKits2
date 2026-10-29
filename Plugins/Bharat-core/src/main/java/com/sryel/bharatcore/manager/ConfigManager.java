package com.sryel.bharatcore.manager;

import com.sryel.bharatcore.BharatCore;
import org.bukkit.Location;


import java.util.HashSet;
import java.util.Set;

import org.bukkit.configuration.file.YamlConfiguration;
import java.io.File;

public class ConfigManager {

    private final BharatCore plugin;
    public Set<String> blockedWords;
    public Set<String> teamForbiddenWords;
    private File locationsFile;
    private YamlConfiguration locationsConfig;
    public Location spawnLocation;
    
    // GUI configs
    public YamlConfiguration tpaMenuConfig;
    public YamlConfiguration homesMenuConfig;
    public YamlConfiguration chatColorMenuConfig;
    public YamlConfiguration tagsMenuConfig;
    public YamlConfiguration nameColorMenuConfig;
    public YamlConfiguration warpsMenuConfig;
    public YamlConfiguration settingsMenuConfig;
    public YamlConfiguration glowMenuConfig;
    public YamlConfiguration shardShopMenuConfig;
    public YamlConfiguration coinShopMenuConfig;
    public YamlConfiguration perksMenuConfig;
    public YamlConfiguration flyPerksMenuConfig;
    public YamlConfiguration godPerksMenuConfig;
    public YamlConfiguration playtimeRewardsConfig;
    public YamlConfiguration antiExploitConfig;
    public YamlConfiguration teamLevelsConfig;
    private YamlConfiguration config;
    
    public java.util.Map<Integer, com.sryel.bharatcore.model.TeamLevel> teamLevels = new java.util.HashMap<>();

    public ConfigManager(BharatCore plugin) {
        this.plugin = plugin;
        loadConfig();
        loadTpaMenuConfig();
        loadHomesMenuConfig();
        loadChatColorMenuConfig();
        loadTagsMenuConfig();
        loadNameColorMenuConfig();
        loadWarpsMenuConfig();
        loadSettingsMenuConfig();
        loadGlowMenuConfig();
        loadShardShopMenuConfig();
        loadCoinShopMenuConfig();
        loadPerksMenuConfig();
        loadFlyPerksMenuConfig();
        loadGodPerksMenuConfig();
        loadPlaytimeConfig();
        loadAntiExploitConfig();
        loadTeamLevelsConfig();
    }

    private void loadConfig() {
        plugin.saveDefaultConfig();

        // Non-destructively auto-merge new default keys from the resource config.yml into the existing config on disk
        File configFile = new File(plugin.getDataFolder(), "config.yml");
        
        // Strict syntax validation before auto-merging to prevent key corruption
        boolean valid = true;
        try {
            YamlConfiguration test = new YamlConfiguration();
            test.load(configFile);
        } catch (Exception e) {
            valid = false;
            plugin.getLogger().severe("config.yml has syntax errors! Skipping autoMerge to prevent file corruption: " + e.getMessage());
        }

        if (valid) {
            autoMerge("config.yml", configFile);
        }
        
        plugin.reloadConfig();

        loadTeamSettings();
        config = (YamlConfiguration) plugin.getConfig();
        blockedWords = new HashSet<>(config.getStringList("chat-settings.anti-swear.blocked-words"));
        whitelistedWords = new HashSet<>(config.getStringList("chat-settings.anti-swear.whitelisted-words"));
        
        loadLocations();
    }

    private void loadLocations() {
        locationsFile = new File(plugin.getDataFolder(), "data/locations.yml");
        if (!locationsFile.exists()) {
            locationsFile.getParentFile().mkdirs();
            try { locationsFile.createNewFile(); } catch (Exception ignored) {}
        }
        locationsConfig = YamlConfiguration.loadConfiguration(locationsFile);
        
        if (locationsConfig.contains("spawn")) {
            String worldName = locationsConfig.getString("spawn.world");
            if (worldName != null) {
                org.bukkit.World world = org.bukkit.Bukkit.getWorld(worldName);
                if (world != null) {
                    spawnLocation = new Location(
                        world,
                        locationsConfig.getDouble("spawn.x"),
                        locationsConfig.getDouble("spawn.y"),
                        locationsConfig.getDouble("spawn.z"),
                        (float) locationsConfig.getDouble("spawn.yaw"),
                        (float) locationsConfig.getDouble("spawn.pitch")
                    );
                }
            }
        }
    }

    public Location getSpawnLocation() {
        if (spawnLocation != null && spawnLocation.getWorld() != null) return spawnLocation;
        
        // Try re-resolving if world was null (late load)
        if (locationsConfig != null && locationsConfig.contains("spawn")) {
            String worldName = locationsConfig.getString("spawn.world");
            if (worldName != null) {
                org.bukkit.World world = org.bukkit.Bukkit.getWorld(worldName);
                if (world != null) {
                    spawnLocation = new Location(
                        world,
                        locationsConfig.getDouble("spawn.x"),
                        locationsConfig.getDouble("spawn.y"),
                        locationsConfig.getDouble("spawn.z"),
                        (float) locationsConfig.getDouble("spawn.yaw"),
                        (float) locationsConfig.getDouble("spawn.pitch")
                    );
                }
            }
        }
        return spawnLocation;
    }

    public void loadTeamSettings() {
        teamForbiddenWords = new HashSet<>(plugin.getConfig().getStringList("team-settings.forbidden-words"));
    }

    private void loadTpaMenuConfig() {
        File file = new File(plugin.getDataFolder(), "menus/tpamenu.yml");
        autoMerge("menus/tpamenu.yml", file);
        tpaMenuConfig = YamlConfiguration.loadConfiguration(file);
    }


    private void loadHomesMenuConfig() {
        File file = new File(plugin.getDataFolder(), "menus/homesmenu.yml");
        autoMerge("menus/homesmenu.yml", file);
        homesMenuConfig = YamlConfiguration.loadConfiguration(file);
    }

    private void loadChatColorMenuConfig() {
        File chatColorFile = new File(plugin.getDataFolder(), "coinshop/chatcolor.yml");
        autoMerge("coinshop/chatcolor.yml", chatColorFile);
        chatColorMenuConfig = YamlConfiguration.loadConfiguration(chatColorFile);
    }

    private void loadTagsMenuConfig() {
        File tagsFile = new File(plugin.getDataFolder(), "coinshop/tags.yml");
        autoMerge("coinshop/tags.yml", tagsFile);
        tagsMenuConfig = YamlConfiguration.loadConfiguration(tagsFile);
    }

    private void loadNameColorMenuConfig() {
        File ncFile = new File(plugin.getDataFolder(), "coinshop/namecolor.yml");
        autoMerge("coinshop/namecolor.yml", ncFile);
        nameColorMenuConfig = YamlConfiguration.loadConfiguration(ncFile);
    }

    private void loadWarpsMenuConfig() {
        File file = new File(plugin.getDataFolder(), "menus/warpsmenu.yml");
        autoMerge("menus/warpsmenu.yml", file);
        warpsMenuConfig = YamlConfiguration.loadConfiguration(file);
    }

    private void loadGlowMenuConfig() {
        File file = new File(plugin.getDataFolder(), "coinshop/glow.yml");
        autoMerge("coinshop/glow.yml", file);
        glowMenuConfig = YamlConfiguration.loadConfiguration(file);
    }

    private void loadSettingsMenuConfig() {
        File file = new File(plugin.getDataFolder(), "menus/settings.yml");
        autoMerge("menus/settings.yml", file);
        settingsMenuConfig = YamlConfiguration.loadConfiguration(file);
        
        if (org.bukkit.Bukkit.getPluginManager().getPlugin("BMCAuction") != null) {
            injectAuctionSettings(file);
        }
    }

    private void injectAuctionSettings(File file) {
        boolean changed = false;
        if (!settingsMenuConfig.contains("settings.auction_fast_buy")) {
            settingsMenuConfig.set("settings.auction_fast_buy.slot", 10);
            settingsMenuConfig.set("settings.auction_fast_buy.material", "GOLD_NUGGET");
            settingsMenuConfig.set("settings.auction_fast_buy.name", "<#7AFB00><bold>Auction Fast Buy");
            settingsMenuConfig.set("settings.auction_fast_buy.lore", java.util.Arrays.asList(
                "<neutral>Toggle whether you want to skip",
                "<neutral>the confirmation menu when buying.",
                "",
                "<neutral>Status: {status}"
            ));
            settingsMenuConfig.set("settings.auction_fast_buy.status-enabled", "<success>ENABLED");
            settingsMenuConfig.set("settings.auction_fast_buy.status-disabled", "<error>DISABLED");
            changed = true;
        }
        if (!settingsMenuConfig.contains("settings.auction_fast_sell")) {
            settingsMenuConfig.set("settings.auction_fast_sell.slot", 19);
            settingsMenuConfig.set("settings.auction_fast_sell.material", "GOLD_INGOT");
            settingsMenuConfig.set("settings.auction_fast_sell.name", "<#7AFB00><bold>Auction Fast Sell");
            settingsMenuConfig.set("settings.auction_fast_sell.lore", java.util.Arrays.asList(
                "<neutral>Toggle whether you want to skip",
                "<neutral>the confirmation menu when selling.",
                "",
                "<neutral>Status: {status}"
            ));
            settingsMenuConfig.set("settings.auction_fast_sell.status-enabled", "<success>ENABLED");
            settingsMenuConfig.set("settings.auction_fast_sell.status-disabled", "<error>DISABLED");
            changed = true;
        }
        
        if (changed) {
            try {
                settingsMenuConfig.save(file);
                plugin.getLogger().info("Injected dynamic Auction settings into menus/settings.yml");
            } catch (Exception e) {
                plugin.getLogger().warning("Failed to save injected Auction settings: " + e.getMessage());
            }
        }
    }

    private void loadShardShopMenuConfig() {
        File file = new File(plugin.getDataFolder(), "menus/shardshop.yml");
        autoMerge("menus/shardshop.yml", file);
        shardShopMenuConfig = YamlConfiguration.loadConfiguration(file);
    }

    private void loadCoinShopMenuConfig() {
        File file = new File(plugin.getDataFolder(), "coinshop/coinshop.yml");
        autoMerge("coinshop/coinshop.yml", file);
        coinShopMenuConfig = YamlConfiguration.loadConfiguration(file);
    }

    private void loadPerksMenuConfig() {
        File file = new File(plugin.getDataFolder(), "coinshop/perks.yml");
        autoMerge("coinshop/perks.yml", file);
        perksMenuConfig = YamlConfiguration.loadConfiguration(file);
    }

    private void loadFlyPerksMenuConfig() {
        File file = new File(plugin.getDataFolder(), "coinshop/flyperks.yml");
        autoMerge("coinshop/flyperks.yml", file);
        flyPerksMenuConfig = YamlConfiguration.loadConfiguration(file);
    }

    private void loadGodPerksMenuConfig() {
        File file = new File(plugin.getDataFolder(), "coinshop/godperks.yml");
        autoMerge("coinshop/godperks.yml", file);
        godPerksMenuConfig = YamlConfiguration.loadConfiguration(file);
    }

    private void loadTeamLevelsConfig() {
        File file = new File(plugin.getDataFolder(), "team-levels.yml");
        autoMerge("team-levels.yml", file);
        teamLevelsConfig = YamlConfiguration.loadConfiguration(file);
        
        teamLevels.clear();
        org.bukkit.configuration.ConfigurationSection section = teamLevelsConfig.getConfigurationSection("levels");
        if (section != null) {
            for (String key : section.getKeys(false)) {
                try {
                    int level = Integer.parseInt(key);
                    int reqPlayerKills = section.getInt(key + ".requirements.player_kills", 0);
                    int reqMobsKilled = section.getInt(key + ".requirements.mobs_killed", 0);
                    int reqBlocksBroken = section.getInt(key + ".requirements.blocks_broken", 0);
                    int costShards = section.getInt(key + ".requirements.cost_shards", 0);
                    int costEco = section.getInt(key + ".requirements.cost_eco", 0);

                    int maxAlliesBonus = section.getInt(key + ".rewards.max_allies_bonus", 0);
                    int maxMembersBonus = section.getInt(key + ".rewards.max_members_bonus", 0);
                    int maxWarpsBonus = section.getInt(key + ".rewards.max_warps_bonus", 0);
                    int maxHomesBonus = section.getInt(key + ".rewards.max_homes_bonus", 0);
                    boolean unlockColors = section.getBoolean(key + ".rewards.unlock_colors", false);
                    double ecoBoostMultiplier = section.getDouble(key + ".rewards.eco_boost_multiplier", 1.0);

                    teamLevels.put(level, new com.sryel.bharatcore.model.TeamLevel(
                            level, reqPlayerKills, reqMobsKilled, reqBlocksBroken, costShards, costEco,
                            maxAlliesBonus, maxMembersBonus, maxWarpsBonus, maxHomesBonus, unlockColors, ecoBoostMultiplier
                    ));
                } catch (NumberFormatException e) {
                    plugin.getLogger().warning("Invalid team level key: " + key);
                }
            }
        }
    }

    /**
     * Auto-merge new default keys from a resource in the JAR into an existing config file on disk.
     * Preserves custom values and dynamic custom nodes (like custom group messages) completely.
     * Copies default documentation comments dynamically using native Bukkit YamlConfiguration API.
     */
    public void autoMerge(String resourcePath, File targetFile) {
        if (!targetFile.exists()) {
            plugin.saveResource(resourcePath, false);
            return;
        }

        try {
            YamlConfiguration currentConfig = YamlConfiguration.loadConfiguration(targetFile);
            java.io.InputStream defaultStream = plugin.getResource(resourcePath);
            if (defaultStream == null) return;

            YamlConfiguration defaultConfig = YamlConfiguration.loadConfiguration(
                new java.io.InputStreamReader(defaultStream, java.nio.charset.StandardCharsets.UTF_8)
            );

            boolean modified = false;
            for (String key : defaultConfig.getKeys(true)) {
                if (!currentConfig.contains(key)) {
                    // Do not copy parent section nodes, only actual leaf values
                    if (!defaultConfig.isConfigurationSection(key)) {
                        currentConfig.set(key, defaultConfig.get(key));
                        // Copy default comments non-destructively using native Spigot API
                        try {
                            java.util.List<String> comments = defaultConfig.getComments(key);
                            if (comments != null && !comments.isEmpty()) {
                                currentConfig.setComments(key, comments);
                            }
                            java.util.List<String> inlineComments = defaultConfig.getInlineComments(key);
                            if (inlineComments != null && !inlineComments.isEmpty()) {
                                currentConfig.setInlineComments(key, inlineComments);
                            }
                        } catch (NoSuchMethodError ignored) {
                            // Fallback for older server APIs
                        }
                        modified = true;
                    }
                }
            }

            if (modified) {
                plugin.getLogger().info("Found missing default keys in " + targetFile.getName() + ". Merging non-destructively...");
                currentConfig.save(targetFile);
                plugin.getLogger().info("Merged missing keys into " + targetFile.getName() + " successfully!");
            }

        } catch (Exception e) {
            plugin.getLogger().severe("Failed to merge missing keys for " + targetFile.getName() + ": " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void setSpawn(Location loc) {
        if (loc == null || loc.getWorld() == null) return;
        
        spawnLocation = loc;
        locationsConfig.set("spawn.world", loc.getWorld().getName());
        locationsConfig.set("spawn.x", loc.getX());
        locationsConfig.set("spawn.y", loc.getY());
        locationsConfig.set("spawn.z", loc.getZ());
        locationsConfig.set("spawn.yaw", loc.getYaw());
        locationsConfig.set("spawn.pitch", loc.getPitch());
        
        try {
            locationsConfig.save(locationsFile);
        } catch (Exception e) {
            plugin.getLogger().warning("Could not save locations.yml!");
        }
        
        plugin.getLogger().info("Spawn location updated in data/locations.yml!");
    }

    /**
     * Reloads all configuration files from disk.
     * Returns null if successful, or the error message if config.yml has syntax errors.
     */
    public String reload() {
        File configFile = new File(plugin.getDataFolder(), "config.yml");
        try {
            YamlConfiguration test = new YamlConfiguration();
            test.load(configFile);
        } catch (Exception e) {
            return e.getMessage();
        }

        plugin.reloadConfig();
        loadConfig();
        loadTpaMenuConfig();
        loadHomesMenuConfig();
        loadChatColorMenuConfig();
        loadTagsMenuConfig();
        loadNameColorMenuConfig();
        loadWarpsMenuConfig();
        loadSettingsMenuConfig();
        loadGlowMenuConfig();
        loadShardShopMenuConfig();
        loadCoinShopMenuConfig();
        loadPerksMenuConfig();
        loadFlyPerksMenuConfig();
        loadGodPerksMenuConfig();
        loadPlaytimeConfig();
        loadAntiExploitConfig();
        loadTeamLevelsConfig();
        
        SoundManager.init(plugin);
        
        if (plugin.getCommandGuardManager() != null) {
            plugin.getCommandGuardManager().reload();
        }

        if (plugin.getCombatManager() != null) {
            plugin.getCombatManager().reload();
        }

        if (plugin.getStoreMessageManager() != null) {
            plugin.getStoreMessageManager().load();
        }

        if (plugin.getStoreModule() != null) {
            plugin.getStoreModule().reload();
        }

        if (plugin.getVoteModule() != null) {
            plugin.getVoteModule().reload();
        }

        if (plugin.getPinataManager() != null) {
            plugin.getPinataManager().getConfigManager().reloadConfig();
            plugin.getPinataManager().precacheItems();
        }
        
        plugin.getLogger().info("All configs reloaded.");
        return null;
    }

    private void loadPlaytimeConfig() {
        if (plugin.isModuleEnabled("playtime")) {
            File file = new File(plugin.getDataFolder(), "playtime-rewards.yml");
            autoMerge("playtime-rewards.yml", file);
            playtimeRewardsConfig = YamlConfiguration.loadConfiguration(file);
        }
    }

    private void loadAntiExploitConfig() {
        File file = new File(plugin.getDataFolder(), "antiexploit.yml");
        autoMerge("antiexploit.yml", file);
        antiExploitConfig = YamlConfiguration.loadConfiguration(file);
    }

    public void addBlockedWord(String word) {
        blockedWords.add(word.toLowerCase());
        saveBlockedWords();
    }

    public void removeBlockedWord(String word) {
        blockedWords.remove(word.toLowerCase());
        saveBlockedWords();
    }

    private void saveBlockedWords() {
        plugin.getConfig().set("chat-settings.anti-swear.blocked-words", new java.util.ArrayList<>(blockedWords));
        plugin.saveConfig();
    }

    public Set<String> whitelistedWords;

    public void addWhitelistedWord(String word) {
        whitelistedWords.add(word.toLowerCase());
        saveWhitelistedWords();
    }

    public void removeWhitelistedWord(String word) {
        whitelistedWords.remove(word.toLowerCase());
        saveWhitelistedWords();
    }

    private void saveWhitelistedWords() {
        plugin.getConfig().set("chat-settings.anti-swear.whitelisted-words", new java.util.ArrayList<>(whitelistedWords));
        plugin.saveConfig();
    }
}
