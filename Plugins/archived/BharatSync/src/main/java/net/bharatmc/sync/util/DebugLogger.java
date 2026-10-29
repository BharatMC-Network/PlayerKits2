package net.bharatmc.sync.util;

import net.bharatmc.sync.BharatSync;
import java.util.logging.Logger;

/**
 * Debug logging utility for BharatMC Store Backend Plugin
 * Provides different log levels based on debug mode configuration
 */
public class DebugLogger {
    
    private final BharatSync plugin;
    private final Logger logger;
    private final boolean debugMode;
    private final boolean logApiRequests;
    
    public DebugLogger(BharatSync plugin) {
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
        logger.warning("⚠️ " + message);
    }
    
    /**
     * Log errors (always shown)
     */
    public void error(String message) {
        logger.severe("❌ " + message);
    }
    
    /**
     * Log errors with exception (always shown)
     */
    public void error(String message, Throwable throwable) {
        logger.severe("❌ " + message);
        if (debugMode) {
            throwable.printStackTrace();
        }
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
            logger.info("🌐 [API] " + method + " " + url);
            if (debugMode && requestBody != null) {
                logger.info("📤 [API] Request: " + requestBody);
            }
        }
    }
    
    /**
     * Log API responses (only shown if logApiRequests is enabled)
     */
    public void apiResponse(String method, String url, String responseBody, int statusCode) {
        if (logApiRequests) {
            logger.info("🌐 [API] " + method + " " + url + " -> " + statusCode);
            if (debugMode && responseBody != null) {
                logger.info("📥 [API] Response: " + responseBody);
            }
        }
    }
    
    /**
     * Log session events
     */
    public void logSession(String playerName, String event, java.util.Map<String, Object> data) {
        if (debugMode) {
            StringBuilder logMessage = new StringBuilder();
            logMessage.append("🎮 [SESSION] ").append(playerName).append(" - ").append(event);
            
            if (data != null && !data.isEmpty()) {
                logMessage.append(" | Data: ");
                data.forEach((key, value) -> {
                    logMessage.append(key).append("=").append(value).append(", ");
                });
                // Remove trailing comma and space
                if (logMessage.length() > 2) {
                    logMessage.setLength(logMessage.length() - 2);
                }
            }
            
            logger.info(logMessage.toString());
        }
    }
    
    /**
     * Log security events
     */
    public void logSecurity(String event, java.util.Map<String, Object> data) {
        logger.warning("🔒 [SECURITY] " + event);
        if (debugMode && data != null && !data.isEmpty()) {
            data.forEach((key, value) -> {
                logger.warning("🔒 [SECURITY] " + key + ": " + value);
            });
        }
    }
    
    /**
     * Log performance metrics
     */
    public void logPerformance(String operation, long durationMs, java.util.Map<String, Object> data) {
        if (debugMode) {
            StringBuilder logMessage = new StringBuilder();
            logMessage.append("⚡ [PERFORMANCE] ").append(operation).append(" - ").append(durationMs).append("ms");
            
            if (data != null && !data.isEmpty()) {
                logMessage.append(" | Data: ");
                data.forEach((key, value) -> {
                    logMessage.append(key).append("=").append(value).append(", ");
                });
                // Remove trailing comma and space
                if (logMessage.length() > 2) {
                    logMessage.setLength(logMessage.length() - 2);
                }
            }
            
            logger.info(logMessage.toString());
        }
    }
    
    /**
     * Log database operations (only shown in debug mode)
     */
    public void logDatabase(String operation, String table, String query) {
        if (debugMode) {
            logger.info("🗄️ [DATABASE] " + operation + " on " + table);
            if (query != null) {
                logger.info("🗄️ [DATABASE] Query: " + query);
            }
        }
    }
    
    /**
     * Log cache operations (only shown in debug mode)
     */
    public void logCache(String operation, String key, Object value) {
        if (debugMode) {
            logger.info("💾 [CACHE] " + operation + " - Key: " + key);
            if (value != null) {
                logger.info("💾 [CACHE] Value: " + value.toString());
            }
        }
    }
    
    /**
     * Log plugin message events
     */
    public void logPluginMessage(String channel, String message, String server) {
        if (debugMode) {
            logger.info("📨 [PLUGIN_MSG] Channel: " + channel + " | Server: " + server);
            if (message != null) {
                logger.info("📨 [PLUGIN_MSG] Message: " + message);
            }
        }
    }
    
    /**
     * Log WebSocket events
     */
    public void logWebSocket(String event, String server, String data) {
        if (debugMode) {
            logger.info("🔌 [WEBSOCKET] " + event + " | Server: " + server);
            if (data != null) {
                logger.info("🔌 [WEBSOCKET] Data: " + data);
            }
        }
    }
    
    /**
     * Log command execution
     */
    public void logCommand(String playerName, String command, String server) {
        if (debugMode) {
            logger.info("⌨️ [COMMAND] " + playerName + " executed: " + command + " on " + server);
        }
    }
    
    /**
     * Log player events
     */
    public void logPlayerEvent(String playerName, String event, String server, java.util.Map<String, Object> data) {
        if (debugMode) {
            StringBuilder logMessage = new StringBuilder();
            logMessage.append("👤 [PLAYER] ").append(playerName).append(" - ").append(event).append(" on ").append(server);
            
            if (data != null && !data.isEmpty()) {
                logMessage.append(" | Data: ");
                data.forEach((key, value) -> {
                    logMessage.append(key).append("=").append(value).append(", ");
                });
                // Remove trailing comma and space
                if (logMessage.length() > 2) {
                    logMessage.setLength(logMessage.length() - 2);
                }
            }
            
            logger.info(logMessage.toString());
        }
    }
    
    /**
     * Log system events
     */
    public void logSystem(String event, java.util.Map<String, Object> data) {
        logger.info("⚙️ [SYSTEM] " + event);
        if (debugMode && data != null && !data.isEmpty()) {
            data.forEach((key, value) -> {
                logger.info("⚙️ [SYSTEM] " + key + ": " + value);
            });
        }
    }
    
    /**
     * Log business events (purchases, donations, etc.)
     */
    public void logBusiness(String event, String playerName, java.util.Map<String, Object> data) {
        logger.info("💰 [BUSINESS] " + event + " - Player: " + playerName);
        if (debugMode && data != null && !data.isEmpty()) {
            data.forEach((key, value) -> {
                logger.info("💰 [BUSINESS] " + key + ": " + value);
            });
        }
    }
    
    /**
     * Log analytics events
     */
    public void logAnalytics(String event, java.util.Map<String, Object> data) {
        if (debugMode) {
            logger.info("📊 [ANALYTICS] " + event);
            if (data != null && !data.isEmpty()) {
                data.forEach((key, value) -> {
                    logger.info("📊 [ANALYTICS] " + key + ": " + value);
                });
            }
        }
    }
    
    /**
     * Log configuration changes
     */
    public void logConfig(String setting, String oldValue, String newValue) {
        logger.info("⚙️ [CONFIG] " + setting + " changed from '" + oldValue + "' to '" + newValue + "'");
    }
    
    /**
     * Log startup/shutdown events
     */
    public void logLifecycle(String event, java.util.Map<String, Object> data) {
        logger.info("🔄 [LIFECYCLE] " + event);
        if (debugMode && data != null && !data.isEmpty()) {
            data.forEach((key, value) -> {
                logger.info("🔄 [LIFECYCLE] " + key + ": " + value);
            });
        }
    }
    
    /**
     * Log error with context
     */
    public void logErrorWithContext(String message, Throwable throwable, java.util.Map<String, Object> context) {
        logger.severe("❌ " + message);
        if (debugMode) {
            throwable.printStackTrace();
            if (context != null && !context.isEmpty()) {
                logger.severe("❌ Context:");
                context.forEach((key, value) -> {
                    logger.severe("❌ " + key + ": " + value);
                });
            }
        }
    }
    
    /**
     * Log success with context
     */
    public void logSuccessWithContext(String message, java.util.Map<String, Object> context) {
        logger.info("✅ " + message);
        if (debugMode && context != null && !context.isEmpty()) {
            context.forEach((key, value) -> {
                logger.info("✅ " + key + ": " + value);
            });
        }
    }
    
    /**
     * Log warning with context
     */
    public void logWarningWithContext(String message, java.util.Map<String, Object> context) {
        logger.warning("⚠️ " + message);
        if (debugMode && context != null && !context.isEmpty()) {
            context.forEach((key, value) -> {
                logger.warning("⚠️ " + key + ": " + value);
            });
        }
    }
    
    /**
     * Log info with context
     */
    public void logInfoWithContext(String message, java.util.Map<String, Object> context) {
        logger.info("ℹ️ " + message);
        if (debugMode && context != null && !context.isEmpty()) {
            context.forEach((key, value) -> {
                logger.info("ℹ️ " + key + ": " + value);
            });
        }
    }
    
    /**
     * Log debug with context
     */
    public void logDebugWithContext(String message, java.util.Map<String, Object> context) {
        if (debugMode) {
            logger.info("🔍 [DEBUG] " + message);
            if (context != null && !context.isEmpty()) {
                context.forEach((key, value) -> {
                    logger.info("🔍 [DEBUG] " + key + ": " + value);
                });
            }
        }
    }
    
    /**
     * Log trace with context
     */
    public void logTraceWithContext(String message, java.util.Map<String, Object> context) {
        if (debugMode) {
            logger.info("🔬 [TRACE] " + message);
            if (context != null && !context.isEmpty()) {
                context.forEach((key, value) -> {
                    logger.info("🔬 [TRACE] " + key + ": " + value);
                });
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
     * Log placeholder requests (only shown in debug mode)
     */
    public void placeholder(String placeholder, String playerName, String result) {
        if (debugMode) {
            logger.info("🏷️ [PLACEHOLDER] " + placeholder + " for " + playerName + " = " + result);
        }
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
     * Log database operations (only shown in debug mode)
     */
    public void database(String operation, String table, String details) {
        if (debugMode) {
            logger.info("🗄️ [DATABASE] " + operation + " on " + table + ": " + details);
        }
    }
    
    /**
     * Log performance metrics (only shown in debug mode)
     */
    public void performance(String operation, long durationMs) {
        if (debugMode) {
            logger.info("⏱️ [PERFORMANCE] " + operation + " took " + durationMs + "ms");
        }
    }
    
    /**
     * Log cache operations (only shown in debug mode)
     */
    public void cache(String operation, String key, String details) {
        if (debugMode) {
            logger.info("💾 [CACHE] " + operation + " key: " + key + " - " + details);
        }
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
        logger.warning("🔒 [SECURITY] " + event + ": " + details);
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
}
