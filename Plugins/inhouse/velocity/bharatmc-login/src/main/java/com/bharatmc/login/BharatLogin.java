package com.bharatmc.login;

import com.bharatmc.login.command.AuthCommand;
import com.bharatmc.login.database.DatabaseManager;
import com.bharatmc.login.database.RedisManager;
import com.bharatmc.login.util.AuthUtils;
import com.google.inject.Inject;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.EventTask;
import com.velocitypowered.api.event.connection.DisconnectEvent;
import com.velocitypowered.api.event.connection.PreLoginEvent;
import com.velocitypowered.api.event.command.CommandExecuteEvent;
import com.bharatmc.login.api.BharatLoginAPI;
import com.bharatmc.login.api.BharatLoginProviderImpl;
import com.bharatmc.login.api.events.PlayerLogoutEvent;
import com.velocitypowered.api.command.SimpleCommand;
import com.velocitypowered.api.command.CommandSource;
import net.kyori.adventure.text.Component;
import com.velocitypowered.api.event.ResultedEvent;
import com.velocitypowered.api.event.player.KickedFromServerEvent;
import com.velocitypowered.api.event.player.PlayerChatEvent;
import com.velocitypowered.api.event.player.PlayerSettingsChangedEvent;
import com.velocitypowered.api.event.player.ServerPreConnectEvent;
import com.velocitypowered.api.event.player.ServerConnectedEvent;
import com.velocitypowered.api.event.player.GameProfileRequestEvent;
import com.velocitypowered.api.event.proxy.ProxyInitializeEvent;
import com.velocitypowered.api.event.proxy.ProxyPingEvent;
import com.velocitypowered.api.event.proxy.ProxyShutdownEvent;
import com.velocitypowered.api.plugin.Dependency;
import com.velocitypowered.api.plugin.Plugin;
import com.velocitypowered.api.plugin.annotation.DataDirectory;
import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.api.proxy.ProxyServer;
import lombok.Getter;
import org.slf4j.Logger;
import org.yaml.snakeyaml.Yaml;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.Optional;
import com.google.gson.JsonObject;
import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;

@Plugin(
        id = "bharatmc-login",
        name = "BharatMC-Login",
        version = "5.0.0",
        description = "Custom High-Performance Auth system for BharatMC",
        authors = {"brdshado"},
        dependencies = {
                @Dependency(id = "geyser", optional = true),
                @Dependency(id = "floodgate", optional = true),
                @Dependency(id = "luckperms", optional = true)
        }
)
public class BharatLogin {

    @Getter private final ProxyServer server;
    @Getter private final Logger logger;
    @Getter private final Path dataDirectory;

    @Getter private DatabaseManager databaseManager;
    @Getter private RedisManager redisManager;
    @Getter private Map<String, Object> config;
    @Getter private com.bharatmc.login.command.UserCommandRouter authCommands;
    @Getter private AuthCommand adminCommands;

    @Getter private com.bharatmc.login.sync.ServerAnalyticsTask serverAnalyticsTask;
    @Getter private com.bharatmc.login.sync.StoreSyncManager storeSyncManager;
    @Getter private com.bharatmc.login.listeners.PlayerTrackingListener playerTrackingListener;
    @Getter private com.bharatmc.login.listeners.DiagnosticDisconnectListener diagnosticDisconnectListener;
    @Getter private com.velocitypowered.api.proxy.messages.MinecraftChannelIdentifier storeChannelIdentifier;
    @Getter private com.bharatmc.login.embedded.EmbeddedAuthServer embeddedAuthServer;
    @Getter private com.bharatmc.login.antivpn.AntiVpnManager antiVpnManager;

    @Getter private static BharatLogin instance;
    @Getter private volatile boolean shuttingDown = false;
    private String cachedProxyId = null;

    /**
     * Resolves the canonical proxy identity.
     * Velocity-CTD is the single authoritative source: server.getClusterProxyService().getSelfProxyId()
     * which reads `redis.proxy-id` from velocity.toml.
     * Falls back to JVM property or "proxy-1" only if CTD service is not yet initialized.
     */
    @Getter private com.bharatmc.login.cluster.ClusterCoordinator clusterCoordinator;

    /**
     * Resolves the canonical proxy identity.
     * Hierarchy:
     * 1. JVM system property (-Dbharatmc.proxy_id=velocity-1)
     * 2. config.yml ('proxy.id' or 'proxy-id')
     * 3. Environment variable (BHARATMC_PROXY_ID)
     * 4. Default: "velocity-1"
     */
    public String getProxyId() {
        if (cachedProxyId != null && !cachedProxyId.isBlank()) {
            return cachedProxyId;
        }

        // 1. JVM System Property
        String sysProp = System.getProperty("bharatmc.proxy_id");
        if (sysProp != null && !sysProp.isBlank()) {
            this.cachedProxyId = sysProp.trim();
            return this.cachedProxyId;
        }

        // 2. Config.yml
        if (config != null) {
            Object proxyCfg = config.get("proxy");
            if (proxyCfg instanceof Map<?, ?> pMap) {
                Object idVal = pMap.get("id");
                if (idVal != null && !idVal.toString().isBlank()) {
                    this.cachedProxyId = idVal.toString().trim();
                    return this.cachedProxyId;
                }
            }
            Object directId = config.get("proxy-id");
            if (directId != null && !directId.toString().isBlank()) {
                this.cachedProxyId = directId.toString().trim();
                return this.cachedProxyId;
            }
        }

        // 3. Environment Variable
        String envId = System.getenv("BHARATMC_PROXY_ID");
        if (envId != null && !envId.isBlank()) {
            this.cachedProxyId = envId.trim();
            return this.cachedProxyId;
        }

        this.cachedProxyId = "velocity-1";
        return this.cachedProxyId;
    }

    // Global connection generation counter and per-connection tracking map
    private final java.util.concurrent.atomic.AtomicLong globalGeneration = new java.util.concurrent.atomic.AtomicLong(1);
    private final ConcurrentHashMap<UUID, ConnectionContext> connectionContexts = new ConcurrentHashMap<>();
    private final Cache<String, ConnectionContext> preloginContexts = Caffeine.newBuilder()
            .expireAfterWrite(5, TimeUnit.MINUTES)
            .maximumSize(50_000)
            .build();

    public record ConnectionContext(String connId, long generation, String ip, UUID uuid, long connectTime) {}

    // In-memory locks to prevent Mojang API dog-piling from simultaneous logins
    private final ConcurrentHashMap<String, Object> mojangLocks = new ConcurrentHashMap<>();

    // Multi-tier in-memory cache for Mojang lookup to avoid rate limits (429) and network delays
    private final Cache<String, Optional<UUID>> mojangCache = Caffeine.newBuilder()
            .expireAfterWrite(6, TimeUnit.HOURS)
            .maximumSize(20_000)
            .build();

    // External Limbo per-player countdown and timeout tasks
    private final ConcurrentHashMap<UUID, com.velocitypowered.api.scheduler.ScheduledTask> externalLimboTimeoutTasks = new ConcurrentHashMap<>();

    // Active session ownership heartbeat tasks: mapped by player UUID
    private final ConcurrentHashMap<UUID, HeartbeatState> ownerHeartbeatTasks = new ConcurrentHashMap<>();

    /**
     * Tracks the actual backend server each player is currently connected to, keyed by UUID.
     * Updated on every ServerConnectedEvent (after filtering limbo/excluded servers).
     * Cleared on disconnect. Used exclusively for grace-period creation so we never rely
     * on the historical Redis "player:last_group" key when deciding what grace destination to save.
     *
     * Value format: canonical server group name (stripped trailing digits / hex).
     * Null / absent entry = player is in limbo, lobby, or an excluded server.
     */
    private final ConcurrentHashMap<UUID, String> currentGameplayServer = new ConcurrentHashMap<>();

    public record HeartbeatState(
        String username,
        String connId,
        long generation,
        java.util.concurrent.atomic.AtomicLong lastConfirmedMonoTime,
        java.util.concurrent.atomic.AtomicReference<com.velocitypowered.api.scheduler.ScheduledTask> scheduledTask
    ) {}

    private com.bharatmc.login.embedded.presentation.AuthPresentationManager authPresentationManager;

    @Inject
    public BharatLogin(ProxyServer server, Logger logger, @DataDirectory Path dataDirectory) {
        this.server = server;
        this.logger = logger;
        this.dataDirectory = dataDirectory;
        instance = this;
    }

    @Subscribe
    public void onProxyInitialize(ProxyInitializeEvent event) {
        try {
            logger.info("[BharatLogin] Initializing BharatMC-Login (pure Lettuce pool, zero commons-pool2)...");

            loadConfig();

            // Resolve canonical proxy identifier
            String resolvedProxyId = getProxyId();
            logger.info("[BharatLogin] Initializing proxy node identity: '{}'", resolvedProxyId);

            DatabaseManager.setLogger(this.logger);
            Map<String, Object> dbSection = getMap(config, "database");
            Map<String, Object> pgConfig = getMap(dbSection, "postgresql");
            this.databaseManager = new DatabaseManager(
                    (String) pgConfig.getOrDefault("host", "localhost"),
                    ((Number) pgConfig.getOrDefault("port", 5432)).intValue(),
                    (String) pgConfig.getOrDefault("database", "minecraft"),
                    (String) pgConfig.getOrDefault("username", "postgres"),
                    (String) pgConfig.getOrDefault("password", "")
            );

            Map<String, Object> redisConfig = getMap(dbSection, "redis");
            this.redisManager = new RedisManager(
                    (String) redisConfig.getOrDefault("host", "localhost"),
                    ((Number) redisConfig.getOrDefault("port", 6379)).intValue(),
                    (String) redisConfig.getOrDefault("password", "")
            );

            // Initialize Cluster Coordinator & Acquire Proxy Lease (Fail-Fast Duplicate Guard)
            this.clusterCoordinator = new com.bharatmc.login.cluster.ClusterCoordinator(this);
            if (!this.clusterCoordinator.acquireLease()) {
                logger.error("[BharatLogin] ABORTING STARTUP: Duplicate or invalid proxy lease for '{}'.", resolvedProxyId);
                server.shutdown();
                return;
            }
            this.clusterCoordinator.start();

            // Set session expiry from config
            Map<String, Object> securityConfig = getMap(config, "security");
            long sessionExpiryHours = securityConfig != null ? ((Number) securityConfig.getOrDefault("session-expiry-hours", 24)).longValue() : 24;
            this.redisManager.setSessionExpirySeconds(sessionExpiryHours * 3600L);

            // Initialize Anti-VPN manager and load antivpn.yml
            this.antiVpnManager = new com.bharatmc.login.antivpn.AntiVpnManager(this);
            this.antiVpnManager.load();

            // Start embedded auth Netty server when configured
            if (isEmbeddedAuthEnabled()) {
                try {
                    this.embeddedAuthServer = new com.bharatmc.login.embedded.EmbeddedAuthServer(server);
                    com.bharatmc.login.embedded.EmbeddedAuthCoordinator coordinator =
                            new com.bharatmc.login.embedded.EmbeddedAuthCoordinator(this, embeddedAuthServer);
                    embeddedAuthServer.setCoordinator(coordinator);
                    int port = embeddedAuthServer.start();
                    logger.info("[BharatLogin] EmbeddedAuthServer started on 127.0.0.1:{} (registered as 'auth-limbo')", port);
                } catch (Exception e) {
                    logger.error("[BharatLogin] Failed to start EmbeddedAuthServer — embedded auth disabled!", e);
                    this.embeddedAuthServer = null;
                }
            }

            // Initialize public API
            try {
                BharatLoginAPI.setProvider(new BharatLoginProviderImpl(this));
            } catch (IllegalStateException ignored) {
                // Ignore if reloaded
            }
            
            // Admin Commands (/force...)
            this.adminCommands = new AuthCommand(this);
            String[] forceCmds = {
                "forceauthhelp", "forceviewip", "forceinfo", "force2faoff", "forcelogin",
                "forceunregister", "forcechangepassword", "forceregister", "forcepremium",
                "forcecracked", "forceemail", "forcestartsession", "forcedestroysession", "forcepurge", "forcehistory", "forcealts",
                "forcekick", "forceblacklist", "forceunblacklist",
                "forcewhitelist", "forceunwhitelist", "forcewhitelistinfo", "forcewhitelistlist",
                "forceantivpn", "forcevpnwhitelist",
                "forcedebug",
                // Master help command — /bharatmclogin help, /bharatmc-login help, /bl help
                "bharatmclogin", "bharatmc-login", "bl"
            };
            com.velocitypowered.api.command.CommandMeta[] adminMetas = new com.velocitypowered.api.command.CommandMeta[forceCmds.length];
            for (int i = 0; i < forceCmds.length; i++) {
                adminMetas[i] = server.getCommandManager().metaBuilder(forceCmds[i]).plugin(this).build();
                server.getCommandManager().register(adminMetas[i], this.adminCommands);
            }

            // User Commands
            this.authCommands = new com.bharatmc.login.command.UserCommandRouter(this);
            com.velocitypowered.api.command.CommandMeta[] userMetas = new com.velocitypowered.api.command.CommandMeta[] {
                server.getCommandManager().metaBuilder("login").aliases("l").plugin(this).build(),
                server.getCommandManager().metaBuilder("register").aliases("reg").plugin(this).build(),
                server.getCommandManager().metaBuilder("2fa").plugin(this).build(),
                server.getCommandManager().metaBuilder("changepassword").aliases("changepass").plugin(this).build(),
                server.getCommandManager().metaBuilder("premium").plugin(this).build(),
                server.getCommandManager().metaBuilder("cracked").plugin(this).build(),
                server.getCommandManager().metaBuilder("unregister").plugin(this).build(),
                server.getCommandManager().metaBuilder("logout").aliases("destroysession").plugin(this).build()
            };

            for (com.velocitypowered.api.command.CommandMeta meta : userMetas) {
                server.getCommandManager().register(meta, this.authCommands);
            }
            
            // Register plugin messaging channel for Store Sync
            this.storeChannelIdentifier = com.velocitypowered.api.proxy.messages.MinecraftChannelIdentifier.create("bharatmc", "store");
            server.getChannelRegistrar().register(this.storeChannelIdentifier);

            // Start Sync/Analytics Tasks
            this.serverAnalyticsTask = new com.bharatmc.login.sync.ServerAnalyticsTask(this);
            this.serverAnalyticsTask.start();
            
            this.storeSyncManager = new com.bharatmc.login.sync.StoreSyncManager(this);
            this.storeSyncManager.start();

            this.authPresentationManager = new com.bharatmc.login.embedded.presentation.AuthPresentationManager(this);
            this.authPresentationManager.initialize();

            // Register Player Tracking Listener
            this.playerTrackingListener = new com.bharatmc.login.listeners.PlayerTrackingListener(this);
            server.getEventManager().register(this, this.playerTrackingListener);

            logger.info("=========================================");
            logger.info("🟢 BHARAT-LOGIN v5.0.0 - PRODUCTION READY 🟢");
            logger.info("=========================================");

            logger.info("BharatMC-Login: Ready.");

            // Print debug mode indicator so it's obvious in console
            if (isDebugEnabled()) {
                String purple = "\u001b[35m";
                String reset = "\u001b[0m";
                logger.info("");
                logger.info(purple + "+--------------------------------------------------+" + reset);
                logger.info(purple + "|  [BharatLogin] \u26a0 DEBUG MODE IS ENABLED \u26a0         |" + reset);
                logger.info(purple + "|  Console will log all player sessions & analytics |" + reset);
                logger.info(purple + "+--------------------------------------------------+" + reset);
                logger.info("");
            }

        } catch (Exception e) {
            logger.error("FATAL: Failed to initialize BharatMC-Login! The plugin will not function correctly.", e);
        }
    }

