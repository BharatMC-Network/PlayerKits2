package net.bharatmc.sync.velocity.config;

import net.bharatmc.sync.velocity.BharatSyncVelocity;
import net.bharatmc.sync.velocity.error.ErrorHandler;
import org.slf4j.Logger;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

/**
 * Configuration Manager for Velocity Plugin
 * Handles plugin configuration loading and validation
 */
public class ConfigManager {

    private final BharatSyncVelocity plugin;
    private final Logger logger;
    private final Path configPath;
    private ServerDetector serverDetector;

    // Configuration values
    private String apiUrl;
    private String apiKey;
    private String apiSecret;
    private String serverName;
    private int pollInterval;
    private boolean debugMode;

    // New configuration options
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
    private boolean enableServerSwitch;
    private boolean enablePlayerJoin;
    private String language;
    private String messagePrefix;

    // Notification configuration
    private boolean showFullMessage;
    private int previewLength;
    private boolean enableReminders;
    private java.util.List<Integer> reminderIntervals;
    private int maxReminders;
    private String reminderMessage;

    // Admin permission configuration
    private String ownerUuid;
    private java.util.List<String> additionalAdminUuids;
    private boolean consoleAdminAccess;
    private boolean logAdminCommands;


    private boolean enablePlayerStateTracking;
    private int playerStateCleanupInterval;

    // WebSocket configuration
    private boolean enableWebSocket;
    private String websocketUrl;
    private int websocketHeartbeatInterval;
    private int websocketConnectionTimeout;
    private int websocketMaxReconnectAttempts;
    private int websocketReconnectDelay;

    // Redis configuration
    private boolean redisEnabled;
    private String redisHost;
    private int redisPort;
    private String redisPassword;

    public ConfigManager(BharatSyncVelocity plugin) {
        this.plugin = plugin;
        this.logger = plugin.getLogger();
        this.configPath = plugin.getDataDirectory().resolve("config.yml");

        // Initialize server detector with safe path resolution
        Path velocityConfigPath;
        try {
            // Try to get velocity.toml from the velocity root directory
            Path pluginDataDir = plugin.getDataDirectory();
            Path velocityRoot = pluginDataDir.getParent();

            // Check if velocityRoot is null or if we can go up one more level
            if (velocityRoot != null) {
                velocityRoot = velocityRoot.getParent();
            }

            // If velocityRoot is still null, use fallback
            if (velocityRoot == null) {
                logger.info("ℹ️ Could not determine Velocity root directory, using fallback to current directory");
                velocityConfigPath = Path.of("velocity.toml");
            } else {
                velocityConfigPath = velocityRoot.resolve("velocity.toml");

                // Verify the path exists, if not, use a fallback
                if (!Files.exists(velocityConfigPath)) {
                    logger.warn("⚠️ velocity.toml not found at: " + velocityConfigPath);
                    // Fallback to current working directory
                    velocityConfigPath = Path.of("velocity.toml");
                }
            }
        } catch (Exception e) {
            logger.warn("⚠️ Could not resolve velocity.toml path, using fallback: " + e.getMessage());
            // Fallback to current working directory
            velocityConfigPath = Path.of("velocity.toml");
        }

        this.serverDetector = new ServerDetector(logger, plugin.getServer(), velocityConfigPath);
    }

