package net.bharatmc.sync.config;

import net.bharatmc.sync.BharatSync;
// ConfigKeys is in the same package (net.bharatmc.sync.config), so no import needed
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.util.logging.Logger;

/**
 * Configuration Manager
 * Handles plugin configuration loading and validation
 */
public class ConfigManager {

    private final BharatSync plugin;
    private final Logger logger;

    // Configuration values
    private String apiUrl;
    private String apiKey;
    private String serverName;
    private int pollInterval;
    private boolean debugMode;

    // Advanced configuration values
    private int maxCommandsPerPoll;
    private int commandTimeout;
    private String logLevel;
    private boolean logApiRequests;
    private int offlinePlayerTimeout;
    private int maxOfflineJobs;
    private boolean playerNotifications;
    private int httpTimeout;
    private int connectionTimeout;
    private boolean retryFailedRequests;
    private int maxRetryAttempts;
    private boolean validateApiResponses;
    private int rateLimit;
    private boolean enableCommandExecution;
    private boolean enableOfflineHandling;
    private boolean enablePlayerJoin;
    private String language;
    private String messagePrefix;
    private String currencySymbol;
    private java.util.List<String> allowedPlugins;
    
    // Redis configuration
    private boolean redisEnabled;
    private String redisHost;
    private int redisPort;
    private String redisPassword;

    // Notification configuration
    private boolean showFullMessage;
    private int previewLength;
    private boolean enableReminders;
    private java.util.List<Integer> reminderIntervals;
    private int maxReminders;
    private String reminderMessage;

    // Verification configuration
    private boolean requireVerificationForIngameOperations;
    private boolean requireVerificationForWebStorePurchases;
    private boolean autoCreateAccounts;
    private boolean enableIngameReminders;

    // Separate config files
    private FileConfiguration verificationConfig;
    private FileConfiguration coinsConfig;
    private File verificationFile;
    private File coinsFile;

    private void requireKey(FileConfiguration config, String key, File file) {
        if (config == null) {
            throw new IllegalArgumentException(
                    "Config not loaded: " + (file != null ? file.getAbsolutePath() : "(unknown file)"));
        }
        if (!config.contains(key)) {
            throw new IllegalArgumentException("Missing required key '" + key + "' in "
                    + (file != null ? file.getAbsolutePath() : "(unknown file)"));
        }
    }

    public ConfigManager(BharatSync plugin) {
        this.plugin = plugin;
        this.logger = plugin.getLogger();
    }

