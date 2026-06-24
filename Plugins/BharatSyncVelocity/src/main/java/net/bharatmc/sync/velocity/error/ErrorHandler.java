package net.bharatmc.sync.velocity.error;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Consumer;

/**
 * Centralized Error Handler for Velocity Plugin
 * Provides consistent error handling, logging, and recovery mechanisms
 */
public class ErrorHandler {
    
    private static ErrorHandler instance;
    private final Consumer<String> logger;
    private final ConcurrentMap<String, ErrorStats> errorStats;
    
    // Error categories
    public enum ErrorCategory {
        CONFIGURATION("Configuration Error"),
        NETWORK("Network Error"),
        VALIDATION("Validation Error"),
        SECURITY("Security Error"),
        PERFORMANCE("Performance Error"),
        UNKNOWN("Unknown Error");
        
        private final String description;
        
        ErrorCategory(String description) {
            this.description = description;
        }
        
        public String getDescription() {
            return description;
        }
    }
    
    // Error severity levels
    public enum ErrorSeverity {
        LOW("Low"),
        MEDIUM("Medium"),
        HIGH("High"),
        CRITICAL("Critical");
        
        private final String description;
        
        ErrorSeverity(String description) {
            this.description = description;
        }
        
        public String getDescription() {
            return description;
        }
    }
    
    private ErrorHandler(Consumer<String> logger) {
        this.logger = logger;
        this.errorStats = new ConcurrentHashMap<>();
    }
    
    /**
     * Get singleton instance
     */
    public static synchronized ErrorHandler getInstance(Consumer<String> logger) {
        if (instance == null) {
            instance = new ErrorHandler(logger);
        }
        return instance;
    }
    
    /**
     * Handle an error with category and severity
     */
    public void handleError(String context, Exception error, ErrorCategory category, ErrorSeverity severity) {
        String errorKey = category.name() + "_" + context;
        ErrorStats stats = errorStats.computeIfAbsent(errorKey, k -> new ErrorStats());
        stats.incrementCount();
        stats.setLastError(error);
        
        // Log based on severity
        String logMessage = String.format("[%s] %s in %s: %s", 
            severity.getDescription(), category.getDescription(), context, error.getMessage());
        
        switch (severity) {
            case CRITICAL:
                logger.accept("🚨 CRITICAL ERROR: " + logMessage);
                break;
            case HIGH:
                logger.accept("❌ HIGH ERROR: " + logMessage);
                break;
            case MEDIUM:
                logger.accept("⚠️ MEDIUM ERROR: " + logMessage);
                break;
            case LOW:
                logger.accept("ℹ️ LOW ERROR: " + logMessage);
                break;
        }
        
        // Log stack trace for high severity errors
        if (severity == ErrorSeverity.HIGH || severity == ErrorSeverity.CRITICAL) {
            logger.accept("Stack trace: " + getStackTrace(error));
        }
    }
    
    /**
     * Handle a configuration error
     */
    public void handleConfigurationError(String context, Exception error) {
        handleError(context, error, ErrorCategory.CONFIGURATION, ErrorSeverity.HIGH);
    }
    
    /**
     * Handle a network error
     */
    public void handleNetworkError(String context, Exception error) {
        handleError(context, error, ErrorCategory.NETWORK, ErrorSeverity.MEDIUM);
    }
    
    /**
     * Handle a validation error
     */
    public void handleValidationError(String context, Exception error) {
        handleError(context, error, ErrorCategory.VALIDATION, ErrorSeverity.MEDIUM);
    }
    
    /**
     * Handle a security error
     */
    public void handleSecurityError(String context, Exception error) {
        handleError(context, error, ErrorCategory.SECURITY, ErrorSeverity.CRITICAL);
    }
    
    /**
     * Handle a performance error
     */
    public void handlePerformanceError(String context, Exception error) {
        handleError(context, error, ErrorCategory.PERFORMANCE, ErrorSeverity.LOW);
    }
    
    /**
     * Handle an unknown error
     */
    public void handleUnknownError(String context, Exception error) {
        handleError(context, error, ErrorCategory.UNKNOWN, ErrorSeverity.MEDIUM);
    }
    
    /**
     * Get error statistics
     */
    public String getErrorStats() {
        StringBuilder stats = new StringBuilder();
        stats.append("=== Error Statistics ===\n");
        
        for (String key : errorStats.keySet()) {
            ErrorStats stat = errorStats.get(key);
            stats.append(String.format("%s: %d occurrences, last: %s\n", 
                key, stat.getCount(), stat.getLastErrorTime()));
        }
        
        return stats.toString();
    }
    
    /**
     * Clear error statistics
     */
    public void clearErrorStats() {
        errorStats.clear();
        logger.accept("🧹 Error statistics cleared");
    }
    
    /**
     * Get stack trace as string
     */
    private String getStackTrace(Exception error) {
        StringBuilder sb = new StringBuilder();
        for (StackTraceElement element : error.getStackTrace()) {
            sb.append("\n  at ").append(element.toString());
        }
        return sb.toString();
    }
    
    /**
     * Error statistics class
     */
    private static class ErrorStats {
        private int count = 0;
        private Exception lastError;
        private long lastErrorTime = 0;
        
        public void incrementCount() {
            this.count++;
            this.lastErrorTime = System.currentTimeMillis();
        }
        
        public void setLastError(Exception error) {
            this.lastError = error;
        }
        
        public int getCount() {
            return count;
        }
        
        public Exception getLastError() {
            return lastError;
        }
        
        public long getLastErrorTime() {
            return lastErrorTime;
        }
    }
}
