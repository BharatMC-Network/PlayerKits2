package net.bharatmc.sync;

import net.bharatmc.sync.commands.BMCCommand;
import net.bharatmc.sync.commands.VoteCommand;
import net.bharatmc.sync.config.ConfigManager;
import net.bharatmc.sync.http.ApiClient;
import net.bharatmc.sync.messages.BackendMessageSender;
import net.bharatmc.sync.placeholders.ComprehensivePlaceholderExpansion;
import net.bharatmc.sync.util.AsyncSaver;
import net.bharatmc.sync.util.DebugLogger;
import net.bharatmc.sync.util.MiniMessageUtil;
import net.bharatmc.sync.util.MessageManager;

import net.bharatmc.sync.utils.BharatMCBanner;
import net.bharatmc.sync.jobs.CommandJobManager;
import net.bharatmc.sync.listeners.PlayerJoinListener;
import net.bharatmc.sync.listeners.StorePluginMessageListener;
import net.bharatmc.sync.listeners.DonationWebhookListener;
import net.bharatmc.sync.donation.DonationManager;
import net.bharatmc.sync.api.BharatMCAPI;
import net.bharatmc.sync.api.BharatMCAPIImpl;
import net.bharatmc.sync.util.ThreadManager;
import net.bharatmc.sync.redis.RedisSyncManager;
import net.bharatmc.sync.hooks.PlayerKits2Hook;
import net.bharatmc.sync.integrations.KitIntegrationManager;
import org.bukkit.plugin.ServicePriority;
import org.bukkit.plugin.java.JavaPlugin;

import org.bukkit.plugin.messaging.PluginMessageListener;
import com.google.common.io.ByteArrayDataInput;
import com.google.common.io.ByteStreams;

import java.util.logging.Logger;

/**
 * BharatMC Store Backend Plugin
 * Fetches command jobs from backend and executes them
 */
public class BharatSync extends JavaPlugin {

    private static BharatSync instance;
    private ConfigManager configManager;
    private ApiClient apiClient;
    private CommandJobManager jobManager;
    private Logger logger;
    private long startTime;
    private MessageManager messageManager;
    private BackendMessageSender messageSender;
    private ComprehensivePlaceholderExpansion comprehensivePlaceholderExpansion;
    private DebugLogger debugLogger;
    private DonationManager donationManager;
    private BharatMCAPI api;
    private KitIntegrationManager kitIntegrationManager;
    private net.bharatmc.sync.integrations.KitSyncManager kitSyncManager;
    private ThreadManager threadManager;
    private net.bharatmc.sync.pinata.PinataManager pinataManager;
    private RedisSyncManager redisSyncManager;
    private net.bharatmc.sync.listeners.VoteReminderManager voteReminderManager;

    private com.tcoded.folialib.FoliaLib foliaLib;

    private com.tcoded.folialib.wrapper.task.WrappedTask commandTask;
    private AsyncSaver asyncSaver;
    
    // Rate-limit guard: when the API returns 429, suppress further requests for a cooldown period
    private volatile long rateLimitedUntil = 0L;
    private static final long RATE_LIMIT_COOLDOWN_MS = 60_000L; // 60 seconds backoff
    private PlayerKits2Hook playerKitsHook;
    private net.bharatmc.sync.broadcast.BroadcastManager broadcastManager;
    private net.bharatmc.sync.hooks.BharatCoreHook bharatCoreHook;
    private net.bharatmc.sync.hooks.ExcellentCratesHook excellentCratesHook;
    private java.net.http.HttpClient httpClient;

