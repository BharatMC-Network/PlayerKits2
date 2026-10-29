package net.bharatmc.sync.velocity;

import net.bharatmc.sync.velocity.commands.BMCVCommand;
import net.bharatmc.sync.velocity.config.ConfigManager;
import net.bharatmc.sync.velocity.core.ServiceLocator;
import net.bharatmc.sync.velocity.http.ApiClient;
import net.bharatmc.sync.velocity.jobs.CommandJobManager;
import net.bharatmc.sync.velocity.listeners.ServerSwitchListener;
import net.bharatmc.sync.velocity.messages.VelocityMessageSender;
import net.bharatmc.sync.velocity.error.ErrorHandler;
import net.bharatmc.sync.velocity.redis.RedisSyncManager;
import net.bharatmc.sync.velocity.util.DebugLogger;
import net.bharatmc.sync.velocity.util.MessageManager;
import net.bharatmc.store.common.http.EnhancedApiClient;
import net.bharatmc.store.common.status.PluginStatus;
import net.bharatmc.sync.velocity.utils.BharatMCBanner;
import com.google.inject.Inject;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.proxy.ProxyInitializeEvent;
import com.velocitypowered.api.event.proxy.ProxyShutdownEvent;
import com.velocitypowered.api.plugin.Dependency;
import com.velocitypowered.api.plugin.Plugin;
import com.velocitypowered.api.plugin.annotation.DataDirectory;
import com.velocitypowered.api.proxy.ProxyServer;
import com.velocitypowered.api.proxy.messages.ChannelIdentifier;
import com.velocitypowered.api.proxy.messages.MinecraftChannelIdentifier;
import org.slf4j.Logger;

import java.nio.file.Path;
import java.util.concurrent.TimeUnit;

/**
 * BharatMC Store Velocity Proxy Plugin
 * Handles command jobs for Velocity proxy
 */
@Plugin(
        id = "bharatsync-velocity",
        name = "BharatSync Velocity",
        version = "1.0.0",
        description = "Velocity proxy integration for BharatSync",
        authors = {"BharatMC"},
        dependencies = {
                @Dependency(id = "bharatmc-login", optional = true)
        }
)
public class BharatSyncVelocity {

    private final ProxyServer server;
    private final Logger logger;
    private final Path dataDirectory;

    private ServiceLocator serviceLocator;
    private long startTime;
    private DebugLogger debugLogger;
    private MessageManager messageManager;

    private RedisSyncManager redisSyncManager;

    // Plugin messaging channel identifier
    private static final ChannelIdentifier CHANNEL_IDENTIFIER = MinecraftChannelIdentifier.create("bharatmc", "store");

    @Inject
    public BharatSyncVelocity(ProxyServer server, Logger logger, @DataDirectory Path dataDirectory) {
        this.server = server;
        this.logger = logger;
        this.dataDirectory = dataDirectory;
    }

    @Subscribe
    public void onProxyInitialization(ProxyInitializeEvent event) {
        // Display BharatMC banner
        BharatMCBanner banner = BharatMCBanner.forVelocity("1.0.0", "1.21.1");
        banner.displayFullStartupSequence();

        // Plugin starting
        startTime = System.currentTimeMillis();

        try {
            // Initialize service locator FIRST
            serviceLocator = ServiceLocator.getInstance(logger::info);

            // Initialize message manager BEFORE service locator
            messageManager = new MessageManager(this);

            // Initialize services with message manager
            serviceLocator.initializeServices(this, messageManager);

            // Initialize debug logger AFTER service locator is ready
            debugLogger = new DebugLogger(this);

            // Get services from locator
            ConfigManager configManager = serviceLocator.getService(ConfigManager.class);

            // Initialize job manager only if command execution is enabled
            if (configManager.isEnableCommandExecution()) {
                CommandJobManager jobManager = serviceLocator.getService(CommandJobManager.class);

                // Register event listeners
                server.getEventManager().register(this, new ServerSwitchListener(this, jobManager));

                // Start scheduled task
                startScheduledTask();

                // Command execution enabled
            } else {
                // Command execution disabled
            }

            // Register commands
            server.getCommandManager().register("bmcv", new BMCVCommand(this).createCommand());
            // BMC command removed - now handled by Backend plugin on game servers

            // Register plugin messaging channel
            server.getChannelRegistrar().register(CHANNEL_IDENTIFIER);
            // Plugin messaging channel registered

            // Register available game servers with backend
            registerServer();

            // Initialize Redis sync manager if dependency is present
            if (server.getPluginManager().getPlugin("bharatmc-login").isPresent()) {
                this.redisSyncManager = new RedisSyncManager(this);
            } else {
                logger.warn("⚠️ bharatmc-login not found. Shared Redis sync will be disabled.");
            }

            // WebSocket initialization disabled in favor of Redis
            // initializeWebSocketClient();

            // Plugin enabled successfully

            // Display completion banner
            banner.displayCompletionBanner();

        } catch (Exception e) {
            ErrorHandler.getInstance(logger::error).handleUnknownError("pluginInitialization", e);
            logger.error("❌ Failed to enable plugin: " + e.getMessage(), e);
        }
    }