    @Subscribe
    public void onProxyShutdown(ProxyShutdownEvent event) {
        this.shuttingDown = true;
        logger.info("[BharatLogin] Proxy shutdown initiated. Gracefully terminating background services...");

        // 0. Release Cluster Coordinator lease & PubSub subscriptions
        if (clusterCoordinator != null) {
            try {
                clusterCoordinator.shutdown();
            } catch (Exception e) {
                logger.warn("[BharatLogin] Exception while shutting down ClusterCoordinator: {}", e.getMessage());
            }
        }

        // 1. Terminate analytics heartbeat and send final offline state to Redis
        if (serverAnalyticsTask != null) {
            try {
                serverAnalyticsTask.shutdown();
            } catch (Exception e) {
                logger.warn("[BharatLogin] Exception while shutting down ServerAnalyticsTask: {}", e.getMessage());
            }
        }

        // 2. Abort all pending player async database tasks, external limbo timers & owner heartbeats
        try {
            for (com.velocitypowered.api.scheduler.ScheduledTask task : externalLimboTimeoutTasks.values()) {
                try { task.cancel(); } catch (Exception ignored) {}
            }
            externalLimboTimeoutTasks.clear();

            for (HeartbeatState state : ownerHeartbeatTasks.values()) {
                try {
                    if (state.scheduledTask().get() != null) state.scheduledTask().get().cancel();
                } catch (Exception ignored) {}
            }
            ownerHeartbeatTasks.clear();

            com.bharatmc.login.util.CancellableTask.cancelAll();
        } catch (Exception ignored) {}

        // 3. Stop embedded auth Netty server if running
        if (embeddedAuthServer != null) {
            try {
                embeddedAuthServer.stop();
            } catch (Exception e) {
                logger.warn("[BharatLogin] Exception while stopping EmbeddedAuthServer: {}", e.getMessage());
            }
        }

        // 4. Cancel all remaining tasks registered to this plugin in Velocity's scheduler
        try {
            for (com.velocitypowered.api.scheduler.ScheduledTask task : server.getScheduler().tasksByPlugin(this)) {
                try {
                    task.cancel();
                } catch (Exception ignored) {}
            }
        } catch (Exception ignored) {}

        // 5. Safely close database connection pool (HikariCP)
        if (databaseManager != null) {
            try {
                databaseManager.close();
            } catch (Exception e) {
                logger.warn("[BharatLogin] Exception while closing DatabaseManager: {}", e.getMessage());
            }
        }

        // 6. Finally, close Redis connection pool (Lettuce)
        if (redisManager != null) {
            try {
                redisManager.close();
            } catch (Exception e) {
                logger.warn("[BharatLogin] Exception while closing RedisManager: {}", e.getMessage());
            }
        }

        // 7. Shut down crypto pool
        try {
            AuthUtils.shutdownCryptoPool();
        } catch (Exception ignored) {}

        logger.info("[BharatLogin] Proxy background tasks and connection pools shut down cleanly.");
    }

    private void loadConfig() {
        try {
            if (!Files.exists(dataDirectory)) Files.createDirectories(dataDirectory);
            Path configFile = dataDirectory.resolve("config.yml");
            if (!Files.exists(configFile)) {
                try (InputStream in = getClass().getResourceAsStream("/config.yml")) {
                    if (in != null) {
                        Files.copy(in, configFile);
                    }
                }
            }
            Path installGuide = dataDirectory.resolve("installation.txt");
            if (!Files.exists(installGuide)) {
                try (InputStream in = getClass().getResourceAsStream("/installation.txt")) {
                    if (in != null) {
                        Files.copy(in, installGuide);
                    }
                }
            }
            Yaml yaml = new Yaml();
            try (InputStream in = Files.newInputStream(configFile)) {
                this.config = yaml.load(in);
            }
            com.bharatmc.login.util.AuthDebug.setDebugEnabled(isDebugEnabled());
        } catch (Exception e) {
            logger.error("Failed to load configuration!", e);
        }
    }

    public synchronized void reloadConfig() {
        try {
            Path configFile = dataDirectory.resolve("config.yml");
            if (Files.exists(configFile)) {
                Yaml yaml = new Yaml();
                try (InputStream in = Files.newInputStream(configFile)) {
                    this.config = yaml.load(in);
                }
                com.bharatmc.login.util.AuthDebug.setDebugEnabled(isDebugEnabled());
                logger.info("[BharatLogin] Configuration reloaded successfully from disk.");
            }
            if (this.antiVpnManager != null) {
                this.antiVpnManager.reload();
            }
        } catch (Exception e) {
            logger.error("[BharatLogin] Failed to reload configuration!", e);
        }
    }

    /**
     * Updates debug state in memory and persists the change directly into config.yml on disk.
     * Preserves comments and other settings cleanly.
     *
     * @param enabled whether debug logging should be turned on or off
     * @return true if successfully persisted to disk
     */
    public synchronized boolean setDebugMode(boolean enabled) {
        // 1. Update in-memory state
        if (this.config == null) {
            this.config = new java.util.HashMap<>();
        }
        this.config.put("debug", enabled);
        com.bharatmc.login.util.AuthDebug.setDebugEnabled(enabled);

        // 2. Persist to config.yml on disk preserving comments
        try {
            if (!Files.exists(dataDirectory)) {
                Files.createDirectories(dataDirectory);
            }
            Path configFile = dataDirectory.resolve("config.yml");
            if (!Files.exists(configFile)) {
                loadConfig(); // creates default file if absent
            }

            if (Files.exists(configFile)) {
                String content = Files.readString(configFile, java.nio.charset.StandardCharsets.UTF_8);
                java.util.regex.Pattern debugPattern = java.util.regex.Pattern.compile("(?m)^debug:.*$");
                java.util.regex.Matcher matcher = debugPattern.matcher(content);

                String updatedContent;
                if (matcher.find()) {
                    updatedContent = matcher.replaceFirst("debug: " + enabled);
                } else {
                    // If not found at top level, prepend or append
                    updatedContent = "debug: " + enabled + System.lineSeparator() + content;
                }

                Files.writeString(configFile, updatedContent, java.nio.charset.StandardCharsets.UTF_8);
                logger.info("[BharatLogin] Debug mode toggled to {} and saved to config.yml.", enabled);
                return true;
            }
        } catch (Exception e) {
            logger.error("[BharatLogin] Failed to write debug setting to config.yml!", e);
        }
        return false;
    }

    /**
     * IMPORTANT: This event MUST be handled asynchronously because it makes
     * blocking HTTP calls to the Mojang API. Running it on Velocity's netty
     * thread would cause the entire proxy to lag during Mojang lookups.
     */
    @Subscribe
    public EventTask onPreLogin(PreLoginEvent event) {
        return EventTask.async(() -> doPreLogin(event));
    }

    private void doPreLogin(PreLoginEvent event) {
        if (shuttingDown || redisManager == null || redisManager.isClosed()) {
            event.setResult(PreLoginEvent.PreLoginComponentResult.denied(com.bharatmc.login.util.AuthUtils.color("&cProxy is restarting. Please reconnect shortly.")));
            return;
        }

        String username = event.getUsername();
        String ip = event.getConnection().getRemoteAddress().getAddress().getHostAddress();

        // Assign short connection ID & generation for structured connection lifecycle trace
        String connId = AuthUtils.generateConnectionId();
        long generation = globalGeneration.incrementAndGet();
        ConnectionContext preCtx = new ConnectionContext(connId, generation, ip, null, System.currentTimeMillis());
        preloginContexts.put(username.toLowerCase(), preCtx);

        debug("[DEBUG][conn={}] PRELOGIN username={} ip={} generation={}", connId, username, ip, generation);

        // 0. Bedrock / Floodgate Bypass at PreLogin (Highest Priority)
        // Bedrock clients connect via Geyser/RakNet/UDP, have prefix (e.g. .), and must bypass Java-specific version & ping checks
        boolean isBedrock = AuthUtils.isBedrockUsername(username) || AuthUtils.isFloodgateConnection(event.getConnection());
        if (isBedrock) {
            debug("[DEBUG][conn={}] PRELOGIN Bedrock/Floodgate detected for '{}' -> forceOfflineMode", connId, username);
            event.setResult(PreLoginEvent.PreLoginComponentResult.forceOfflineMode());
            return;
        }


        // 0.2. Duplicate Active Connection Protection:
        // An actively connected player must NEVER be kicked because a second connection appears.
        // The existing player remains online; the new incoming connection is rejected.
        if (checkAlreadyOnline(username, event.getConnection(), connId)) {
            event.setResult(PreLoginEvent.PreLoginComponentResult.denied(
                AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ THIS USERNAME IS ALREADY ONLINE</gradient>\n\n"
                    + "<gray>This username is already connected to BharatMC.</gray>\n"
                    + "<gray>If this is you, please disconnect your existing session first.</gray>")
            ));
            return;
        }

        // 1. IP Blacklist Check
        if (redisManager.isIPBlocked(ip)) {
            Map<String, Object> msgs = getMap(config, "messages");
            String msg = (String) msgs.getOrDefault("ip-blocked", "&cYour IP is temporarily blocked due to too many failed login attempts.");
            event.setResult(PreLoginEvent.PreLoginComponentResult.denied(com.bharatmc.login.util.AuthUtils.color(msg)));
            return;
        }

        // 1.1. Anti-Bot / Join Throttling (Per-IP and Global max-joins-per-second rate limiting)
        long currentSecond = System.currentTimeMillis() / 1000L;
        String throttleScript = 
            "local c = redis.call('INCR', KEYS[1]) " +
            "if c == 1 then redis.call('EXPIRE', KEYS[1], 5) end " +
            "return c";