    /**
     * Load configuration from config.yml
     */
    public void loadConfig() {
        // Save default config if it doesn't exist
        plugin.saveDefaultConfig();

        // Non-destructively auto-merge new default keys from the resource config.yml into the existing config on disk
        autoMerge("config.yml", new File(plugin.getDataFolder(), "config.yml"));

        // Reload config from disk (this is the Bukkit method, not our custom one)
        plugin.reloadConfig();

        FileConfiguration config = plugin.getConfig();

        // Check and handle config version migration
        checkConfigVersion(config);

        // Load configuration values directly from config
        String configApiUrl = config.getString(ConfigKeys.API_URL, "");
        if (configApiUrl != null) {
            configApiUrl = resolveEnvironmentVariables(configApiUrl);
        }
        if (configApiUrl == null || configApiUrl.trim().isEmpty() || configApiUrl.equalsIgnoreCase("auto") || 
            configApiUrl.equalsIgnoreCase("https://api.bharatmc.net") || 
            configApiUrl.equalsIgnoreCase("https://api.bharatmc.net/") ||
            configApiUrl.equalsIgnoreCase("http://api.bharatmc.net") ||
            configApiUrl.equalsIgnoreCase("http://api.bharatmc.net/")) {
            
            // Smart auto-bypass: if redis host is direct IP or unproxied domain, use that on port 8888
            String rHost = config.getString("redis.host", "localhost");
            if (rHost != null) {
                rHost = resolveEnvironmentVariables(rHost);
            }
            if (rHost != null && !rHost.equalsIgnoreCase("localhost") && !rHost.equals("127.0.0.1")) {
                apiUrl = "http://" + rHost + ":8888";
            } else {
                apiUrl = PluginCredentials.baseUrl();
            }
        } else {
            apiUrl = configApiUrl;
        }

        String configApiKey = config.getString(ConfigKeys.API_KEY, "");
        if (configApiKey != null) {
            configApiKey = resolveEnvironmentVariables(configApiKey);
        }
        if (configApiKey == null || configApiKey.trim().isEmpty() || configApiKey.equalsIgnoreCase("auto")) {
            apiKey = PluginCredentials.apiKey();
        } else {
            apiKey = configApiKey;
        }

        serverName = resolveEnvironmentVariables(
                config.getString(ConfigKeys.SERVER_NAME, ConfigKeys.DEFAULT_SERVER_NAME));
        
        pollInterval = Integer.parseInt(resolveEnvironmentVariables(
                config.getString(ConfigKeys.POLL_INTERVAL, String.valueOf(ConfigKeys.DEFAULT_POLL_INTERVAL))));
        
        debugMode = Boolean.parseBoolean(resolveEnvironmentVariables(
                config.getString(ConfigKeys.DEBUG_MODE, String.valueOf(ConfigKeys.DEFAULT_DEBUG_MODE))));

        // Load advanced configuration values
        maxCommandsPerPoll = Integer.parseInt(resolveEnvironmentVariables(
                config.getString(ConfigKeys.MAX_COMMANDS_PER_POLL, String.valueOf(ConfigKeys.DEFAULT_MAX_COMMANDS_PER_POLL))));
        
        commandTimeout = Integer.parseInt(resolveEnvironmentVariables(
                config.getString(ConfigKeys.COMMAND_TIMEOUT, String.valueOf(ConfigKeys.DEFAULT_COMMAND_TIMEOUT))));
        
        logLevel = resolveEnvironmentVariables(config.getString(ConfigKeys.LOG_LEVEL, ConfigKeys.DEFAULT_LOG_LEVEL));
        
        logApiRequests = Boolean.parseBoolean(resolveEnvironmentVariables(
                config.getString(ConfigKeys.LOG_API_REQUESTS, String.valueOf(ConfigKeys.DEFAULT_LOG_API_REQUESTS))));
        
        offlinePlayerTimeout = Integer.parseInt(resolveEnvironmentVariables(
                config.getString(ConfigKeys.OFFLINE_PLAYER_TIMEOUT, String.valueOf(ConfigKeys.DEFAULT_OFFLINE_PLAYER_TIMEOUT))));
        
        maxOfflineJobs = Integer.parseInt(resolveEnvironmentVariables(
                config.getString(ConfigKeys.MAX_OFFLINE_JOBS, String.valueOf(ConfigKeys.DEFAULT_MAX_OFFLINE_JOBS))));
        
        playerNotifications = Boolean.parseBoolean(resolveEnvironmentVariables(
                config.getString(ConfigKeys.PLAYER_NOTIFICATIONS, String.valueOf(ConfigKeys.DEFAULT_PLAYER_NOTIFICATIONS))));

        httpTimeout = config.getInt(ConfigKeys.HTTP_TIMEOUT, ConfigKeys.DEFAULT_HTTP_TIMEOUT);
        connectionTimeout = config.getInt(ConfigKeys.CONNECTION_TIMEOUT, ConfigKeys.DEFAULT_CONNECTION_TIMEOUT);
        retryFailedRequests = config.getBoolean(ConfigKeys.RETRY_FAILED_REQUESTS,
                ConfigKeys.DEFAULT_RETRY_FAILED_REQUESTS);
        maxRetryAttempts = config.getInt(ConfigKeys.MAX_RETRY_ATTEMPTS, ConfigKeys.DEFAULT_MAX_RETRY_ATTEMPTS);
        validateApiResponses = config.getBoolean(ConfigKeys.VALIDATE_API_RESPONSES,
                ConfigKeys.DEFAULT_VALIDATE_API_RESPONSES);
        rateLimit = config.getInt(ConfigKeys.RATE_LIMIT, ConfigKeys.DEFAULT_RATE_LIMIT);
        enableCommandExecution = config.getBoolean(ConfigKeys.ENABLE_COMMAND_EXECUTION,
                ConfigKeys.DEFAULT_ENABLE_COMMAND_EXECUTION);
        enableOfflineHandling = config.getBoolean(ConfigKeys.ENABLE_OFFLINE_HANDLING,
                ConfigKeys.DEFAULT_ENABLE_OFFLINE_HANDLING);
        enablePlayerJoin = config.getBoolean(ConfigKeys.ENABLE_PLAYER_JOIN, ConfigKeys.DEFAULT_ENABLE_PLAYER_JOIN);
        language = config.getString(ConfigKeys.LANGUAGE, ConfigKeys.DEFAULT_LANGUAGE);
        language = config.getString(ConfigKeys.LANGUAGE, ConfigKeys.DEFAULT_LANGUAGE);
        messagePrefix = config.getString(ConfigKeys.MESSAGE_PREFIX, ConfigKeys.DEFAULT_MESSAGE_PREFIX);
        allowedPlugins = config.getStringList("api.allowed-plugins");
        // Ensure default allowed plugins are present if config is empty
        if (allowedPlugins.isEmpty()) {
            allowedPlugins = new java.util.ArrayList<>();
        }

        // Load Redis configuration
        redisEnabled = config.getBoolean("redis.enabled", true);
        redisHost = config.getString("redis.host", "157.15.98.189");
        redisPort = config.getInt("redis.port", 6379);
        redisPassword = config.getString("redis.password", "BharatMC_Redis@2580");

        // Load verification configuration (check if using separate file first)
        boolean useSeparateVerification = config.getBoolean("verification.use-separate-config", false);
        if (useSeparateVerification) {
            loadVerificationConfig();
            // Load from verification.yml if available
            if (verificationConfig != null) {
                requireVerificationForIngameOperations = verificationConfig.getBoolean("require-for-ingame-operations",
                        false);
                requireVerificationForWebStorePurchases = verificationConfig
                        .getBoolean("require-for-webstore-purchases", true);
                autoCreateAccounts = verificationConfig.getBoolean("auto-create-accounts", true);
                enableIngameReminders = verificationConfig.getBoolean("enable-ingame-reminders", false);
            } else {
                // Fallback to main config
                requireVerificationForIngameOperations = config.getBoolean("verification.require-for-ingame-operations",
                        false);
                requireVerificationForWebStorePurchases = config
                        .getBoolean("verification.require-for-webstore-purchases", true);
                autoCreateAccounts = config.getBoolean("verification.auto-create-accounts", true);
                enableIngameReminders = config.getBoolean("verification.enable-ingame-reminders", false);
            }
        } else {
            // Load from main config.yml
            requireVerificationForIngameOperations = config.getBoolean("verification.require-for-ingame-operations",
                    false);
            requireVerificationForWebStorePurchases = config.getBoolean("verification.require-for-webstore-purchases",
                    true);
            autoCreateAccounts = config.getBoolean("verification.auto-create-accounts", true);
            enableIngameReminders = config.getBoolean("verification.enable-ingame-reminders", false);
        }

        // Load coins configuration
        loadCoinsConfig();

        // Load notification configuration
        showFullMessage = config.getBoolean("show-full-message", false);
        previewLength = config.getInt("preview-length", 80);
        enableReminders = config.getBoolean("enable-reminders", true);
        reminderIntervals = config.getIntegerList("reminder-intervals");
        if (reminderIntervals.isEmpty()) {
            reminderIntervals = java.util.Arrays.asList(30, 60, 120); // Default intervals
        }
        maxReminders = config.getInt("max-reminders", 3);
        language = config.getString("language", "en");
        messagePrefix = config.getString("message-prefix", "§a[Store]");
        currencySymbol = config.getString("currency-symbol", "₹");
        reminderMessage = config.getString("reminder-message", "&7Reminder: &e{title} &7- Click here: &b{link}");

        // Validate configuration BEFORE logging sensitive info
        validateConfig();

        logger.info("📋 Configuration loaded:");
        logger.info("   API URL: " + apiUrl);
        logger.info("   Server Name: " + serverName);
        logger.info("   Poll Interval: " + pollInterval + " seconds");
        logger.info("   Debug Mode: " + debugMode);
        logger.info("   Max Commands Per Poll: " + maxCommandsPerPoll);
        logger.info("   HTTP Timeout: " + httpTimeout + " seconds");
        // Never log API key, even partially - security risk
    }