    @Override
    public void onEnable() {
        instance = this;
        foliaLib = new com.tcoded.folialib.FoliaLib(this);
        // Display BharatMC banner
        BharatMCBanner banner = BharatMCBanner.forBackend("1.0.0", "1.21.1");
        banner.displayFullStartupSequence();

        instance = this;
        logger = getLogger();
        startTime = System.currentTimeMillis();
        this.asyncSaver = new AsyncSaver(this);
        
        // Initialize the shared HTTP client
        this.httpClient = java.net.http.HttpClient.newBuilder()
                .version(java.net.http.HttpClient.Version.HTTP_1_1)
                .followRedirects(java.net.http.HttpClient.Redirect.NORMAL)
                .connectTimeout(java.time.Duration.ofSeconds(10))
                .build();

        logger.info("=== BharatMC Store Backend Plugin Starting ===");

        try {
            // Initialize configuration FIRST
            configManager = new ConfigManager(this);
            configManager.loadConfig();

            // Initialize debug logger AFTER config manager is ready
            debugLogger = new DebugLogger(this);

            // Initialize API client
            apiClient = new ApiClient(configManager, httpClient, getLogger());

            // Initialize message system
            messageManager = new MessageManager(this);
            messageSender = new BackendMessageSender(this, configManager.getServerName(), logger::info);

            // Initialize and register API
            api = new BharatMCAPIImpl(this);
            getServer().getServicesManager().register(BharatMCAPI.class, api, this, ServicePriority.Normal);
            logger.info("🔌 Registered BharatMCAPI service");

            // Initialize job manager
            jobManager = new CommandJobManager(this, apiClient);

            // Initialize Hooks
            playerKitsHook = new PlayerKits2Hook(this);
            excellentCratesHook = new net.bharatmc.sync.hooks.ExcellentCratesHook(this);
            bharatCoreHook = new net.bharatmc.sync.hooks.BharatCoreHook(this);
            

            // Initialize modern threading first (Java 21 Virtual Threads)
            threadManager = new ThreadManager(this);
            logger.info("⚡ Modern Threading Engine (Java 21) initialized");

            // Extract default DeluxeMenus files
            // extractDefaultMenus();

            // Initialize MenuManager for native coinshop GUIs
            // menuManager = new net.bharatmc.sync.gui.MenuManager(this);
            // menuManager.loadMenus();

            // Initialize dynamic cosmetic shop system
            // cosmeticShopManager = new net.bharatmc.sync.cosmetics.CosmeticShopManager(this);
            // cosmeticShopManager.loadCategories();


            // Initialize integrations
            kitIntegrationManager = new KitIntegrationManager(this);
            logger.info("🛠️ Kit Integration Manager initialized");
            
            kitSyncManager = new net.bharatmc.sync.integrations.KitSyncManager(this, httpClient);
            logger.info("📦 Kit Sync Manager initialized");

            // Initialize Redis Real-time Sync (Push-based)
            redisSyncManager = new RedisSyncManager(this);
            redisSyncManager.requestEventSync();

            // Register commands
            BMCCommand bmcCommand = new BMCCommand(this);

            // Main unified command - handles all functions
            org.bukkit.command.PluginCommand bmcCmd = getCommand("bmc");
            if (bmcCmd != null) {
                bmcCmd.setExecutor(bmcCommand);
                bmcCmd.setTabCompleter(bmcCommand);
            } else {
                logger.severe("❌ Failed to register 'bmc' command - command not found in plugin.yml!");
            }

            // Quick vote command
            org.bukkit.command.PluginCommand voteCmd = getCommand("vote");
            if (voteCmd != null) {
                voteCmd.setExecutor(new VoteCommand(this));
            } else {
                logger.warning("⚠️ Failed to register 'vote' command - command not found in plugin.yml!");
            }

            // Register event listeners
            getServer().getPluginManager().registerEvents(new PlayerJoinListener(jobManager, this), this);
            // getServer().getPluginManager().registerEvents(menuManager, this);
            // getServer().getPluginManager().registerEvents(cosmeticShopManager, this);

            // Register donation webhook listener for automatic donation processing
            getServer().getPluginManager().registerEvents(new DonationWebhookListener(this), this);
            this.voteReminderManager = new net.bharatmc.sync.listeners.VoteReminderManager(this);
            getServer().getPluginManager().registerEvents(this.voteReminderManager, this);
            logger.info("💰 Registered donation webhook listener for automatic donation processing");

            // Create the plugin message listener instance
            StorePluginMessageListener pluginMessageListener = new StorePluginMessageListener(this);

            // Register plugin message listener for BharatMC store channel
            getServer().getMessenger().registerIncomingPluginChannel(this, "bharatmc:store", pluginMessageListener);
            getServer().getMessenger().registerOutgoingPluginChannel(this, "bharatmc:store");
            logger.info("📞 Registered plugin message listener for channel: bharatmc:store");

            // Register BungeeCord plugin messaging channel for cross-server broadcasts
            getServer().getMessenger().registerOutgoingPluginChannel(this, "BungeeCord");
            getServer().getMessenger().registerIncomingPluginChannel(this, "BungeeCord", pluginMessageListener);
            logger.info("📞 Registered BungeeCord plugin channels for cross-server communication");

            // Register PlaceholderAPI expansions
            if (getServer().getPluginManager().getPlugin("PlaceholderAPI") != null) {
                logger.info("🔍 Registering unified BharatSync Placeholder expansion...");

                // Comprehensive placeholders (Unified)
                comprehensivePlaceholderExpansion = new ComprehensivePlaceholderExpansion(this);
                if (comprehensivePlaceholderExpansion.register()) {
                    logger.info("✅ BharatSync PlaceholderExpansion registered successfully (Unified)");
                } else {
                    logger.warning("⚠️ Failed to register BharatSync PlaceholderExpansion");
                }
                
                if (new net.bharatmc.sync.placeholders.LegacyPlaceholderExpansion(this, comprehensivePlaceholderExpansion).register()) {
                    logger.info("✅ BharatSync Legacy PlaceholderExpansion registered ('bharatsync' identifier)");
                }
            } else {
                logger.info("ℹ️ PlaceholderAPI not found, placeholders will not be available");
            }

            // Initialize MiniMessage system
            MiniMessageUtil.initialize(this);
            logger.info("🎨 MiniMessage system initialized");

            // Initialize donation manager
            donationManager = new DonationManager(this);
            logger.info("✨ Donation manager initialized");

            broadcastManager = new net.bharatmc.sync.broadcast.BroadcastManager(this);

            logger.info("o Broadcast manager initialized");

            pinataManager = new net.bharatmc.sync.pinata.PinataManager(this);
            logger.info("✨ Pinata manager initialized");

            // Register server with backend API
            registerServer();

            // Start scheduled task
            startScheduledTask();

            logger.info("✅ BharatMC Store Backend Plugin enabled successfully!");
            logger.info("📋 Server: " + configManager.getServerName());
            logger.info("🌐 API URL: " + configManager.getApiUrl());
            logger.info("⚙️ Max Commands Per Poll: " + configManager.getMaxCommandsPerPoll());
            logger.info("⏱️ Command Timeout: " + configManager.getCommandTimeout() + "s");
            logger.info("🔧 Debug Mode: " + configManager.isDebugMode());
            logger.info("📊 Log Level: " + configManager.getLogLevel());

            // Display completion banner
            banner.displayCompletionBanner();

        } catch (Exception e) {
            logger.severe("❌ Failed to enable plugin: " + e.getMessage());
            e.printStackTrace();
            getServer().getPluginManager().disablePlugin(this);
        }
    }