    /**
     * Load configuration from config.yml
     */
    public void loadConfig() {
        try {
            // Create data directory if it doesn't exist
            if (!Files.exists(plugin.getDataDirectory())) {
                Files.createDirectories(plugin.getDataDirectory());
            }

            // Copy default config from resources if it doesn't exist
            if (!Files.exists(configPath)) {
                copyDefaultConfigFromResources();
            }

            // Load configuration
            Map<String, String> config = loadConfigFile();

            // Initialize server detector first
            serverDetector.initialize();

            // Load API URL from config, fallback to PluginCredentials if empty or auto
            String configApiUrl = config.get("api-url");
            if (configApiUrl != null) {
                configApiUrl = resolveEnvironmentVariables(configApiUrl);
            }
            if (configApiUrl == null || configApiUrl.trim().isEmpty() || configApiUrl.equalsIgnoreCase("auto") || 
                configApiUrl.equalsIgnoreCase("https://api.bharatmc.net") || 
                configApiUrl.equalsIgnoreCase("https://api.bharatmc.net/") ||
                configApiUrl.equalsIgnoreCase("http://api.bharatmc.net") ||
                configApiUrl.equalsIgnoreCase("http://api.bharatmc.net/")) {
                apiUrl = PluginCredentials.baseUrl();
            } else {
                apiUrl = configApiUrl;
            }

            String configApiKey = config.get("api-key");
            if (configApiKey != null) {
                configApiKey = resolveEnvironmentVariables(configApiKey);
            }
            if (configApiKey == null || configApiKey.trim().isEmpty() || configApiKey.equalsIgnoreCase("auto")) {
                apiKey = PluginCredentials.apiKey();
            } else {
                apiKey = configApiKey;
            }

            apiSecret = PluginCredentials.apiSecret();
            ownerUuid = PluginCredentials.ownerUuid();

            // Use auto-detected server name as primary source
            serverName = serverDetector.getDetectedServerName();

            // Check if config has a specific server name override
            String configServerName = config.get("server-name");
            if (configServerName != null && !configServerName.trim().isEmpty() &&
                    !configServerName.equals("auto-detect") && !configServerName.equals(serverName)) {
                logger.info("🔧 Using configured server name: " + configServerName + " (overriding detected: "
                        + serverName + ")");
                serverName = configServerName;
            }

            pollInterval = Integer.parseInt(config.getOrDefault("poll-interval", "30"));
            debugMode = Boolean.parseBoolean(config.getOrDefault("debug-mode", "false"));

            // Load new configuration options
            maxCommandsPerPoll = Integer.parseInt(config.getOrDefault("max-commands-per-poll", "50"));
            commandTimeout = Integer.parseInt(config.getOrDefault("command-timeout", "10"));
            logLevel = config.getOrDefault("log-level", "INFO");
            logApiRequests = Boolean.parseBoolean(config.getOrDefault("log-api-requests", "false"));
            offlinePlayerTimeout = Integer.parseInt(config.getOrDefault("offline-player-timeout", "300"));
            maxOfflineJobs = Integer.parseInt(config.getOrDefault("max-offline-jobs", "100"));
            playerNotifications = Boolean.parseBoolean(config.getOrDefault("player-notifications", "true"));
            httpTimeout = Integer.parseInt(config.getOrDefault("http-timeout", "15"));
            connectionTimeout = Integer.parseInt(config.getOrDefault("connection-timeout", "10"));
            retryFailedRequests = Boolean.parseBoolean(config.getOrDefault("retry-failed-requests", "true"));
            maxRetryAttempts = Integer.parseInt(config.getOrDefault("max-retry-attempts", "3"));
            validateApiResponses = Boolean.parseBoolean(config.getOrDefault("validate-api-responses", "true"));
            rateLimit = Integer.parseInt(config.getOrDefault("rate-limit", "60"));
            enableCommandExecution = Boolean.parseBoolean(config.getOrDefault("enable-command-execution", "true"));
            enableOfflineHandling = Boolean.parseBoolean(config.getOrDefault("enable-offline-handling", "true"));
            enableServerSwitch = Boolean.parseBoolean(config.getOrDefault("enable-server-switch", "true"));
            enablePlayerJoin = Boolean.parseBoolean(config.getOrDefault("enable-player-join", "true"));
            language = config.getOrDefault("language", "en");
            messagePrefix = config.getOrDefault("message-prefix", "§a[Store]");

            // Load notification configuration
            showFullMessage = Boolean.parseBoolean(config.getOrDefault("show-full-message", "false"));
            previewLength = Integer.parseInt(config.getOrDefault("preview-length", "80"));
            enableReminders = Boolean.parseBoolean(config.getOrDefault("enable-reminders", "true"));

            // Parse reminder intervals (comma-separated list)
            String reminderIntervalsStr = config.getOrDefault("reminder-intervals", "30,60,120");
            // Sanitize input: remove brackets if present (e.g. from "[30, 60]")
            reminderIntervalsStr = reminderIntervalsStr.replace("[", "").replace("]", "");
            reminderIntervals = new java.util.ArrayList<>();
            for (String interval : reminderIntervalsStr.split(",")) {
                try {
                    reminderIntervals.add(Integer.parseInt(interval.trim()));
                } catch (NumberFormatException e) {
                    logger.warn("Invalid reminder interval: " + interval);
                }
            }
            if (reminderIntervals.isEmpty()) {
                reminderIntervals = java.util.Arrays.asList(30, 60, 120); // Default intervals
            }

            maxReminders = Integer.parseInt(config.getOrDefault("max-reminders", "3"));
            reminderMessage = config.getOrDefault("reminder-message", "&7Reminder: &e{title} &7- Click here: &b{link}");


            enablePlayerStateTracking = Boolean
                    .parseBoolean(config.getOrDefault("enable-player-state-tracking", "true"));
            playerStateCleanupInterval = Integer.parseInt(config.getOrDefault("player-state-cleanup-interval", "60"));

            // Load WebSocket configuration
            enableWebSocket = Boolean.parseBoolean(config.getOrDefault("websocket-enabled", "true"));
            
            // Derive WebSocket URL from API URL if a custom direct backend is configured
            if (apiUrl != null && (apiUrl.contains("db.sryel.com") || apiUrl.contains("129.154.245.197") || 
                apiUrl.contains("8888") || apiUrl.contains("8889"))) {
                String wsBase = apiUrl.replace("https://", "wss://").replace("http://", "ws://");
                if (wsBase.endsWith("/")) {
                    wsBase = wsBase.substring(0, wsBase.length() - 1);
                }
                websocketUrl = wsBase + "/ws?apiKey=" + (apiKey != null ? apiKey : "");
            } else {
                websocketUrl = PluginCredentials.wsUrl();
            }
            
            websocketHeartbeatInterval = Integer.parseInt(config.getOrDefault("websocket-heartbeat-interval", "30"));
            websocketConnectionTimeout = Integer.parseInt(config.getOrDefault("websocket-connection-timeout", "10"));
            websocketMaxReconnectAttempts = Integer
                    .parseInt(config.getOrDefault("websocket-max-reconnect-attempts", "10"));
            websocketReconnectDelay = Integer.parseInt(config.getOrDefault("websocket-reconnect-delay", "5"));

            // Load Redis configuration
            redisEnabled = Boolean.parseBoolean(config.getOrDefault("redis-enabled", "false"));
            redisHost = config.getOrDefault("redis-host", "localhost");
            redisPort = Integer.parseInt(config.getOrDefault("redis-port", "6379"));
            redisPassword = config.getOrDefault("redis-password", "");

            // Validate configuration
            validateConfig();

            logger.info("📋 Configuration loaded:");
            logger.info("   API URL: " + apiUrl);
            logger.info("   Server Name: " + serverName);
            if (websocketUrl != null && !websocketUrl.trim().isEmpty()) {
                logger.info("   WebSocket URL: " + websocketUrl.replace(apiKey != null ? apiKey : "", "***"));
            } else {
                logger.info("   WebSocket URL: (auto-derived from API URL)");
            }
            logger.info("   Poll Interval: " + pollInterval + " seconds");
            logger.info("   Debug Mode: " + debugMode);

        } catch (Exception e) {
            ErrorHandler.getInstance(logger::error).handleConfigurationError("loadConfig", e);
            throw new RuntimeException("Configuration loading failed", e);
        }
    }

