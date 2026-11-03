package net.bharatmc.vote.velocity;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.velocitypowered.api.event.Subscribe;
import com.velocitypowered.api.event.proxy.ProxyInitializeEvent;
import com.velocitypowered.api.plugin.Plugin;
import com.velocitypowered.api.plugin.Dependency;
import com.velocitypowered.api.plugin.annotation.DataDirectory;
import com.velocitypowered.api.proxy.ProxyServer;
import org.slf4j.Logger;

import com.google.inject.Inject;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Plugin(id = "bharatmcvotevelocity", name = "BharatMC Vote Velocity", version = "1.0.0", description = "Velocity plugin to forward NuVotifier votes to BharatMC backend", authors = {"BharatMC"}, dependencies = {@Dependency(id = "bharatmc-login")})
public class BharatMCVoteVelocity {

    private final ProxyServer proxy;
    private final Logger logger;
    private final Path dataDirectory;

    private final Gson gson;
    private HttpClient httpClient;

    private VoteForwardConfig config;

    private Path configPath;

    private VoteRedisManager voteRedisManager;
    private VoteReminderManager voteReminderManager;

    @Inject
    public BharatMCVoteVelocity(ProxyServer proxy, Logger logger, @DataDirectory Path dataDirectory) {
        this.proxy = proxy;
        this.logger = logger;
        this.dataDirectory = dataDirectory;
        this.gson = new GsonBuilder().setPrettyPrinting().create();
    }

    public ProxyServer getProxy() {
        return proxy;
    }

    public Logger getLogger() {
        return logger;
    }

    public Path getDataDirectory() {
        return dataDirectory;
    }

    @Subscribe
    public void onProxyShutdown(com.velocitypowered.api.event.proxy.ProxyShutdownEvent event) {
        if (voteRedisManager != null) {
            voteRedisManager.shutdown();
        }
    }

    public VoteForwardConfig getConfig() {
        return config;
    }

    @Subscribe
    public void onProxyInitialization(ProxyInitializeEvent event) {
        this.httpClient = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(10))
                .build();

        try {
            loadConfig();
        } catch (Exception e) {
            logger.error("Failed to load config", e);
            return;
        }

        // Initialize Managers
        this.voteReminderManager = new VoteReminderManager(this);
        this.voteReminderManager.loadConfig();

        if (!config.enabled) {
            logger.info("[BharatMCVoteVelocity] Vote forwarding is disabled in config.yml");
            return;
        }

        logger.info("[BharatMCVoteVelocity] Enabled. Forwarding NuVotifier votes to: {}", config.backendUrl);
        if (config.debug) {
            logger.info("[BharatMCVoteVelocity] Debug mode: enabled");
            logger.info("[BharatMCVoteVelocity] Retry settings: attempts={}, delayMs={}", config.retryAttempts,
                    config.retryDelayMs);
        }

        // Initialize Redis Pub/Sub sync for vote forwarding and notifications
        initializeRedis();

        // Register NuVotifier listener dynamically (avoids compile-time NuVotifier
        // dependency)
        // Register NuVotifier listener dynamically (avoids compile-time NuVotifier
        // dependency)
        registerNuVotifierListener();

        // Start Vote Party status updater
        proxy.getScheduler().buildTask(this, this::updateVotePartyStatus)
                .repeat(Duration.ofSeconds(60))
                .schedule();