    @Override
    public void onDisable() {
        if (broadcastManager != null) {
            broadcastManager.shutdown();
        }
        if (redisSyncManager != null) {
            redisSyncManager.shutdown();
        }
        
        if (jobManager != null) {
            jobManager.shutdown();
        }
        
        if (threadManager != null) {
            threadManager.shutdown();
        }

        if (asyncSaver != null) {
            asyncSaver.flushAll();
        }

        logger.info("✅ BharatMC Store Backend Plugin disabled");
    }

    /**
     * Register server with backend API
     */
    private void registerServer() {
        foliaLib.getImpl().runAsync((task) -> {
            try {
                String serverName = configManager.getServerName();
                String apiUrl = configManager.getApiUrl();
                String apiKey = configManager.getApiKey();

                logger.info("🔗 Registering server '" + serverName + "' with backend API...");

                java.net.http.HttpRequest request = java.net.http.HttpRequest.newBuilder()
                        .uri(java.net.URI.create(apiUrl + "/servers/register"))
                        .header("Content-Type", "application/json")
                        .header("x-api-key", apiKey)
                        .POST(java.net.http.HttpRequest.BodyPublishers.ofString(
                                "{\"serverName\":\"" + serverName + "\",\"pluginType\":\"backend\"}"))
                        .build();

                // Non-blocking: sendAsync so we don't block the async thread
                httpClient.sendAsync(request, java.net.http.HttpResponse.BodyHandlers.ofString())
                        .thenAccept(response -> {
                            if (response.statusCode() == 200 || response.statusCode() == 201) {
                                logger.info("✅ Server '" + serverName + "' registered successfully with backend API");
                            } else {
                                logger.warning("⚠️ Server registration returned status: " + response.statusCode());
                                if (configManager.isDebugMode()) {
                                    logger.warning("Response: " + response.body());
                                }
                            }
                        })
                        .exceptionally(e -> {
                            logger.severe("❌ Failed to register server: " + e.getMessage());
                            return null;
                        });

            } catch (Exception e) {
                logger.severe("❌ Failed to build server-registration request: " + e.getMessage());
            }
        });
    }