    @Subscribe
    public void onProxyShutdown(ProxyShutdownEvent event) {
        // Plugin disabling

        // Shutdown Redis sync manager
        if (redisSyncManager != null) {
            redisSyncManager.shutdown();
        }

        // Shutdown all services
        if (serviceLocator != null) {
            serviceLocator.shutdownServices();
        }

        // Plugin disabled
    }

    /**
     * Update backend about available game servers from velocity.toml
     * This reports available servers, not registers them as plugins
     */
    private void registerServer() {
        server.getScheduler()
                .buildTask(this, () -> {
                    try {
                        ConfigManager configManager = serviceLocator.getService(ConfigManager.class);
                        String apiUrl = configManager.getApiUrl();
                        String apiKey = configManager.getApiKey();

                        java.util.Collection<com.velocitypowered.api.proxy.server.RegisteredServer> velocityServers = server
                                .getAllServers();

                        java.util.List<String> serverNames = new java.util.ArrayList<>();
                        for (com.velocitypowered.api.proxy.server.RegisteredServer velocityServer : velocityServers) {
                            serverNames.add(velocityServer.getServerInfo().getName());
                        }

                        String baseUrl = apiUrl.endsWith("/") ? apiUrl.substring(0, apiUrl.length() - 1) : apiUrl;

                        java.net.http.HttpClient client = net.bharatmc.sync.velocity.http.ConnectionPoolManager
                                .getInstance(logger::info).getHttpClient();
                        java.net.http.HttpRequest request = java.net.http.HttpRequest.newBuilder()
                                .uri(java.net.URI.create(baseUrl + "/servers/update"))
                                .header("Content-Type", "application/json")
                                .header("x-api-key", apiKey)
                                .POST(java.net.http.HttpRequest.BodyPublishers.ofString(
                                        "{\"proxyServer\":\"" + configManager.getServerName() + "\",\"servers\":" +
                                                new com.google.gson.Gson().toJson(serverNames) + "}"))
                                .build();

                        // Non-blocking: sendAsync so we never block Velocity's scheduler thread
                        client.sendAsync(request, java.net.http.HttpResponse.BodyHandlers.ofString())
                                .thenAccept(response -> {
                                    if (response.statusCode() != 200 && response.statusCode() != 201) {
                                        logger.warn("⚠️ Failed to update available servers. Status: " + response.statusCode());
                                        if (serviceLocator.getService(ConfigManager.class).isDebugMode()) {
                                            logger.warn("Response: " + response.body());
                                        }
                                    }
                                })
                                .exceptionally(e -> {
                                    logger.error("❌ Failed to update available servers: " + e.getMessage());
                                    return null;
                                });

                    } catch (Exception e) {
                        logger.error("❌ Failed to build server-update request: " + e.getMessage());
                    }
                })
                .schedule();
    }

    private void startScheduledTask() {
        server.getScheduler()
                .buildTask(this, () -> {
                    if (serviceLocator.hasService(CommandJobManager.class)) {
                        CommandJobManager jobManager = serviceLocator.getService(CommandJobManager.class);
                        jobManager.fetchAndProcessJobs();
                    }
                })
                .repeat(15, TimeUnit.MINUTES) // 15-minute fallback sweep
                .schedule();

        logger.info("⏰ Scheduled fallback task started (every 15 minutes)");
    }

    /**
     * Reload configuration
     */
    /**
     * Reload configuration
     */
    public void reloadConfig() {
        try {
            ConfigManager configManager = serviceLocator.getService(ConfigManager.class);
            configManager.loadConfig();

            if (serviceLocator.hasService(ApiClient.class)) {
                ApiClient apiClient = serviceLocator.getService(ApiClient.class);
                apiClient.updateConfig(configManager);
            }

            // Reload Redis sync manager
            if (redisSyncManager != null) {
                redisSyncManager.shutdown();
            }
            if (configManager.isRedisEnabled() && server.getPluginManager().getPlugin("bharatmc-login").isPresent()) {
                redisSyncManager = new RedisSyncManager(this);
            }

            // Configuration reloaded
        } catch (Exception e) {
            logger.error("❌ Failed to reload configuration: " + e.getMessage(), e);
        }
    }

    // Getters
    public ProxyServer getServer() {
        return server;
    }

    public Logger getLogger() {
        return logger;
    }

    public Path getDataDirectory() {
        return dataDirectory;
    }

    public ConfigManager getConfigManager() {
        return serviceLocator.getService(ConfigManager.class);
    }

    public ApiClient getApiClient() {
        return serviceLocator.getService(ApiClient.class);
    }

    public CommandJobManager getJobManager() {
        return serviceLocator.hasService(CommandJobManager.class) ? serviceLocator.getService(CommandJobManager.class)
                : null;
    }

    public VelocityMessageSender getMessageSender() {
        return serviceLocator.getService(VelocityMessageSender.class);
    }

    public ServiceLocator getServiceLocator() {
        return serviceLocator;
    }

    public ChannelIdentifier getChannelIdentifier() {
        return CHANNEL_IDENTIFIER;
    }

    public DebugLogger getDebugLogger() {
        return debugLogger;
    }

    public MessageManager getMessageManager() {
        return messageManager;
    }

    public RedisSyncManager getRedisSyncManager() {
        return redisSyncManager;
    }
}
