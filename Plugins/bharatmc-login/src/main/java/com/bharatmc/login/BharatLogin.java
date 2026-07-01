package com.bharatmc.login;

import com.bharatmc.login.command.AuthCommand;
import com.bharatmc.login.command.AuthCommands;
import com.bharatmc.login.database.DatabaseManager;
import com.bharatmc.login.database.RedisManager;
import com.bharatmc.login.limbo.LimboHandler;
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

@Plugin(
        id = "bharatmc-login",
        name = "BharatMC-Login",
        version = "5.0.0",
        description = "Custom High-Performance Auth system for BharatMC",
        authors = {"brdshado"},
        dependencies = {
                @Dependency(id = "limboapi", optional = true)
        }
)
public class BharatLogin {

    @Getter private final ProxyServer server;
    @Getter private final Logger logger;
    @Getter private final Path dataDirectory;

    @Getter private DatabaseManager databaseManager;
    @Getter private RedisManager redisManager;
    @Getter private LimboHandler limboHandler;
    @Getter private Map<String, Object> config;
    @Getter private AuthCommands authCommands;
    @Getter private AuthCommand adminCommands;

    @Getter private static BharatLogin instance;

    // In-memory locks to prevent Mojang API dog-piling from simultaneous logins
    private final ConcurrentHashMap<String, Object> mojangLocks = new ConcurrentHashMap<>();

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
            // Eagerly load commons-pool2 classes to avoid ClassLoader errors on shutdown
            try {
                Class.forName("com.bharatmc.login.libs.pool2.DestroyMode");
            } catch (ClassNotFoundException ignored) {}

            loadConfig();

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

            // Set session expiry from config
            Map<String, Object> securityConfig = getMap(config, "security");
            long sessionExpiryHours = securityConfig != null ? ((Number) securityConfig.getOrDefault("session-expiry-hours", 24)).longValue() : 24;
            this.redisManager.setSessionExpirySeconds(sessionExpiryHours * 3600L);

            this.limboHandler = new LimboHandler(this);

            // Initialize public API
            try {
                BharatLoginAPI.setProvider(new BharatLoginProviderImpl(this));
            } catch (IllegalStateException ignored) {
                // Ignore if reloaded
            }
            
            // Load Forbidden Passwords Dictionary into memory for O(1) checks
            com.bharatmc.login.util.ForbiddenPasswords.load(this);

            // DISCORD BRIDGE: Listen for "Approved" messages from the Bot
            this.redisManager.subscribeToDiscordResponses(payload -> {
                try {
                    // Payload format: "uuid:ip"
                    String[] parts = payload.split(":");
                    if (parts.length < 2) return;
                    UUID uuid = UUID.fromString(parts[0]);
                    String ip = parts[1];

                    // Dispatch to Velocity Scheduler to be thread-safe (fixes H1 & L3)
                    server.getScheduler().buildTask(this, () -> {
                        Player player = server.getPlayer(uuid).orElse(null);
                        if (player != null && player.getRemoteAddress().getAddress().getHostAddress().equals(ip)) {
                            logger.info("Discord 2FA: Player {} approved via Discord.", player.getUsername());
                            redisManager.setSession(player.getUsername(), ip);
                        }
                    }).schedule();
                } catch (IllegalArgumentException e) {
                    logger.warn("Malformed Discord 2FA payload received: {}", payload);
                } catch (Exception e) {
                    logger.error("Error processing Discord 2FA response", e);
                }
            });

            // Admin Commands (/force...)
            this.adminCommands = new AuthCommand(this);
            String[] forceCmds = {
                "forceauthhelp", "forceviewip", "forceinfo", "force2faoff", "forcelogin", 
                "forceunregister", "forcechangepassword", "forceregister", "forcepremium", 
                "forcecracked", "forceemail", "forcestartsession", "forcedestroysession", "forcepurge", "forcehistory", "forcealts"
            };
            com.velocitypowered.api.command.CommandMeta[] adminMetas = new com.velocitypowered.api.command.CommandMeta[forceCmds.length];
            for (int i = 0; i < forceCmds.length; i++) {
                adminMetas[i] = server.getCommandManager().metaBuilder(forceCmds[i]).plugin(this).build();
                server.getCommandManager().register(adminMetas[i], this.adminCommands);
            }

