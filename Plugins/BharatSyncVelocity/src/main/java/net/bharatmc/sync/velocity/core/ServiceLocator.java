package net.bharatmc.sync.velocity.core;

import net.bharatmc.sync.velocity.BharatSyncVelocity;
import net.bharatmc.sync.velocity.config.ConfigManager;
import net.bharatmc.sync.velocity.error.ErrorHandler;
import net.bharatmc.sync.velocity.http.ApiClient;
import net.bharatmc.sync.velocity.http.ConnectionPoolManager;
import net.bharatmc.sync.velocity.jobs.CommandJobManager;
import net.bharatmc.sync.velocity.messages.VelocityMessageSender;
import net.bharatmc.sync.velocity.security.SecurityManager;
import net.bharatmc.store.common.http.EnhancedApiClient;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Consumer;

/**
 * Service Locator for Velocity Plugin
 * Provides centralized access to services and reduces coupling
 */
public class ServiceLocator {
    
    private static ServiceLocator instance;
    private final ConcurrentMap<Class<?>, Object> services;
    private final Consumer<String> logger;
    
    private ServiceLocator(Consumer<String> logger) {
        this.logger = logger;
        this.services = new ConcurrentHashMap<>();
    }
    
    /**
     * Get singleton instance
     */
    public static synchronized ServiceLocator getInstance(Consumer<String> logger) {
        if (instance == null) {
            instance = new ServiceLocator(logger);
        }
        return instance;
    }
    
    /**
     * Register a service
     */
    public <T> void registerService(Class<T> serviceClass, T service) {
        services.put(serviceClass, service);
        logger.accept("🔧 Registered service: " + serviceClass.getSimpleName());
    }
    
    /**
     * Get a service
     */
    @SuppressWarnings("unchecked")
    public <T> T getService(Class<T> serviceClass) {
        Object service = services.get(serviceClass);
        if (service == null) {
            throw new IllegalStateException("Service not found: " + serviceClass.getSimpleName());
        }
        return (T) service;
    }
    
    /**
     * Check if a service is registered
     */
    public boolean hasService(Class<?> serviceClass) {
        return services.containsKey(serviceClass);
    }
    
    /**
     * Initialize all core services
     */
    public void initializeServices(BharatSyncVelocity plugin, net.bharatmc.sync.velocity.util.MessageManager messageManager) {
        try {
            // Register core services
            registerService(ConfigManager.class, new ConfigManager(plugin));
            registerService(ErrorHandler.class, ErrorHandler.getInstance(plugin.getLogger()::error));
            registerService(SecurityManager.class, SecurityManager.getInstance(plugin.getLogger()::info));
            registerService(ConnectionPoolManager.class, ConnectionPoolManager.getInstance(plugin.getLogger()::info));
            
            // Get config manager for dependent services
            ConfigManager configManager = getService(ConfigManager.class);
            configManager.loadConfig();
            
            // Register dependent services
            registerService(ApiClient.class, new ApiClient(configManager, plugin.getLogger()));
            registerService(EnhancedApiClient.class, new EnhancedApiClient(
                configManager.getApiUrl(),
                configManager.getApiKey(),
                configManager.getApiSecret(),
                plugin.getLogger()::info
            ));
            registerService(VelocityMessageSender.class, new VelocityMessageSender(
                plugin.getServer(),
                configManager.getServerName(),
                plugin.getLogger()::info,
                messageManager
            ));
            
            // Register job manager if command execution is enabled
            if (configManager.isEnableCommandExecution()) {
                registerService(CommandJobManager.class, new CommandJobManager(plugin, getService(ApiClient.class)));
            }
            
            logger.accept("✅ All services initialized successfully");
            
        } catch (Exception e) {
            logger.accept("❌ Failed to initialize services: " + e.getMessage());
            throw new RuntimeException("Service initialization failed", e);
        }
    }
    
    /**
     * Shutdown all services
     */
    public void shutdownServices() {
        try {
            // Shutdown services in reverse order
            if (hasService(CommandJobManager.class)) {
                getService(CommandJobManager.class).shutdown();
            }
            
            if (hasService(ConnectionPoolManager.class)) {
                getService(ConnectionPoolManager.class).shutdown();
            }
            
            // Clear all services
            services.clear();
            logger.accept("✅ All services shutdown successfully");
            
        } catch (Exception e) {
            logger.accept("❌ Error during service shutdown: " + e.getMessage());
        }
    }
    
    /**
     * Get service statistics
     */
    public String getServiceStats() {
        StringBuilder stats = new StringBuilder();
        stats.append("=== Service Statistics ===\n");
        stats.append("Registered Services: ").append(services.size()).append("\n");
        
        for (Class<?> serviceClass : services.keySet()) {
            stats.append("- ").append(serviceClass.getSimpleName()).append("\n");
        }
        
        return stats.toString();
    }
    
    /**
     * Clear all services (for testing)
     */
    public void clearServices() {
        services.clear();
        logger.accept("🧹 All services cleared");
    }
}