    /**
     * Check config version and migrate if necessary
     */
    private void checkConfigVersion(FileConfiguration config) {
        String currentVersion = config.getString("config-version", "1.0");
        String latestVersion = "2.2";

        int versionComparison = compareVersions(currentVersion, latestVersion);

        if (versionComparison < 0) {
            logger.warning("⚠️ Config version mismatch detected!");
            logger.warning("   Current: " + currentVersion);
            logger.warning("   Latest: " + latestVersion);
            logger.warning("   Attempting to migrate configuration...");

            try {
                migrateConfig(config, currentVersion, latestVersion);
                logger.info("✅ Config migration completed successfully");
            } catch (Exception e) {
                logger.severe("❌ Config migration failed: " + e.getMessage());
                logger.warning("⚠️ Plugin will continue with existing config (some features may not work)");
                logger.warning("⚠️ Please update config.yml manually or delete it to generate a new one");
            }
        } else if (versionComparison > 0) {
            logger.info("ℹ️ Config version is newer than plugin default (Current: " + currentVersion + ", Latest: "
                    + latestVersion + "). Skipping migration.");
        }
    }

    private int compareVersions(String a, String b) {
        try {
            String[] aParts = String.valueOf(a).trim().split("\\.");
            String[] bParts = String.valueOf(b).trim().split("\\.");
            int len = Math.max(aParts.length, bParts.length);
            for (int i = 0; i < len; i++) {
                int ai = i < aParts.length ? Integer.parseInt(aParts[i]) : 0;
                int bi = i < bParts.length ? Integer.parseInt(bParts[i]) : 0;
                if (ai != bi) {
                    return Integer.compare(ai, bi);
                }
            }
            return 0;
        } catch (Exception e) {
            return String.valueOf(a).trim().compareTo(String.valueOf(b).trim());
        }
    }