        // Register /vote command
        proxy.getCommandManager().register(
                proxy.getCommandManager().metaBuilder("vote").build(),
                new VoteCommand(this));
    }

    private VotePartyCache votePartyCache = new VotePartyCache();

    private void updateVotePartyStatus() {
        if (config == null || !config.enabled)
            return;

        try {
            String base = config.backendUrl;
            if (base.endsWith("/"))
                base = base.substring(0, base.length() - 1);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(base + "/voting/plugin/voteparty/status"))
                    .timeout(Duration.ofSeconds(5))
                    .header("x-api-key", config.pluginApiKey)
                    .GET()
                    .build();

            httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                    .thenAccept(response -> {
                        if (response.statusCode() == 200) {
                            try {
                                JsonObject json = gson.fromJson(response.body(), JsonObject.class);
                                if (json.has("success") && json.get("success").getAsBoolean() && json.has("data")) {
                                    JsonObject data = json.getAsJsonObject("data");
                                    VotePartyCache newCache = new VotePartyCache();
                                    newCache.enabled = data.has("enabled") ? data.get("enabled").getAsBoolean() : true;
                                    newCache.current_votes = data.has("current") ? data.get("current").getAsInt()
                                            : data.has("current_votes") ? data.get("current_votes").getAsInt() : 0;
                                    newCache.votes_required = data.has("goal") ? data.get("goal").getAsInt()
                                            : data.has("votes_required") ? data.get("votes_required").getAsInt() : 100;
                                    this.votePartyCache = newCache;
                                }
                            } catch (Exception e) {
                                // Silent failure for parsing
                            }
                        }
                    });
        } catch (Exception e) {
            // Silent failure for request
        }
    }

    static class VotePartyCache {
        boolean enabled = false;
        int current_votes = 0;
        int votes_required = 100;
    }

    public void updateVotePartyCache(int current, int required) {
        if (this.votePartyCache == null) {
            this.votePartyCache = new VotePartyCache();
        }
        this.votePartyCache.current_votes = current;
        this.votePartyCache.votes_required = required;
        // Assume enabled if receiving updates, or keep existing
    }

    private void initializeRedis() {
        try {
            this.voteRedisManager = new VoteRedisManager(this, logger);
            this.voteRedisManager.connect(config.redisHost, config.redisPort, config.redisPassword);
        } catch (Exception e) {
            logger.warn("[BharatMCVoteVelocity] Failed to initialize Redis: {}", e.getMessage());
        }
    }

    private void registerNuVotifierListener() {
        try {
            Class<?> votifierEventClass = Class.forName("com.vexsoftware.votifier.velocity.event.VotifierEvent");

            // Use raw types to avoid compile-time linkage against NuVotifier classes.
            @SuppressWarnings("unchecked")
            Class<Object> rawEventClass = (Class<Object>) votifierEventClass;

            proxy.getEventManager().register(this, rawEventClass, (event) -> {
                try {
                    handleVotifierEvent(event);
                } catch (Exception e) {
                    logger.error("[BharatMCVoteVelocity] Failed to handle VotifierEvent", e);
                }
            });

            logger.info("[BharatMCVoteVelocity] Registered NuVotifier listener (dynamic)");
        } catch (ClassNotFoundException e) {
            logger.warn("[BharatMCVoteVelocity] NuVotifier not found - vote forwarding will not work.");
        } catch (Exception e) {
            logger.error("[BharatMCVoteVelocity] Failed to register NuVotifier listener", e);
        }
    }

    private void handleVotifierEvent(Object event) throws Exception {
        // Trigger Vote Party logic with username for server tracking
        Object vote = event.getClass().getMethod("getVote").invoke(event);
        String username = (String) vote.getClass().getMethod("getUsername").invoke(vote);
        String serviceName = (String) vote.getClass().getMethod("getServiceName").invoke(vote);
        String originalServiceName = serviceName;

        if (serviceName == null || serviceName.trim().isEmpty()) {
            serviceName = "default";
            logger.warn("[BharatMCVoteVelocity] NuVotifier serviceName was blank; using fallback serviceName='{}'",
                    serviceName);
        }

        if (config == null || !config.enabled)
            return;

        // event is com.vexsoftware.votifier.velocity.event.VotifierEvent
        String timestamp = (String) vote.getClass().getMethod("getTimeStamp").invoke(vote);
        String address = null;

        if (config.includeAddress) {
            try {
                Object addr = vote.getClass().getMethod("getAddress").invoke(vote);
                address = addr != null ? addr.toString() : null;
            } catch (Exception ignored) {
            }
        }

        // Track which service names we are receiving votes from
        try {
            recordSeenService(serviceName);
        } catch (Exception e) {
            logger.warn("[BharatMCVoteVelocity] Failed to record seen serviceName: {}", serviceName, e);
        }

        JsonObject payload = new JsonObject();
        payload.addProperty("username", username);
        payload.addProperty("minecraft_username", username);
        payload.addProperty("serviceName", serviceName);
        payload.addProperty("timestamp", timestamp);
        payload.addProperty("player_type", "java");

        if (address != null) {
            payload.addProperty("address", address);
            if (config.debug) {
                logger.info("[BharatMCVoteVelocity] Vote address='{}'", address);
            }
        }

        final String finalServiceName = serviceName;

        // Run all networking off the main/event threads
        proxy.getScheduler().buildTask(this, () -> {
            try {
                // First, forward vote to Backend synchronously in this worker thread
                // Publish via Redis
                if (voteRedisManager != null && voteRedisManager.isConnected()) {
                    voteRedisManager.publishVote(gson.toJson(payload));
                } else {
                    postVote(payload);
                }

                // Then synchronously fetch the TRUE vote party progress
                boolean fetchedCorrectly = false;
                try {
                    String base = config.backendUrl;
                    if (base.endsWith("/"))
                        base = base.substring(0, base.length() - 1);

                    HttpRequest request = HttpRequest.newBuilder()
                            .uri(URI.create(base + "/voting/public/voteparty")) // Match your API structure
                            .timeout(Duration.ofSeconds(6)) // Add a short fail-fast timeout
                            .GET()
                            .build();

                    HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
                    if (response.statusCode() == 200) {
                        JsonObject json = gson.fromJson(response.body(), JsonObject.class);
                        if (json.has("success") && json.get("success").getAsBoolean() && json.has("data")) {
                            JsonObject data = json.getAsJsonObject("data");
                            // Read updated keys sent from Backend
                            int current = data.has("current") ? data.get("current").getAsInt() : 0;
                            int goal = data.has("goal") ? data.get("goal").getAsInt() : 100;

                            updateVotePartyCache(current, goal);
                            fetchedCorrectly = true;
                        }
                    }
                } catch (Exception e) {
                    if (e.getMessage() != null && e.getMessage().contains("Connection reset by peer")) {
                        logger.warn("[BharatMCVoteVelocity] Vote party fetch lost connection to backend (Reset by peer)");
                    } else {
                        logger.warn("[BharatMCVoteVelocity] Failed to fetch synced vote party stats: {}", e.getMessage());
                    }
                }

                // Broadcast vote across all proxy players network-wide
                broadcastVote(username, finalServiceName);

                // Schedule async status update for future caching anyway
                proxy.getScheduler().buildTask(this, this::updateVotePartyStatus).delay(Duration.ofSeconds(2)).schedule();
            } catch (Exception e) {
                logger.error("[BharatMCVoteVelocity] Error processing vote in background: {}", e.getMessage());
            }
        }).schedule();
    }

    public void broadcastVote(String username, String serviceName) {
        if (config == null || !config.voteBroadcastEnabled) return;
        String template = config.voteBroadcastMessage;
        if (template == null || template.trim().isEmpty()) {
            template = "&a&lVOTE &8» &e{player} &7has cast a vote on &b{service}&7. &dVote Party Progress: {voteparty_votes}/{voteparty_target}";
        }

        int vpCurrent = votePartyCache != null ? votePartyCache.current_votes : 0;
        int vpTarget = votePartyCache != null ? votePartyCache.votes_required : 100;

        String formatted = template
                .replace("{player}", username)
                .replace("{service}", serviceName)
                .replace("{voteparty_votes}", String.valueOf(vpCurrent))
                .replace("{voteparty_target}", String.valueOf(vpTarget));

        var serializer = net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer.legacyAmpersand();
        net.kyori.adventure.text.Component messageComponent = serializer.deserialize(formatted);

        for (com.velocitypowered.api.proxy.Player player : proxy.getAllPlayers()) {
            player.sendMessage(messageComponent);
        }
        logger.info("[BharatMCVoteVelocity] Network-wide broadcast sent for vote by {} on {}", username, serviceName);
    }

    private void postVote(JsonObject payload) throws IOException, InterruptedException {
        String base = config.backendUrl;
        if (base.endsWith("/"))
            base = base.substring(0, base.length() - 1);

        String body = gson.toJson(payload);

        if (config.debug) {
            logger.info("[BharatMCVoteVelocity] Sending vote payload to backend: {}", body);
        }

        // Use the standard endpoint - no need for port modification
        String apiBase = base;

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(apiBase + "/voting/plugin/ingest"))
                .timeout(Duration.ofSeconds(10))
                .header("Content-Type", "application/json")
                .header("x-api-key", config.pluginApiKey)
                .POST(HttpRequest.BodyPublishers.ofString(body, StandardCharsets.UTF_8))
                .build();

        int maxAttempts = Math.max(1, 1 + config.retryAttempts);
        IOException lastIo = null;
        InterruptedException lastInterrupted = null;

        for (int attempt = 1; attempt <= maxAttempts; attempt++) {
            try {
                HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

                if (config.debug) {
                    logger.info("[BharatMCVoteVelocity] Backend response (attempt {}): status={}, body={}", attempt,
                            response.statusCode(), response.body());
                }

                if (response.statusCode() >= 200 && response.statusCode() < 300) {
                    logger.info("[BharatMCVoteVelocity] Vote forwarded: {} -> {} (status {})",
                            payload.get("serviceName").getAsString(), payload.get("username").getAsString(),
                            response.statusCode());
                    return;
                }

                logger.warn("[BharatMCVoteVelocity] Vote forward failed (attempt {}, status {}): {}", attempt,
                        response.statusCode(), response.body());
            } catch (IOException e) {
                lastIo = e;
                if (e.getMessage() != null && e.getMessage().contains("Connection reset by peer")) {
                    logger.warn("[BharatMCVoteVelocity] Vote forward lost connection (attempt {}): Backend closed connection mid-request.", attempt);
                } else {
                    logger.warn("[BharatMCVoteVelocity] Vote forward IO error (attempt {}): {}", attempt, e.getMessage());
                }
            } catch (InterruptedException e) {
                lastInterrupted = e;
                logger.warn("[BharatMCVoteVelocity] Vote forward interrupted (attempt {}): {}", attempt,
                        e.getMessage());
                throw e;
            }

            if (attempt < maxAttempts && config.retryDelayMs > 0) {
                try {
                    Thread.sleep(config.retryDelayMs);
                } catch (InterruptedException e) {
                    lastInterrupted = e;
                    throw e;
                }
            }
        }

        if (lastIo != null) {
            throw lastIo;
        }
        if (lastInterrupted != null) {
            throw lastInterrupted;
        }
    }

    public void sendVotePartyReached(String partyName, List<String> rewards) {
        if (config == null || !config.enabled)
            return;

        // Run async
        proxy.getScheduler().buildTask(this, () -> {
            try {
                String base = config.backendUrl;
                if (base.endsWith("/"))
                    base = base.substring(0, base.length() - 1);

                JsonObject payload = new JsonObject();
                payload.addProperty("partyName", partyName);

                com.google.gson.JsonArray rewardsArray = new com.google.gson.JsonArray();
                for (String cmd : rewards) {
                    rewardsArray.add(cmd);
                }
                payload.add("rewards", rewardsArray);

                String body = gson.toJson(payload);

                if (config.debug) {
                    logger.info("[BharatMCVoteVelocity] Sending Vote Party Reached: {}", body);
                }

                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create(base + "/voting/plugin/voteparty"))
                        .timeout(Duration.ofSeconds(10))
                        .header("Content-Type", "application/json")
                        .header("x-api-key", config.pluginApiKey)
                        .POST(HttpRequest.BodyPublishers.ofString(body, StandardCharsets.UTF_8))
                        .build();

                httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                        .thenAccept(response -> {
                            if (response.statusCode() >= 200 && response.statusCode() < 300) {
                                if (config.debug)
                                    logger.info("[BharatMCVoteVelocity] Vote Party sent successfully");
                            } else {
                                logger.warn("[BharatMCVoteVelocity] Failed to send Vote Party: {}",
                                        response.statusCode());
                            }
                        })
                        .exceptionally(e -> {
                            logger.error("[BharatMCVoteVelocity] Error sending Vote Party: {}", e.getMessage());
                            return null;
                        });

            } catch (Exception e) {
                logger.error("[BharatMCVoteVelocity] Error processing Vote Party hook", e);
            }
        }).schedule();
    }

    private void loadConfig() throws IOException {
        Files.createDirectories(dataDirectory);

        this.configPath = dataDirectory.resolve("config.yml");
        boolean createdDefault = false;
        if (!Files.exists(configPath)) {
            copyDefaultConfigFromResources(configPath);
            createdDefault = true;
        }

        Map<String, String> values = loadSimpleYaml(configPath);

        VoteForwardConfig cfg = VoteForwardConfig.defaultConfig();
        cfg.enabled = Boolean.parseBoolean(values.getOrDefault("enabled", "false"));
        cfg.backendUrl = PluginCredentials.baseUrl();
        cfg.pluginApiKey = PluginCredentials.apiKey();
        cfg.includeAddress = Boolean.parseBoolean(values.getOrDefault("include-address", "false"));
        cfg.debug = Boolean.parseBoolean(values.getOrDefault("debug", "false"));

        try {
            cfg.retryAttempts = Integer
                    .parseInt(values.getOrDefault("retry-attempts", String.valueOf(cfg.retryAttempts)));
        } catch (Exception e) {
            cfg.retryAttempts = 0;
        }

        try {
            cfg.retryDelayMs = Long.parseLong(values.getOrDefault("retry-delay-ms", String.valueOf(cfg.retryDelayMs)));
        } catch (Exception e) {
            cfg.retryDelayMs = 0;
        }

        cfg.seenServices = parseCsvSet(values.getOrDefault("seen-services", ""));
        cfg.voteBroadcastEnabled = Boolean.parseBoolean(values.getOrDefault("vote-broadcast-enabled", "true"));
        cfg.voteBroadcastMessage = values.getOrDefault("vote-broadcast-message", cfg.voteBroadcastMessage);
        cfg.voteUrl = values.getOrDefault("vote-url", cfg.voteUrl);
        cfg.redisHost = values.getOrDefault("redis.host", values.getOrDefault("redis-host", "157.15.98.189"));
        try {
            cfg.redisPort = Integer.parseInt(values.getOrDefault("redis.port", values.getOrDefault("redis-port", "6379")));
        } catch (Exception ignored) {
            cfg.redisPort = 6379;
        }
        cfg.redisPassword = values.getOrDefault("redis.password", values.getOrDefault("redis-password", "BharatMC_Redis@2580"));

        this.config = cfg;

        if (createdDefault) {
            logger.info("[BharatMCVoteVelocity] Created default config at {}.", configPath);
        }
    }

    private void copyDefaultConfigFromResources(Path destination) throws IOException {
        try (java.io.InputStream in = getClass().getClassLoader().getResourceAsStream("config.yml")) {
            if (in == null) {
                // Fallback minimal config if resource missing
                String minimal = "enabled: false\n" +
                        "# (Backend URL and API Key are hardcoded in the plugin jar for security)\n" +
                        "include-address: false\n";
                Files.writeString(destination, minimal, StandardCharsets.UTF_8);
                return;
            }
            Files.copy(in, destination);
        }
    }

    private Map<String, String> loadSimpleYaml(Path path) throws IOException {
        Map<String, String> out = new HashMap<>();
        List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);
        for (String line : lines) {
            String s = line.trim();
            if (s.isEmpty() || s.startsWith("#"))
                continue;

            int idx = s.indexOf(':');
            if (idx <= 0)
                continue;

            String key = s.substring(0, idx).trim();
            String val = s.substring(idx + 1).trim();

            int commentIdx = val.indexOf('#');
            if (commentIdx >= 0) {
                val = val.substring(0, commentIdx).trim();
            }

            if ((val.startsWith("\"") && val.endsWith("\"")) || (val.startsWith("'") && val.endsWith("'"))) {
                val = val.substring(1, val.length() - 1);
            }

            out.put(key, val);
        }
        return out;
    }

    private Set<String> parseCsvSet(String csv) {
        Set<String> out = new LinkedHashSet<>();
        if (csv == null)
            return out;
        for (String part : csv.split(",")) {
            String s = part.trim();
            if (!s.isEmpty())
                out.add(s);
        }
        return out;
    }

    private synchronized void recordSeenService(String serviceName) throws IOException {
        if (serviceName == null)
            return;
        String s = serviceName.trim();
        if (s.isEmpty())
            return;
        if (configPath == null)
            return;

        if (config.seenServices == null) {
            config.seenServices = new LinkedHashSet<>();
        }

        if (config.seenServices.contains(s)) {
            return;
        }

        config.seenServices.add(s);

        List<String> lines = Files.readAllLines(configPath, StandardCharsets.UTF_8);
        boolean updated = false;
        for (int i = 0; i < lines.size(); i++) {
            String raw = lines.get(i);
            String trimmed = raw.trim();
            if (trimmed.startsWith("#") || !trimmed.startsWith("seen-services"))
                continue;

            int idx = raw.indexOf(':');
            if (idx < 0)
                continue;

            String prefix = raw.substring(0, idx + 1);
            String nextValue = String.join(", ", config.seenServices);
            lines.set(i, prefix + " \"" + nextValue + "\"");
            updated = true;
            break;
        }

        if (!updated) {
            lines.add("");
            lines.add("# Auto-updated: NuVotifier service names seen by this proxy");
            lines.add("seen-services: \"" + String.join(", ", config.seenServices) + "\"");
        }

        Files.write(configPath, lines, StandardCharsets.UTF_8);
        logger.info("[BharatMCVoteVelocity] Detected new vote source serviceName='{}' (saved to config.yml)", s);
    }

    static class VoteForwardConfig {
        public boolean enabled;
        public String backendUrl;
        public String pluginApiKey;
        public boolean includeAddress;
        public boolean debug;
        public int retryAttempts;
        public long retryDelayMs;
        public Set<String> seenServices;
        public boolean voteBroadcastEnabled = true;
        public String voteBroadcastMessage;
        public String voteUrl;
        public String redisHost = "157.15.98.189";
        public int redisPort = 6379;
        public String redisPassword = "BharatMC_Redis@2580";

        static VoteForwardConfig defaultConfig() {
            VoteForwardConfig c = new VoteForwardConfig();
            c.enabled = false;
            c.backendUrl = "https://your-domain.com/api";
            c.pluginApiKey = "REPLACE_ME";
            c.includeAddress = false;
            c.debug = false;
            c.retryAttempts = 0;
            c.retryDelayMs = 1000;
            c.seenServices = new LinkedHashSet<>();
            c.voteBroadcastEnabled = true;
            c.voteBroadcastMessage = "&a&lVOTE &8» &e{player} &7has cast a vote on &b{service}&7. &dVote Party Progress: {voteparty_votes}/{voteparty_target}";
            c.voteUrl = "https://bharatmc.net/vote";
            return c;
        }
    }
}
