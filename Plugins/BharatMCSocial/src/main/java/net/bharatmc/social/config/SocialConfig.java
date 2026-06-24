package net.bharatmc.social.config;

import org.slf4j.Logger;
import org.yaml.snakeyaml.Yaml;

import java.io.*;
import java.nio.file.*;
import java.util.Map;

/**
 * Loads and provides config.yml values for BharatMC Social.
 */
public class SocialConfig {

    private final Path dataDirectory;
    private final Logger logger;

    private Map<String, Object> root;

    // Cached values
    private String apiBaseUrl;
    private String apiKey;
    private String apiSecret;
    private String wsUrl;
    private int apiTimeoutSeconds;
    private boolean encryptionEnabled;
    private int keyRotationDays;
    private boolean debugMode;
    private String language;

    private int maxMessageLength;
    private int rateLimitPerSecond;
    private int maxFriends;
    private boolean emotesEnabled;
    private int emoteCooldown;

    public SocialConfig(Path dataDirectory, Logger logger) {
        this.dataDirectory = dataDirectory;
        this.logger = logger;
    }

    public void load() {
        try {
            Files.createDirectories(dataDirectory);
            Path configFile = dataDirectory.resolve("config.yml");

            // Copy default config if not present
            if (!Files.exists(configFile)) {
                try (InputStream in = getClass().getClassLoader().getResourceAsStream("config.yml")) {
                    if (in != null) {
                        Files.copy(in, configFile, StandardCopyOption.REPLACE_EXISTING);
                        logger.info("📄 Default config.yml created");
                    }
                }
            }

            // Load YAML
            Yaml yaml = new Yaml();
            try (InputStream in = Files.newInputStream(configFile)) {
                root = yaml.load(in);
            }

            // Parse all values
            parseValues();
            // ⚠️  Always override secrets from hardcoded class — config.yml values are ignored for security
            overrideCredentials();
            logger.info("\u2705 Config parsed successfully (Language: " + language + ")");

        } catch (Exception e) {
            logger.error("❌ Failed to load config.yml: " + e.getMessage(), e);
            loadDefaults();
        }
    }

    @SuppressWarnings("unchecked")
    private void parseValues() {
        Map<String, Object> social = (Map<String, Object>) root.get("bharatmc-social");
        Map<String, Object> api = (Map<String, Object>) social.get("api");
        Map<String, Object> encryption = (Map<String, Object>) social.get("encryption");
        Map<String, Object> chat = (Map<String, Object>) social.getOrDefault("chat", Map.of());
        Map<String, Object> friends = (Map<String, Object>) social.get("friends");
        Map<String, Object> emotes = (Map<String, Object>) social.get("emotes");

        apiBaseUrl = (String) api.getOrDefault("base-url", "https://api.bharatmc.net");
        apiKey = (String) api.getOrDefault("key", "");
        apiSecret = (String) api.getOrDefault("secret", "");
        wsUrl = (String) api.getOrDefault("websocket-url", "wss://api.bharatmc.net/social/ws");
        apiTimeoutSeconds = (int) api.getOrDefault("timeout-seconds", 10);

        encryptionEnabled = (boolean) encryption.getOrDefault("enabled", true);
        keyRotationDays = (int) encryption.getOrDefault("key-rotation-days", 30);

        debugMode = (boolean) social.getOrDefault("debug", false);
        language  = (String)  social.getOrDefault("language", "en_US");

        maxMessageLength = (int) chat.getOrDefault("max-message-length", 256);
        rateLimitPerSecond = (int) chat.getOrDefault("rate-limit-messages-per-second", 1);

        maxFriends = (int) friends.getOrDefault("max-friends", 100);

        emotesEnabled = (boolean) emotes.getOrDefault("enabled", true);
        emoteCooldown = (int) emotes.getOrDefault("cooldown-seconds", 5);
    }

    /**
     * Always called after parseValues().
     * Secrets are baked into the JAR via PluginCredentials — they cannot be seen
     * in config.yml, logs, or any file readable by server administrators.
     */
    /**
     * Called after parseValues().
     * If config.yml is empty, fall back to hardcoded PluginCredentials.
     * This allows production security while maintaining development flexibility.
     */
    private void overrideCredentials() {
        if (apiKey == null || apiKey.isEmpty()) {
            apiKey = PluginCredentials.apiKey();
        }
        if (apiSecret == null || apiSecret.isEmpty()) {
            apiSecret = PluginCredentials.apiSecret();
        }
        if (apiBaseUrl == null || apiBaseUrl.equals("https://api.bharatmc.net") || apiBaseUrl.isEmpty()) {
            apiBaseUrl = PluginCredentials.baseUrl();
        }
        if (wsUrl == null || wsUrl.equals("wss://api.bharatmc.net/social/ws") || wsUrl.isEmpty()) {
            wsUrl = PluginCredentials.wsUrl();
        }
        
        if (apiTimeoutSeconds <= 0) {
            apiTimeoutSeconds = PluginCredentials.TIMEOUT_SECONDS;
        }
    }

    private void loadDefaults() {
        apiBaseUrl = "https://api.bharatmc.net";
        apiKey = "";
        apiSecret = "";
        wsUrl = "wss://api.bharatmc.net/social/ws";
        apiTimeoutSeconds = 10;
        encryptionEnabled = true;
        keyRotationDays = 30;
        debugMode = false;
        language  = "en_US";
        maxMessageLength = 256;
        rateLimitPerSecond = 1;
        maxFriends = 100;
        emotesEnabled = true;
        emoteCooldown = 5;
    }

    // ── Getters ───────────────────────────────────────────────

    public String getApiBaseUrl() { return apiBaseUrl; }
    public String getApiKey() { return apiKey; }
    public String getApiSecret() { return apiSecret; }
    public String getWsUrl() { return wsUrl; }
    public int getApiTimeoutSeconds() { return apiTimeoutSeconds; }
    public boolean isEncryptionEnabled() { return encryptionEnabled; }
    public int getKeyRotationDays() { return keyRotationDays; }
    public boolean isDebug() { return debugMode; }
    public String getLanguage() { return language; }
    public int getMaxMessageLength() { return maxMessageLength; }
    public int getRateLimitPerSecond() { return rateLimitPerSecond; }
    public int getMaxFriends() { return maxFriends; }
    public boolean isEmotesEnabled() { return emotesEnabled; }
    public int getEmoteCooldown() { return emoteCooldown; }
}