        // Global joins per second enforcement from config
        Map<String, Object> botProtCfg = getMap(config, "bot-protection");
        int maxGlobalJoins = botProtCfg != null ? ((Number) botProtCfg.getOrDefault("max-joins-per-second", 10)).intValue() : 10;
        String globalThrottleKey = "auth:joins:global:" + currentSecond;
        Long globalJoins = com.bharatmc.login.util.RedisNumberUtils.toLong(redisManager.withCommands(cmd -> cmd.<Object>eval(throttleScript, io.lettuce.core.ScriptOutputType.INTEGER, new String[]{globalThrottleKey})));
        if (globalJoins != null && globalJoins > maxGlobalJoins) {
            logger.warn("Anti-Bot: Blocked connection from {} due to global proxy join spike (> {} joins/sec)", ip, maxGlobalJoins);
            if (redisManager != null) {
                redisManager.execute(cmd -> cmd.hincrby("analytics:security_events", "global_join_throttles", 1));
            }
            event.setResult(PreLoginEvent.PreLoginComponentResult.denied(
                    com.bharatmc.login.util.AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ NETWORK BUSY</gradient>\n\n<gray>The network is receiving too many connections right now.</gray>\n<dark_gray>Please try connecting again in a few seconds.</dark_gray>")));
            return;
        }

        // Per-IP throttle (max 10 joins per second from single IP to accommodate siblings/LAN players)
        String throttleKey = "auth:joins:" + ip + ":" + currentSecond;
        Long joinsThisSecond = com.bharatmc.login.util.RedisNumberUtils.toLong(redisManager.withCommands(cmd -> cmd.<Object>eval(throttleScript, io.lettuce.core.ScriptOutputType.INTEGER, new String[]{throttleKey})));
        if (joinsThisSecond != null && joinsThisSecond > 10) {
            logger.warn("Anti-Bot: Blocked connection from {} due to per-IP throttling (> 10 joins/sec)", ip);
            if (redisManager != null) {
                redisManager.execute(cmd -> cmd.hincrby("analytics:security_events", "rate_limited_ips", 1));
            }
            event.setResult(PreLoginEvent.PreLoginComponentResult.denied(
                    com.bharatmc.login.util.AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ RATE LIMITED</gradient>\n\n<gray>You are connecting too quickly.</gray>\n<dark_gray>Please wait a moment before reconnecting.</dark_gray>")));
            return;
        }

        // 1.2. Anti-VPN / Proxy Blocking (via dedicated antivpn.yml, Cloudflare CIDRs, and player/IP whitelist)
        if (antiVpnManager != null && antiVpnManager.isEnabled() && !antiVpnManager.isExempt(username, ip)) {
            if (antiVpnManager.isVpnOrProxy(ip)) {
                logger.warn("Anti-VPN: Blocked connection from {} / {} (VPN/Proxy detected)", username, ip);
                event.setResult(PreLoginEvent.PreLoginComponentResult.denied(
                        com.bharatmc.login.util.AuthUtils.color(antiVpnManager.getKickMessage())));
                return;
            }
        }

        // 1.5. Historical Alt Limit Check
        Map<String, Object> securityConfig = getMap(config, "security");
        boolean blockLogins = (boolean) securityConfig.getOrDefault("block-logins-over-ip-limit", false);
        int maxAccounts = ((Number) securityConfig.getOrDefault("max-accounts-per-ip", 3)).intValue();
        if (blockLogins) {
            java.util.List<String> accountsOnIp = databaseManager.getActivePlayersByIP(ip);
            boolean containsPlayer = accountsOnIp.stream().anyMatch(name -> name.equalsIgnoreCase(username));
            // Whitelisted players (verified family/shared-router) bypass the account-count limit.
            // Alt detection is NOT affected — they still appear as alts in /forcealts.
            boolean isIpWhitelisted = databaseManager.getIpWhitelistInfo(username) != null;
            if (accountsOnIp.size() >= maxAccounts && !containsPlayer && !isIpWhitelisted) {
                event.setResult(PreLoginEvent.PreLoginComponentResult.denied(
                    AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ ACCOUNT LIMIT REACHED</gradient>\n\n<gray>Too many accounts have been registered on your connection (Maximum: " + maxAccounts + ").</gray>\n<dark_gray>Please join using your existing registered accounts or contact support.</dark_gray>")
                ));
                return;
            }
        }

        // 2. Prevent Another Case Check
        // If the player is registered, ensure they join with the EXACT same casing they registered with
        // Otherwise they get a different UUID which ruins their player data on the backend servers.
        // NOTE: Bedrock / Floodgate players derive their UUID from their Xbox XUID, so casing differences
        // never alter their backend UUID. They are exempt from this check.
        boolean isBedrockJoin = isBedrock 
                || AuthUtils.isBedrockUsername(username) 
                || AuthUtils.isFloodgateConnection(event.getConnection());

        if (!isBedrockJoin) {
            String originalCase = databaseManager.getOriginalCaseUsername(username);
            if (originalCase != null && !originalCase.equals(username)) {
                event.setResult(PreLoginEvent.PreLoginComponentResult.denied(
                        AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ USERNAME CASING MISMATCH</gradient>\n\n<gray>Please connect using the exact uppercase/lowercase spelling you registered with:</gray>\n\n<gradient:#00C9FF:#92FE9D><b>" + originalCase + "</b></gradient>\n\n<dark_gray>This prevents player data corruption across our servers.</dark_gray>")
                ));
                return;
            }
        }

        // 3. Premium Seamless Logic (Auto-OnlineMode) & Hijack Protection
        boolean hijackProtection = (boolean) securityConfig.getOrDefault("hijack-protection", true);

        String accountType = databaseManager.getAccountType(username);
        UUID knownPremiumUuid = databaseManager.getPremiumUUID(username);
        boolean isPremium = false;

        if ("bedrock".equals(accountType)) {
            // Bedrock players use offline mode for proxy handshake
            isPremium = false;
        } else if (knownPremiumUuid != null) {
            // Verified Mojang UUID already in DB — fast path trust signal.
            isPremium = true;
        } else if ("premium".equals(accountType)) {
            // DB says premium but no UUID stored yet (old/migrated data) — do one live check to self-heal.
            UUID mojangUuid = fetchPremiumUUID(username);
            if (mojangUuid != null) {
                isPremium = true;
                final UUID fUuid = mojangUuid;
                databaseManager.updatePremiumUUID(username, fUuid);
                databaseManager.updateLogin(username, fUuid, null);
                databaseManager.deleteStaleUsernameRows(username, fUuid);
                if (redisManager != null && !redisManager.isClosed()) {
                    redisManager.execute(cmd -> {
                        cmd.setex("auth:premium:" + username.toLowerCase(), 86400, "true");
                        cmd.setex("auth:uuid:" + username.toLowerCase(), 86400, fUuid.toString());
                    });
                }
                logger.info("[BharatLogin] Self-healed premium UUID for {} -> {}", username, fUuid);
            } else {
                logger.warn("[BharatLogin] {} is DB-premium but has no Mojang account. Reverting to cracked.", username);
                UUID fixUUID = databaseManager.getUUIDByUsername(username);
                if (fixUUID != null) databaseManager.setAccountType(fixUUID, "cracked");
                if (redisManager != null && !redisManager.isClosed()) {
                    redisManager.execute(cmd -> cmd.setex("auth:premium:" + username.toLowerCase(), 3600, "false"));
                }
                isPremium = false;
            }
        } else if ("cracked".equals(accountType)) {
            // Player is marked cracked in DB.
            // Check if account has an existing in-game password set.
            String existingHash = databaseManager.getPasswordHash(username);
            if (existingHash == null || existingHash.isEmpty()) {
                // No password set yet (e.g. web placeholder, librelogin migration, or uninitialized row).
                // Check if this username is a legitimate Mojang account.
                UUID mojangUuid = fetchPremiumUUID(username);
                if (mojangUuid != null) {
                    logger.info("[BharatLogin] Upgrading passwordless cracked account {} to premium (Mojang UUID: {})", username, mojangUuid);
                    isPremium = true;
                } else {
                    isPremium = false;
                }
            } else {
                // Has an in-game password.
                if (!hijackProtection) {
                    // Hijack protection disabled: check if the username is a valid Mojang premium account
                    UUID mojangUuid = fetchPremiumUUID(username);
                    isPremium = (mojangUuid != null);
                } else {
                    // Hijack protection enabled: keep offline mode so password authentication is enforced.
                    isPremium = false;
                }
            }
        } else {
            // Not registered in DB yet: Check Caffeine / Redis / Mojang API
            String cacheKey = "auth:premium:" + username.toLowerCase();
            String cachedStatus = redisManager != null && !redisManager.isClosed()
                    ? redisManager.withCommands(cmd -> cmd.get(cacheKey)) : null;

            if (cachedStatus != null) {
                isPremium = "true".equalsIgnoreCase(cachedStatus);
            } else {
                Object lock = mojangLocks.computeIfAbsent(username.toLowerCase(), k -> new Object());
                synchronized (lock) {
                    try {
                        UUID mojangUuid = fetchPremiumUUID(username);
                        isPremium = (mojangUuid != null);
                    } catch (Exception e) {
                        logger.warn("Mojang verification failed for account {}: {}. Falling back to offline authentication.", username, e.getMessage());
                        isPremium = false;
                    }
                }
            }
        }

        if (isPremium) {
            debug("[DEBUG][conn={}] PRELOGIN_RESULT username={} type=PREMIUM (Enabling Online Mode)", connId, username);
            event.setResult(PreLoginEvent.PreLoginComponentResult.forceOnlineMode());
        } else {
            debug("[DEBUG][conn={}] PRELOGIN_RESULT username={} type=CRACKED (Forcing Offline Mode)", connId, username);
            event.setResult(PreLoginEvent.PreLoginComponentResult.forceOfflineMode());
        }
    }


    /**
     * Authoritative check for whether a player is authenticated.
     * A player is authenticated if:
     * 1. They are online-mode (authenticated with Mojang), OR
     * 2. They are verified Bedrock via Floodgate, OR
     * 3. They have a valid active Redis session matching their current IP and bound UUID.
     *
     * NOTE: Limbo state is intentionally NOT a disqualifier here.
     * A player can be simultaneously authenticated=true AND inLimbo=true immediately
     * after a successful /register or /login, before releaseAndRedirect() removes them
     * from Limbo. Using isInLimbo() as an auth gate would cause a race-condition kick
     * of a legitimately authenticated player (confirmed production bug: yaxh_w).
     * Authentication is determined exclusively from the Redis session, not routing state.
     */
    public boolean isAuthenticated(Player player) {
        if (player == null || !player.isActive()) {
            return false;
        }
        if (player.isOnlineMode()) {
            return true;
        }
        if (AuthUtils.isBedrockPlayer(server, player)) {
            return true;
        }
        if (redisManager == null) {
            return false;
        }
        if (player.getRemoteAddress() == null || player.getRemoteAddress().getAddress() == null) {
            return false;
        }
        String currentIp = player.getRemoteAddress().getAddress().getHostAddress();
        boolean sessionValid = redisManager.validateSession(player.getUsername(), player.getUniqueId(), currentIp);
        debug("[Session] isAuthenticated player={} sessionValid={} result={}",
                player.getUsername(),
                sessionValid,
                sessionValid);
        return sessionValid;
    }

    public UUID fetchPremiumUUID(String username) {
        if (username == null || username.isEmpty() || username.startsWith(".")) {
            return null;
        }
        String lowerName = username.toLowerCase();

        // 1. In-memory Caffeine cache (ultra-fast, zero Redis / HTTP roundtrip)
        Optional<UUID> localOpt = mojangCache.getIfPresent(lowerName);
        if (localOpt != null) {
            return localOpt.orElse(null);
        }

        // 2. Redis distributed cache
        if (redisManager != null && !redisManager.isClosed()) {
            try {
                String cachedUuid = redisManager.withCommands(cmd -> cmd.get("auth:uuid:" + lowerName));
                if ("none".equalsIgnoreCase(cachedUuid)) {
                    mojangCache.put(lowerName, Optional.empty());
                    return null;
                } else if (cachedUuid != null && !cachedUuid.isEmpty()) {
                    try {
                        UUID parsed = UUID.fromString(cachedUuid);
                        mojangCache.put(lowerName, Optional.of(parsed));
                        return parsed;
                    } catch (IllegalArgumentException ignored) {}
                }
            } catch (Exception e) {
                logger.debug("[MojangLookup] Redis cache read failed for {}: {}", username, e.getMessage());
            }
        }

        // 3. Database check
        if (databaseManager != null) {
            try {
                UUID dbUuid = databaseManager.getPremiumUUID(username);
                if (dbUuid != null) {
                    mojangCache.put(lowerName, Optional.of(dbUuid));
                    if (redisManager != null && !redisManager.isClosed()) {
                        redisManager.execute(cmd -> {
                            cmd.setex("auth:premium:" + lowerName, 86400, "true");
                            cmd.setex("auth:uuid:" + lowerName, 86400, dbUuid.toString());
                        });
                    }
                    return dbUuid;
                }
            } catch (Exception e) {
                logger.debug("[MojangLookup] DB check failed for {}: {}", username, e.getMessage());
            }
        }

        // 4. Remote API Query Chain: Mojang -> PlayerDB -> Ashcon
        UUID resolvedUuid = null;
        try {
            resolvedUuid = queryMojangAPI(username);
        } catch (Exception e) {
            logger.warn("Mojang API failed for {} ({}), falling back to PlayerDB...", username, e.getMessage());
            try {
                resolvedUuid = queryPlayerDB(username);
            } catch (Exception ex) {
                logger.warn("PlayerDB API failed for {} ({}), falling back to Ashcon...", username, ex.getMessage());
                try {
                    resolvedUuid = queryAshcon(username);
                } catch (Exception exc) {
                    logger.warn("Ashcon API also failed for {} ({}). All Mojang lookups exhausted.", username, exc.getMessage());
                }
            }
        }

        // 5. Store in In-Memory & Redis caches
        if (resolvedUuid != null) {
            mojangCache.put(lowerName, Optional.of(resolvedUuid));
            final UUID fUuid = resolvedUuid;
            if (redisManager != null && !redisManager.isClosed()) {
                redisManager.execute(cmd -> {
                    cmd.setex("auth:premium:" + lowerName, 86400, "true");
                    cmd.setex("auth:uuid:" + lowerName, 86400, fUuid.toString());
                });
            }
        } else {
            // Negative cache for 1 hour to prevent hammering APIs for non-premium / invalid names
            mojangCache.put(lowerName, Optional.empty());
            if (redisManager != null && !redisManager.isClosed()) {
                redisManager.execute(cmd -> {
                    cmd.setex("auth:premium:" + lowerName, 3600, "false");
                    cmd.setex("auth:uuid:" + lowerName, 3600, "none");
                });
            }
        }

        return resolvedUuid;
    }

    private UUID queryAshcon(String username) throws Exception {
        HttpURLConnection conn = null;
        try {
            URL url = new URL("https://api.ashcon.app/mojang/v2/user/" + username);
            conn = (HttpURLConnection) url.openConnection();
            conn.setRequestProperty("User-Agent", "BharatMC/1.0");
            conn.setConnectTimeout(3000);
            conn.setReadTimeout(3000);
            int code = conn.getResponseCode();
            if (code == 200) {
                try (InputStream in = conn.getInputStream()) {
                    byte[] bytes = in.readAllBytes();
                    String body = new String(bytes, java.nio.charset.StandardCharsets.UTF_8);
                    int uuidIndex = body.indexOf("\"uuid\"");
                    if (uuidIndex != -1) {
                        int colonIndex = body.indexOf(":", uuidIndex);
                        if (colonIndex != -1) {
                            int startQuote = body.indexOf("\"", colonIndex);
                            if (startQuote != -1) {
                                int endQuote = body.indexOf("\"", startQuote + 1);
                                if (endQuote != -1) {
                                    String id = body.substring(startQuote + 1, endQuote);
                                    return UUID.fromString(id);
                                }
                            }
                        }
                    }
                }
            } else if (code == 404) {
                return null;
            } else {
                throw new Exception("Ashcon HTTP " + code);
            }
        } finally {
            if (conn != null) conn.disconnect();
        }
        throw new Exception("Failed to parse Ashcon response");
    }

    private UUID queryMojangAPI(String username) throws Exception {
        HttpURLConnection conn = null;
        try {
            URL url = new URL("https://api.mojang.com/users/profiles/minecraft/" + username);
            conn = (HttpURLConnection) url.openConnection();
            conn.setRequestProperty("User-Agent", "BharatMC/1.0");
            conn.setConnectTimeout(2500);
            conn.setReadTimeout(2500);
            int code = conn.getResponseCode();
            if (code == 200) {
                try (InputStream in = conn.getInputStream()) {
                    byte[] bytes = in.readAllBytes();
                    String body = new String(bytes, java.nio.charset.StandardCharsets.UTF_8);
                    int idIndex = body.indexOf("\"id\"");
                    if (idIndex != -1) {
                        int colonIndex = body.indexOf(":", idIndex);
                        if (colonIndex != -1) {
                            int startQuote = body.indexOf("\"", colonIndex);
                            if (startQuote != -1) {
                                int endQuote = body.indexOf("\"", startQuote + 1);
                                if (endQuote != -1) {
                                    String id = body.substring(startQuote + 1, endQuote);
                                    String dashed = id.replaceAll("(\\w{8})(\\w{4})(\\w{4})(\\w{4})(\\w{12})", "$1-$2-$3-$4-$5");
                                    return UUID.fromString(dashed);
                                }
                            }
                        }
                    }
                }
            } else if (code == 204 || code == 404) {
                return null;
            } else if (code == 429) {
                throw new Exception("Mojang HTTP 429 Rate Limited");
            } else {
                throw new Exception("Mojang HTTP " + code);
            }
        } finally {
            if (conn != null) conn.disconnect();
        }
        throw new Exception("Failed to parse Mojang response");
    }

    private UUID queryPlayerDB(String username) throws Exception {
        HttpURLConnection conn = null;
        try {
            URL url = new URL("https://playerdb.co/api/player/minecraft/" + username);
            conn = (HttpURLConnection) url.openConnection();
            conn.setRequestProperty("User-Agent", "BharatMC/1.0");
            conn.setConnectTimeout(3000);
            conn.setReadTimeout(3000);
            int code = conn.getResponseCode();
            if (code == 200) {
                try (InputStream in = conn.getInputStream()) {
                    byte[] bytes = in.readAllBytes();
                    String body = new String(bytes, java.nio.charset.StandardCharsets.UTF_8);
                    int rawIdIndex = body.indexOf("\"raw_id\"");
                    if (rawIdIndex != -1) {
                        int colonIndex = body.indexOf(":", rawIdIndex);
                        if (colonIndex != -1) {
                            int startQuote = body.indexOf("\"", colonIndex);
                            if (startQuote != -1) {
                                int endQuote = body.indexOf("\"", startQuote + 1);
                                if (endQuote != -1) {
                                    String id = body.substring(startQuote + 1, endQuote);
                                    String dashed = id.replaceAll("(\\w{8})(\\w{4})(\\w{4})(\\w{4})(\\w{12})", "$1-$2-$3-$4-$5");
                                    return UUID.fromString(dashed);
                                }
                            }
                        }
                    }
                }
            } else if (code == 404 || code == 204) {
                return null;
            } else {
                throw new Exception("PlayerDB HTTP " + code);
            }
        } finally {
            if (conn != null) conn.disconnect();
        }
        throw new Exception("Failed to parse PlayerDB response");
    }

    @Subscribe
    public void onLogin(com.velocitypowered.api.event.connection.LoginEvent event) {
        if (shuttingDown || databaseManager == null || redisManager == null || redisManager.isClosed()) return;

        Player player = event.getPlayer();
        boolean isPremium = player.isOnlineMode();
        boolean isBedrock = com.bharatmc.login.util.AuthUtils.isBedrockPlayer(server, player);
        String ip = player.getRemoteAddress().getAddress().getHostAddress();

        // Retrieve or generate connection context
        ConnectionContext preCtx = preloginContexts.asMap().remove(player.getUsername().toLowerCase());
        String connId = preCtx != null ? preCtx.connId() : AuthUtils.generateConnectionId();
        long generation = preCtx != null ? preCtx.generation() : globalGeneration.incrementAndGet();
        ConnectionContext ctx = new ConnectionContext(connId, generation, ip, player.getUniqueId(), System.currentTimeMillis());
        connectionContexts.put(player.getUniqueId(), ctx);

        debug("[DEBUG][conn={}] LOGIN username={} uuid={} isPremium={} isBedrock={} ip={}",
                connId, player.getUsername(), player.getUniqueId(), isPremium, isBedrock, ip);

        // Claim cluster-wide ownership lease (60 seconds TTL)
        String canonicalProxy = getProxyId();
        com.bharatmc.login.database.RedisManager.OwnershipClaimResult claimResult =
                redisManager.claimOwnership(player.getUsername(), canonicalProxy, connId, player.getUniqueId(), generation, 60L);
        debug("[DEBUG][SESSION][conn={}] SESSION_OWNER_CLAIM username={} uuid={} proxy={} generation={} result={}",
                connId, player.getUsername(), player.getUniqueId(), canonicalProxy, generation, claimResult);

        if (claimResult == com.bharatmc.login.database.RedisManager.OwnershipClaimResult.CONFLICT) {
            logger.warn("[BharatLogin][OwnershipConflict] Duplicate connection rejected for {} (conn={})", player.getUsername(), connId);
            connectionContexts.remove(player.getUniqueId(), ctx);
            event.setResult(com.velocitypowered.api.event.connection.LoginEvent.ComponentResult.denied(
                    AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ CONNECTION REJECTED</gradient>\n\n<gray>You are already connected to BharatMC.</gray>\n<dark_gray>If this is an error, please wait 60 seconds and retry.</dark_gray>")
            ));
            return;
        } else if (claimResult == com.bharatmc.login.database.RedisManager.OwnershipClaimResult.ERROR) {
            logger.error("[BharatLogin][OwnershipError] Redis error claiming ownership for {} (conn={}). Failing closed.", player.getUsername(), connId);
            connectionContexts.remove(player.getUniqueId(), ctx);
            event.setResult(com.velocitypowered.api.event.connection.LoginEvent.ComponentResult.denied(
                    AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ SERVICE UNAVAILABLE</gradient>\n\n<gray>Authentication coordinator is unavailable. Please reconnect shortly.</gray>")
            ));
            return;
        }

        // Ownership confirmed: start repeating heartbeat lease renewal
        startOwnerHeartbeat(player, ctx);

        if (isPremium || isBedrock) {
            // Premium and Bedrock players are already authenticated by Mojang/Xbox.
            String accType = isBedrock ? "bedrock" : "premium";

            // Immediately store active session in Redis so PlayerChooseInitialServerEvent / ServerPreConnectEvent
            // never encounters a missing session race condition
            redisManager.setSession(player.getUsername(), ip, player.getUniqueId());

            server.getScheduler().buildTask(this, () -> {
                if (shuttingDown) return;
                try {
                    if (isBedrock) {
                        // Purge duplicate/conflicting dot-prefixed profile entries for Bedrock players
                        databaseManager.cleanupBedrockDuplicates(player.getUsername(), player.getUniqueId());
                    }

                    if (!databaseManager.isRegistered(player.getUsername())) {
                        databaseManager.register(player.getUniqueId(), player.getUsername(), null, ip, accType);
                        databaseManager.setAccountType(player.getUniqueId(), accType);
                    } else {
                        databaseManager.updateLogin(player.getUsername(), player.getUniqueId(), ip);
                        databaseManager.setAccountType(player.getUniqueId(), accType); // Ensure type is updated if they switched
                    }
                    if (isPremium) {
                        databaseManager.updatePremiumUUID(player.getUsername(), player.getUniqueId());
                        databaseManager.deleteStaleUsernameRows(player.getUsername(), player.getUniqueId());
                    }
                    debug("[DEBUG][conn={}] AUTH_SEAMLESS_SUCCESS username={} type={}", connId, player.getUsername(), accType);
                    logger.info("Player {} connected [conn={}, type={}]", player.getUsername(), connId, accType);
                } catch (Throwable t) {
                    if (!shuttingDown) {
                        try {
                            logger.error("Error during automatic seamless login registration for " + player.getUsername(), t);
                        } catch (Throwable ignored) {}
                    }
                }
            }).schedule();
            return;
        } else {
            logger.info("Player {} connected [conn={}, type=CRACKED]", player.getUsername(), connId);
        }

        // Session Type Guard: Only heal true Java players if they are positively NOT Bedrock in any shape or form.
        // Guards use layered checks — all checks must agree the player is Java before we touch the DB type.
        if (!isBedrock && !AuthUtils.isFloodgateId(player.getUniqueId()) && !player.getUsername().startsWith(".")) {
            final UUID playerUuid = player.getUniqueId();
            server.getScheduler().buildTask(this, () -> {
                if (shuttingDown) return;
                try {
                    // Hard mathematical guard: Floodgate UUIDs always have MSB == 0.
                    // If this fires, APIs lied — the player IS Bedrock. Abort immediately.
                    if (playerUuid.getMostSignificantBits() == 0L || AuthUtils.isFloodgateId(playerUuid)) {
                        logger.warn("[SessionTypeGuard] Aborting guard for '{}' — UUID {} is a Floodgate UUID (MSB=0). APIs were unreliable at login time.",
                                player.getUsername(), playerUuid);
                        return;
                    }
                    // Re-verify Floodgate and Geyser one more time inside the task to guard against registration race condition
                    if (AuthUtils.isBedrockPlayer(server, player)) {
                        return;
                    }
                    // Username prefix is the final safety net — never flip a dot-prefixed player
                    if (player.getUsername().startsWith(".")) {
                        return;
                    }
                    // Check if an existing bedrock row exists with this exact UUID. If so, never overwrite!
                    String currentDbAccType = databaseManager.getAccountTypeByUUID(player.getUniqueId());
                    if ("bedrock".equalsIgnoreCase(currentDbAccType)) {
                        return; // This UUID belongs to Bedrock, never mutate!
                    }
                    String nameType = databaseManager.getAccountType(player.getUsername());
                    if ("bedrock".equalsIgnoreCase(nameType)) {
                        // The name in DB is marked bedrock, but this is a separate Java player connecting with non-bedrock UUID
                        String correctedType = isPremium ? "premium" : "cracked";
                        databaseManager.setAccountType(player.getUniqueId(), correctedType);
                        logger.info("[SessionTypeGuard] Recorded Java identity for '{}' with UUID {} as '{}'",
                                player.getUsername(), player.getUniqueId(), correctedType);
                    }
                } catch (Throwable ignored) {}
            }).schedule();
        }

        // Trigger immediate analytics update to refresh network player count
        if (serverAnalyticsTask != null) {
            serverAnalyticsTask.triggerImmediate();
        }
    }

    @Subscribe
    public void onProxyPing(ProxyPingEvent event) {
        if (shuttingDown || redisManager == null || redisManager.isClosed()) return;
        debug("[PlayerCountDebug] PING_RESPONSE | online={} | max={}",
                server.getPlayerCount(), server.getConfiguration().getShowMaxPlayers());
        server.getScheduler().buildTask(this, () -> {
            if (shuttingDown || redisManager == null || redisManager.isClosed()) return;
            try {
                redisManager.execute(cmd -> cmd.setex(
                        "auth:ping:" + event.getConnection().getRemoteAddress().getAddress().getHostAddress(), 300, "1"));
            } catch (Throwable t) {
                // Ignore transient ping cache errors
            }
        }).schedule();
    }

    @Subscribe
    public void onPlayerDisconnect(DisconnectEvent event) {
        if (shuttingDown) return;
        Player player = (event != null) ? event.getPlayer() : null;
        if (player == null) return;

        String username = player.getUsername();
        ConnectionContext ctx = connectionContexts.remove(player.getUniqueId());
        String connId = ctx != null ? ctx.connId() : "unknown";
        long generation = ctx != null ? ctx.generation() : 0L;

        debug("[DEBUG][conn={}] DISCONNECT username={} uuid={} generation={}",
                connId, username, player.getUniqueId(), generation);

        try {
            // Immediately cancel any pending async database operations for this player
            com.bharatmc.login.util.CancellableTask.cancelTask(player.getUniqueId());

            boolean wasInLimbo = isPlayerInLimbo(player.getUniqueId());
            boolean wasWaiting = embeddedAuthServer != null
                    && embeddedAuthServer.getCoordinator() != null
                    && embeddedAuthServer.getCoordinator().isWaiting(player.getUniqueId());

            // Fire Logout Event if they were fully authenticated
            if (!shuttingDown && (!wasInLimbo || wasWaiting) && redisManager != null && !redisManager.isClosed() && redisManager.getSessionIp(player.getUsername()) != null) {
                server.getEventManager().fire(new PlayerLogoutEvent(player));

                // Publish Redis event for backend sync
                JsonObject payloadObj = new JsonObject();
                payloadObj.addProperty("action", "auth_quit");
                payloadObj.addProperty("username", player.getUsername());
                payloadObj.addProperty("uuid", player.getUniqueId().toString());
                payloadObj.addProperty("connId", connId);
                String payload = payloadObj.toString();

                server.getScheduler().buildTask(this, () -> {
                    if (shuttingDown || redisManager == null || redisManager.isClosed()) return;
                    try {
                        redisManager.execute(cmd -> {
                            cmd.publish("bharatmc:login:events", payload);
                            cmd.publish("bharatsync:login:events", payload);
                        });
                    } catch (Throwable t) {
                        if (!shuttingDown) {
                            debug("[BharatLogin] Failed to publish auth_quit event to Redis for {}", player.getUsername());
                        }
                    }
                }).schedule();
            }

            cancelExternalLimboTimeout(player.getUniqueId());
            stopOwnerHeartbeat(player.getUniqueId());

            if (embeddedAuthServer != null && embeddedAuthServer.getCoordinator() != null) {
                embeddedAuthServer.getCoordinator().cleanup(player);
            }
            if (redisManager != null) {
                // ── Grace Period: fast-reconnect to actual disconnect server ──────────────────
                //
                // FIX (RoizPlayz bug): We MUST use the in-memory currentGameplayServer map,
                // NOT the Redis "player:last_group:<uuid>" key.
                //
                // Rationale:
                //   "player:last_group" is a historical Redis key that persists across
                //   sessions and is updated on every ServerConnectedEvent — including lobby
                //   transitions. Crucially it is never cleared when a player switches FROM
                //   a gameplay server TO lobby. So at disconnect it reflects the most recent
                //   server event but NOT the actual server the player was on when they quit:
                //   if the player went Survival → Lobby → quit, "player:last_group" = "lobby"
                //   but we want to create NO grace period (they left survival intentionally).
                //
                //   The currentGameplayServer map is maintained locally and cleared whenever
                //   the player transitions to any excluded server (lobby, hub, auth, limbo).
                //   It is therefore always accurate at disconnect time.
                //
                // Additionally: we only create a grace period if:
                //   1. The player was not in auth-limbo at disconnect time.
                //   2. The disconnect reason is NOT PRE_SERVER_JOIN (player never confirmed a backend).
                //   3. The server is grace-eligible per config.
                //
                Map<String, Object> graceCfg = getGraceCfg();
                boolean graceEnabled = (boolean) graceCfg.getOrDefault("enabled", true);

                // Determine if this disconnect is worth grace-persisting:
                // wasInLimbo — player was stuck in auth/limbo and never played
                // wasWaiting — player was in the authenticated waiting room (not a gameplay server)
                // neverJoinedBackend — Velocity's login status says PRE_SERVER_JOIN
                boolean neverJoinedBackend = false;
                try {
                    var loginStatus = event.getLoginStatus();
                    if (loginStatus == com.velocitypowered.api.event.connection.DisconnectEvent.LoginStatus.PRE_SERVER_JOIN) {
                        neverJoinedBackend = true;
                    }
                } catch (Throwable ignored) {}

                if (graceEnabled && !wasInLimbo && !neverJoinedBackend) {
                    // Pull the actual gameplay server from the in-memory map.
                    // This is null if the player never connected to a grace-eligible server
                    // in this session (e.g. they were only ever in lobby / hub).
                    String actualGameplayServer = currentGameplayServer.remove(player.getUniqueId());

                    if (actualGameplayServer != null) {
                        // Final eligibility guard — config may have changed at runtime
                        if (isGraceEligibleServer(actualGameplayServer)) {
                            long graceSecs = ((Number) graceCfg.getOrDefault("seconds", 120)).longValue();
                            redisManager.saveGracePeriod(player.getUsername(), actualGameplayServer, graceSecs);
                            debug("[GracePeriod] Saved grace='{}' for {} (conn={})", actualGameplayServer, username, connId);
                        } else {
                            // Server became excluded after they connected (config reload?) — do not persist.
                            redisManager.clearGracePeriod(player.getUsername());
                        }
                    } else {
                        // Player disconnected from lobby, hub, or any excluded server.
                        // Clear any stale grace period key so a previous session's grace
                        // cannot silently survive into the next reconnect.
                        redisManager.clearGracePeriod(player.getUsername());
                        debug("[GracePeriod] Cleared stale grace for {} (disconnected from non-gameplay server, conn={})", username, connId);
                    }
                } else {
                    // Player was in limbo, never finished joining, or grace is disabled.
                    // Always clear: a limbo-disconnect must never create a grace period.
                    currentGameplayServer.remove(player.getUniqueId());
                    if (graceEnabled) {
                        redisManager.clearGracePeriod(player.getUsername());
                    }
                }

                boolean isBedrock = AuthUtils.isBedrockPlayer(server, player);
                if (isBedrock) {
                    // Identity-Safe Cleanup: Only delete session & owner if this disconnecting connection is the owner!
                    boolean deleted = redisManager.deleteSessionIfOwner(player.getUsername(), connId);
                    debug("[DEBUG][SESSION][conn={}] SESSION_OWNER_RELEASE username={} result={}", connId, username, deleted);
                    String cleanName = AuthUtils.stripBedrockPrefix(player.getUsername());
                    redisManager.deleteSessionIfOwner(cleanName, connId);
                    redisManager.deleteSessionIfOwner("." + cleanName, connId);
                } else {
                    // For cracked players: start the 24h continuous session clock from disconnect, and release owner lease
                    redisManager.refreshSessionExpiry(player.getUsername());
                    boolean released = redisManager.releaseOwnership(player.getUsername(), connId);
                    debug("[DEBUG][SESSION][conn={}] SESSION_OWNER_RELEASE username={} released={}", connId, username, released);
                }
            }

            // --- Phase 21 Relocated Telemetry & Churn Tracking ---
            // Safely get server or default to "proxy_drop"
            String serverName = "proxy_drop";
            try {
                if (player.getCurrentServer().isPresent()) {
                    serverName = player.getCurrentServer().get().getServerInfo().getName();
                }
            } catch (Throwable ignored) {
                serverName = "proxy_drop";
            }

            // Safely determine reason
            String reason = "User Cancelled / Quit";
            try {
                com.velocitypowered.api.event.connection.DisconnectEvent.LoginStatus loginStatus = event.getLoginStatus();
                if (loginStatus != null && loginStatus != com.velocitypowered.api.event.connection.DisconnectEvent.LoginStatus.SUCCESSFUL_LOGIN) {
                    if (loginStatus == com.velocitypowered.api.event.connection.DisconnectEvent.LoginStatus.CONFLICTING_LOGIN) {
                        reason = "Conflicting Login (Logged in elsewhere)";
                    } else if (loginStatus == com.velocitypowered.api.event.connection.DisconnectEvent.LoginStatus.PRE_SERVER_JOIN) {
                        // PRE_SERVER_JOIN means the Velocity auth phase completed but the backend
                        // TCP handshake was not fully confirmed before disconnect.  This can happen
                        // even for players who *visually* connected to a server (RoizPlayz incident):
                        // Velocity's PRE_SERVER_JOIN refers to the proxy ↔ backend handshake phase,
                        // not whether a game session was established.  Distinguish by checking whether
                        // the player was ever tracked in a real backend vs only in limbo.
                        boolean hadGameplayServer = serverName != null && !serverName.equals("proxy_drop")
                                && !serverName.equalsIgnoreCase(getLimboServerName());
                        if (hadGameplayServer) {
                            reason = "User Cancelled / Quit";
                        } else {
                            reason = "Abandoned in Auth/Limbo (Never Joined Server)";
                        }
                    } else {
                        reason = "Abandoned in Auth/Limbo";
                    }
                } else {
                    Throwable ex = null;
                    try {
                        java.lang.reflect.Method mEx = event.getClass().getMethod("getLastConnectionException");
                        Object opt = mEx.invoke(event);
                        if (opt instanceof java.util.Optional<?> o && o.isPresent() && o.get() instanceof Throwable t) {
                            ex = t;
                        }
                    } catch (Throwable ignored) {}

                    String strReason = "";
                    try {
                        java.lang.reflect.Method mReason = event.getClass().getMethod("getReason");
                        Object opt = mReason.invoke(event);
                        if (opt instanceof java.util.Optional<?> o && o.isPresent() && o.get() instanceof net.kyori.adventure.text.Component comp) {
                            strReason = net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer.plainText().serialize(comp);
                        }
                    } catch (Throwable ignored) {}

                    String exMsg = ex != null ? (ex.getClass().getSimpleName() + ": " + ex.getMessage()) : "";
                    String combined = (strReason + " " + exMsg).toLowerCase();

                    if (combined.contains("read timed out")
                            || combined.contains("readtimeoutexception")
                            || combined.contains("internal-server-connection-error")
                            || combined.contains("server connection error")
                            || combined.contains("connection error")) {
                        reason = "Read timed out";
                    } else if (combined.contains("full or restarting")) {
                        reason = "Read timed out (Server Full/Restarting)";
                    } else if (!strReason.isBlank() && !strReason.contains("has disconnected")) {
                        reason = strReason;
                    }
                }
            } catch (Throwable t) {
                reason = "User Cancelled / Quit";
            }

            // Concise production log
            logger.info("Player {} disconnected [conn={}, reason={}]", username, connId, reason);

            // Call tracking listener update method to publish telemetry & churn
            if (playerTrackingListener != null) {
                playerTrackingListener.sendPlayerUpdate(player, serverName, "disconnect", playerTrackingListener.getPlayerType(player), reason);
            }

            // Clean up player active routing from Redis if disconnected
            if (redisManager != null && !redisManager.isClosed()) {
                redisManager.removePlayerServer(player.getUsername(), player.getUniqueId());
            }

            // Trigger immediate analytics update to refresh network player count
            if (serverAnalyticsTask != null) {
                serverAnalyticsTask.triggerImmediate();
            }

        } catch (Exception e) {
            getLogger().error("FATAL ERROR in Main DisconnectEvent for " + username, e);
        }
    }

    @Subscribe(order = com.velocitypowered.api.event.PostOrder.LAST)
    public void onPlayerChooseInitialServer(com.velocitypowered.api.event.player.PlayerChooseInitialServerEvent event) {
        Player player = event.getPlayer();

        boolean useLimbo = (boolean) config.getOrDefault("use-limbo", true);
        if (!useLimbo) return;

        // Check whether embedded auth mode is active
        boolean useEmbedded = isEmbeddedAuthEnabled()
                && embeddedAuthServer != null
                && embeddedAuthServer.isActive();

        // Check authentication state
        boolean isOnlineMode = player.isOnlineMode();
        boolean isBedrock = AuthUtils.isBedrockPlayer(server, player);
        String currentIp = player.getRemoteAddress() != null && player.getRemoteAddress().getAddress() != null
                ? player.getRemoteAddress().getAddress().getHostAddress() : "";
        boolean hasActiveSession = false;
        if (redisManager != null) {
            hasActiveSession = redisManager.validateSession(player.getUsername(), player.getUniqueId(), currentIp);
            if (!hasActiveSession && redisManager.getSessionData(player.getUsername()) != null) {
                // SECURITY: Mismatched session (IP or UUID collision/change)
                redisManager.deleteSession(player.getUsername());
                debug("[Security] Session invalid for {} (UUID or IP mismatch). Invalidating session.", player.getUsername());
            }
        }

        boolean isAuthenticated = isOnlineMode || isBedrock || hasActiveSession;
        debug("[DEBUG][AuthCheck] player={} uuid={} currentIp={} isOnlineMode={} isBedrock={} hasActiveSession={} isAuthenticated={} useEmbedded={}",
                player.getUsername(), player.getUniqueId(), currentIp, isOnlineMode, isBedrock, hasActiveSession, isAuthenticated, useEmbedded);

        if (isAuthenticated) {
            // Player is authenticated — check if Velocity already assigned a valid backend
            com.velocitypowered.api.proxy.server.RegisteredServer chosenServer = event.getInitialServer().orElse(null);
            String chosenName = chosenServer != null ? chosenServer.getServerInfo().getName() : null;
            String limboName = getLimboServerName();
            boolean chosenIsLimbo = limboName.equalsIgnoreCase(chosenName);
            if (chosenServer != null && !chosenIsLimbo && isServerOnline(chosenServer)) {
                debug("[DEBUG][LimboFlow] Player {} is authenticated. Proceeding to chosen server '{}'.", player.getUsername(), chosenName);
                return;
            }

            // Otherwise, look for an available lobby server
            com.velocitypowered.api.proxy.server.RegisteredServer initialServer = findInitialServer();
            if (initialServer != null) {
                event.setInitialServer(initialServer);
                debug("[DEBUG][LimboFlow] Player {} is authenticated. Routed to initial server '{}'.", player.getUsername(), initialServer.getServerInfo().getName());
                return;
            }

            // All backend lobbies are OFFLINE — route authenticated player to waiting limbo
            debug("[DEBUG][LimboFlow] No backend servers online for authenticated player {}. Routing to Waiting Limbo.", player.getUsername());
            server.getServer(limboName).ifPresent(event::setInitialServer);
            return;
        }

        // ── Unauthenticated cracked player ──────────────────────────────────────────
        // Route to authoritative limbo (in-process Netty or external LOOHP Limbo container)
        String limboName = getLimboServerName();
        var authLimboOpt = server.getServer(limboName);
        if (authLimboOpt.isEmpty() && embeddedAuthServer != null && embeddedAuthServer.isActive()) {
            try {
                com.velocitypowered.api.proxy.server.ServerInfo info = embeddedAuthServer.getServerInfo();
                if (info == null && embeddedAuthServer.getBoundPort() > 0) {
                    info = new com.velocitypowered.api.proxy.server.ServerInfo(
                            limboName,
                            new java.net.InetSocketAddress("127.0.0.1", embeddedAuthServer.getBoundPort()));
                }
                if (info != null) {
                    server.registerServer(info);
                    authLimboOpt = server.getServer(limboName);
                }
            } catch (Exception e) {
                logger.warn("[BharatLogin] Error self-registering auth limbo in InitialServer: {}", e.getMessage());
            }
        }
        authLimboOpt.ifPresent(authServer -> {
            event.setInitialServer(authServer);
            debug("[DEBUG][AuthLimbo] Unauthenticated player {} routed to limbo '{}'.", player.getUsername(), limboName);
        });
    }

    @Subscribe
    public void onServerPreConnect(ServerPreConnectEvent event) {
        Player player = event.getPlayer();

        // 1. Premium players bypass — already authenticated by Mojang
        if (player.isOnlineMode()) {
            // Still check grace period for premium players
            applyGracePeriodIfEligible(event, player);
            return;
        }

        // 2. Bedrock players bypass — verified via Floodgate API
        if (AuthUtils.isBedrockPlayer(server, player)) {
            applyGracePeriodIfEligible(event, player);
            return;
        }

        // 3. Active session check (Redis)
        boolean hasActiveSession = false;
        if (redisManager != null) {
            String currentIp = player.getRemoteAddress() != null && player.getRemoteAddress().getAddress() != null
                    ? player.getRemoteAddress().getAddress().getHostAddress() : "";
            hasActiveSession = redisManager.validateSession(player.getUsername(), player.getUniqueId(), currentIp);

            if (hasActiveSession) {
                // Authenticated — check grace period before routing normally
                applyGracePeriodIfEligible(event, player);
                return;
            } else if (redisManager.getSessionData(player.getUsername()) != null) {
                // SECURITY: Mismatched session
                redisManager.deleteSession(player.getUsername());
                debug("[Security] IP or UUID mismatch in PreConnect for {}. Session deleted.", player.getUsername());
            }
        }

        // ── Auth fail-closed gate ─────────────────────────────────────────
        // Unauthenticated players are ONLY permitted to connect to auth-limbo. Any attempt to reach
        // lobby, practice, survival, or any other backend must be intercepted and forced to auth-limbo.
        String destName = event.getResult().getServer()
                .map(s -> s.getServerInfo().getName()).orElse("");
        String limboName = getLimboServerName();
        if (!limboName.equalsIgnoreCase(destName)) {
            var authLimboOpt = server.getServer(limboName);
            if (authLimboOpt.isEmpty() && embeddedAuthServer != null && embeddedAuthServer.isActive()) {
                // Ensure auth-limbo ServerInfo is re-registered in Velocity if missing
                try {
                    com.velocitypowered.api.proxy.server.ServerInfo info = embeddedAuthServer.getServerInfo();
                    if (info == null && embeddedAuthServer.getBoundPort() > 0) {
                        info = new com.velocitypowered.api.proxy.server.ServerInfo(
                                limboName,
                                new java.net.InetSocketAddress("127.0.0.1", embeddedAuthServer.getBoundPort()));
                    }
                    if (info != null) {
                        server.registerServer(info);
                        authLimboOpt = server.getServer(limboName);
                    }
                } catch (Exception e) {
                    logger.warn("[BharatLogin] Error self-registering auth limbo in PreConnect: {}", e.getMessage());
                }
            }

            if (authLimboOpt.isPresent()) {
                logger.info("[BharatLogin][FailClosed] Redirecting unauthenticated player {} from '{}' to '{}'.",
                        player.getUsername(), destName, limboName);
                event.setResult(ServerPreConnectEvent.ServerResult.allowed(authLimboOpt.get()));
            } else {
                logger.warn("[BharatLogin][FailClosed] Unauthenticated player {} blocked from reaching '{}' (auth limbo '{}' not found). Denying.",
                        player.getUsername(), destName, limboName);
                event.setResult(ServerPreConnectEvent.ServerResult.denied());
            }
        }
    }

    /**
     * Checks if a player currently has an active session in limbo.
     * Evaluates in-process coordinator if active; otherwise checks if player is connected to the external limbo server.
     */
    public boolean isPlayerInLimbo(UUID uuid) {
        if (uuid == null) return false;
        if (embeddedAuthServer != null
                && embeddedAuthServer.getCoordinator() != null
                && embeddedAuthServer.getCoordinator().isInLimbo(uuid)) {
            return true;
        }
        java.util.Optional<? extends Player> pOpt = server.getPlayer(uuid);
        if (pOpt.isPresent()) {
            Player p = pOpt.get();
            if (!isAuthenticated(p)) {
                return true;
            }
            return p.getCurrentServer()
                    .map(conn -> conn.getServerInfo().getName().equalsIgnoreCase(getLimboServerName()))
                    .orElse(false);
        }
        return false;
    }

    /**
     * Directs a player connection to the authoritative auth server.
     */
    public void captureToLimbo(Player player) {
        if (player == null || !player.isActive()) return;
        server.getServer(getLimboServerName()).ifPresent(authServer -> {
            player.createConnectionRequest(authServer).connect();
        });
    }


    /**
     * Handles kicks from servers.
     *
     * <p>1. Auth-limbo kicks:
     * When auth-limbo encounters an error (pipeline exception, timeout, etc.),
     * Velocity fires {@link KickedFromServerEvent}. If unauthenticated, this intercepts
     * that redirect and replaces it with a clean disconnect so that auth failures can NEVER
     * grant unauthenticated access to backend servers (FAIL-CLOSED).</p>
     *
     * <p>2. Backend server kicks (e.g. Lobby restarts or goes offline):
     * If an authenticated player is kicked from a backend server and Velocity cannot find
     * an alternate fallback server (or the kick would disconnect them), redirect them cleanly
     * into the in-process Waiting Limbo room instead of disconnecting them from BharatMC Network.</p>
     */
    @Subscribe(order = com.velocitypowered.api.event.PostOrder.FIRST)
    public void onKickedFromServer(KickedFromServerEvent event) {
        boolean useLimbo = config != null && (boolean) config.getOrDefault("use-limbo", true);
        if (!useLimbo) return;

        Player player = event.getPlayer();
        String serverKickedFrom = event.getServer().getServerInfo().getName();
        String limboName = getLimboServerName();
        boolean isAuthLimbo = limboName.equalsIgnoreCase(serverKickedFrom);

        if (isAuthLimbo) {
            // Authenticated players kicked from auth-limbo follow normal fallback logic
            if (isAuthenticated(player)) {
                debug("[BharatLogin][KickFromAuthLimbo] Authenticated player {} kicked from auth-limbo — allowing normal fallback.",
                        player.getUsername());
                return;
            }

            // Unauthenticated player kicked from auth-limbo: FAIL-CLOSED — disconnect, never lobby.
            cancelExternalLimboTimeout(player.getUniqueId());
            logger.warn("[BharatLogin][FailClosed] Unauthenticated player {} kicked from auth limbo '{}'. " +
                    "Disconnecting to prevent lobby bypass (kick reason: {}).",
                    player.getUsername(),
                    limboName,
                    event.getServerKickReason().map(r ->
                        net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer
                            .plainText().serialize(r)).orElse("<none>"));

            event.setResult(KickedFromServerEvent.DisconnectPlayer.create(
                AuthUtils.color("<gradient:#FF416C:#FF4B2B>\u2715 AUTHENTICATION ERROR</gradient>\n\n"
                    + "<gray>An error occurred during authentication.</gray>\n"
                    + "<dark_gray>Please reconnect to try again.</dark_gray>")
            ));
            return;
        }

        // ── Backend server kick handling ─────────────────────────────────────────
        // If an authenticated player was kicked from a backend server (e.g. lobby restarted, crashed, or was offline)
        if (isAuthenticated(player)) {
            // Check if Velocity found a valid fallback redirect
            boolean hasFallback = event.getResult() instanceof KickedFromServerEvent.RedirectPlayer redirect
                    && isServerOnline(redirect.getServer())
                    && !redirect.getServer().getServerInfo().getName().equalsIgnoreCase(serverKickedFrom)
                    && !redirect.getServer().getServerInfo().getName().equalsIgnoreCase(limboName);

            if (!hasFallback) {
                // Check if any other backend server is available
                com.velocitypowered.api.proxy.server.RegisteredServer alternateServer = findInitialServer();
                if (alternateServer != null 
                        && !alternateServer.getServerInfo().getName().equalsIgnoreCase(serverKickedFrom)
                        && !alternateServer.getServerInfo().getName().equalsIgnoreCase(limboName)
                        && isServerOnline(alternateServer)) {
                    debug("[BharatLogin][KickFallback] Redirecting authenticated player {} from '{}' to alternate server '{}'",
                            player.getUsername(), serverKickedFrom, alternateServer.getServerInfo().getName());
                    event.setResult(KickedFromServerEvent.RedirectPlayer.create(alternateServer));
                    return;
                }

                // No backend lobby/fallback server is online!
                // Pass-through the ACTUAL kick reason sent by the backend server (e.g. Outdated server, Banned, Whitelisted)
                // rather than masking it with a generic "offline" message.
                net.kyori.adventure.text.Component actualReason = event.getServerKickReason().orElse(null);
                if (actualReason != null) {
                    debug("[BharatLogin][KickFallback] Disconnecting {} with actual backend kick reason.",
                            player.getUsername());
                    event.setResult(KickedFromServerEvent.DisconnectPlayer.create(actualReason));
                } else {
                    debug("[BharatLogin][KickFallback] No online fallback server or kick reason for {}. Disconnecting cleanly.",
                            player.getUsername());
                    event.setResult(KickedFromServerEvent.DisconnectPlayer.create(
                            AuthUtils.color("<gradient:#FF512F:#DD2476><b>✦ BHARATMC NETWORK</b></gradient>\n\n"
                                    + "<white>Unable to connect to <gold>" + serverKickedFrom + "</gold>: Server is offline.</white>\n"
                                    + "<gray>Please try reconnecting in a few moments.</gray>\n\n"
                                    + "<dark_gray>discord.gg/bharatmc</dark_gray>")
                    ));
                }
            }
        }
    }


    // ─────────────────────────────────────────────────────────────────────────────
    // Grace-Period Server Tracking Helpers
    // ─────────────────────────────────────────────────────────────────────────────

    /**
     * Returns the grace-period configuration map from config.yml, never null.
     */
    @SuppressWarnings("unchecked")
    private Map<String, Object> getGraceCfg() {
        Map<String, Object> m = getMap(config, "grace-period");
        return m != null ? m : Map.of();
    }

    /**
     * Returns true if the given server name is a valid grace-period destination:
     *  - grace-period.enabled is true
     *  - server is NOT in excluded-servers (lobby, hub, auth, limbo, etc.)
     *  - server IS in servers list (or the list is empty, meaning all non-excluded are allowed)
     *
     * This is the single authoritative eligibility gate used both when SAVING and when APPLYING
     * a grace period, so the two paths can never disagree.
     */
    @SuppressWarnings("unchecked")
    public boolean isGraceEligibleServer(String serverName) {
        if (serverName == null || serverName.isBlank()) return false;
        Map<String, Object> graceCfg = getGraceCfg();
        if (!(boolean) graceCfg.getOrDefault("enabled", true)) return false;

        List<String> excluded = (List<String>) graceCfg.getOrDefault("excluded-servers", List.of());
        boolean isExcluded = excluded.stream()
                .anyMatch(ex -> serverName.toLowerCase().startsWith(ex.toLowerCase()));
        if (isExcluded) return false;

        List<String> allowed = (List<String>) graceCfg.getOrDefault("servers", List.of());
        return allowed.isEmpty() || allowed.stream()
                .anyMatch(al -> serverName.toLowerCase().startsWith(al.toLowerCase()));
    }

    /**
     * Updates the in-memory currentGameplayServer map on every backend server transition.
     * If the server is NOT grace-eligible (lobby, hub, auth, limbo, etc.) the entry is cleared
     * so disconnect never creates a grace period for excluded destinations.
     *
     * Called synchronously from onServerConnected — always on the event-dispatch thread,
     * so there is no race with onPlayerDisconnect which also runs on Velocity's event thread.
     */
    private void updateCurrentGameplayServer(UUID uuid, String serverName) {
        if (isGraceEligibleServer(serverName)) {
            // Strip trailing digits / hex suffix for the canonical group name
            // (matches what RedisManager.setPlayerServer does for player:last_group)
            String group = serverName.replaceAll("([\\d\\-]+|[0-9a-f]{4,8})$", "");
            if (group.isBlank()) group = serverName;
            currentGameplayServer.put(uuid, group);
        } else {
            // Player moved to lobby / hub / excluded server — wipe the tracked gameplay server
            // so we do not create a grace period for a destination they left earlier this session.
            currentGameplayServer.remove(uuid);
        }
    }

    /**
     * Checks if the player has an active grace period and redirects them to their last server.
     * Called after confirming the player is authenticated (premium/bedrock/session valid).
     *
     * Grace period skips the lobby for players who reconnect within the configured window.
     * Only applies to servers listed in grace-period.servers in config.
     */
    private boolean applyGracePeriodIfEligible(ServerPreConnectEvent event, Player player) {
        if (redisManager == null) return false;
        Map<String, Object> graceCfg = getMap(config, "grace-period");
        if (!(boolean) graceCfg.getOrDefault("enabled", true)) return false;

        String graceServer = redisManager.getGracePeriodServer(player.getUsername());
        if (graceServer == null) return false; // Grace period expired or not set

        // Check if this server name is allowed for grace period redirect
        List<String> allowedServers = (List<String>) graceCfg.getOrDefault("servers", List.of());
        List<String> excludedServers = (List<String>) graceCfg.getOrDefault("excluded-servers", List.of());

        // Check exclusions first
        final String graceServerFinal = graceServer;
        boolean isExcluded = excludedServers.stream()
                .anyMatch(ex -> graceServerFinal.toLowerCase().startsWith(ex.toLowerCase()));
        if (isExcluded) return false;

        // Check if graceServer matches any allowed prefix
        boolean isAllowed = allowedServers.isEmpty() || allowedServers.stream()
                .anyMatch(allowed -> graceServerFinal.toLowerCase().startsWith(allowed.toLowerCase()));
        if (!isAllowed) return false;

        // Find the actual server using Velocity-CTD or native registry
        com.velocitypowered.api.proxy.server.RegisteredServer target = findServer(graceServerFinal);

        if (target == null) {
            // Server is offline or doesn't exist anymore — fall through to normal routing
            logger.debug("Grace period: target server '{}' not found for {}. Falling back to normal routing.",
                    graceServer, player.getUsername());
            return false;
        }

        // Don't redirect if the player is already going to the right server
        if (event.getResult().getServer().isPresent() &&
                event.getResult().getServer().get().getServerInfo().getName()
                        .equalsIgnoreCase(target.getServerInfo().getName())) {
            redisManager.clearGracePeriod(player.getUsername());
            return true;
        }

        // Consume the grace period and redirect
        redisManager.clearGracePeriod(player.getUsername());
        event.setResult(ServerPreConnectEvent.ServerResult.allowed(target));
        player.sendMessage(AuthUtils.color(
                "§a[BharatMC] §fWelcome back! Sending you back to §e" + target.getServerInfo().getName() + "§f..."));
        logger.info("Grace period redirect: {} → {}", player.getUsername(), target.getServerInfo().getName());
        return true;
    }



    @Subscribe
    public void onServerConnected(ServerConnectedEvent event) {
        if (shuttingDown) return;
        Player player = event.getPlayer();
        String serverName = event.getServer().getServerInfo().getName();
        String limboName = getLimboServerName();

        // 1. Player connected to Limbo (embedded or external LOOHP Limbo container)
        if (limboName.equalsIgnoreCase(serverName)) {
            // If running with external limbo (no in-process coordinator ticks), start Velocity-level timer & prompts
            if (!isEmbeddedAuthEnabled()) {
                startExternalLimboAuthPrompt(player);
            }
            // Player is in limbo — clear any in-memory gameplay server so we never create
            // a stale grace period if they disconnect while in limbo.
            currentGameplayServer.remove(player.getUniqueId());
            return;
        }

        // 2. Player connected to real game server — cancel any active limbo timers
        cancelExternalLimboTimeout(player.getUniqueId());

        // Track whether this server is an eligible grace-period destination.
        // We update the in-memory map here (synchronously on the event thread) so that
        // onPlayerDisconnect can read a reliable value without touching Redis.
        updateCurrentGameplayServer(player.getUniqueId(), serverName);

        if (redisManager == null || redisManager.isClosed()) return;

        // Persist real-time player location in Redis
        redisManager.setPlayerServer(player.getUsername(), player.getUniqueId(), serverName);
        
        server.getScheduler().buildTask(this, () -> {
            if (shuttingDown || redisManager == null || redisManager.isClosed()) return;
            
            // If player just transitioned out of limbo into a real game server, publish auth_join for backend sync
            boolean inLimbo = isPlayerInLimbo(player.getUniqueId());
            boolean isInitialJoin = event.getPreviousServer().isEmpty() 
                || event.getPreviousServer().get().getServerInfo().getName().equalsIgnoreCase(limboName);

            if (!inLimbo && isInitialJoin && redisManager.getSessionIp(player.getUsername()) != null) {
                JsonObject payloadObj = new JsonObject();
                payloadObj.addProperty("action", "auth_join");
                payloadObj.addProperty("type", "AUTH_JOIN");
                payloadObj.addProperty("username", event.getPlayer().getUsername());
                payloadObj.addProperty("player", event.getPlayer().getUsername());
                payloadObj.addProperty("uuid", event.getPlayer().getUniqueId().toString());
                payloadObj.addProperty("server", serverName);
                payloadObj.addProperty("timestamp", System.currentTimeMillis());
                String payload = payloadObj.toString();
                
                redisManager.execute(cmd -> {
                    cmd.publish("bharatmc:login:events", payload);
                    cmd.publish("bharatsync:login:events", payload);
                });
            }
        }).schedule();
    }

    @Subscribe
    public void onPlayerSettings(PlayerSettingsChangedEvent event) {
        // Reserved for future use (e.g. hardware fingerprinting)
    }

    @Subscribe
    public void onChat(PlayerChatEvent event) {
        // Block raw chat while in Limbo — players should use /login or /register
        if (isPlayerInLimbo(event.getPlayer().getUniqueId())) {
            event.setResult(PlayerChatEvent.ChatResult.denied());
        }
    }

    @Subscribe
    public void onTabComplete(com.velocitypowered.api.event.player.TabCompleteEvent event) {
        // Prevent tab completion while in Limbo to prevent leaking server commands, plugins, or player list
        if (isPlayerInLimbo(event.getPlayer().getUniqueId())) {
            event.getSuggestions().clear();
        }
    }

    @Subscribe
    public void onCommandExecute(CommandExecuteEvent event) {
        if (!(event.getCommandSource() instanceof Player)) return;
        Player player = (Player) event.getCommandSource();

        String cmdLine = event.getCommand();
        if (cmdLine.startsWith("/")) cmdLine = cmdLine.substring(1);
        
        java.util.List<String> argList = new java.util.ArrayList<>();
        java.util.regex.Matcher m = java.util.regex.Pattern.compile("([^\"]\\S*|\".+?\")\\s*").matcher(cmdLine);
        while (m.find()) {
            argList.add(m.group(1).replace("\"", ""));
        }
        if (argList.isEmpty()) return;
        String[] parts = argList.toArray(new String[0]);
        String alias = parts[0].toLowerCase();

        boolean isAuthCommand = alias.equals("login") || alias.equals("l") || alias.equals("register") || alias.equals("reg") 
                             || alias.equals("unregister") || alias.equals("changepassword") || alias.equals("changepass")
                             || alias.equals("premium") || alias.equals("cracked");

        boolean isAdminAuthCommand = alias.equals("forceregister") || alias.equals("forcechangepassword")
                             || alias.equals("forcepremium") || alias.equals("forcecracked") || alias.equals("forceemail");

        boolean isTypo = !isAuthCommand && !isAdminAuthCommand && 
                         (alias.equals("lgoin") || alias.equals("logni") || alias.equals("logun") || 
                          alias.equals("regisetr") || alias.equals("rgeister") || alias.equals("regester") || 
                          alias.equals("changepasswrod") || alias.equals("changpass"));

        boolean inLimbo = isPlayerInLimbo(player.getUniqueId());

        if (isAuthCommand || isAdminAuthCommand) {
            // Cancel the event so Velocity never executes it natively and never logs it
            event.setResult(CommandExecuteEvent.CommandResult.denied());
            
            // Create a fake Invocation to execute it internally
            SimpleCommand.Invocation invocation = new SimpleCommand.Invocation() {
                @Override
                public CommandSource source() { return player; }
                
                @Override
                public String[] arguments() {
                    if (parts.length <= 1) return new String[0];
                    String[] args = new String[parts.length - 1];
                    System.arraycopy(parts, 1, args, 0, args.length);
                    return args;
                }
                
                @Override
                public String alias() { return alias; }
            };
            
            // Execute on the next tick to mimic standard command execution without logging
            server.getScheduler().buildTask(this, () -> {
                if (shuttingDown) return;
                if (isAdminAuthCommand) {
                    if (adminCommands != null) adminCommands.execute(invocation);
                } else {
                    if (authCommands != null) authCommands.execute(invocation);
                }
            }).schedule();
            return;
        }

        if (isTypo) {
            event.setResult(CommandExecuteEvent.CommandResult.denied());
            player.sendMessage(AuthUtils.color("§cUnknown auth command. Did you mean /login or /register?"));
            return;
        }

        // If it's a non-auth command, block it entirely for Limbo players
        if (inLimbo) {
            if (alias.equals("recovery")) {
                return; // Allow recovery command to pass through natively
            }
            event.setResult(CommandExecuteEvent.CommandResult.denied());
            player.sendMessage(AuthUtils.color("§cYou must authenticate before using commands!"));
        }
    }

    @Subscribe(order = com.velocitypowered.api.event.PostOrder.LAST)
    public void onGameProfileRequest(GameProfileRequestEvent event) {
        String username = event.getGameProfile().getName();
        UUID currentUuid = event.getGameProfile().getId();

        // 1. Bedrock / Floodgate players: NEVER override their UUID!
        boolean isBedrock = AuthUtils.isBedrockUsername(username)
                || (currentUuid != null && AuthUtils.isFloodgateId(currentUuid))
                || AuthUtils.isFloodgateConnection(event.getConnection());
        if (!isBedrock && currentUuid != null) {
            try {
                if (org.geysermc.floodgate.api.FloodgateApi.getInstance() != null) {
                    isBedrock = org.geysermc.floodgate.api.FloodgateApi.getInstance().isFloodgateId(currentUuid);
                }
            } catch (Throwable ignored) {}
        }
        if (!isBedrock && currentUuid != null) {
            try {
                isBedrock = org.geysermc.geyser.api.GeyserApi.api().isBedrockPlayer(currentUuid);
            } catch (Throwable ignored) {}
        }
        if (!isBedrock) {
            String dbType = databaseManager != null ? databaseManager.getAccountType(username) : null;
            if ("bedrock".equalsIgnoreCase(dbType)) {
                isBedrock = true;
            }
        }
        if (isBedrock) {
            debug("[DEBUG] Bedrock player '{}' keeps intact profile UUID {}", username, currentUuid);
            return; // Skip Bedrock players completely
        }

        // ── CRITICAL FIX: Never override UUID for online-mode (premium) players ──
        // Premium players already have their real Mojang UUID from Velocity's Mojang auth.
        // Overwriting it caused DB to store the offline UUID as premium_uuid on onLogin(),
        // making getAccountType() fail the premium check on every subsequent join.
        if (event.isOnlineMode()) {
            // Cache their real Mojang UUID for fast lookups on future joins
            UUID realUuid = event.getGameProfile().getId();
            if (realUuid != null) {
                String cacheKey = "auth:uuid:" + username.toLowerCase();
                final UUID fUuid = realUuid;
                if (!shuttingDown && redisManager != null && !redisManager.isClosed()) {
                    redisManager.execute(cmd -> {
                        cmd.setex(cacheKey, 86400, fUuid.toString());
                        cmd.setex("auth:premium:" + username.toLowerCase(), 86400, "true");
                    });
                }
                // Persist to DB if not already set correctly
                server.getScheduler().buildTask(this, () -> {
                    if (shuttingDown || databaseManager == null) return;
                    UUID stored = databaseManager.getPremiumUUID(username);
                    if (stored == null || !stored.equals(fUuid)) {
                        databaseManager.updatePremiumUUID(username, fUuid);
                        logger.info("[BharatLogin] Synced real Mojang UUID {} for premium player {}", fUuid, username);
                    }
                }).schedule();
            }
            debug("[DEBUG] Online-mode player {} keeps real Mojang UUID {} (no override)", username, event.getGameProfile().getId());
            return;
        }

        // ── Offline mode (cracked) player: apply stable offline UUID ──
        // Check if cosmetic-uuid-support is enabled
        Map<String, Object> securityConfig = getMap(config, "security");
        boolean cosmeticUuidSupport = (boolean) securityConfig.getOrDefault("cosmetic-uuid-support", true);
        if (!cosmeticUuidSupport) {
            return;
        }

        // Get their premium UUID
        UUID premiumUuid = null;
        String cacheKey = "auth:uuid:" + username.toLowerCase();
        String cachedUuid = redisManager.withCommands(cmd -> cmd.get(cacheKey));

        if (cachedUuid != null) {
            if (!cachedUuid.equals("none")) {
                try { premiumUuid = UUID.fromString(cachedUuid); } catch (IllegalArgumentException ignored) {}
            }
        } else {
            premiumUuid = databaseManager.getPremiumUUID(username);
            if (premiumUuid == null) {
                try {
                    premiumUuid = fetchPremiumUUID(username);
                } catch (Exception e) {
                    debug("[BharatLogin] Failed to fetch premium UUID for {} during profile request: {}", username, e.getMessage());
                }
            }
            
            final UUID finalUuid = premiumUuid;
            if (premiumUuid != null) {
                redisManager.execute(cmd -> cmd.setex(cacheKey, 86400, finalUuid.toString()));
                redisManager.execute(cmd -> cmd.setex("auth:premium:" + username.toLowerCase(), 86400, "true"));
            } else {
                redisManager.execute(cmd -> cmd.setex(cacheKey, 86400, "none"));
                redisManager.execute(cmd -> cmd.setex("auth:premium:" + username.toLowerCase(), 86400, "false"));
            }
        }

        // Assign stable offline UUID for cracked players (JPremium parity for skin rendering)
        UUID offlineUuid = java.util.UUID.nameUUIDFromBytes(("OfflinePlayer:" + username).getBytes(java.nio.charset.StandardCharsets.UTF_8));
        event.setGameProfile(event.getGameProfile().withId(offlineUuid));

        if (premiumUuid != null) {
            debug("[DEBUG] Assigned OFFLINE UUID {} to connection for premium player {}", offlineUuid, username);
        } else {
            debug("[DEBUG] Assigned OFFLINE UUID {} to connection for cracked player {}", offlineUuid, username);
        }
    }




    @SuppressWarnings("unchecked")
    public Map<String, Object> getMap(Map<String, Object> parent, String key) {
        if (parent == null) return Map.of();
        Object val = parent.get(key);
        if (val instanceof Map) {
            return (Map<String, Object>) val;
        }
        return Map.of();
    }

    /**
     * Checks if a server is currently online and healthy.
     * Uses Velocity-CTD's ServerHealthMonitor if available, otherwise true.
     */
    public boolean isServerOnline(com.velocitypowered.api.proxy.server.RegisteredServer registeredServer) {
        if (registeredServer == null) return false;
        try {
            Object monitor = server.getClass().getMethod("getServerHealthMonitor").invoke(server);
            if (monitor != null) {
                return (boolean) monitor.getClass().getMethod("isServerOnline", String.class)
                        .invoke(monitor, registeredServer.getServerInfo().getName());
            }
        } catch (Exception ignored) {}
        return true;
    }

    public com.velocitypowered.api.proxy.server.RegisteredServer findServer(String groupName) {
        // 1. Try Velocity-CTD's ServerGroupManager for dynamic routing and load balancing
        try {
            Object groupManager = server.getClass().getMethod("getServerGroupManager").invoke(server);
            if (groupManager != null) {
                java.util.Optional<?> opt = (java.util.Optional<?>) groupManager.getClass()
                        .getMethod("selectBestServer", String.class).invoke(groupManager, groupName);
                if (opt.isPresent()) {
                    com.velocitypowered.api.proxy.server.RegisteredServer rs = (com.velocitypowered.api.proxy.server.RegisteredServer) opt.get();
                    if (isServerOnline(rs)) {
                        return rs;
                    }
                }
            }
        } catch (Exception ignored) {}

        // 2. Fall back: name-prefix match (for static servers in velocity.toml)
        String limboName = getLimboServerName();
        return server.getAllServers().stream()
                .filter(s -> !s.getServerInfo().getName().equalsIgnoreCase(limboName))
                .filter(s -> s.getServerInfo().getName().startsWith(groupName))
                .filter(this::isServerOnline)
                .findFirst()
                .orElse(null);
    }

    public com.velocitypowered.api.proxy.server.RegisteredServer findInitialServer() {
        // 1. Follow velocity attempt-connection-order first
        String limboName = getLimboServerName();
        java.util.List<String> pipeline = server.getConfiguration().getAttemptConnectionOrder();
        for (String alias : pipeline) {
            if (alias.equalsIgnoreCase(limboName)) continue;
            com.velocitypowered.api.proxy.server.RegisteredServer target = findServer(alias);
            if (target != null && isServerOnline(target)) {
                return target;
            }
        }

        // 2. Check standard lobby groups in priority order
        com.velocitypowered.api.proxy.server.RegisteredServer target = findServer("hub");
        if (target != null && isServerOnline(target)) return target;

        target = findServer("lobby");
        if (target != null && isServerOnline(target)) return target;

        target = findServer("pvp-lobby");
        if (target != null && isServerOnline(target)) return target;

        // If no lobby server is online, return null so players wait in Limbo Waiting Room
        return null;
    }

    public String getLimboServerName() {
        return com.bharatmc.login.embedded.EmbeddedAuthServer.SERVER_NAME;
    }

    public void cancelExternalLimboTimeout(UUID uuid) {
        if (uuid == null) return;
        com.velocitypowered.api.scheduler.ScheduledTask task = externalLimboTimeoutTasks.remove(uuid);
        if (task != null) {
            task.cancel();
        }
    }

    /**
     * Starts a race-safe Velocity repeating heartbeat task for the given connection.
     * Renews the 60-second Redis ownership lease every 20 seconds.
     * Enforces a monotonic 45-second confidence deadline.
     */
    public void startOwnerHeartbeat(Player player, ConnectionContext ctx) {
        if (player == null || ctx == null || redisManager == null || redisManager.isClosed()) return;
        UUID uuid = player.getUniqueId();
        String username = player.getUsername();
        String connId = ctx.connId();
        long generation = ctx.generation();

        java.util.concurrent.atomic.AtomicLong lastConfirmedMonoTime = new java.util.concurrent.atomic.AtomicLong(System.nanoTime());
        java.util.concurrent.atomic.AtomicReference<com.velocitypowered.api.scheduler.ScheduledTask> taskRef = new java.util.concurrent.atomic.AtomicReference<>();
        HeartbeatState state = new HeartbeatState(username, connId, generation, lastConfirmedMonoTime, taskRef);

        // Safely replace state and cancel any older task atomically
        HeartbeatState oldState = ownerHeartbeatTasks.put(uuid, state);
        if (oldState != null && oldState.scheduledTask().get() != null) {
            oldState.scheduledTask().get().cancel();
        }

        com.velocitypowered.api.scheduler.ScheduledTask scheduled = server.getScheduler().buildTask(this, () -> {
            if (shuttingDown) {
                return;
            }

            HeartbeatState current = ownerHeartbeatTasks.get(uuid);
            if (current != state) {
                // Stale callback: ownership has been replaced or cancelled
                return;
            }

            // Connection liveness check
            ConnectionContext activeCtx = connectionContexts.get(uuid);
            if (activeCtx == null || !connId.equals(activeCtx.connId()) || generation != activeCtx.generation() || !player.isActive()) {
                stopOwnerHeartbeat(uuid, state);
                return;
            }

            // Execute non-blocking Redis heartbeat call
            com.bharatmc.login.database.RedisManager.HeartbeatResult result = redisManager.refreshOwnerHeartbeat(username, connId, 60L);

            // Re-verify exact connection and expected heartbeat state on return
            activeCtx = connectionContexts.get(uuid);
            if (ownerHeartbeatTasks.get(uuid) != state
                    || activeCtx == null
                    || !connId.equals(activeCtx.connId())
                    || generation != activeCtx.generation()
                    || !player.isActive()) {
                return;
            }

            long now = System.nanoTime();
            if (result == com.bharatmc.login.database.RedisManager.HeartbeatResult.CONFIRMED_SUCCESS) {
                lastConfirmedMonoTime.set(now);
                debug("[Heartbeat] Ownership renewed successfully for {} (conn={})", username, connId);
            } else if (result == com.bharatmc.login.database.RedisManager.HeartbeatResult.CONFIRMED_REJECTION) {
                // Overtaken or missing: immediate fail-closed
                logger.warn("[Heartbeat] Ownership lease CONFIRMED_REJECTION for {} (conn={}). Disconnecting matching connection.", username, connId);
                if (stopOwnerHeartbeat(uuid, state)) {
                    // Revalidate connection one last time immediately prior to disconnect
                    ConnectionContext dcCtx = connectionContexts.get(uuid);
                    if (dcCtx != null && connId.equals(dcCtx.connId()) && generation == dcCtx.generation() && player.isActive()) {
                        if (connectionContexts.remove(uuid, dcCtx)) {
                            player.disconnect(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ DISCONNECTED</gradient>\n\n<gray>Your account was logged in from another location.</gray>"));
                        }
                    }
                }
            } else {
                // UNKNOWN_FAILURE (Redis timeout / error): check monotonic 45-second confidence window
                long elapsedNanos = now - lastConfirmedMonoTime.get();
                long elapsedSeconds = java.util.concurrent.TimeUnit.NANOSECONDS.toSeconds(elapsedNanos);
                if (elapsedSeconds >= 45) {
                    logger.error("[Heartbeat] Ownership lease confidence deadline EXPIRED ({}s >= 45s) for {} (conn={}). Disconnecting safely.",
                            elapsedSeconds, username, connId);
                    if (stopOwnerHeartbeat(uuid, state)) {
                        // Revalidate connection one last time immediately prior to disconnect
                        ConnectionContext dcCtx = connectionContexts.get(uuid);
                        if (dcCtx != null && connId.equals(dcCtx.connId()) && generation == dcCtx.generation() && player.isActive()) {
                            if (connectionContexts.remove(uuid, dcCtx)) {
                                player.disconnect(AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ CONNECTION TIMEOUT</gradient>\n\n<gray>Lost connection to session coordinator. Please reconnect.</gray>"));
                            }
                        }
                    }
                } else {
                    logger.warn("[Heartbeat] Redis error renewing ownership for {} (conn={}) (elapsed {}s / 45s). Retrying next tick.",
                            username, connId, elapsedSeconds);
                }
            }
        }).repeat(20, java.util.concurrent.TimeUnit.SECONDS).schedule();

        taskRef.set(scheduled);

        // Edge case: if state was conditionally replaced or cancelled before taskRef was set
        if (ownerHeartbeatTasks.get(uuid) != state) {
            scheduled.cancel();
        }
    }

    public boolean stopOwnerHeartbeat(UUID uuid, HeartbeatState expectedState) {
        if (uuid == null || expectedState == null) return false;
        boolean removed = ownerHeartbeatTasks.remove(uuid, expectedState);
        if (removed && expectedState.scheduledTask().get() != null) {
            expectedState.scheduledTask().get().cancel();
        }
        return removed;
    }

    public boolean stopOwnerHeartbeat(UUID uuid, String connId, long generation) {
        if (uuid == null || connId == null) return false;
        HeartbeatState current = ownerHeartbeatTasks.get(uuid);
        if (current != null && connId.equals(current.connId()) && generation == current.generation()) {
            return stopOwnerHeartbeat(uuid, current);
        }
        return false;
    }

    public void stopOwnerHeartbeat(UUID uuid) {
        if (uuid == null) return;
        HeartbeatState removed = ownerHeartbeatTasks.remove(uuid);
        if (removed != null && removed.scheduledTask().get() != null) {
            removed.scheduledTask().get().cancel();
        }
    }

    public void startExternalLimboAuthPrompt(Player player) {
        if (player == null || !player.isActive()) return;
        UUID uuid = player.getUniqueId();
        cancelExternalLimboTimeout(uuid);

        if (isAuthenticated(player)) {
            player.sendActionBar(AuthUtils.color("<gradient:#00C9FF:#92FE9D>✔ Authenticated! Connecting...</gradient>"));
            return;
        }

        int authTimeoutSeconds = 60;
        try {
            Map<String, Object> sec = getMap(config, "security");
            if (sec != null && sec.containsKey("auth-timeout")) {
                authTimeoutSeconds = ((Number) sec.get("auth-timeout")).intValue();
            }
        } catch (Exception ignored) {}

        final int finalTimeout = Math.max(authTimeoutSeconds, 10);
        java.util.concurrent.atomic.AtomicInteger remainingSeconds = new java.util.concurrent.atomic.AtomicInteger(finalTimeout);

        // Schedule per-second auth countdown with on-screen actionbar timer
        com.velocitypowered.api.scheduler.ScheduledTask countdownTask = server.getScheduler().buildTask(this, () -> {
            if (!player.isActive()) {
                cancelExternalLimboTimeout(uuid);
                return;
            }
            if (isAuthenticated(player)) {
                cancelExternalLimboTimeout(uuid);
                player.sendActionBar(AuthUtils.color("<gradient:#00C9FF:#92FE9D>✔ Authenticated! Connecting...</gradient>"));
                return;
            }
            int left = remainingSeconds.getAndDecrement();
            if (left <= 0) {
                logger.info("[ExternalLimbo] Player {} timed out waiting to authenticate ({}s). Disconnecting.", player.getUsername(), finalTimeout);
                cancelExternalLimboTimeout(uuid);
                player.disconnect(AuthUtils.color(
                        "<gradient:#FF416C:#FF4B2B>✕ AUTHENTICATION TIMED OUT</gradient>\n\n"
                                + "<gray>You failed to log in or register within " + finalTimeout + " seconds.</gray>\n"
                                + "<dark_gray>Please reconnect and try again.</dark_gray>"));
                return;
            }

            // Live action bar timer
            String timerColor = left <= 10 ? "#FF4B2B" : (left <= 25 ? "#FFAA00" : "#00E5FF");
            player.sendActionBar(AuthUtils.color(
                    "<dark_gray>⌛</dark_gray> <gray>Time Remaining:</gray> <" + timerColor + "><bold>" + left + "s</bold></" + timerColor + "> <dark_gray>•</dark_gray> <gray>Please authenticate</gray>"));
        }).repeat(1, java.util.concurrent.TimeUnit.SECONDS).schedule();

        externalLimboTimeoutTasks.put(uuid, countdownTask);

        // Async chat instructions prompt
        server.getScheduler().buildTask(this, () -> {
            if (!player.isActive() || isAuthenticated(player)) return;
            try {
                boolean registered = databaseManager != null && databaseManager.isRegistered(player.getUsername());
                boolean has2fa = databaseManager != null && databaseManager.has2FA(player.getUsername());

                if (registered) {
                    if (has2fa) {
                        player.sendMessage(AuthUtils.color("<gradient:#00C9FF:#92FE9D>✦ BHARAT</gradient> <dark_gray>»</dark_gray> <gray>2FA is enabled. Type</gray> <gradient:#00C9FF:#92FE9D>/login <password> <2fa-code></gradient> <gray>to continue (" + finalTimeout + "s remaining).</gray>"));
                    } else {
                        player.sendMessage(AuthUtils.color("<gradient:#00C9FF:#92FE9D>✦ BHARAT</gradient> <dark_gray>»</dark_gray> <gray>Welcome back! Type</gray> <gradient:#00C9FF:#92FE9D>/login <password></gradient> <gray>to continue (" + finalTimeout + "s remaining).</gray>"));
                    }
                } else {
                    player.sendMessage(AuthUtils.color("<gradient:#00C9FF:#92FE9D>✦ BHARAT</gradient> <dark_gray>»</dark_gray> <gray>First time here! Type</gray> <gradient:#00C9FF:#92FE9D>/register <password> <password></gradient> <gray>to create an account (" + finalTimeout + "s remaining).</gray>"));
                }
            } catch (Exception e) {
                logger.warn("[ExternalLimbo] Error displaying auth prompt to {}: {}", player.getUsername(), e.getMessage());
            }
        }).schedule();
    }

    public boolean isEmbeddedAuthEnabled() {
        if (config == null) return true;
        // Check new clean config format: limbo.enabled
        Map<String, Object> limboSection = getMap(config, "limbo");
        if (limboSection != null && limboSection.containsKey("enabled")) {
            Object en = limboSection.get("enabled");
            if (en instanceof Boolean b) return b;
        }
        // Legacy fallback
        if (config.containsKey("use-limbo")) {
            return (boolean) config.getOrDefault("use-limbo", true);
        }
        return true;
    }

    public boolean isAuthFallbackEnabled() {
        if (config == null) return false;
        Map<String, Object> fallbackCfg = getMap(config, "auth-fallback");
        Object enabled = fallbackCfg.get("enabled");
        return enabled instanceof Boolean b && b;
    }

    @SuppressWarnings("unchecked")
    public List<String> getAuthFallbackServers() {
        if (config == null) return List.of();
        Map<String, Object> fallbackCfg = getMap(config, "auth-fallback");
        Object servers = fallbackCfg.get("servers");
        if (servers instanceof List<?> list) {
            return (List<String>) list;
        }
        return List.of();
    }

    public com.velocitypowered.api.proxy.server.RegisteredServer findAuthFallbackServer() {
        if (!isAuthFallbackEnabled()) return null;
        for (String serverName : getAuthFallbackServers()) {
            com.velocitypowered.api.proxy.server.RegisteredServer s = findServer(serverName);
            if (s != null && isServerOnline(s)) {
                return s;
            }
        }
        return null;
    }
    /**
     * Resolves the debug flag from config — accepts EITHER format:
     *   debug: true              (scalar boolean)
     *   debug:\n    enabled: true  (map with 'enabled' key)
     */
    public ConnectionContext getConnectionContext(UUID uuid) {
        if (uuid == null) return null;
        return connectionContexts.get(uuid);
    }

    public boolean isDebugEnabled() {
        if (config == null) return false;
        Object raw = config.get("debug");
        if (raw == null) return false;
        // Format 1: debug: true
        if (raw instanceof Boolean) return (Boolean) raw;
        // Format 2: debug:\n  enabled: true
        if (raw instanceof Map) {
            Map<?, ?> map = (Map<?, ?>) raw;
            Object enabled = map.get("enabled");
            return enabled instanceof Boolean && (Boolean) enabled;
        }
        return false;
    }

    public void debug(String message, Object... args) {
        if (isDebugEnabled()) {
            String purple = "\u001b[35m";
            String reset = "\u001b[0m";
            logger.info(purple + message + reset, args);
        }
    }

    @SuppressWarnings("unchecked")
    public java.util.Optional<Player> getPlayer(String username) {
        return (java.util.Optional<Player>) (Object) server.getPlayer(username);
    }

    private boolean checkAlreadyOnline(String incomingUsername, com.velocitypowered.api.proxy.InboundConnection connection, String connId) {
        if (incomingUsername == null || incomingUsername.isEmpty()) return false;

        String rawName = incomingUsername.trim();
        String cleanName = AuthUtils.stripBedrockPrefix(rawName);
        String dotName = "." + cleanName;

        org.geysermc.floodgate.api.player.FloodgatePlayer fIncoming = AuthUtils.getFloodgatePlayer(connection);
        String incomingXuid = fIncoming != null ? fIncoming.getXuid() : null;
        UUID incomingJavaUuid = fIncoming != null ? fIncoming.getJavaUniqueId() : null;
        String incomingBedrockName = fIncoming != null ? fIncoming.getUsername() : null;
        boolean incomingIsBedrock = (fIncoming != null) || AuthUtils.isBedrockUsername(rawName) || AuthUtils.isFloodgateConnection(connection);

        debug("[DEBUG][SESSION][conn={}] OWNER_LOOKUP username={} isBedrock={} ip={}",
                connId, rawName, incomingIsBedrock, connection.getRemoteAddress().getAddress().getHostAddress());

        // 1. Check local players online on THIS proxy
        for (Player onlinePlayer : server.getAllPlayers()) {
            String onlineName = onlinePlayer.getUsername();
            boolean onlineIsBedrock = AuthUtils.isBedrockPlayer(server, onlinePlayer);

            boolean isExactNameMatch = onlineName.equalsIgnoreCase(rawName);
            boolean isBedrockEquivMatch = false;
            if (incomingIsBedrock && onlineIsBedrock) {
                isBedrockEquivMatch = onlineName.equalsIgnoreCase(cleanName)
                        || onlineName.equalsIgnoreCase(dotName)
                        || (incomingBedrockName != null && onlineName.equalsIgnoreCase(incomingBedrockName));
            }

            boolean xuidMatch = false;
            boolean uuidMatch = (incomingJavaUuid != null && incomingJavaUuid.equals(onlinePlayer.getUniqueId()));

            if (incomingXuid != null) {
                try {
                    org.geysermc.floodgate.api.FloodgateApi floodgate = org.geysermc.floodgate.api.FloodgateApi.getInstance();
                    if (floodgate != null) {
                        org.geysermc.floodgate.api.player.FloodgatePlayer fOnline = floodgate.getPlayer(onlinePlayer.getUniqueId());
                        if (fOnline != null && incomingXuid.equals(fOnline.getXuid())) {
                            xuidMatch = true;
                        }
                    }
                } catch (Throwable ignored) {}
            }

            // Only consider already-online if:
            // 1) Both are Bedrock and share Bedrock identity/xuid/uuid
            // 2) Both are Java and share the exact Java username or UUID
            // NEVER collide a Bedrock player (.Steve) with a Java player (Steve) unless exact raw name matches
            boolean isConflict = false;
            if (xuidMatch || uuidMatch) {
                isConflict = true;
            } else if (incomingIsBedrock && onlineIsBedrock && (isExactNameMatch || isBedrockEquivMatch)) {
                isConflict = true;
            } else if (!incomingIsBedrock && !onlineIsBedrock && isExactNameMatch) {
                isConflict = true;
            } else if (isExactNameMatch && (incomingIsBedrock == onlineIsBedrock)) {
                isConflict = true;
            }

            if (isConflict) {
                if (onlinePlayer.isActive()) {
                    ConnectionContext ctx = connectionContexts.get(onlinePlayer.getUniqueId());
                    String existingConn = ctx != null ? ctx.connId() : "local_unknown";
                    String existingBackend = onlinePlayer.getCurrentServer().map(s -> s.getServerInfo().getName()).orElse("limbo/auth");

                    debug("[DEBUG][SESSION][conn={}] OWNER_CONFLICT username={} newConn={} existingConn={} existingUuid={} existingProxy={} existingBackend={} action=REJECT_NEW_CONNECTION",
                            connId, rawName, connId, existingConn, onlinePlayer.getUniqueId(), getProxyId(), existingBackend);
                    logger.warn("[BharatLogin] Duplicate active connection rejected for '{}' [newConn={}, existingConn={}] - existing player remains online.",
                            rawName, connId, existingConn);
                    return true; // Already online!
                } else {
                    debug("[DEBUG][SESSION][conn={}] STALE_WRAPPER_FOUND for '{}' (isActive=false). Cleaning up dead wrapper without kicking active player.",
                            connId, onlineName);
                    try {
                        if (embeddedAuthServer != null && embeddedAuthServer.getCoordinator() != null) {
                            embeddedAuthServer.getCoordinator().cleanup(onlinePlayer);
                        }
                    } catch (Throwable ignored) {}
                }
            }
        }

        // 2. Check cluster-wide active ownership in Redis (multi-proxy protection & graceful cross-proxy kick)
        if (redisManager != null && !redisManager.isClosed()) {
            RedisManager.OwnerData owner = redisManager.getOwner(rawName);
            if (owner != null && !owner.connId().equalsIgnoreCase(connId)) {
                long now = System.currentTimeMillis();
                // Lease TTL in Redis is 60s. If the record was written within last 60s, owner is actively connected on another proxy.
                if ((now - owner.timestamp()) < 60_000L) {
                    debug("[DEBUG][SESSION][conn={}] OWNER_CONFLICT_REMOTE username={} newConn={} existingConn={} existingProxy={} existingUuid={} action=CROSS_PROXY_KICK",
                            connId, rawName, connId, owner.connId(), owner.proxyId(), owner.uuid());
                    logger.info("[BharatLogin] Initiating cross-proxy handoff kick for '{}' on proxy '{}'", rawName, owner.proxyId());

                    // Broadcast cross-proxy disconnect signal so remote proxy drops old socket
                    if (clusterCoordinator != null) {
                        clusterCoordinator.broadcastDisconnect(owner.proxyId(), rawName, "Connected from another proxy");
                    }

                    // Yield for 350ms to allow remote proxy to release Redis ownership cleanly
                    try {
                        Thread.sleep(350);
                    } catch (InterruptedException ignored) {}

                    // Re-check if ownership was successfully yielded
                    RedisManager.OwnerData updatedOwner = redisManager.getOwner(rawName);
                    if (updatedOwner != null && !updatedOwner.connId().equalsIgnoreCase(connId)) {
                        logger.warn("[BharatLogin] Remote proxy failed to yield ownership in time for '{}' [newConn={}, remoteOwner={}:{}]",
                                rawName, connId, updatedOwner.proxyId(), updatedOwner.connId());
                        return true; // Still conflicted, reject to protect state
                    }
                    // Remote proxy yielded ownership! Allow new connection to proceed
                    logger.info("[BharatLogin] Cross-proxy handoff succeeded for '{}'", rawName);
                    return false;
                }
            }
        } else {
            debug("[DEBUG][SESSION][conn={}] Redis unavailable - skipping cross-proxy ownership check (local check already passed).", connId);
        }

        debug("[DEBUG][SESSION][conn={}] OWNER_NOT_FOUND username={} (Available to connect)", connId, rawName);
        return false;
    }

    private void publishImmediateDisconnect(Player player, String reason) {
        if (player == null || redisManager == null) return;
        try {
            JsonObject json = new JsonObject();
            json.addProperty("action", "disconnect");
            json.addProperty("username", player.getUsername());
            json.addProperty("player", player.getUsername());
            json.addProperty("minecraft_username", player.getUsername());
            json.addProperty("server", player.getCurrentServer().map(s -> s.getServerInfo().getName()).orElse("proxy_drop"));
            json.addProperty("uuid", player.getUniqueId().toString());
            json.addProperty("player_type", AuthUtils.isBedrockPlayer(server, player) ? "Bedrock" : (player.isOnlineMode() ? "Java" : "Cracked"));
            json.addProperty("reason", reason);
            json.addProperty("timestamp", System.currentTimeMillis());
            String payload = json.toString();

            redisManager.execute(cmd -> {
                cmd.publish("bharatmc:login:events", payload);
                cmd.publish("bharatsync:login:events", payload);
            });
        } catch (Throwable t) {
            debug("[BharatLogin] Failed to publish immediate disconnect for {}", player.getUsername());
        }
    }

    public com.bharatmc.login.embedded.presentation.AuthPresentationManager getAuthPresentationManager() {
        return this.authPresentationManager;
    }
}
