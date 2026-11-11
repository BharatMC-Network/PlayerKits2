package net.bharatmc.social;

import com.google.inject.Inject;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.proxy.ProxyInitializeEvent;
import com.velocitypowered.api.event.proxy.ProxyShutdownEvent;
import com.velocitypowered.api.plugin.Plugin;
import com.velocitypowered.api.plugin.Dependency;
import com.velocitypowered.api.plugin.annotation.DataDirectory;
import com.velocitypowered.api.proxy.ProxyServer;
import net.bharatmc.social.api.SocialApiClient;
import net.bharatmc.social.commands.*;
import net.bharatmc.social.config.SocialConfig;
import net.bharatmc.social.crypto.ECDHKeyManager;
import net.bharatmc.social.lang.LangManager;
import net.bharatmc.social.listeners.PlayerConnectionListener;
import net.bharatmc.social.managers.FriendManager;
import net.bharatmc.social.managers.IgnoreManager;
import net.bharatmc.social.managers.MailManager;
import net.bharatmc.social.managers.MessageRouter;
import net.bharatmc.social.managers.PlayerCacheManager;
import net.bharatmc.social.redis.SocialRedisManager;
import net.bharatmc.social.redis.SocialStreamConsumer;
import org.slf4j.Logger;

import java.nio.file.Path;
import java.util.concurrent.TimeUnit;

/**
 * BharatMC Social — Velocity Plugin
 *
 * Provides cross-server social features:
 *   - /msg /r (E2E encrypted private messages)
 *   - /friend system with online status + server context
 *   - /mail (offline messaging)
 *   - /ignore /unignore /dnd
 *   - /status /profile /lastseen
 *   - /emote (hug, wave, gg, highfive, poke)
 *   - /report
 *   - Real-time website sync via WebSocket
 */
@Plugin(
    id = "bharatmcsocial",
    name = "BharatMC Social",
    version = "1.0.0",
    description = "Cross-platform social plugin with E2E encryption and website sync",
    authors = {"BharatMC"},
    dependencies = {
        @Dependency(id = "bharatmc-login")
    }
)
public class BharatMCSocial {

    private final ProxyServer server;
    private final Logger logger;
    private final Path dataDirectory;

    private SocialConfig config;
    private SocialApiClient apiClient;
    private ECDHKeyManager keyManager;
    private FriendManager friendManager;
    private IgnoreManager ignoreManager;
    private MailManager mailManager;
    private MessageRouter messageRouter;
    private PlayerCacheManager playerCacheManager;
    private LangManager langManager;
    private java.net.http.HttpClient httpClient;

    // Phase 2A: Redis Stream infrastructure
    private SocialRedisManager redisManager;
    private SocialStreamConsumer streamConsumer;

    private static BharatMCSocial instance;

    @Inject
    public BharatMCSocial(ProxyServer server, Logger logger, @DataDirectory Path dataDirectory) {
        instance = this;
        this.server = server;
        this.logger = logger;
        this.dataDirectory = dataDirectory;
    }

    public static BharatMCSocial getInstance() {
        return instance;
    }

    @Subscribe
    public void onProxyInitialize(ProxyInitializeEvent event) {
        logger.info("╔════════════════════════════════════╗");
        logger.info("║     BharatMC Social  v1.0.0        ║");
        logger.info("║  E2E Encrypted · Website Synced    ║");
        logger.info("╚════════════════════════════════════╝");

        try {
            // 1. Load configuration
            config = new SocialConfig(dataDirectory, logger);
            config.load();
            logger.info("✅ Configuration loaded");

            // 1b. Initialize language manager
            langManager = new LangManager(dataDirectory, logger, config.getLanguage());
            langManager.load();
            logger.info("✅ Language loaded: {}", config.getLanguage());

            // 2. Initialize crypto key manager
            keyManager = new ECDHKeyManager(dataDirectory, logger);
            logger.info("✅ ECDH Key Manager initialized");

            // 2.5 Phase 2A: Initialize Redis Stream infrastructure
            try {
                redisManager = new SocialRedisManager(config, logger);
                redisManager.connect(); // logs a warning if API not ready yet — that's OK, consumer handles it

                streamConsumer = new SocialStreamConsumer(this, config, redisManager, logger);
                streamConsumer.start();
                logger.info("✅ Phase 2A Redis Stream infrastructure initialized (proxy-id: {})",
                        config.getRedisProxyId());
            } catch (Exception redisEx) {
                // Redis failure is non-fatal for Phase 2A — log and continue
                // The outbox worker will retry XADD, and consumers can connect later
                logger.error("⚠️ Phase 2A Redis initialization failed (non-fatal): {}", redisEx.getMessage());
                redisManager = null;
                streamConsumer = null;
            }

            // 2b. Initialize shared HTTP client
            this.httpClient = java.net.http.HttpClient.newBuilder()
                    .connectTimeout(java.time.Duration.ofSeconds(config.getApiTimeoutSeconds()))
                    .build();

            // 3. Initialize API client (HTTP)
            apiClient = new SocialApiClient(config, httpClient, logger);
            logger.info("✅ API Client initialized");

            // 4. Initialize managers (with caching)
            friendManager = new FriendManager(apiClient, logger);
            ignoreManager = new IgnoreManager(apiClient, logger);
            mailManager = new MailManager(apiClient, logger);
            messageRouter = new MessageRouter(this);
            logger.info("✅ Core systems initialized");

            // 4.5 Initialize player cache manager
            playerCacheManager = new PlayerCacheManager(this);
            logger.info("✅ Player Cache initialized");

            // 5. Register event listeners
            server.getEventManager().register(this, new PlayerConnectionListener(
                this, apiClient, keyManager, friendManager, mailManager, config, logger
            ));
            logger.info("✅ Event listeners registered");

            // 6. Register commands
            registerCommands();
            logger.info("✅ Commands registered");

            // 7. WebSocket completely removed in favor of Redis Streams & PubSub
            logger.info("✅ Redis-based sync architecture active (Zero-WebSocket mode)");

            // 8. Schedule periodic key rotation check (every 6 hours)
            server.getScheduler()
                .buildTask(this, keyManager::checkRotations)
                .repeat(6, TimeUnit.HOURS)
                .schedule();

            logger.info("🟢 BharatMC Social enabled successfully!");

        } catch (Exception e) {
            logger.error("❌ Failed to initialize BharatMC Social: " + e.getMessage(), e);
        }
    }