            // User Commands
            this.authCommands = new AuthCommands(this);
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

            // Register user commands directly to LimboAPI so the virtual world client knows about them
            limboHandler.registerCommands(userMetas, this.authCommands);

            logger.info("BharatMC-Login: Ready.");
        } catch (Exception e) {
            logger.error("FATAL: Failed to initialize BharatMC-Login! The plugin will not function correctly.", e);
        }
    }

    @Subscribe
    public void onProxyShutdown(ProxyShutdownEvent event) {
        if (limboHandler != null) limboHandler.shutdown();
        if (databaseManager != null) databaseManager.close();
        if (redisManager != null) redisManager.close();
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
            Yaml yaml = new Yaml();
            try (InputStream in = Files.newInputStream(configFile)) {
                this.config = yaml.load(in);
            }
        } catch (Exception e) {
            logger.error("Failed to load configuration!", e);
        }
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
        if (redisManager == null) return;

        String username = event.getUsername();
        String ip = event.getConnection().getRemoteAddress().getAddress().getHostAddress();

        // 1. IP Blacklist Check
        if (redisManager.isIPBlocked(ip)) {
            Map<String, Object> msgs = getMap(config, "messages");
            String msg = (String) msgs.getOrDefault("ip-blocked", "&cYour IP is temporarily blocked due to too many failed login attempts.");
            event.setResult(PreLoginEvent.PreLoginComponentResult.denied(com.bharatmc.login.util.AuthUtils.color(msg)));
            return;
        }

        // 1.1. Anti-Bot / Join Throttling
        long currentSecond = System.currentTimeMillis() / 1000L;
        String throttleKey = "auth:joins:" + currentSecond;
        Long joinsThisSecond = redisManager.withCommands(cmd -> cmd.incr(throttleKey));
        if (joinsThisSecond != null && joinsThisSecond == 1) {
            redisManager.execute(cmd -> cmd.expire(throttleKey, 5));
        }
        if (joinsThisSecond != null && joinsThisSecond > 5) {
            logger.warn("Anti-Bot: Blocked connection from {} due to throttling (> 5 joins/sec)", ip);
            event.setResult(PreLoginEvent.PreLoginComponentResult.denied(
                    com.bharatmc.login.util.AuthUtils.color("§c[BharatMC] High Traffic Alert\n\n§7The server is receiving too many connections right now.\n§7Please wait a few seconds and try again.")));
            return;
        }

        // 1.2. Anti-VPN / Proxy Blocking
        String vpnKey = "auth:vpn:" + ip;
        String vpnCached = redisManager.withCommands(cmd -> cmd.get(vpnKey));
        if (vpnCached == null) {
            try {
                java.net.URL url = new java.net.URL("https://blackbox.ipinfo.app/lookup/" + ip);
                java.net.HttpURLConnection conn = (java.net.HttpURLConnection) url.openConnection();
                conn.setRequestProperty("User-Agent", "BharatMC/1.0");
                conn.setConnectTimeout(2000);
                conn.setReadTimeout(2000);
                if (conn.getResponseCode() == 200) {
                    try (java.io.InputStream in = conn.getInputStream()) {
                        String result = new String(in.readAllBytes(), java.nio.charset.StandardCharsets.UTF_8).trim();
                        vpnCached = "Y".equals(result) ? "Y" : "N";
                        final String finalVpn = vpnCached;
                        // Cache for 7 days
                        redisManager.execute(cmd -> cmd.setex(vpnKey, 86400 * 7, finalVpn));
                    }
                }
            } catch (Exception ignored) {}
        }
        if ("Y".equals(vpnCached)) {
            logger.warn("Anti-VPN: Blocked connection from {} (VPN/Proxy detected)", ip);
            event.setResult(PreLoginEvent.PreLoginComponentResult.denied(
                    com.bharatmc.login.util.AuthUtils.color("§c[BharatMC] VPN / Proxy Detected\n\n§7Please disable your VPN to play on this server.")));
            return;
        }

        // 1.5. Historical Alt Limit Check
        Map<String, Object> securityConfig = getMap(config, "security");
        boolean blockLogins = (boolean) securityConfig.getOrDefault("block-logins-over-ip-limit", false);
        int maxAccounts = ((Number) securityConfig.getOrDefault("max-accounts-per-ip", 3)).intValue();
        if (blockLogins) {
            java.util.List<String> accountsOnIp = databaseManager.getActivePlayersByIP(ip);
            boolean containsPlayer = accountsOnIp.stream().anyMatch(name -> name.equalsIgnoreCase(username));
            if (accountsOnIp.size() >= maxAccounts && !containsPlayer) {
                event.setResult(PreLoginEvent.PreLoginComponentResult.denied(
                    AuthUtils.color("§cAuthentication Error\n\n§7Too many accounts have been registered\n§7on this connection. (Max: " + maxAccounts + ")")
                ));
                return;
            }
        }

        // 2. Prevent Another Case Check
        // If the player is registered, ensure they join with the EXACT same casing they registered with
        // Otherwise they get a different UUID which ruins their player data on the backend servers.
        String originalCase = databaseManager.getOriginalCaseUsername(username);
        if (originalCase != null && !originalCase.equals(username)) {
            event.setResult(PreLoginEvent.PreLoginComponentResult.denied(
                    AuthUtils.color("§cAuthentication Error\n\n§7Please join using the exact username you registered with:\n§e" + originalCase)
            ));
            return;
        }

        // 2. Bedrock / Floodgate Bypass
        // NOTE: At PreLogin stage the UUID is not yet assigned so FloodgateApi.isFloodgatePlayer(uuid)
        // cannot be used. The prefix check is the only reliable signal here, and it is set by
        // Geyser/Floodgate itself — a regular cracked player cannot register a username starting with "."
        // because Mojang and Velocity reject those usernames for Java clients.
        if (username.startsWith(".") || username.startsWith("_")) {
            event.setResult(PreLoginEvent.PreLoginComponentResult.forceOfflineMode());
            return;
        }

        // 3. Premium Seamless Logic (Auto-OnlineMode) & Hijack Protection
        boolean hijackProtection = (boolean) securityConfig.getOrDefault("hijack-protection", true);

        String accountType = databaseManager.getAccountType(username);
        boolean isPremium = false;

        if ("cracked".equals(accountType)) {
            // Already registered as cracked. Force offline mode to require password.
            // This prevents premium users from hijacking a cracked account that was registered before the premium account existed.
            isPremium = false;
        } else if ("premium".equals(accountType)) {
            // Already registered as premium, bypass Mojang lookup to avoid rate limit failures
            isPremium = true;
        } else if ("bedrock".equals(accountType)) {
            // Bedrock players use offline mode for proxy handshake
            isPremium = false;
        } else if (accountType != null && !hijackProtection) {
            // Already registered, and hijack protection is disabled -> respect database setting
            isPremium = accountType.equals("premium");
        } else {
            // Not registered OR hijack protection is enabled.
            // Check if the username belongs to a premium Mojang account.
            String cacheKey = "auth:premium:" + username.toLowerCase();
            String cachedStatus = redisManager.withCommands(cmd -> cmd.get(cacheKey));

            if (cachedStatus != null) {
                isPremium = cachedStatus.equals("true");
            } else {
                UUID dbPremiumUuid = databaseManager.getPremiumUUID(username);
                if (dbPremiumUuid != null) {
                    isPremium = true;
                    redisManager.execute(cmd -> cmd.setex(cacheKey, 86400, "true"));
                    redisManager.execute(cmd -> cmd.setex("auth:uuid:" + username.toLowerCase(), 86400, dbPremiumUuid.toString()));
                } else {
                    Object lock = mojangLocks.computeIfAbsent(username.toLowerCase(), k -> new Object());
                    synchronized (lock) {
                        try {
                            // Double-check the cache in case another thread just fetched it
                            cachedStatus = redisManager.withCommands(cmd -> cmd.get(cacheKey));
                            if (cachedStatus != null) {
                                isPremium = cachedStatus.equals("true");
                            } else {
                                UUID mojangUuid = fetchPremiumUUID(username);
                                isPremium = (mojangUuid != null);
                                final boolean finalIsPremium = isPremium;
                                final UUID finalMojangUuid = mojangUuid;
                                // Cache failed lookups (false) for 1 hour, successful (true) for 24 hours.
                                int cacheTtl = finalIsPremium ? 86400 : 3600;
                                redisManager.execute(cmd -> cmd.setex(cacheKey, cacheTtl, String.valueOf(finalIsPremium)));
                                if (mojangUuid != null) {
                                    redisManager.execute(cmd -> cmd.setex("auth:uuid:" + username.toLowerCase(), 86400, finalMojangUuid.toString()));
                                    databaseManager.updatePremiumUUID(username, finalMojangUuid);
                                } else {
                                    redisManager.execute(cmd -> cmd.setex("auth:uuid:" + username.toLowerCase(), cacheTtl, "none"));
                                }
                            }
                        } catch (Exception e) {
                            logger.error("Failed to fetch premium UUID for {}: {}", username, e.getMessage());
                            event.setResult(PreLoginEvent.PreLoginComponentResult.denied(
                                    AuthUtils.color("§c[BharatMC] Authentication Service Unavailable\n\n§7We could not verify your premium account status.\n§7Please try rejoining in a few seconds.")));
                            return;
                        } finally {
                            // Clean up the lock to prevent memory leaks over time.
                            // Minor risk: A simultaneous thread could acquire a newly created lock
                            // while this one removes the old one, but both would eventually
                            // see the Redis cache, safely mitigating the dog-pile anyway.
                            mojangLocks.remove(username.toLowerCase());
                        }
                    }
                }
            }
            // Note: We deliberately DO NOT manually check event.getUniqueId() here. 
            // 1.19.2 and older Premium clients send a nil UUID, which breaks manual checks.
            // Returning forceOnlineMode() automatically and securely drops cracked spoofer clients.
        }

        if (isPremium) {
            logger.info("Player {} is PREMIUM. Enabling Online Mode encryption.", username);
            event.setResult(PreLoginEvent.PreLoginComponentResult.forceOnlineMode());
        } else {
            logger.info("Player {} is CRACKED. Forcing Offline Mode.", username);
            event.setResult(PreLoginEvent.PreLoginComponentResult.forceOfflineMode());
        }
    }

    public UUID fetchPremiumUUID(String username) throws Exception {
        try {
            return queryMojangAPI(username);
        } catch (Exception e) {
            logger.warn("Mojang API failed for {} ({}), falling back to PlayerDB...", username, e.getMessage());
            try {
                return queryPlayerDB(username);
            } catch (Exception ex) {
                logger.warn("PlayerDB API failed for {} ({}), falling back to Ashcon...", username, ex.getMessage());
                return queryAshcon(username);
            }
        }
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
            conn.setConnectTimeout(2000);
            conn.setReadTimeout(2000);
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
        if (databaseManager == null || redisManager == null) return;

        Player player = event.getPlayer();
        boolean isPremium = player.isOnlineMode();
        boolean isBedrock = com.bharatmc.login.util.AuthUtils.isBedrockPlayer(server, player);
        
        if (isPremium || isBedrock) {
            // Premium and Bedrock players are already authenticated by Mojang/Xbox.
            server.getScheduler().buildTask(this, () -> {
                try {
                    String ip = player.getRemoteAddress().getAddress().getHostAddress();
                    String accType = isBedrock ? "bedrock" : "premium";

                    if (!databaseManager.isRegistered(player.getUsername())) {
                        databaseManager.register(player.getUniqueId(), player.getUsername(), null, ip, accType);
                        databaseManager.setAccountType(player.getUniqueId(), accType);
                    } else {
                        databaseManager.updateLogin(player.getUsername(), player.getUniqueId(), ip);
                        databaseManager.setAccountType(player.getUniqueId(), accType); // Ensure type is updated if they switched
                    }
                    redisManager.setSession(player.getUsername(), ip);
                    logger.info("{} player {} logged in seamlessly.", accType.toUpperCase(), player.getUsername());
                } catch (Exception e) {
                    logger.error("Error during automatic seamless login registration for " + player.getUsername(), e);
                }
            }).schedule();
            return;
        }

    }

    @Subscribe
    public void onProxyPing(ProxyPingEvent event) {
        if (redisManager == null) return;
        redisManager.execute(cmd -> cmd.setex(
                "auth:ping:" + event.getConnection().getRemoteAddress().getAddress().getHostAddress(), 300, "1"));
    }

    @Subscribe
    public void onDisconnect(DisconnectEvent event) {
        Player player = event.getPlayer();
        
        // Immediately cancel any pending async database operations for this player
        com.bharatmc.login.util.CancellableTask.cancelTask(player.getUniqueId());
        
        boolean wasInLimbo = limboHandler != null && limboHandler.isInLimbo(player.getUniqueId());
        
        // Fire Logout Event if they were fully authenticated
        if (!wasInLimbo && redisManager != null && redisManager.getSessionIp(player.getUsername()) != null) {
            server.getEventManager().fire(new PlayerLogoutEvent(player));
            
            // Publish Redis event for backend sync
            String payload = String.format("{\"action\":\"auth_quit\",\"username\":\"%s\",\"uuid\":\"%s\"}",
                player.getUsername(),
                player.getUniqueId().toString()
            );
            redisManager.execute(cmd -> cmd.publish("bharatmc:login:events", payload));
        }

        if (limboHandler != null) limboHandler.release(player);
        if (redisManager != null) {
            // Save grace period: remember last server so player can fast-reconnect
            // Only save if grace period is enabled and the player was on an actual server
            // (not just in Limbo without authenticating)
            Map<String, Object> graceCfg = getMap(config, "grace-period");
            boolean graceEnabled = graceCfg != null && (boolean) graceCfg.getOrDefault("enabled", true);
            if (graceEnabled && !wasInLimbo) {
                String lastServer = redisManager.withCommands(
                        cmd -> cmd.get("player:last_group:" + player.getUniqueId()));
                if (lastServer != null) {
                    long graceSecs = ((Number) graceCfg.getOrDefault("seconds", 120)).longValue();
                    redisManager.saveGracePeriod(player.getUsername(), lastServer, graceSecs);
                }
            }
            // Strict session expiry — closing the game logs them out to prevent IP hijacking (unless sticky sessions are enabled)
            Map<String, Object> secCfg = getMap(config, "security");
            boolean stickySession = secCfg != null && (boolean) secCfg.getOrDefault("sticky-ip-session", true);
            if (!stickySession) {
                redisManager.deleteSession(player.getUsername());
            }
        }
    }

    @Subscribe(order = com.velocitypowered.api.event.PostOrder.FIRST)
    public void onPlayerChooseInitialServer(com.velocitypowered.api.event.player.PlayerChooseInitialServerEvent event) {
        if (databaseManager == null || redisManager == null || limboHandler == null) return;
        Player player = event.getPlayer();

        if (player.isOnlineMode() || AuthUtils.isBedrockPlayer(server, player)) {
            return;
        }

        String sessionIp = redisManager.getSessionIp(player.getUsername());
        String currentIp = player.getRemoteAddress().getAddress().getHostAddress();
        if (currentIp.equals(sessionIp)) {
            return;
        }

        boolean useLimbo = (boolean) config.getOrDefault("use-limbo", true);
        if (useLimbo) {
            if (!limboHandler.isInLimbo(player.getUniqueId())) {
                limboHandler.capture(player);
            }

            if (event.getInitialServer().isEmpty()) {
                if (!server.getAllServers().isEmpty()) {
                    event.setInitialServer(server.getAllServers().iterator().next());
                } else {
                    logger.warn("No backend nodes available. Providing dummy server to prevent Velocity from kicking the player before LimboAPI intercepts.");
                    event.setInitialServer(server.createRawRegisteredServer(
                            new com.velocitypowered.api.proxy.server.ServerInfo("dummy-limbo-preventer", new java.net.InetSocketAddress("127.0.0.1", 25565))
                    ));
                }
            }
        }
    }

    @Subscribe
    public void onServerPreConnect(ServerPreConnectEvent event) {
        if (databaseManager == null || redisManager == null || limboHandler == null) return;

        Player player = event.getPlayer();

        // 1. Premium players bypass — already authenticated by Mojang
        if (player.isOnlineMode()) {
            // Still check grace period for premium players
            boolean applied = applyGracePeriodIfEligible(event, player);
            if (!applied) enforceLobbyOnInitialLogin(event);
            return;
        }

        // 2. Bedrock players bypass — verified via Floodgate API
        if (AuthUtils.isBedrockPlayer(server, player)) {
            boolean applied = applyGracePeriodIfEligible(event, player);
            if (!applied) enforceLobbyOnInitialLogin(event);
            return;
        }

        // 3. Active session check (Redis)
        String sessionIp = redisManager.getSessionIp(player.getUsername());
        String currentIp = player.getRemoteAddress().getAddress().getHostAddress();
        if (currentIp.equals(sessionIp)) {
            // Authenticated — check grace period before routing normally
            boolean applied = applyGracePeriodIfEligible(event, player);
            if (!applied) enforceLobbyOnInitialLogin(event);
            return;
        }

        // 4. Discord 2FA bridge — notify linked players (cached in Redis to avoid repeated DB hits)
        String cacheKey  = "cache:discord_id:" + player.getUniqueId();
        String cached    = redisManager.withCommands(cmd -> cmd.get(cacheKey));
        String discordId;
        if (cached != null) {
            discordId = cached.equals("none") ? null : cached;
        } else {
            discordId = databaseManager.getDiscordId(player.getUniqueId());
            // Cache result for 1 hour; "none" means no discord linked
            final String discordIdFinal = discordId;
            redisManager.execute(cmd -> cmd.setex(cacheKey, 3600, discordIdFinal != null ? discordIdFinal : "none"));
        }
        if (discordId != null) {
            redisManager.sendDiscordAuthRequest(player.getUniqueId().toString(), player.getUsername(), currentIp, discordId);
            player.sendMessage(AuthUtils.color(
                    "§b[Security] §eA login request has been sent to your Discord DM. §fPlease approve it to join."));
        }

        // If the player is in Limbo, DENY the connection so Velocity doesn't try to connect to dummy-limbo-preventer!
        if (limboHandler != null && limboHandler.isInLimbo(player.getUniqueId())) {
            event.setResult(ServerPreConnectEvent.ServerResult.denied());
        }
    }

    @Subscribe(order = com.velocitypowered.api.event.PostOrder.LAST)
    public void onPlayerKicked(KickedFromServerEvent event) {
        if (limboHandler != null && limboHandler.isInLimbo(event.getPlayer().getUniqueId())) {
            // If the player is in the Limbo login state and gets kicked (e.g., NanoLimbo rejects their client version),
            // we MUST force-disconnect them. Otherwise, Velocity's dynamic fallback system will catch the kick, 
            // send them to a fallback lobby, trigger ServerPreConnectEvent, which redirects them BACK to Limbo,
            // creating an infinite fallback loop that crashes the proxy.
            event.setResult(KickedFromServerEvent.DisconnectPlayer.create(
                event.getServerKickReason().orElse(AuthUtils.color("§cDisconnected during authentication."))
            ));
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

    private void enforceLobbyOnInitialLogin(ServerPreConnectEvent event) {
        if (event.getPreviousServer() != null) return; // Not an initial login

        String fallback = (String) getMap(config, "routing").getOrDefault("fallback-server", "lobby");
        server.getAllServers().stream()
                .filter(s -> s.getServerInfo().getName().equalsIgnoreCase(fallback))
                .findFirst()
                .ifPresent(target -> {
                    if (event.getResult().getServer().isEmpty() || !event.getResult().getServer().get().getServerInfo().getName().equalsIgnoreCase(target.getServerInfo().getName())) {
                        event.setResult(ServerPreConnectEvent.ServerResult.allowed(target));
                    }
                });
    }

    @Subscribe
    public void onServerConnected(ServerConnectedEvent event) {
        if (redisManager != null) {
            String key = "player:last_group:" + event.getPlayer().getUniqueId();
            String serverName = event.getServer().getServerInfo().getName();
            // Strip trailing numbers/hyphens to get the dynamic server group name
            String groupName = serverName.replaceAll("[\\d\\-]+$", "");
            redisManager.execute(cmd -> cmd.set(key, groupName));
            
            // Publish Redis event for backend sync (store commands, votes)
            boolean inLimbo = limboHandler != null && limboHandler.isInLimbo(event.getPlayer().getUniqueId());
            if (!inLimbo && redisManager.getSessionIp(event.getPlayer().getUsername()) != null) {
                String payload = String.format("{\"action\":\"auth_join\",\"username\":\"%s\",\"uuid\":\"%s\",\"server\":\"%s\"}",
                    event.getPlayer().getUsername(),
                    event.getPlayer().getUniqueId().toString(),
                    serverName
                );
                redisManager.execute(cmd -> cmd.publish("bharatmc:login:events", payload));
            }
        }
    }

    @Subscribe
    public void onPlayerSettings(PlayerSettingsChangedEvent event) {
        // Reserved for future use (e.g. hardware fingerprinting)
    }

    @Subscribe
    public void onChat(PlayerChatEvent event) {
        // Block raw chat while in Limbo — players should use /login or /register
        if (limboHandler != null && limboHandler.isInLimbo(event.getPlayer().getUniqueId())) {
            event.setResult(PlayerChatEvent.ChatResult.denied());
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

        boolean inLimbo = limboHandler != null && limboHandler.isInLimbo(player.getUniqueId());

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
            event.setResult(CommandExecuteEvent.CommandResult.denied());
            player.sendMessage(AuthUtils.color("§cYou must authenticate before using commands!"));
        }
    }

    @Subscribe
    public void onGameProfileRequest(GameProfileRequestEvent event) {
        String username = event.getUsername();
        if (username.startsWith(".") || username.startsWith("_")) {
            return; // Skip Bedrock players
        }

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
                    logger.warn("Failed to fetch premium UUID for {} during profile request: {}", username, e.getMessage());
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

        // ALWAYS assign offline UUID (JPremium parity)
        UUID offlineUuid = java.util.UUID.nameUUIDFromBytes(("OfflinePlayer:" + username).getBytes(java.nio.charset.StandardCharsets.UTF_8));
        event.setGameProfile(event.getGameProfile().withId(offlineUuid));

        if (premiumUuid != null) {
            logger.info("Assigned OFFLINE UUID {} to connection for premium player {}", offlineUuid, username);
        } else {
            logger.info("Assigned OFFLINE UUID {} to connection for cracked player {}", offlineUuid, username);
        }
    }



    @SuppressWarnings("unchecked")
    private Map<String, Object> getMap(Map<String, Object> parent, String key) {
        if (parent == null) return Map.of();
        Object val = parent.get(key);
        if (val instanceof Map) {
            return (Map<String, Object>) val;
        }
        return Map.of();
    }

    public com.velocitypowered.api.proxy.server.RegisteredServer findServer(String groupName) {
        // 1. Try Velocity-CTD's ServerGroupManager for dynamic routing and load balancing
        try {
            Object groupManager = server.getClass().getMethod("getServerGroupManager").invoke(server);
            if (groupManager != null) {
                java.util.Optional<?> opt = (java.util.Optional<?>) groupManager.getClass()
                        .getMethod("selectBestServer", String.class).invoke(groupManager, groupName);
                if (opt.isPresent()) {
                    return (com.velocitypowered.api.proxy.server.RegisteredServer) opt.get();
                }
            }
        } catch (Exception ignored) {}

        // 2. Fall back: name-prefix match (for static servers in velocity.toml)
        return server.getAllServers().stream()
                .filter(s -> s.getServerInfo().getName().startsWith(groupName))
                .findFirst()
                .orElse(null);
    }
}
