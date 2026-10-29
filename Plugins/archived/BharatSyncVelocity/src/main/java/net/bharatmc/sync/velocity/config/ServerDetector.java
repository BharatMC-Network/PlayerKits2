package net.bharatmc.sync.velocity.config;

import com.velocitypowered.api.proxy.ProxyServer;
import com.velocitypowered.api.proxy.server.RegisteredServer;
import org.slf4j.Logger;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

/**
 * Server Detection System for Velocity Plugin
 * Automatically detects server names from velocity.toml and current server context
 */
public class ServerDetector {
    
    private final Logger logger;
    private final ProxyServer proxyServer;
    private final Path velocityConfigPath;
    private Map<String, String> serverMappings;
    private String detectedServerName;
    
    public ServerDetector(Logger logger, ProxyServer proxyServer, Path velocityConfigPath) {
        this.logger = logger;
        this.proxyServer = proxyServer;
        this.velocityConfigPath = velocityConfigPath;
        this.serverMappings = new HashMap<>();
        this.detectedServerName = null;
    }
    
    /**
     * Initialize server detection
     */
    public void initialize() {
        try {
            loadServerMappingsFromConfig();
            detectCurrentServer();
            logServerInfo();
        } catch (Exception e) {
            logger.error("❌ Failed to initialize server detection: " + e.getMessage());
            // Fallback to default
            detectedServerName = "lobby";
        }
    }
    
    /**
     * Load server mappings from velocity.toml
     */
    private void loadServerMappingsFromConfig() throws IOException {
        if (!Files.exists(velocityConfigPath)) {
            logger.warn("⚠️ Velocity config file not found: " + velocityConfigPath);
            return;
        }
        
        List<String> lines = Files.readAllLines(velocityConfigPath);
        boolean inServersSection = false;
        
        for (String line : lines) {
            line = line.trim();
            
            // Check if we're entering the [servers] section
            if (line.equals("[servers]")) {
                inServersSection = true;
                continue;
            }
            
            // Check if we're leaving the [servers] section
            if (inServersSection && line.startsWith("[")) {
                inServersSection = false;
                continue;
            }
            
            // Parse server mappings
            if (inServersSection && line.contains("=")) {
                String[] parts = line.split("=", 2);
                if (parts.length == 2) {
                    String serverName = parts[0].trim();
                    String serverAddress = parts[1].trim().replace("\"", "");
                    
                    // Skip comments and empty lines
                    if (!serverName.startsWith("#") && !serverName.isEmpty()) {
                        serverMappings.put(serverName, serverAddress);
                        logger.info("📋 Found server mapping: " + serverName + " -> " + serverAddress);
                    }
                }
            }
        }
        
        logger.info("📋 Loaded " + serverMappings.size() + " server mappings from velocity.toml");
    }
    
    /**
     * Detect current server based on available servers and context
     */
    private void detectCurrentServer() {
        // Method 1: Use environment variable if available (highest priority)
        String envServerName = System.getenv("SERVER_NAME");
        if (envServerName != null && !envServerName.isEmpty()) {
            detectedServerName = envServerName;
            logger.info("🌍 Using server name from environment: " + envServerName);
            return;
        }
        
        // Method 2: Velocity proxy should always identify as "velocity-proxy"
        // This is a proxy server, not a game server
        detectedServerName = "velocity-proxy";
        logger.info("🎯 Velocity proxy detected - using server name: " + detectedServerName);
    }
    
    /**
     * Get the detected server name
     */
    public String getDetectedServerName() {
        return detectedServerName != null ? detectedServerName : "lobby";
    }
    
    /**
     * Get all available server names
     */
    public Set<String> getAvailableServerNames() {
        return new HashSet<>(serverMappings.keySet());
    }
    
    /**
     * Check if a server name is valid
     */
    public boolean isValidServerName(String serverName) {
        return serverMappings.containsKey(serverName);
    }
    
    /**
     * Get server address for a server name
     */
    public String getServerAddress(String serverName) {
        return serverMappings.get(serverName);
    }
    
    /**
     * Log server information
     */
    private void logServerInfo() {
        logger.info("🔍 === SERVER DETECTION RESULTS ===");
        logger.info("🎯 Detected Server: " + getDetectedServerName());
        logger.info("📋 Available Servers: " + getAvailableServerNames());
        logger.info("🌍 Environment SERVER_NAME: " + System.getenv("SERVER_NAME"));
        logger.info("🔍 === END SERVER DETECTION ===");
    }
    
    /**
     * Reload server mappings (useful for config reloads)
     */
    public void reload() {
        logger.info("🔄 Reloading server detection...");
        serverMappings.clear();
        detectedServerName = null;
        initialize();
    }
}