    @Subscribe
    public void onProxyShutdown(ProxyShutdownEvent event) {
        logger.info("🔴 BharatMC Social shutting down...");
        // Phase 2A: Stop stream consumer before closing Redis connections
        if (streamConsumer != null) {
            try { streamConsumer.stop(); } catch (Exception e) {
                logger.warn("Error stopping stream consumer: {}", e.getMessage());
            }
        }
        if (redisManager != null) {
            try { redisManager.shutdown(); } catch (Exception e) {
                logger.warn("Error shutting down Redis manager: {}", e.getMessage());
            }
        }
        logger.info("✅ BharatMC Social disabled.");
    }

    private void registerCommands() {
        var commandManager = server.getCommandManager();

        // /msg <player> <message>  — E2E encrypted DM
        commandManager.register(
            commandManager.metaBuilder("msg").aliases("message", "pm", "dm", "tell", "w").build(),
            new MsgCommand(this)
        );

        // /r <message>  — reply to last sender
        commandManager.register(
            commandManager.metaBuilder("r").aliases("reply").build(),
            new ReplyCommand(this)
        );

        // /friend  — full friend system
        commandManager.register(
            commandManager.metaBuilder("friend").aliases("f", "friends").build(),
            new FriendCommand(this)
        );

        // /mail  — offline messaging
        commandManager.register(
            commandManager.metaBuilder("mail").build(),
            new MailCommand(this)
        );

        // /ignore / /unignore
        commandManager.register(
            commandManager.metaBuilder("ignore").aliases("block").build(),
            new IgnoreCommand(this, false)
        );
        commandManager.register(
            commandManager.metaBuilder("unignore").aliases("unblock").build(),
            new IgnoreCommand(this, true)
        );

        // /ignorelist
        commandManager.register(
            commandManager.metaBuilder("ignorelist").aliases("blocklist").build(),
            new IgnoreListCommand(this)
        );

        // /dnd — do not disturb toggle
        commandManager.register(
            commandManager.metaBuilder("dnd").build(),
            new DndCommand(this)
        );

        // /status set|clear|view
        commandManager.register(
            commandManager.metaBuilder("status").build(),
            new StatusCommand(this)
        );

        // /profile <player>
        commandManager.register(
            commandManager.metaBuilder("profile").build(),
            new ProfileCommand(this)
        );

        // /lastseen <player>
        commandManager.register(
            commandManager.metaBuilder("lastseen").aliases("seen").build(),
            new LastSeenCommand(this)
        );

        // /emote <type> <player>
        commandManager.register(
            commandManager.metaBuilder("emote").aliases("hug", "wave", "gg", "highfive", "poke").build(),
            new EmoteCommand(this)
        );

        // /report <player> <reason>
        commandManager.register(
            commandManager.metaBuilder("report").build(),
            new ReportCommand(this)
        );

        // /social — admin/help
        commandManager.register(
            commandManager.metaBuilder("social").build(),
            new SocialCommand(this)
        );

        // /link — Discord Account Linking
        commandManager.register(
            commandManager.metaBuilder("link").aliases("discordlink", "dclink").build(),
            new LinkCommand(this)
        );

        // /unlink — Discord Account Unlinking
        commandManager.register(
            commandManager.metaBuilder("unlink").aliases("discordunlink", "dcunlink").build(),
            new UnlinkCommand(this)
        );
    }

    // ── Getters ──────────────────────────────────────────────

    public ProxyServer getServer() { return server; }
    public Logger getLogger() { return logger; }
    public Path getDataDirectory() { return dataDirectory; }
    public SocialConfig getConfig() { return config; }
    public SocialApiClient getApiClient() { return apiClient; }
    public ECDHKeyManager getKeyManager() { return keyManager; }
    public FriendManager getFriendManager() { return friendManager; }
    public IgnoreManager getIgnoreManager() { return ignoreManager; }
    public MailManager getMailManager() { return mailManager; }
    public MessageRouter getMessageRouter() { return messageRouter; }
    public PlayerCacheManager getPlayerCacheManager() { return playerCacheManager; }
    public LangManager getLang() { return langManager; }
    // Phase 2A: Redis getters
    public SocialRedisManager getRedisManager()       { return redisManager; }
    public SocialStreamConsumer getStreamConsumer()   { return streamConsumer; }
}