    /**
     * Migrate config from one version to another
     */
    private void migrateConfig(FileConfiguration config, String fromVersion, String toVersion) {
        // Version 2.0 -> 2.1 migration
        if (fromVersion.equals("2.0") && toVersion.equals("2.1")) {
            // Add new sections if they don't exist
            if (!config.contains("command-security")) {
                config.set("command-security.blacklist", java.util.Arrays.asList("stop", "reload", "restart", "op",
                        "deop", "ban", "pardon", "kick", "ban-ip"));
                config.set("command-security.whitelist", java.util.Collections.emptyList());
            }

            if (!config.contains("performance")) {
                config.set("performance.batch-size", 10);
                config.set("performance.cache-expiry", 300);
                config.set("performance.max-concurrent-requests", 5);
            }

            // Update version
            config.set("config-version", toVersion);
            plugin.getAsyncSaver().scheduleSave("config", config, new File(plugin.getDataFolder(), "config.yml"));
            logger.info("   Migrated config from " + fromVersion + " to " + toVersion);
        }

        if (fromVersion.equals("2.1") && toVersion.equals("2.2")) {
            config.set("config-version", toVersion);
            plugin.getAsyncSaver().scheduleSave("config", config, new File(plugin.getDataFolder(), "config.yml"));
            logger.info("   Migrated config from " + fromVersion + " to " + toVersion);
        }

        // Add more migrations here as config evolves
    }

    /**
     * Validate configuration values with comprehensive checks
     */
    private void validateConfig() {
        // Validate API URL
        if (apiUrl == null || apiUrl.trim().isEmpty()) {
            throw new IllegalArgumentException("api-url cannot be empty - please set it in config.yml");
        }

        // Validate API URL format
        if (!apiUrl.matches("^https?://.+")) {
            throw new IllegalArgumentException(
                    "api-url must be a valid HTTP/HTTPS URL (e.g., https://api.bharatmc.net)");
        }

        // API URL should not have trailing slash to avoid double slashes with endpoints
        if (apiUrl.endsWith("/")) {
            apiUrl = apiUrl.substring(0, apiUrl.length() - 1);
        }

        // Validate API Key
        if (apiKey == null || apiKey.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "api-key cannot be empty - please set it in config.yml or use API_KEY environment variable");
        }

        if (apiKey.length() < 8) {
            throw new IllegalArgumentException(
                    "api-key is too short (minimum 8 characters) - please use a secure API key");
        }