    /**
     * Copy default configuration from resources
     */
    private void copyDefaultConfigFromResources() throws IOException {
        java.io.InputStream resourceStream = getClass().getClassLoader().getResourceAsStream("config.yml");
        if (resourceStream != null) {
            Files.copy(resourceStream, configPath);
            logger.info("📝 Copied default configuration from resources");
        } else {
            throw new IOException("Could not find config.yml in resources");
        }
    }

    /**
     * Load configuration file
     */
    private Map<String, String> loadConfigFile() throws IOException {
        Map<String, String> config = new HashMap<>();

        for (String line : Files.readAllLines(configPath)) {
            line = line.trim();

            // Skip comments and empty lines
            if (line.isEmpty() || line.startsWith("#")) {
                continue;
            }

            // Parse key: value pairs
            int colonIndex = line.indexOf(':');
            if (colonIndex > 0) {
                String key = line.substring(0, colonIndex).trim();
                String value = line.substring(colonIndex + 1).trim();

                // Remove inline comments (everything after #)
                int commentIndex = value.indexOf('#');
                if (commentIndex > 0) {
                    value = value.substring(0, commentIndex).trim();
                }

                // Clean the value
                value = cleanConfigValue(value);

                config.put(key, value);
            }
        }

        return config;
    }

    /**
     * Clean configuration value - remove quotes and trim
     */
    private String cleanConfigValue(String value) {
        if (value == null) {
            return "";
        }

        value = value.trim();

        // Remove quotes if present (double or single)
        if ((value.startsWith("\"") && value.endsWith("\"")) || (value.startsWith("'") && value.endsWith("'"))) {
            value = value.substring(1, value.length() - 1);
        }

        return value;
    }

