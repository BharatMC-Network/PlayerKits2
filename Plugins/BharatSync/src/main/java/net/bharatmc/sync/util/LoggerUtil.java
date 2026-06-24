package net.bharatmc.sync.util;

import java.util.function.Consumer;

/**
 * Simple LoggerUtil for backend plugin
 */
public class LoggerUtil {
    
    public static Consumer<String> createDebugLogger(Consumer<String> logger, boolean debugMode) {
        return debugMode ? logger : msg -> {}; // Only log if debug mode is enabled
    }
    
    public static Consumer<String> createErrorLogger(Consumer<String> logger) {
        return logger; // Always log errors
    }
}