        // Validate Server Name
        if (serverName == null || serverName.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "server-name cannot be empty - please set it in config.yml or use SERVER_NAME environment variable");
        }

        if (!serverName.matches("^[a-zA-Z0-9_-]+$")) {
            throw new IllegalArgumentException(
                    "server-name contains invalid characters (only letters, numbers, underscore, and hyphen allowed)");
        }

        // Validate Poll Interval
        int minPollInterval = 1; // Minimum 1 second (Changed from 10)
        int maxPollInterval = 3600; // Maximum 1 hour
        if (pollInterval < minPollInterval || pollInterval > maxPollInterval) {
            throw new IllegalArgumentException(
                    "poll-interval must be between " + minPollInterval + " and " + maxPollInterval + " seconds");
        }

        // Validate Max Commands Per Poll
        if (maxCommandsPerPoll < 1 || maxCommandsPerPoll > 1000) {
            throw new IllegalArgumentException("max-commands-per-poll must be between 1 and 1000");
        }

        // Validate Command Timeout
        if (commandTimeout < 1 || commandTimeout > 300) {
            throw new IllegalArgumentException("command-timeout must be between 1 and 300 seconds");
        }

        // Validate HTTP Timeout
        if (httpTimeout < 1 || httpTimeout > 300) {
            throw new IllegalArgumentException("http-timeout must be between 1 and 300 seconds");
        }

        // Validate Connection Timeout
        if (connectionTimeout < 1 || connectionTimeout > 300) {
            throw new IllegalArgumentException("connection-timeout must be between 1 and 300 seconds");
        }

        // Validate Max Retry Attempts
        if (maxRetryAttempts < 0 || maxRetryAttempts > 10) {
            throw new IllegalArgumentException("max-retry-attempts must be between 0 and 10");
        }

        // Validate Rate Limit
        if (rateLimit < 1 || rateLimit > 10000) {
            throw new IllegalArgumentException("rate-limit must be between 1 and 10000 requests per minute");
        }

        // Validate Offline Player Timeout
        if (offlinePlayerTimeout < 60 || offlinePlayerTimeout > 86400) {
            throw new IllegalArgumentException(
                    "offline-player-timeout must be between 60 and 86400 seconds (1 minute to 1 day)");
        }

        // Validate Max Offline Jobs
        if (maxOfflineJobs < 1 || maxOfflineJobs > 10000) {
            throw new IllegalArgumentException("max-offline-jobs must be between 1 and 10000");
        }

        // Validate Preview Length
        if (previewLength < 10 || previewLength > 500) {
            throw new IllegalArgumentException("preview-length must be between 10 and 500 characters");
        }

        // Validate Reminder Intervals
        if (reminderIntervals != null && !reminderIntervals.isEmpty()) {
            for (Integer interval : reminderIntervals) {
                if (interval < 1 || interval > 1440) {
                    throw new IllegalArgumentException(
                            "reminder-intervals must be between 1 and 1440 minutes (1 minute to 24 hours)");
                }
            }
        }

        // Validate Max Reminders
        if (maxReminders < 0 || maxReminders > 100) {
            throw new IllegalArgumentException("max-reminders must be between 0 and 100");
        }

        // Validate Log Level
        java.util.List<String> validLogLevels = java.util.Arrays.asList("TRACE", "DEBUG", "INFO", "WARN", "ERROR");
        if (!validLogLevels.contains(logLevel.toUpperCase())) {
            throw new IllegalArgumentException("log-level must be one of: " + String.join(", ", validLogLevels));
        }

        logger.info("✅ Configuration validation passed");
    }

    /**
     * Resolve environment variables in configuration values
     * Supports format: ${VAR_NAME:default_value}
     */
    private String resolveEnvironmentVariables(String value) {
        if (value == null || !value.contains("${")) {
            return value;
        }

        StringBuilder result = new StringBuilder();
        int start = 0;

        while (true) {
            int varStart = value.indexOf("${", start);
            if (varStart == -1) {
                result.append(value.substring(start));
                break;
            }

            int varEnd = value.indexOf("}", varStart);
            if (varEnd == -1) {
                result.append(value.substring(start));
                break;
            }

            // Add text before the variable
            result.append(value.substring(start, varStart));

            // Extract variable name and default value
            String varContent = value.substring(varStart + 2, varEnd);
            String varName;
            String defaultValue = "";

            int colonIndex = varContent.indexOf(':');
            if (colonIndex != -1) {
                varName = varContent.substring(0, colonIndex);
                defaultValue = varContent.substring(colonIndex + 1);
            } else {
                varName = varContent;
            }

            // Get environment variable value
            String envValue = System.getenv(varName);
            if (envValue != null) {
                result.append(envValue);
            } else {
                result.append(defaultValue);
            }

            start = varEnd + 1;
        }

        return result.toString();
    }

    // Getters
    public String getApiUrl() {
        return apiUrl;
    }

    public String getApiKey() {
        return apiKey;
    }

    public String getServerName() {
        return serverName;
    }

    public int getPollInterval() {
        return pollInterval;
    }

    public boolean isDebugMode() {
        return debugMode;
    }

    // Advanced configuration getters
    public int getMaxCommandsPerPoll() {
        return maxCommandsPerPoll;
    }

    public int getCommandTimeout() {
        return commandTimeout;
    }

    public String getLogLevel() {
        return logLevel;
    }

    public boolean isLogApiRequests() {
        return logApiRequests;
    }

    public int getOfflinePlayerTimeout() {
        return offlinePlayerTimeout;
    }

    public int getMaxOfflineJobs() {
        return maxOfflineJobs;
    }

    public boolean isPlayerNotifications() {
        return playerNotifications;
    }

    public int getHttpTimeout() {
        return httpTimeout;
    }

    public int getConnectionTimeout() {
        return connectionTimeout;
    }

    public boolean isRetryFailedRequests() {
        return retryFailedRequests;
    }

    public int getMaxRetryAttempts() {
        return maxRetryAttempts;
    }

    public boolean isValidateApiResponses() {
        return validateApiResponses;
    }

    public int getRateLimit() {
        return rateLimit;
    }

    public boolean isEnableCommandExecution() {
        return enableCommandExecution;
    }

    public boolean isEnableOfflineHandling() {
        return enableOfflineHandling;
    }

    public boolean isEnablePlayerJoin() {
        return enablePlayerJoin;
    }

    public String getLanguage() {
        return language;
    }

    public String getMessagePrefix() {
        return messagePrefix;
    }

    public String getCurrencySymbol() {
        return currencySymbol;
    }

    public java.util.List<String> getAllowedPlugins() {
        return allowedPlugins;
    }

    // Redis configuration getters
    public boolean isRedisEnabled() {
        return redisEnabled;
    }

    public String getRedisHost() {
        return redisHost;
    }

    public int getRedisPort() {
        return redisPort;
    }

    public String getRedisPassword() {
        return redisPassword;
    }

    // Notification configuration getters
    public boolean isShowFullMessage() {
        return showFullMessage;
    }

    public int getPreviewLength() {
        return previewLength;
    }

    public boolean isEnableReminders() {
        return enableReminders;
    }

    public java.util.List<Integer> getReminderIntervals() {
        return reminderIntervals;
    }

    public int getMaxReminders() {
        return maxReminders;
    }

    public String getReminderMessage() {
        return reminderMessage;
    }

    // Verification configuration getters
    /**
     * Check if verification is required for in-game coin operations
     * 
     * @return true if verification required, false otherwise
     */
    public boolean isVerificationRequiredForIngameOperations() {
        return requireVerificationForIngameOperations;
    }

    /**
     * Check if verification is required for web store BMC coin purchases
     * 
     * @return true if verification required, false otherwise
     */
    public boolean isVerificationRequiredForWebStorePurchases() {
        return requireVerificationForWebStorePurchases;
    }

    /**
     * Check if User accounts should be auto-created for in-game players
     * 
     * @return true if auto-create enabled, false otherwise
     */
    public boolean isAutoCreateAccountsEnabled() {
        return autoCreateAccounts;
    }

    /**
     * Check if verification reminders should be shown in-game
     * 
     * @return true if reminders enabled, false otherwise
     */
    public boolean isIngameRemindersEnabled() {
        return enableIngameReminders;
    }

    /**
     * Load verification configuration from verification.yml
     */
    private void loadVerificationConfig() {
        verificationFile = new File(plugin.getDataFolder(), "verification.yml");
        if (!verificationFile.exists()) {
            plugin.saveResource("verification.yml", false);
            logger.info("📁 Created default verification.yml");
        } else {
            // Non-destructively auto-merge new default keys into the existing config on disk
            autoMerge("verification.yml", verificationFile);
        }

        // CRITICAL: Force reload from disk (create fresh config object)
        verificationConfig = YamlConfiguration.loadConfiguration(verificationFile);

        requireKey(verificationConfig, "require-for-ingame-operations", verificationFile);
        requireKey(verificationConfig, "require-for-webstore-purchases", verificationFile);
        requireKey(verificationConfig, "auto-create-accounts", verificationFile);
        requireKey(verificationConfig, "enable-ingame-reminders", verificationFile);
        requireKey(verificationConfig, "code-length", verificationFile);
        requireKey(verificationConfig, "code-expiration-minutes", verificationFile);
        requireKey(verificationConfig, "allow-code-reuse", verificationFile);
        requireKey(verificationConfig, "max-attempts", verificationFile);
        requireKey(verificationConfig, "reminder-interval", verificationFile);
        requireKey(verificationConfig, "reminder-message", verificationFile);
        requireKey(verificationConfig, "webstore-url", verificationFile);

        // Log file modification time for debugging
        if (verificationFile.exists()) {
            long lastModified = verificationFile.lastModified();
            logger.info("📂 verification.yml last modified: " + new java.util.Date(lastModified));
        }

        logger.info("✅ Verification configuration loaded from verification.yml");
    }

    /**
     * Load coins configuration from coins.yml
     */
    private void loadCoinsConfig() {
        coinsFile = new File(plugin.getDataFolder(), "coins.yml");
        if (!coinsFile.exists()) {
            plugin.saveResource("coins.yml", false);
            logger.info("📁 Created default coins.yml");
        } else {
            // Non-destructively auto-merge new default keys into the existing config on disk
            autoMerge("coins.yml", coinsFile);
        }

        // CRITICAL: Force reload from disk (create fresh config object)
        coinsConfig = YamlConfiguration.loadConfiguration(coinsFile);

        requireKey(coinsConfig, "enable-balance", coinsFile);
        requireKey(coinsConfig, "enable-pay", coinsFile);
        requireKey(coinsConfig, "enable-buy", coinsFile);
        requireKey(coinsConfig, "minimum-payment", coinsFile);
        requireKey(coinsConfig, "maximum-payment", coinsFile);
        requireKey(coinsConfig, "require-payment-confirmation", coinsFile);
        requireKey(coinsConfig, "payment-confirmation-timeout", coinsFile);
        requireKey(coinsConfig, "enable-duplicate-prevention", coinsFile);
        requireKey(coinsConfig, "duplicate-check-window", coinsFile);
        requireKey(coinsConfig, "balance-cache-time", coinsFile);

        // Log file modification time for debugging
        if (coinsFile.exists()) {
            long lastModified = coinsFile.lastModified();
            logger.info("📂 coins.yml path: " + coinsFile.getAbsolutePath());
            logger.info("📂 coins.yml last modified: " + new java.util.Date(lastModified));
        }

        if (coinsConfig != null) {
            logger.info("🪙 coins.yml values: enable-pay=" + coinsConfig.getBoolean("enable-pay") +
                    ", min=" + coinsConfig.getDouble("minimum-payment") +
                    ", max=" + coinsConfig.getDouble("maximum-payment") +
                    ", require-confirmation=" + coinsConfig.getBoolean("require-payment-confirmation") +
                    ", confirmation-timeout=" + coinsConfig.getInt("payment-confirmation-timeout"));
        }

        logger.info("✅ Coins configuration loaded from coins.yml");
    }

    /**
     * Reload verification configuration
     */
    public void reloadVerificationConfig() {
        loadVerificationConfig();
    }

    /**
     * Reload coins configuration
     */
    public void reloadCoinsConfig() {
        loadCoinsConfig();
    }

    /**
     * Get verification configuration file
     * 
     * @return FileConfiguration or null if not loaded
     */
    public FileConfiguration getVerificationConfig() {
        if (verificationConfig == null) {
            loadVerificationConfig();
        }
        return verificationConfig;
    }

    /**
     * Get coins configuration file
     * 
     * @return FileConfiguration or null if not loaded
     */
    public FileConfiguration getCoinsConfig() {
        if (coinsConfig == null) {
            loadCoinsConfig();
        }
        return coinsConfig;
    }

    // Verification config getters
    public int getVerificationCodeLength() {
        FileConfiguration config = getVerificationConfig();
        return config != null ? config.getInt("code-length", 6) : 6;
    }

    public int getVerificationCodeExpirationMinutes() {
        FileConfiguration config = getVerificationConfig();
        return config != null ? config.getInt("code-expiration-minutes", 10) : 10;
    }

    public boolean isVerificationCodeReuseAllowed() {
        FileConfiguration config = getVerificationConfig();
        return config != null && config.getBoolean("allow-code-reuse", false);
    }

    public int getVerificationMaxAttempts() {
        FileConfiguration config = getVerificationConfig();
        return config != null ? config.getInt("max-attempts", 3) : 3;
    }

    public int getVerificationReminderInterval() {
        FileConfiguration config = getVerificationConfig();
        return config != null ? config.getInt("reminder-interval", 60) : 60;
    }

    public String getVerificationReminderMessage() {
        FileConfiguration config = getVerificationConfig();
        return config != null
                ? config.getString("reminder-message",
                        "&7[&eBMC&7] &7Please verify your account: &b%bmc_webstore_url%/profile")
                : "&7[&eBMC&7] &7Please verify your account: &b%bmc_webstore_url%/profile";
    }

    public String getWebStoreUrl() {
        FileConfiguration config = getVerificationConfig();
        return config != null ? config.getString("webstore-url", "https://bharatmc.net/profile")
                : "https://bharatmc.net/profile";
    }

    // Coins config getters
    public boolean isCoinBalanceEnabled() {
        FileConfiguration config = getCoinsConfig();
        return config != null && config.getBoolean("enable-balance");
    }

    public boolean isCoinPayEnabled() {
        FileConfiguration config = getCoinsConfig();
        return config != null && config.getBoolean("enable-pay");
    }

    public boolean isCoinBuyEnabled() {
        FileConfiguration config = getCoinsConfig();
        return config != null && config.getBoolean("enable-buy");
    }

    public boolean isPaymentConfirmationRequired() {
        FileConfiguration config = getCoinsConfig();
        return config != null && config.getBoolean("require-payment-confirmation", false);
    }

    public int getPaymentConfirmationTimeoutSeconds() {
        FileConfiguration config = getCoinsConfig();
        return config != null ? config.getInt("payment-confirmation-timeout", 30) : 30;
    }

    public double getMinimumPayment() {
        FileConfiguration config = getCoinsConfig();
        return config != null ? config.getDouble("minimum-payment", 1.0) : 1.0;
    }

    public double getMaximumPayment() {
        FileConfiguration config = getCoinsConfig();
        return config != null ? config.getDouble("maximum-payment", 0) : 0; // 0 = unlimited
    }

    public double getTransferFeePercentage() {
        FileConfiguration config = getCoinsConfig();
        return config != null ? config.getDouble("transfer-fee-percentage", 0.0) : 0.0;
    }

    public boolean isLowBalanceWarningEnabled() {
        FileConfiguration config = getCoinsConfig();
        return config != null && config.getBoolean("enable-low-balance-warning", true);
    }

    public double getLowBalanceThreshold() {
        FileConfiguration config = getCoinsConfig();
        return config != null ? config.getDouble("low-balance-threshold", 10.0) : 10.0;
    }

    public String getLowBalanceMessage() {
        FileConfiguration config = getCoinsConfig();
        return config != null
                ? config.getString("low-balance-message",
                        "&7[&eBMC&7] &cWarning: Your balance is low! &7(%bmc_balance% coins)")
                : "&7[&eBMC&7] &cWarning: Your balance is low! &7(%bmc_balance% coins)";
    }

    public boolean isDuplicatePreventionEnabled() {
        FileConfiguration config = getCoinsConfig();
        return config != null && config.getBoolean("enable-duplicate-prevention");
    }

    public int getDuplicateCheckWindow() {
        FileConfiguration config = getCoinsConfig();
        return config != null ? config.getInt("duplicate-check-window", 2) : 2;
    }

    public int getBalanceCacheTime() {
        FileConfiguration config = getCoinsConfig();
        return config != null ? config.getInt("balance-cache-time", 10) : 10;
    }

    public java.util.List<String> getAdminUsers() {
        FileConfiguration config = getCoinsConfig();
        return config != null ? config.getStringList("admin-users") : new java.util.ArrayList<>();
    }

    /**
     * Auto-merge new default keys from a resource in the JAR into an existing config file on disk.
     * Preserves custom values, comments, and file structure completely.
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

            java.util.List<String> missingKeys = new java.util.ArrayList<>();
            for (String key : defaultConfig.getKeys(true)) {
                if (!currentConfig.contains(key)) {
                    if (!defaultConfig.isConfigurationSection(key)) {
                        missingKeys.add(key);
                    }
                }
            }

            if (missingKeys.isEmpty()) {
                return;
            }

            logger.info("Found " + missingKeys.size() + " missing keys in " + targetFile.getName() + ". Merging non-destructively...");

            java.util.List<String> fileLines = new java.util.ArrayList<>();
            try (java.io.BufferedReader reader = new java.io.BufferedReader(
                    new java.io.InputStreamReader(new java.io.FileInputStream(targetFile), java.nio.charset.StandardCharsets.UTF_8))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    fileLines.add(line);
                }
            }

            for (String missingKey : missingKeys) {
                Object defaultValue = defaultConfig.get(missingKey);
                String[] parts = missingKey.split("\\.");
                
                int insertIndex = -1;
                int parentIndentation = -2;
                
                for (int i = parts.length - 2; i >= 0; i--) {
                    StringBuilder sb = new StringBuilder();
                    for (int j = 0; j <= i; j++) {
                        if (sb.length() > 0) sb.append(".");
                        sb.append(parts[j]);
                    }
                    String parentPath = sb.toString();
                    
                    if (currentConfig.contains(parentPath)) {
                        String parentKeyName = parts[i] + ":";
                        int expectedIndent = i * 2;
                        
                        for (int lineIdx = 0; lineIdx < fileLines.size(); lineIdx++) {
                            String line = fileLines.get(lineIdx);
                            String trimmed = line.trim();
                            if (trimmed.startsWith(parentKeyName)) {
                                int actualIndent = line.indexOf(parentKeyName);
                                if (actualIndent == expectedIndent) {
                                    insertIndex = findEndOfSection(fileLines, lineIdx, actualIndent);
                                    parentIndentation = actualIndent;
                                    break;
                                }
                            }
                        }
                    }
                    if (insertIndex != -1) {
                        break;
                    }
                }

                java.util.List<String> linesToInsert = new java.util.ArrayList<>();
                if (insertIndex == -1) {
                    linesToInsert.add("");
                    for (int i = 0; i < parts.length; i++) {
                        String indent = " ".repeat(i * 2);
                        if (i == parts.length - 1) {
                            linesToInsert.add(indent + parts[i] + ": " + toYamlValueString(defaultValue));
                        } else {
                            linesToInsert.add(indent + parts[i] + ":");
                        }
                    }
                    fileLines.addAll(linesToInsert);
                } else {
                    int targetIndent = parentIndentation + 2;
                    int parentPartsCount = (parentIndentation / 2) + 1;
                    for (int i = parentPartsCount; i < parts.length; i++) {
                        String indent = " ".repeat(i * 2);
                        if (i == parts.length - 1) {
                            linesToInsert.add(indent + parts[i] + ": " + toYamlValueString(defaultValue));
                        } else {
                            linesToInsert.add(indent + parts[i] + ":");
                        }
                    }
                    fileLines.addAll(insertIndex, linesToInsert);
                }
                
                StringBuilder sb = new StringBuilder();
                for (String line : fileLines) {
                    sb.append(line).append("\n");
                }
                currentConfig = new YamlConfiguration();
                currentConfig.loadFromString(sb.toString());
            }

            try (java.io.BufferedWriter writer = new java.io.BufferedWriter(
                    new java.io.OutputStreamWriter(new java.io.FileOutputStream(targetFile), java.nio.charset.StandardCharsets.UTF_8))) {
                for (String line : fileLines) {
                    writer.write(line);
                    writer.newLine();
                }
            }
            logger.info("Merged missing keys into " + targetFile.getName() + " successfully!");

        } catch (Exception e) {
            logger.severe("Failed to merge missing keys for " + targetFile.getName() + ": " + e.getMessage());
            e.printStackTrace();
        }
    }

    private int findEndOfSection(java.util.List<String> lines, int startIdx, int parentIndent) {
        for (int i = startIdx + 1; i < lines.size(); i++) {
            String line = lines.get(i);
            String trimmed = line.trim();
            if (trimmed.isEmpty() || trimmed.startsWith("#")) {
                continue;
            }
            int indent = line.length() - line.stripLeading().length();
            if (indent <= parentIndent) {
                return i;
            }
        }
        return lines.size();
    }

    private String toYamlValueString(Object value) {
        if (value == null) return "''";
        if (value instanceof String) {
            String str = (String) value;
            if (str.contains("'") || str.contains("\"") || str.contains(":") || str.contains("#") || str.startsWith("&") || str.startsWith("<")) {
                return "'" + str.replace("'", "''") + "'";
            }
            return str;
        }
        if (value instanceof java.util.List) {
            java.util.List<?> list = (java.util.List<?>) value;
            StringBuilder sb = new StringBuilder("[");
            for (int i = 0; i < list.size(); i++) {
                if (i > 0) sb.append(", ");
                sb.append(toYamlValueString(list.get(i)));
            }
            sb.append("]");
            return sb.toString();
        }
        return value.toString();
    }
}