    /**
     * Start the scheduled task to fetch command jobs
     */
    private void startScheduledTask() {
        if (commandTask != null && !commandTask.isCancelled()) {
            commandTask.cancel();
        }

        commandTask = foliaLib.getImpl().runTimerAsync(() -> { if (jobManager != null) jobManager.fetchAndProcessJobs(); }, 20L, 18000L);

        logger.info("⏰ Scheduled fallback task started (every 15 minutes)");
    }

    /**
     * Returns true if the plugin is currently rate-limited by the API (HTTP 429).
     */
    public boolean isRateLimited() {
        return System.currentTimeMillis() < rateLimitedUntil;
    }

    /**
     * Flags the plugin as rate-limited by the API (HTTP 429).
     * Suppresses further requests for the cooldown period.
     */
    public void flagRateLimit() {
        this.rateLimitedUntil = System.currentTimeMillis() + RATE_LIMIT_COOLDOWN_MS;
        logger.warning("⚠️ Rate limit flag activated. Pausing all API requests for " + (RATE_LIMIT_COOLDOWN_MS / 1000) + " seconds.");
    }

    /**
     * Reload plugin configuration
     */
    public void reloadPluginConfig() {
        try {
            configManager.loadConfig();
            if (messageManager != null) {
                messageManager.reload();
            }

            // Recreate API client with new config
            apiClient = new ApiClient(configManager, httpClient, getLogger());

            // Update JobManager with new client
            if (jobManager != null) {
                jobManager.updateApiClient(apiClient);
                logger.info("🔄 Updated JobManager API Client");
            }

            // Restart tasks
            if (redisSyncManager == null) {
                startScheduledTask();
            } else {
                // Keep as fallback but at a slower rate
                startScheduledTask();
            }

            logger.info("✅ Configuration reloaded successfully");
        } catch (Exception e) {
            logger.severe("❌ Failed to reload configuration: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Getters
    public static BharatSync getInstance() {
        return instance;
    }

    public ConfigManager getConfigManager() {
        return configManager;
    }

    public com.tcoded.folialib.FoliaLib getFoliaLib() { return foliaLib; }

    public ApiClient getApiClient() {
        return apiClient;
    }

    public CommandJobManager getJobManager() {
        return jobManager;
    }

    /**
     * Get the message sender instance
     */
    public net.bharatmc.sync.broadcast.BroadcastManager getBroadcastManager() { return broadcastManager; }
    public net.bharatmc.sync.hooks.BharatCoreHook getBharatCoreHook() { return bharatCoreHook; }
    public BackendMessageSender getMessageSender() {
        return messageSender;
    }

    /**
     * Get the message manager instance
     */
    public MessageManager getMessageManager() {
        return messageManager;
    }

    /**
     * Get the plugin start time
     */
    public long getStartTime() {
        return startTime;
    }

    /**
     * Get the unified placeholder expansion
     */
    public ComprehensivePlaceholderExpansion getComprehensivePlaceholderExpansion() {
        return comprehensivePlaceholderExpansion;
    }

    /**
     * Get the debug logger
     */
    public DebugLogger getDebugLogger() {
        return debugLogger;
    }

    /**
     * Get the donation manager
     */
    public DonationManager getDonationManager() {
        return donationManager;
    }

    /**
     * Get the BharatMC API instance
     */
    public BharatMCAPI getAPI() {
        return api;
    }

    /**
     * Get the Kit Integration Manager instance
     */
    public KitIntegrationManager getKitIntegrationManager() {
        return kitIntegrationManager;
    }

    /**
     * Get the Kit Sync Manager instance
     */
    public net.bharatmc.sync.integrations.KitSyncManager getKitSyncManager() {
        return kitSyncManager;
    }

    public AsyncSaver getAsyncSaver() {
        return asyncSaver;
    }

    public ThreadManager getThreadManager() {
        return threadManager;
    }

    public RedisSyncManager getRedisSyncManager() {
        return redisSyncManager;
    }

    public net.bharatmc.sync.listeners.VoteReminderManager getVoteReminderManager() {
        return voteReminderManager;
    }

    public PlayerKits2Hook getPlayerKitsHook() {
        return playerKitsHook;
    }

    public net.bharatmc.sync.hooks.ExcellentCratesHook getExcellentCratesHook() {
        return excellentCratesHook;
    }

    public java.net.http.HttpClient getHttpClient() {
        return httpClient;
    }

    public net.bharatmc.sync.pinata.PinataManager getPinataManager() {
        return pinataManager;
    }

    /**
     * Extracts default menu configuration files to the plugin's data folder.
     */
    private void extractDefaultMenus() {
        // Static menus (non-cosmetic, handled by MenuManager)
        String[] staticMenuFiles = {
            "_main.yml",
            "keys.yml",
            "sellwand.yml",
            "media.yml",
            "profile.yml",
            "ranks.yml"
        };
        // Dynamic cosmetic menus (type: cosmetic, handled by CosmeticShopManager)
        String[] cosmeticMenuFiles = {
            "chatcolors.yml",
            "namegradient.yml",
            "tags.yml",
            "perks.yml"
        };

        java.io.File menusDir = new java.io.File(getDataFolder(), "coinshop");
        if (!menusDir.exists()) {
            menusDir.mkdirs();
        }

        for (String file : staticMenuFiles) {
            java.io.File targetFile = new java.io.File(menusDir, file);
            if (!targetFile.exists()) {
                try {
                    saveResource("coinshop/" + file, false);
                    logger.info("📁 Created default static menu: coinshop/" + file);
                } catch (Exception e) {
                    logger.warning("⚠️ Failed to create default menu " + file + ": " + e.getMessage());
                }
            }
        }
        for (String file : cosmeticMenuFiles) {
            java.io.File targetFile = new java.io.File(menusDir, file);
            if (!targetFile.exists()) {
                try {
                    saveResource("coinshop/" + file, false);
                    logger.info("📁 Created default cosmetic menu: coinshop/" + file);
                } catch (Exception e) {
                    logger.warning("⚠️ Failed to create default menu " + file + ": " + e.getMessage());
                }
            }
        }
    }
}






