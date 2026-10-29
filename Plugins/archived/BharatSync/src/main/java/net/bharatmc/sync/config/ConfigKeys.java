package net.bharatmc.sync.config;

public final class ConfigKeys {

    private ConfigKeys() {
    }

    // API Configuration
    public static final String API_URL = "api-url";
    public static final String DEFAULT_API_URL = "https://api.bharatmc.net";

    public static final String API_KEY = "api-key";
    public static final String DEFAULT_API_KEY = "";

    public static final String SERVER_NAME = "server-name";
    public static final String DEFAULT_SERVER_NAME = "survival";

    // Polling Configuration
    public static final String POLL_INTERVAL = "poll-interval";
    public static final int DEFAULT_POLL_INTERVAL = 10;

    public static final String MAX_COMMANDS_PER_POLL = "max-commands-per-poll";
    public static final int DEFAULT_MAX_COMMANDS_PER_POLL = 100;

    public static final String COMMAND_TIMEOUT = "command-timeout";
    public static final int DEFAULT_COMMAND_TIMEOUT = 10;

    // Debug & Logging
    public static final String DEBUG_MODE = "debug-mode";
    public static final boolean DEFAULT_DEBUG_MODE = false;

    public static final String LOG_LEVEL = "log-level";
    public static final String DEFAULT_LOG_LEVEL = "INFO";

    public static final String LOG_API_REQUESTS = "log-api-requests";
    public static final boolean DEFAULT_LOG_API_REQUESTS = false;

    // Network Configuration
    public static final String HTTP_TIMEOUT = "http-timeout";
    public static final int DEFAULT_HTTP_TIMEOUT = 15;

    public static final String CONNECTION_TIMEOUT = "connection-timeout";
    public static final int DEFAULT_CONNECTION_TIMEOUT = 10;

    public static final String RETRY_FAILED_REQUESTS = "retry-failed-requests";
    public static final boolean DEFAULT_RETRY_FAILED_REQUESTS = true;

    public static final String MAX_RETRY_ATTEMPTS = "max-retry-attempts";
    public static final int DEFAULT_MAX_RETRY_ATTEMPTS = 3;

    public static final String VALIDATE_API_RESPONSES = "validate-api-responses";
    public static final boolean DEFAULT_VALIDATE_API_RESPONSES = true;

    public static final String RATE_LIMIT = "rate-limit";
    public static final int DEFAULT_RATE_LIMIT = 60;

    // Feature Toggles
    public static final String ENABLE_COMMAND_EXECUTION = "enable-command-execution";
    public static final boolean DEFAULT_ENABLE_COMMAND_EXECUTION = true;

    public static final String ENABLE_OFFLINE_HANDLING = "enable-offline-handling";
    public static final boolean DEFAULT_ENABLE_OFFLINE_HANDLING = true;

    public static final String ENABLE_PLAYER_JOIN = "enable-player-join";
    public static final boolean DEFAULT_ENABLE_PLAYER_JOIN = true;

    // Localization
    public static final String LANGUAGE = "language";
    public static final String DEFAULT_LANGUAGE = "en";

    public static final String MESSAGE_PREFIX = "message-prefix";
    public static final String DEFAULT_MESSAGE_PREFIX = "§a[Store]";

    // Player Handling
    public static final String OFFLINE_PLAYER_TIMEOUT = "offline-player-timeout";
    public static final int DEFAULT_OFFLINE_PLAYER_TIMEOUT = 300;

    public static final String MAX_OFFLINE_JOBS = "max-offline-jobs";
    public static final int DEFAULT_MAX_OFFLINE_JOBS = 100;

    public static final String PLAYER_NOTIFICATIONS = "player-notifications";
    public static final boolean DEFAULT_PLAYER_NOTIFICATIONS = true;
}
