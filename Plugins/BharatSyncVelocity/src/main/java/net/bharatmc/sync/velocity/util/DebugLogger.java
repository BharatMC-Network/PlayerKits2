package net.bharatmc.sync.velocity.util;

import net.bharatmc.sync.velocity.BharatSyncVelocity;
import org.slf4j.Logger;

/**
 * Debug logging utility for BharatMC Store Velocity Plugin
 * Provides different log levels based on debug mode configuration
 */
public class DebugLogger {
    
    private final BharatSyncVelocity plugin;
    private final Logger logger;
    private final boolean debugMode;
    private final boolean logApiRequests;
    
    public DebugLogger(BharatSyncVelocity plugin) {
        this.plugin = plugin;
        this.logger = plugin.getLogger();
        this.debugMode = plugin.getConfigManager().isDebugMode();
        this.logApiRequests = plugin.getConfigManager().isLogApiRequests();
    }
    
    /**
     * Log important information (always shown)
     */
    public void info(String message) {
        logger.info("ℹ️ " + message);
    }
    
    /**
     * Log warnings (always shown)
     */
    public void warning(String message) {
        logger.warn("⚠️ " + message);
    }
    
    /**
     * Log errors (always shown)
     */
    public void error(String message) {
        logger.error("❌ " + message);
    }
    
    /**
     * Log errors with exception (always shown)
     */
    public void error(String message, Throwable throwable) {
        logger.error("❌ " + message, throwable);
    }
    
    /**
     * Log debug information (only shown in debug mode)
     */
    public void debug(String message) {
        if (debugMode) {
            logger.info("🔍 [DEBUG] " + message);
        }
    }
    
    /**
     * Log trace information (only shown in debug mode)
     */
    public void trace(String message) {
        if (debugMode) {
            logger.info("🔬 [TRACE] " + message);
        }
    }
    
    /**
     * Log API requests (only shown if logApiRequests is enabled)
     */
    public void apiRequest(String method, String url, String requestBody) {
        if (logApiRequests) {
            logger.info("🌐 [API REQUEST] " + method + " " + url);
            if (debugMode && requestBody != null && !requestBody.isEmpty()) {
                logger.info("📤 [REQUEST BODY] " + requestBody);
            }
        }
    }
    
    /**
     * Log API responses (only shown if logApiRequests is enabled)
     */
    public void apiResponse(String method, String url, int statusCode, String responseBody) {
        if (logApiRequests) {
            String statusEmoji = statusCode >= 200 && statusCode < 300 ? "✅" : "❌";
            logger.info("🌐 [API RESPONSE] " + method + " " + url + " " + statusEmoji + " " + statusCode);
            if (debugMode && responseBody != null && !responseBody.isEmpty()) {
                logger.info("📥 [RESPONSE BODY] " + responseBody);
            }
        }
    }
    
    /**
     * Log command execution (always shown for important commands)
     */
    public void command(String playerName, String command, String server) {
        logger.info("⚡ [COMMAND] " + playerName + " executed: " + command + " on " + server);
    }
    
    /**
     * Log command execution with debug details
     */
    public void commandDebug(String playerName, String command, String server, String details) {
        command(playerName, command, server);
        debug("Command details: " + details);
    }
    
    /**
     * Log donor announcements (always shown)
     */
    public void donorAnnouncement(String playerName, String packageName, String amount, String currency) {
        logger.info("🎉 [DONOR] " + playerName + " purchased " + packageName + " for " + amount + " " + currency);
    }
    
    /**
     * Log donor announcement with debug details
     */
    public void donorAnnouncementDebug(String playerName, String packageName, String amount, String currency, String details) {
        donorAnnouncement(playerName, packageName, amount, currency);
        debug("Donor announcement details: " + details);
    }
    
    /**
     * Log WebSocket connections (always shown)
     */
    public void websocket(String action, String serverName) {
        logger.info("🔌 [WEBSOCKET] " + action + " for server: " + serverName);
    }
    
    /**
     * Log WebSocket messages (only shown in debug mode)
     */
    public void websocketMessage(String serverName, String messageType, String message) {
        if (debugMode) {
            logger.info("📡 [WEBSOCKET MSG] " + serverName + " - " + messageType + ": " + message);
        }
    }
    
    /**
     * Log player verification (always shown)
     */
    public void verification(String playerName, String action, String result) {
        logger.info("🔐 [VERIFICATION] " + playerName + " " + action + ": " + result);
    }
    
    /**
     * Log verification with debug details
     */
    public void verificationDebug(String playerName, String action, String result, String details) {
        verification(playerName, action, result);
        debug("Verification details: " + details);
    }
    
    /**
     * Log coin operations (always shown)
     */
    public void coins(String playerName, String operation, String amount) {
        logger.info("💰 [COINS] " + playerName + " " + operation + ": " + amount + " BMC");
    }
    
    /**
     * Log coin operations with debug details
     */
    public void coinsDebug(String playerName, String operation, String amount, String details) {
        coins(playerName, operation, amount);
        debug("Coin operation details: " + details);
    }
    
    /**
     * Log configuration changes (always shown)
     */
    public void config(String key, String oldValue, String newValue) {
        logger.info("⚙️ [CONFIG] " + key + " changed from '" + oldValue + "' to '" + newValue + "'");
    }
    
    /**
     * Log plugin lifecycle events (always shown)
     */
    public void lifecycle(String event, String details) {
        logger.info("🔄 [LIFECYCLE] " + event + ": " + details);
    }
    
    /**
     * Log security events (always shown)
     */
    public void security(String event, String details) {
        logger.warn("🔒 [SECURITY] " + event + ": " + details);
    }
    
    /**
     * Log startup information
     */
    public void startup(String component, String status, String details) {
        String emoji = "✅".equals(status) ? "✅" : "❌";
        logger.info(emoji + " [" + component.toUpperCase() + "] " + status + ": " + details);
    }
    
    /**
     * Log shutdown information
     */
    public void shutdown(String component, String details) {
        logger.info("🛑 [SHUTDOWN] " + component + ": " + details);
    }
    
    /**
     * Log server detection (always shown)
     */
    public void serverDetection(String detected, String configured, String finalChoice) {
        logger.info("🖥️ [SERVER] Detected: " + detected + ", Configured: " + configured + ", Using: " + finalChoice);
    }
    
    /**
     * Log proxy operations (always shown)
     */
    public void proxy(String operation, String details) {
        logger.info("🌐 [PROXY] " + operation + ": " + details);
    }
}
