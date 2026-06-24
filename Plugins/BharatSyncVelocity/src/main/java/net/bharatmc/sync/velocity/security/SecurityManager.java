package net.bharatmc.sync.velocity.security;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Consumer;

/**
 * Security Manager for Velocity Plugin
 * Handles API key security, validation, and other security measures
 */
public class SecurityManager {
    
    private static SecurityManager instance;
    private final Consumer<String> logger;
    private final ConcurrentMap<String, String> apiKeyHashes;
    private final SecureRandom secureRandom;
    
    // Security configuration
    private static final String HASH_ALGORITHM = "SHA-256";
    private static final int API_KEY_LENGTH = 32;
    private static final int MAX_FAILED_ATTEMPTS = 5;
    private static final long LOCKOUT_DURATION = 300000; // 5 minutes
    
    // Failed attempt tracking
    private final ConcurrentMap<String, FailedAttempt> failedAttempts;
    
    private SecurityManager(Consumer<String> logger) {
        this.logger = logger;
        this.apiKeyHashes = new ConcurrentHashMap<>();
        this.secureRandom = new SecureRandom();
        this.failedAttempts = new ConcurrentHashMap<>();
    }
    
    /**
     * Get singleton instance
     */
    public static synchronized SecurityManager getInstance(Consumer<String> logger) {
        if (instance == null) {
            instance = new SecurityManager(logger);
        }
        return instance;
    }
    
    /**
     * Validate API key
     */
    public boolean validateApiKey(String apiKey, String expectedApiKey) {
        if (apiKey == null || expectedApiKey == null) {
            return false;
        }
        
        // Check for rate limiting
        String clientId = getClientIdentifier();
        if (isRateLimited(clientId)) {
            logger.accept("🚨 Rate limited API key validation attempt from " + clientId);
            return false;
        }
        
        boolean isValid = apiKey.equals(expectedApiKey);
        
        if (!isValid) {
            recordFailedAttempt(clientId);
            logger.accept("⚠️ Invalid API key attempt from " + clientId);
        } else {
            clearFailedAttempts(clientId);
        }
        
        return isValid;
    }
    
    /**
     * Hash API key for secure storage
     */
    public String hashApiKey(String apiKey) {
        try {
            MessageDigest digest = MessageDigest.getInstance(HASH_ALGORITHM);
            byte[] hash = digest.digest(apiKey.getBytes());
            return Base64.getEncoder().encodeToString(hash);
        } catch (NoSuchAlgorithmException e) {
            logger.accept("❌ Error hashing API key: " + e.getMessage());
            return null;
        }
    }
    
    /**
     * Generate secure API key
     */
    public String generateApiKey() {
        byte[] keyBytes = new byte[API_KEY_LENGTH];
        secureRandom.nextBytes(keyBytes);
        return Base64.getEncoder().encodeToString(keyBytes);
    }
    
    /**
     * Sanitize API key for logging (hide most characters)
     */
    public String sanitizeApiKeyForLogging(String apiKey) {
        if (apiKey == null || apiKey.length() < 8) {
            return "***";
        }
        
        return apiKey.substring(0, 4) + "..." + apiKey.substring(apiKey.length() - 4);
    }
    
    /**
     * Check if client is rate limited
     */
    private boolean isRateLimited(String clientId) {
        FailedAttempt attempt = failedAttempts.get(clientId);
        if (attempt == null) {
            return false;
        }
        
        long now = System.currentTimeMillis();
        if (now - attempt.getLastAttempt() > LOCKOUT_DURATION) {
            failedAttempts.remove(clientId);
            return false;
        }
        
        return attempt.getCount() >= MAX_FAILED_ATTEMPTS;
    }
    
    /**
     * Record failed attempt
     */
    private void recordFailedAttempt(String clientId) {
        FailedAttempt attempt = failedAttempts.computeIfAbsent(clientId, k -> new FailedAttempt());
        attempt.increment();
        
        if (attempt.getCount() >= MAX_FAILED_ATTEMPTS) {
            logger.accept("🚨 Client " + clientId + " has been rate limited due to " + 
                attempt.getCount() + " failed attempts");
        }
    }
    
    /**
     * Clear failed attempts for client
     */
    private void clearFailedAttempts(String clientId) {
        failedAttempts.remove(clientId);
    }
    
    /**
     * Get client identifier (simplified for this context)
     */
    private String getClientIdentifier() {
        // In a real implementation, this would be based on IP address or other identifying factors
        return "client-" + Thread.currentThread().getId();
    }
    
    /**
     * Validate command for security
     */
    public boolean isCommandSecure(String command) {
        if (command == null || command.trim().isEmpty()) {
            return false;
        }
        
        // Check for dangerous patterns
        String lowerCommand = command.toLowerCase();
        
        // Block system commands
        if (lowerCommand.contains("system") || lowerCommand.contains("exec") || 
            lowerCommand.contains("runtime") || lowerCommand.contains("process")) {
            return false;
        }
        
        // Block file system access
        if (lowerCommand.contains("file:") || lowerCommand.contains("file://") ||
            lowerCommand.contains("..") || lowerCommand.contains("~")) {
            return false;
        }
        
        // Block network access
        if (lowerCommand.contains("curl") || lowerCommand.contains("wget") ||
            lowerCommand.contains("ping") || lowerCommand.contains("telnet")) {
            return false;
        }
        
        return true;
    }
    
    /**
     * Get security statistics
     */
    public String getSecurityStats() {
        return String.format("Rate Limited Clients: %d, API Key Hashes: %d", 
            failedAttempts.size(), apiKeyHashes.size());
    }
    
    /**
     * Clear security data
     */
    public void clearSecurityData() {
        failedAttempts.clear();
        apiKeyHashes.clear();
        logger.accept("🧹 Security data cleared");
    }
    
    /**
     * Failed attempt tracking class
     */
    private static class FailedAttempt {
        private int count = 0;
        private long lastAttempt = System.currentTimeMillis();
        
        public void increment() {
            this.count++;
            this.lastAttempt = System.currentTimeMillis();
        }
        
        public int getCount() {
            return count;
        }
        
        public long getLastAttempt() {
            return lastAttempt;
        }
    }
}