    /**
     * Validate configuration values
     */
    private void validateConfig() {
        if (apiUrl == null || apiUrl.trim().isEmpty()) {
            throw new IllegalArgumentException("api-url cannot be empty - please set it in config.yml");
        }

        if (apiKey == null || apiKey.trim().isEmpty()) {
            throw new IllegalArgumentException("api-key cannot be empty - please set it in config.yml");
        }

        if (apiSecret == null || apiSecret.trim().isEmpty()) {
            throw new IllegalArgumentException("api-secret cannot be empty - please set it in config.yml");
        }

        if (serverName == null || serverName.trim().isEmpty()) {
            throw new IllegalArgumentException("server-name cannot be empty - please set it in config.yml");
        }

        // Validate URL format
        if (!isValidUrl(apiUrl)) {
            throw new IllegalArgumentException("api-url must be a valid URL (e.g., https://api.bharatmc.net)");
        }

        // Validate numeric ranges
        if (pollInterval < 5 || pollInterval > 300) {
            throw new IllegalArgumentException("poll-interval must be between 5 and 300 seconds");
        }

        if (maxCommandsPerPoll < 1 || maxCommandsPerPoll > 1000) {
            throw new IllegalArgumentException("max-commands-per-poll must be between 1 and 1000");
        }

        if (commandTimeout < 1 || commandTimeout > 60) {
            throw new IllegalArgumentException("command-timeout must be between 1 and 60 seconds");
        }

        if (httpTimeout < 1 || httpTimeout > 120) {
            throw new IllegalArgumentException("http-timeout must be between 1 and 120 seconds");
        }

        if (connectionTimeout < 1 || connectionTimeout > 60) {
            throw new IllegalArgumentException("connection-timeout must be between 1 and 60 seconds");
        }

        if (maxRetryAttempts < 0 || maxRetryAttempts > 10) {
            throw new IllegalArgumentException("max-retry-attempts must be between 0 and 10");
        }

        if (rateLimit < 1 || rateLimit > 1000) {
            throw new IllegalArgumentException("rate-limit must be between 1 and 1000 requests per minute");
        }

        if (offlinePlayerTimeout < 60 || offlinePlayerTimeout > 3600) {
            throw new IllegalArgumentException("offline-player-timeout must be between 60 and 3600 seconds");
        }

        if (maxOfflineJobs < 1 || maxOfflineJobs > 10000) {
            throw new IllegalArgumentException("max-offline-jobs must be between 1 and 10000");
        }

        // Ensure API URL ends with /
        if (!apiUrl.endsWith("/")) {
            apiUrl += "/";
        }
    }

    /**
     * Validate URL format
     */
    private boolean isValidUrl(String url) {
        try {
            new java.net.URI(url);
            return url.startsWith("http://") || url.startsWith("https://");
        } catch (Exception e) {
            return false;
        }
    }

    // Getters
    public String getApiUrl() {
        // Ensure API URL doesn't contain redirect-prone domains
        if (apiUrl != null && apiUrl.contains("bharatmc.fun")) {
            logger.warn("⚠️ API URL contains bharatmc.fun - replacing with api.bharatmc.net to avoid redirects");
            apiUrl = apiUrl.replace("bharatmc.fun", "api.bharatmc.net");
        }
        return apiUrl;
    }

    public String getApiKey() {
        return apiKey;
    }

    public String getApiSecret() {
        return apiSecret;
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

    public ServerDetector getServerDetector() {
        return serverDetector;
    }

    // New configuration getters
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

    public boolean isEnableServerSwitch() {
        return enableServerSwitch;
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

    // Admin permission getters
    public String getOwnerUuid() {
        return ownerUuid;
    }

    public java.util.List<String> getAdditionalAdminUuids() {
        return additionalAdminUuids;
    }

    public boolean isConsoleAdminAccess() {
        return consoleAdminAccess;
    }

    public boolean isLogAdminCommands() {
        return logAdminCommands;
    }

    /**
     * Check if a UUID is an admin (owner or additional admin)
     */
    public boolean isAdminUuid(String uuid) {
        if (uuid == null)
            return false;

        // Check if it's the owner
        if (uuid.equals(ownerUuid)) {
            return true;
        }

        // Check additional admins
        return additionalAdminUuids != null && additionalAdminUuids.contains(uuid);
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



    public boolean isEnablePlayerStateTracking() {
        return enablePlayerStateTracking;
    }

    public int getPlayerStateCleanupInterval() {
        return playerStateCleanupInterval;
    }

    // WebSocket configuration getters
    public boolean isWebSocketEnabled() {
        return enableWebSocket;
    }

    public String getWebsocketUrl() {
        return websocketUrl;
    }

    public int getWebsocketHeartbeatInterval() {
        return websocketHeartbeatInterval;
    }

    public int getWebsocketConnectionTimeout() {
        return websocketConnectionTimeout;
    }

    public int getWebsocketMaxReconnectAttempts() {
        return websocketMaxReconnectAttempts;
    }

    public int getWebsocketReconnectDelay() {
        return websocketReconnectDelay;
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
}
