package net.bharatmc.sync.velocity.jobs;

import net.bharatmc.sync.velocity.BharatSyncVelocity;
import net.bharatmc.sync.velocity.http.ApiClient;
import net.bharatmc.sync.velocity.validation.CommandValidator;
import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.api.proxy.server.RegisteredServer;
import com.google.common.io.ByteArrayDataOutput;
import com.google.common.io.ByteStreams;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.Optional;
import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * Command Job Manager for Velocity Plugin
 * Handles fetching, validating, and executing command jobs
 * Enhanced with smart offline player handling
 */
public class CommandJobManager {

    private final BharatSyncVelocity plugin;
    private final ApiClient apiClient;
    private final CommandValidator commandValidator;
    private final ConcurrentMap<String, Long> lastProcessedJobs;

    // Enhanced offline player handling (event-driven, no timers)
    private final ConcurrentMap<String, OfflinePlayerJob> offlinePlayerJobs;

    // Cleanup configuration
    private static final long JOB_CLEANUP_INTERVAL = 300000; // 5 minutes
    private static final long MAX_JOB_AGE = 3600000; // 1 hour
    private static final long MAX_OFFLINE_JOB_AGE = 7 * 24 * 60 * 60 * 1000; // 7 days (increased from 30 minutes)
    private long lastCleanup = System.currentTimeMillis();

    // Command execution configuration
    private static final long COMMAND_COOLDOWN_MS = 5000; // 5 seconds
    private static final int MAX_PLAYER_NAME_LENGTH = 16;
    private static final String UNKNOWN_PLAYER_NAME = "UnknownPlayer";
    private static final String PLUGIN_MESSAGE_TYPE = "EXECUTE_COMMAND";

    public CommandJobManager(BharatSyncVelocity plugin, ApiClient apiClient) {
        this.plugin = plugin;
        this.apiClient = apiClient;
        this.commandValidator = new CommandValidator();
        this.lastProcessedJobs = new ConcurrentHashMap<>();

        // Initialize enhanced offline handling (event-driven)
        this.offlinePlayerJobs = new ConcurrentHashMap<>();
    }

    /**
     * Fetch and process command jobs
     */
    public void fetchAndProcessJobs() {
        // Check if command execution is enabled
        if (!plugin.getConfigManager().isEnableCommandExecution()) {
            return;
        }

        // Perform cleanup if needed
        performCleanupIfNeeded();

        // Get online players with UUIDs for secure command execution (optimized)
        PlayerData playerData = getOnlinePlayersData();
        String onlinePlayerNames = playerData.names;
        String onlinePlayerUuids = playerData.uuids;

        // Fetch command jobs only (broadcast announcements now handled via command
        // queue)
        CompletableFuture<List<CommandJob>> commandsFuture = apiClient.fetchPendingCommands(onlinePlayerNames,
                onlinePlayerUuids);

        // Process command jobs
        commandsFuture.thenAccept(jobs -> {
            if (jobs.isEmpty()) {
                if (plugin.getConfigManager().isDebugMode()) {
                    plugin.getLogger().info("📋 No pending command jobs found");
                }
                return;
            }

            // Limit jobs per poll cycle
            int maxJobs = plugin.getConfigManager().getMaxCommandsPerPoll();
            if (jobs.size() > maxJobs) {
                jobs = jobs.subList(0, maxJobs);
                plugin.getLogger().info("📊 Limited to " + maxJobs + " commands per poll cycle");
            }

            plugin.getLogger().info("📋 Processing " + jobs.size() + " command jobs");

            for (CommandJob job : jobs) {
                processCommandJob(job);
            }
        }).exceptionally(throwable -> {
            plugin.getLogger().error("❌ Error processing command jobs: " + throwable.getMessage(), throwable);
            return null;
        });
    }

    /**
     * Process a single command job
     */
    private void processCommandJob(CommandJob job) {
        try {
            // Check if we've already processed this job recently
            String jobKey = job.getId();
            long lastProcessed = lastProcessedJobs.getOrDefault(jobKey, 0L);
            long now = System.currentTimeMillis();

            if (now - lastProcessed < COMMAND_COOLDOWN_MS) {
                return;
            }

            lastProcessedJobs.put(jobKey, now);

            // Validate player with Bedrock name variations
            Optional<Player> playerOpt = findPlayerWithVariations(job.getPlayer());
            if (!playerOpt.isPresent()) {
                // Enhanced offline player handling
                handleOfflinePlayer(job);
                return;
            }
            Player player = playerOpt.get();

            // For broadcast commands, don't validate server - route to all servers
            if (job.getExecuteCommand().startsWith("broadcast ")) {
                // Broadcast commands go to all servers, not just one
                plugin.getLogger().info("📢 Processing broadcast command for player " + job.getPlayer());
            } else {
                // For regular commands, validate server - handle global/all/lobby as universal servers
                String currentServer = player.getCurrentServer().isPresent() 
                        ? player.getCurrentServer().get().getServerInfo().getName() 
                        : "unknown";
                String jobServer = job.getServer();

                // Check if this is a global/universal server value
                boolean isGlobalServer = jobServer != null && (jobServer.equalsIgnoreCase("global") ||
                        jobServer.equalsIgnoreCase("all") ||
                        jobServer.equalsIgnoreCase("universal") ||
                        jobServer.equalsIgnoreCase("*") ||
                        jobServer.equalsIgnoreCase("any"));

                // Execute if server matches OR if it's a global server (execute on any server where player is online)
                if (!isGlobalServer && !jobServer.equalsIgnoreCase(currentServer)) {
                    plugin.getLogger().info("🔄 Player " + job.getPlayer() + " is on wrong server (" + currentServer
                            + "), queuing for correct server (" + jobServer + ")");

                    // Store job for when player switches to correct server
                    offlinePlayerJobs.put(job.getId(), new OfflinePlayerJob(job, System.currentTimeMillis()));
                    apiClient.updateCommandStatus(job.getId(), "Pending",
                            "Player on wrong server - waiting for server switch");

                    // Send helpful message to player using new message system
                    plugin.getMessageSender().sendMessage(player.getUsername(), "command.wrong_server");
                    return;
                }

                if (isGlobalServer) {
                    plugin.getLogger().info("🌍 Global command detected for " + job.getPlayer()
                            + " - executing on current server: " + currentServer);
                }
            }

            // Execute command
            executeCommand(job);

        } catch (Exception e) {
            plugin.getLogger().error("❌ Error processing command job " + job.getId() + ": " + e.getMessage(), e);
            apiClient.updateCommandStatus(job.getId(), "Failed", e.getMessage());
        }
    }

    /**
     * Enhanced offline player handling (event-driven, no timers)
     */
    private void handleOfflinePlayer(CommandJob job) {
        String playerName = job.getPlayer();
        String jobId = job.getId();

        // Determine if this is a Bedrock player
        boolean isBedrockPlayer = playerName.startsWith(".") ||
                plugin.getServer().getAllPlayers().stream()
                        .anyMatch(p -> p.getUsername().equalsIgnoreCase("." + playerName));

        String playerType = isBedrockPlayer ? "Bedrock player" : "player";

        // Check if this is a new offline job
        if (!offlinePlayerJobs.containsKey(jobId)) {
            plugin.getLogger().info("👤 " + playerType + " " + playerName + " is offline, queuing for when they join");

            // Store offline job - will be processed when player joins
            offlinePlayerJobs.put(jobId, new OfflinePlayerJob(job, System.currentTimeMillis()));

            // Mark as "Pending" in backend (not Failed)
            apiClient.updateCommandStatus(jobId, "Pending", "Player offline - waiting for join");

            // Log for admin visibility
            plugin.getLogger().info(
                    "📋 Queued command for offline " + playerType + ": " + playerName + " (Job ID: " + jobId + ")");
        } else {
            // Job already queued, just log
            plugin.getLogger().info("👤 " + playerType + " " + playerName + " still offline, job remains queued");
        }
    }

    /**
     * Execute a command job with validation
     */
    private void executeCommand(CommandJob job) {
        try {
            String command = job.getExecuteCommand();

            // Sanitize player name to prevent command injection
            String sanitizedPlayerName = sanitizePlayerName(job.getPlayer());

            // Replace placeholders in command with sanitized name
            command = command.replace("{ign}", sanitizedPlayerName);
            command = command.replace("{player}", sanitizedPlayerName);
            command = command.replace("{username}", sanitizedPlayerName);

            if (plugin.getConfigManager().isDebugMode()) {
                plugin.getLogger().info("⚡ Executing command: " + command);
            }

            // Handle special broadcast commands
            if (command.startsWith("broadcast ")) {
                handleBroadcastCommand(job, command);
                return;
            }

            // Handle donor announcement commands
            if ("donor_announcement".equals(command)) {
                handleDonorAnnouncementCommand(job);
                return;
            }

            // Validate command for security
            CommandValidator.ValidationResult validation = commandValidator.validateCommand(command);
            if (!validation.isValid()) {
                plugin.getLogger().warn("⚠️ Command validation failed: " + validation.getMessage());
                apiClient.updateCommandStatus(job.getId(), "Failed",
                        "Command validation failed: " + validation.getMessage());

                // Send error message to player
                Optional<Player> playerOpt = findPlayerWithVariations(job.getPlayer());
                if (playerOpt.isPresent()) {
                    plugin.getMessageSender().sendMessage(playerOpt.get().getUsername(), "purchase.failed");
                }
                return;
            }

            // Sanitize command
            String sanitizedCommand = commandValidator.sanitizeCommand(command);
            if (sanitizedCommand.isEmpty()) {
                plugin.getLogger().warn("⚠️ Command became empty after sanitization");
                apiClient.updateCommandStatus(job.getId(), "Failed", "Command became empty after sanitization");
                return;
            }

            // Execute command via plugin messaging to target server
            boolean success = executeCommandOnServer(sanitizedCommand, job.getServer());

            if (success) {
                plugin.getLogger().info("✅ Command executed successfully for " + job.getPlayer());
                plugin.getLogger().info("🎁 ITEM DELIVERED: " + job.getPlayer() + " received " + sanitizedCommand
                        + " on server " + job.getServer());
                apiClient.updateCommandStatus(job.getId(), "Completed", null);

                // Check if this is a vote party reward - if so, don't spam "Purchase
                // Successful"
                boolean isVoteParty = false;
                if (job.getMetadata() != null && job.getMetadata().contains("vote_party")) {
                    isVoteParty = true;
                }
                // Also check package name just in case (legacy)
                if (job.getPackageName() != null && job.getPackageName().contains("vote_party")) {
                    isVoteParty = true;
                }

                // Send success message to player using new message system (ONLY if not vote
                // party)
                if (!isVoteParty) {
                    Optional<Player> playerOpt = findPlayerWithVariations(job.getPlayer());
                    if (playerOpt.isPresent()) {
                        // Create placeholders for the message
                        java.util.Map<String, String> placeholders = new java.util.HashMap<>();
                        placeholders.put("player", job.getPlayer());
                        placeholders.put("package",
                                job.getPackageName() != null ? job.getPackageName() : "your purchase");
                        placeholders.put("server", job.getServer());
                        placeholders.put("time",
                                new java.text.SimpleDateFormat("HH:mm:ss").format(new java.util.Date()));

                        plugin.getMessageSender().sendMessage(playerOpt.get().getUsername(), "purchase.success",
                                placeholders);
                    }
                } else {
                    plugin.getLogger()
                            .info("ℹ️ Suppressed purchase message for Vote Party reward for " + job.getPlayer());
                }
            } else {
                plugin.getLogger().warn("⚠️ Command execution failed for " + job.getPlayer());
                plugin.getLogger().warn("❌ ITEM DELIVERY FAILED: " + job.getPlayer() + " - " + sanitizedCommand
                        + " on server " + job.getServer());
                apiClient.updateCommandStatus(job.getId(), "Failed", "Command execution returned false");

                // Send error message to player
                Optional<Player> playerOpt = findPlayerWithVariations(job.getPlayer());
                if (playerOpt.isPresent()) {
                    // Create placeholders for the message
                    java.util.Map<String, String> placeholders = new java.util.HashMap<>();
                    placeholders.put("player", job.getPlayer());
                    placeholders.put("package", job.getPackageName() != null ? job.getPackageName() : "your purchase");
                    placeholders.put("reason", "Command execution failed");

                    plugin.getMessageSender().sendMessage(playerOpt.get().getUsername(), "purchase.failed",
                            placeholders);
                }
            }

        } catch (Exception e) {
            plugin.getLogger().error("❌ Error executing command: " + e.getMessage(), e);
            apiClient.updateCommandStatus(job.getId(), "Failed", e.getMessage());
        }
    }

    /**
     * Find player with Bedrock name variations (dot prefix, case insensitive)
     */
    private Optional<Player> findPlayerWithVariations(String playerName) {
        Optional<Player> foundPlayer = Optional.empty();

        // First try exact match
        Optional<Player> exactPlayer = plugin.getServer().getPlayer(playerName);
        if (exactPlayer.isPresent()) {
            foundPlayer = exactPlayer;
        } else {
            // Try case insensitive match
            for (Player onlinePlayer : plugin.getServer().getAllPlayers()) {
                if (onlinePlayer.getUsername().equalsIgnoreCase(playerName)) {
                    foundPlayer = Optional.of(onlinePlayer);
                    break;
                }
            }

            // Try Bedrock variations (with/without dot prefix)
            if (!foundPlayer.isPresent()) {
                String bedrockName = playerName.startsWith(".") ? playerName.substring(1) : "." + playerName;
                Optional<Player> bedrockPlayer = plugin.getServer().getPlayer(bedrockName);
                if (bedrockPlayer.isPresent()) {
                    foundPlayer = bedrockPlayer;
                } else {
                    for (Player onlinePlayer : plugin.getServer().getAllPlayers()) {
                        if (onlinePlayer.getUsername().equalsIgnoreCase(bedrockName)) {
                            foundPlayer = Optional.of(onlinePlayer);
                            break;
                        }
                    }
                }
            }
        }

        // Check if player is authenticated via bharatmc-login (not in Limbo)
        if (foundPlayer.isPresent()) {
            Player p = foundPlayer.get();
            try {
                if (!com.bharatmc.login.api.BharatLoginAPI.get().isAuthenticated(p.getUniqueId())) {
                    return Optional.empty(); // Treat as offline if they haven't authenticated yet
                }
            } catch (Exception | NoClassDefFoundError e) {
                // Ignore if login plugin is not installed or unavailable
            }
        }

        return foundPlayer;
    }

    /**
     * Get online players with their UUIDs for secure command execution
     * Bedrock players don't get UUIDs (null) to match database storage
     */

    /**
     * Route broadcast command to ALL game servers
     * Velocity is a proxy - it routes commands to game servers, not execute them
     * directly
     */
    private void routeBroadcastToAllServers(String command, java.util.Map<String, String> placeholders) {
        try {
            // Get all registered game servers (excluding velocity-proxy itself)
            java.util.Collection<com.velocitypowered.api.proxy.server.RegisteredServer> allServers = plugin.getServer()
                    .getAllServers();

            int serversNotified = 0;
            for (com.velocitypowered.api.proxy.server.RegisteredServer server : allServers) {
                String serverName = server.getServerInfo().getName();

                // Skip velocity-proxy itself
                if ("velocity-proxy".equals(serverName)) {
                    continue;
                }

                // Send broadcast command to this game server
                boolean success = executeCommandOnServer(command, serverName);
                if (success) {
                    serversNotified++;
                    plugin.getLogger().info("📤 Broadcast routed to server: " + serverName);
                } else {
                    plugin.getLogger().warn("⚠️ Failed to route broadcast to server: " + serverName);
                }
            }

            plugin.getLogger().info("🎉 Donor announcement routed to " + serversNotified + " game servers");

        } catch (Exception e) {
            plugin.getLogger().error("❌ Error routing broadcast to servers: " + e.getMessage(), e);
        }
    }

    /**
     * Execute command on target server
     * Handles local execution (Proxy) or remote execution (Bridge via Plugin
     * Message)
     */
    private boolean executeCommandOnServer(String command, String serverName) {
        try {
            // Validate inputs
            if (command == null || command.trim().isEmpty()) {
                plugin.getLogger().warn("⚠️ Cannot execute empty command on server '" + serverName + "'");
                return false;
            }

            if (serverName == null || serverName.trim().isEmpty()) {
                plugin.getLogger().warn("⚠️ Cannot execute command on empty server name");
                return false;
            }

            // Check if command should be executed locally on the Proxy
            String currentServerName = plugin.getConfigManager().getServerName();
            boolean isLocal = serverName.equalsIgnoreCase(currentServerName) ||
                    serverName.equalsIgnoreCase("local") ||
                    serverName.equalsIgnoreCase("velocity") ||
                    serverName.equalsIgnoreCase("proxy");

            if (isLocal) {
                if (plugin.getConfigManager().isDebugMode()) {
                    plugin.getLogger().info("⚡ Executing local proxy command: " + command);
                }
                plugin.getServer().getCommandManager().executeAsync(plugin.getServer().getConsoleCommandSource(),
                        command);
                return true;
            }

            // Remote Execution (Bridge)

            // Get the target server
            Optional<RegisteredServer> targetServer = plugin.getServer().getServer(serverName);
            if (!targetServer.isPresent()) {
                plugin.getLogger().warn("⚠️ Target server '" + serverName + "' not found");
                return false;
            }

            // Create plugin message to send command to backend plugin on target server
            ByteArrayDataOutput out = ByteStreams.newDataOutput();
            out.writeUTF(PLUGIN_MESSAGE_TYPE);
            out.writeUTF(command);

            if (plugin.getConfigManager().isDebugMode()) {
                plugin.getLogger().info("📤 Sending command to server '" + serverName + "': " + command);
            }

            // Send plugin message to the first available player on target server
            // The backend plugin will receive this and execute the command
            java.util.Collection<Player> connectedPlayers = targetServer.get().getPlayersConnected();

            if (connectedPlayers.isEmpty()) {
                plugin.getLogger().warn("⚠️ No players online on server '" + serverName + "', command queued");
                // The command will be executed when a player joins
                return true; // Consider it successful as it's queued
            }

            // Send to the first player (most efficient approach)
            Player firstPlayer = connectedPlayers.iterator().next();
            try {
                firstPlayer.sendPluginMessage(plugin.getChannelIdentifier(), out.toByteArray());
                if (plugin.getConfigManager().isDebugMode()) {
                    plugin.getLogger().info("📤 Command sent via player " + firstPlayer.getUsername() + " on server '"
                            + serverName + "'");
                }
            } catch (Exception e) {
                plugin.getLogger().warn("⚠️ Failed to send plugin message to player " + firstPlayer.getUsername() + ": "
                        + e.getMessage());
                return false;
            }

            return true;

        } catch (IllegalArgumentException e) {
            plugin.getLogger().error(
                    "❌ Invalid argument for command execution on server '" + serverName + "': " + e.getMessage());
            return false;
        } catch (SecurityException e) {
            plugin.getLogger()
                    .error("❌ Security error executing command on server '" + serverName + "': " + e.getMessage());
            return false;
        } catch (Exception e) {
            plugin.getLogger()
                    .error("❌ Unexpected error executing command on server '" + serverName + "': " + e.getMessage(), e);
            return false;
        }
    }

    /**
     * Check pending commands for a specific player
     */
    public void checkPendingCommandsForPlayer(String playerName) {
        apiClient.fetchPendingCommands().thenAccept(jobs -> {
            for (CommandJob job : jobs) {
                if (job.getPlayer().equalsIgnoreCase(playerName)) {
                    processCommandJob(job);
                }
            }
        }).exceptionally(throwable -> {
            plugin.getLogger().error(
                    "❌ Error checking pending commands for " + playerName + ": " + throwable.getMessage(), throwable);
            return null;
        });
    }

    public void onServerSwitch(String playerName, String newServer) {
        if (plugin.getConfigManager().isDebugMode()) {
            plugin.getLogger().info("🔄 Player " + playerName + " switched to server " + newServer);
        }

        int processedJobsCount = 0;

        // Check for any queued jobs for this player that match the new server
        for (String jobId : offlinePlayerJobs.keySet()) {
            OfflinePlayerJob offlineJob = offlinePlayerJobs.get(jobId);
            CommandJob job = offlineJob.getJob();

            if (job.getPlayer().equalsIgnoreCase(playerName) && job.getServer().equals(newServer)) {
                plugin.getLogger().info("✅ Found queued job for " + playerName + " on correct server " + newServer
                        + ", processing immediately");
                offlinePlayerJobs.remove(jobId);
                processCommandJob(job);
                processedJobsCount++;
            }
        }

        // Send notification if jobs were processed
        if (processedJobsCount > 0) {
            Optional<Player> playerOpt = findPlayerWithVariations(playerName);
            if (playerOpt.isPresent()) {
                plugin.getMessageSender().sendMessage(playerOpt.get().getUsername(), "command.processing");
            }
        }

        // Also check for new pending commands
        checkPendingCommandsForPlayer(playerName);
    }

    /**
     * Get queued jobs count for admin visibility
     */
    public int getQueuedJobsCount() {
        return offlinePlayerJobs.size();
    }

    /**
     * Get queued jobs for a specific player
     */
    public int getQueuedJobsCountForPlayer(String playerName) {
        int count = 0;
        for (OfflinePlayerJob job : offlinePlayerJobs.values()) {
            if (job.getJob().getPlayer().equalsIgnoreCase(playerName)) {
                count++;
            }
        }
        return count;
    }

    /**
     * Process a broadcast event - routes to all registered servers via plugin
     * messaging
     */
    public void processBroadcastEvent(String eventType, com.google.gson.JsonObject eventData) {
        try {
            // Personal messages should only be delivered directly to the target player on proxy/network,
            // never routed as a broadcast to all game servers.
            if ("achievement_personal".equals(eventType) || "personal_message".equals(eventType)
                    || (eventData.has("subType") && "personal_message".equalsIgnoreCase(eventData.get("subType").getAsString()))) {
                String message = eventData.has("message") ? eventData.get("message").getAsString() : null;
                String targetPlayer = eventData.has("targetPlayer") ? eventData.get("targetPlayer").getAsString() : null;
                if (message != null && targetPlayer != null) {
                    plugin.getMessageSender().sendMessage(targetPlayer, message);
                }
                return;
            }

            // Convert event to JSON string for plugin messaging
            String jsonData = eventData.toString();

            // Route broadcast to all registered servers
            routeBroadcastToRegisteredServers(eventType, jsonData);

            // Also broadcast directly on proxy for players not on game servers
            if ("donor_announcement".equals(eventType)) {
                processDonorAnnouncement(eventData);
            } else if ("purchase_completed".equals(eventType)) {
                processPurchaseCompleted(eventData);
            } else if ("achievement_broadcast".equals(eventType)) {
                String message = eventData.has("message") ? eventData.get("message").getAsString() : null;
                if (message != null) {
                    plugin.getMessageSender().broadcastMessage(message);
                }
            }

        } catch (Exception e) {
            plugin.getLogger().error("❌ Error processing broadcast event: " + e.getMessage(), e);
        }
    }

    /**
     * Process a broadcast announcement (legacy method for command-based broadcasts)
     */
    private void processBroadcastAnnouncement(com.google.gson.JsonObject announcement) {
        try {
            String type = announcement.has("type") ? announcement.get("type").getAsString() : "unknown";

            // Route to all registered servers
            routeBroadcastToRegisteredServers(type, announcement.toString());

            // Process locally for proxy players
            if ("donor_announcement".equals(type)) {
                processDonorAnnouncement(announcement);
            } else if ("purchase_completed".equals(type)) {
                processPurchaseCompleted(announcement);
            } else if ("announcement_notification".equals(type)) {
                processAnnouncementNotification(announcement);
            } else if ("changelog_notification".equals(type)) {
                processChangelogNotification(announcement);
            } else if ("server_event".equals(type)) {
                processServerEvent(announcement);
            } else if ("milestone".equals(type)) {
                processMilestone(announcement);
            } else if ("package_received".equals(type)) {
                processPackageReceived(announcement);
            } else {
                String message = announcement.has("message") ? announcement.get("message").getAsString() : "No message";
                plugin.getLogger().info("📢 Processing broadcast: " + type);
                plugin.getMessageSender().broadcastMessage(message);
                plugin.getLogger().info("📢 Broadcast sent: " + message);
            }

        } catch (Exception e) {
            plugin.getLogger().error("❌ Error processing broadcast announcement: " + e.getMessage(), e);
        }
    }

    /**
     * Route broadcast message to all registered servers via plugin messaging
     */
    private void routeBroadcastToRegisteredServers(String eventType, String jsonData) {
        try {
            // Get all registered game servers from Velocity
            java.util.Collection<com.velocitypowered.api.proxy.server.RegisteredServer> allServers = plugin.getServer()
                    .getAllServers();

            int serversNotified = 0;
            int serversSkipped = 0;

            for (com.velocitypowered.api.proxy.server.RegisteredServer server : allServers) {
                String serverName = server.getServerInfo().getName();

                // Skip velocity-proxy itself
                if ("velocity-proxy".equals(serverName)) {
                    continue;
                }

                // Send broadcast message via plugin messaging
                boolean success = sendBroadcastMessageToServer(jsonData, serverName);
                if (success) {
                    serversNotified++;
                    plugin.getLogger().info("📤 Broadcast '" + eventType + "' routed to server: " + serverName);
                } else {
                    serversSkipped++;
                    plugin.getLogger().warn("⚠️ Failed to route broadcast to server: " + serverName);
                }
            }

            plugin.getLogger().info("🎉 Broadcast '" + eventType + "' routed to " + serversNotified + " game servers" +
                    (serversSkipped > 0 ? " (" + serversSkipped + " skipped)" : ""));

        } catch (Exception e) {
            plugin.getLogger().error("❌ Error routing broadcast to servers: " + e.getMessage(), e);
        }
    }

    /**
     * Send broadcast message to a specific server via plugin messaging
     */
    private boolean sendBroadcastMessageToServer(String jsonData, String serverName) {
        try {
            Optional<RegisteredServer> targetServer = plugin.getServer().getServer(serverName);
            if (!targetServer.isPresent()) {
                plugin.getLogger().warn("⚠️ Target server '" + serverName + "' not found - skipping");
                return false;
            }

            // Create plugin message with BROADCAST_MESSAGE type
            ByteArrayDataOutput out = ByteStreams.newDataOutput();
            out.writeUTF("BROADCAST_MESSAGE");
            out.writeUTF(jsonData);

            // Send to first available player on server
            java.util.Collection<Player> connectedPlayers = targetServer.get().getPlayersConnected();

            if (connectedPlayers.isEmpty()) {
                plugin.getLogger().warn("⚠️ No players online on server '" + serverName
                        + "' - broadcast will be delivered when player joins");
                return true; // Still considered successful - backend plugin will handle when player joins
            }

            // Send via first player
            Player firstPlayer = connectedPlayers.iterator().next();
            firstPlayer.sendPluginMessage(plugin.getChannelIdentifier(), out.toByteArray());

            if (plugin.getConfigManager().isDebugMode()) {
                plugin.getLogger().info("📤 Broadcast sent via player " + firstPlayer.getUsername() + " on server '"
                        + serverName + "'");
            }

            return true;

        } catch (Exception e) {
            plugin.getLogger().warn("⚠️ Failed to send broadcast to server '" + serverName + "': " + e.getMessage());
            return false;
        }
    }

    /**
     * Process donor announcement event
     */
    private void processDonorAnnouncement(com.google.gson.JsonObject data) {
        try {
            String playerName = data.has("playerName") && !data.get("playerName").isJsonNull()
                    ? data.get("playerName").getAsString()
                    : "Unknown Player";
            String packageName = data.has("packageName") && !data.get("packageName").isJsonNull()
                    ? data.get("packageName").getAsString()
                    : "an item";
            String amount = data.has("amount") && !data.get("amount").isJsonNull()
                    ? data.get("amount").getAsString()
                    : "0";
            String currency = data.has("currency") && !data.get("currency").isJsonNull()
                    ? data.get("currency").getAsString()
                    : "USD";

            java.util.Map<String, String> placeholders = new java.util.HashMap<>();
            placeholders.put("donor_latest_name", playerName);
            placeholders.put("donor_latest_package", packageName);
            placeholders.put("donor_latest_amount", amount);
            placeholders.put("donor_latest_currency", currency);

            plugin.getMessageSender().broadcastMessage("broadcast.donor_announcement", placeholders);
            plugin.getLogger().info("🎉 Donor announcement broadcast: " + playerName + " purchased " + packageName);

        } catch (Exception e) {
            plugin.getLogger().error("❌ Error processing donor announcement: " + e.getMessage(), e);
        }
    }

    /**
     * Process purchase completed event
     */
    private void processPurchaseCompleted(com.google.gson.JsonObject data) {
        try {
            String playerName = data.has("player") && !data.get("player").isJsonNull()
                    ? data.get("player").getAsString()
                    : "Unknown Player";
            String itemName = data.has("item") && !data.get("item").isJsonNull()
                    ? data.get("item").getAsString()
                    : "Unknown Item";

            plugin.getLogger().info("🛒 Purchase completed broadcast: " + playerName + " purchased " + itemName);
            // Purchase completed events are handled by backend plugins on game servers

        } catch (Exception e) {
            plugin.getLogger().error("❌ Error processing purchase completed: " + e.getMessage(), e);
        }
    }

    /**
     * Process server event
     */
    private void processServerEvent(com.google.gson.JsonObject data) {
        try {
            String eventName = data.has("event") && !data.get("event").isJsonNull()
                    ? data.get("event").getAsString()
                    : "Unknown Event";

            plugin.getLogger().info("🎯 Server event broadcast: " + eventName);
            // Server events are handled by backend plugins on game servers

        } catch (Exception e) {
            plugin.getLogger().error("❌ Error processing server event: " + e.getMessage(), e);
        }
    }

    /**
     * Process milestone event
     */
    private void processMilestone(com.google.gson.JsonObject data) {
        try {
            String playerName = data.has("player") && !data.get("player").isJsonNull()
                    ? data.get("player").getAsString()
                    : "Unknown Player";
            String milestone = data.has("milestone") && !data.get("milestone").isJsonNull()
                    ? data.get("milestone").getAsString()
                    : "Unknown Milestone";

            plugin.getLogger().info("🎉 Milestone broadcast: " + playerName + " - " + milestone);
            // Milestone events are handled by backend plugins on game servers

        } catch (Exception e) {
            plugin.getLogger().error("❌ Error processing milestone: " + e.getMessage(), e);
        }
    }

    /**
     * Process package received event
     */
    private void processPackageReceived(com.google.gson.JsonObject data) {
        try {
            String playerName = data.has("player") && !data.get("player").isJsonNull()
                    ? data.get("player").getAsString()
                    : "Unknown Player";
            String packageName = data.has("package") && !data.get("package").isJsonNull()
                    ? data.get("package").getAsString()
                    : "Unknown Package";

            plugin.getLogger().info("📦 Package received broadcast: " + playerName + " - " + packageName);
            // Package received events are handled by backend plugins on game servers

        } catch (Exception e) {
            plugin.getLogger().error("❌ Error processing package received: " + e.getMessage(), e);
        }
    }

    /**
     * Perform cleanup if needed
     */
    private void performCleanupIfNeeded() {
        long now = System.currentTimeMillis();
        if (now - lastCleanup > JOB_CLEANUP_INTERVAL) {
            cleanupOldJobs();
            cleanupOldOfflineJobs();
            lastCleanup = now;
        }
    }

    /**
     * Clean up old processed jobs
     */
    private void cleanupOldJobs() {
        long now = System.currentTimeMillis();
        int initialSize = lastProcessedJobs.size();

        // Remove old entries from lastProcessedJobs
        lastProcessedJobs.entrySet().removeIf(entry -> {
            return now - entry.getValue() > MAX_JOB_AGE;
        });

        int removedCount = initialSize - lastProcessedJobs.size();
        if (removedCount > 0) {
            plugin.getLogger().info("🧹 Cleaned up " + removedCount + " old processed jobs");
        }
    }

    /**
     * Clean up old offline player jobs
     */
    private void cleanupOldOfflineJobs() {
        long now = System.currentTimeMillis();
        int initialSize = offlinePlayerJobs.size();

        // Remove old offline jobs
        offlinePlayerJobs.entrySet().removeIf(entry -> {
            OfflinePlayerJob job = entry.getValue();
            boolean shouldRemove = now - job.getQueuedTime() > MAX_OFFLINE_JOB_AGE;
            if (shouldRemove) {
                // Mark as failed in backend
                apiClient.updateCommandStatus(job.getJob().getId(), "Failed", "Job expired - player offline too long");
            }
            return shouldRemove;
        });

        int removedCount = initialSize - offlinePlayerJobs.size();
        if (removedCount > 0) {
            plugin.getLogger().info("🧹 Cleaned up " + removedCount + " expired offline jobs");
        }
    }

    /**
     * Force cleanup of all maps
     */
    public void forceCleanup() {
        cleanupOldJobs();
        cleanupOldOfflineJobs();
        plugin.getLogger().info("🧹 Forced cleanup completed");
    }

    /**
     * Get memory usage statistics
     */
    public String getMemoryStats() {
        return String.format("Processed Jobs: %d, Offline Jobs: %d",
                lastProcessedJobs.size(), offlinePlayerJobs.size());
    }

    /**
     * Optimized player data container
     */
    private static class PlayerData {
        final String names;
        final String uuids;

        PlayerData(String names, String uuids) {
            this.names = names;
            this.uuids = uuids;
        }
    }

    /**
     * Get online players data efficiently (optimized version)
     */
    private PlayerData getOnlinePlayersData() {
        try {
            java.util.List<String> playerNames = new java.util.ArrayList<>();
            java.util.List<String> playerUuids = new java.util.ArrayList<>();

            for (Player player : plugin.getServer().getAllPlayers()) {
                try {
                    String username = player.getUsername();
                    String uuid = player.getUniqueId().toString();

                    // Validate player data
                    if (username != null && !username.trim().isEmpty() &&
                            uuid != null && !uuid.trim().isEmpty()) {
                        playerNames.add(username);
                        playerUuids.add(uuid);
                    } else {
                        plugin.getLogger().warn("⚠️ Skipping player with invalid data: username='" + username
                                + "', uuid='" + uuid + "'");
                    }
                } catch (Exception e) {
                    plugin.getLogger().warn("⚠️ Error processing player data: " + e.getMessage());
                }
            }

            return new PlayerData(
                    String.join(",", playerNames),
                    String.join(",", playerUuids));
        } catch (Exception e) {
            plugin.getLogger().error("❌ Error getting online players data: " + e.getMessage(), e);
            return new PlayerData("", "");
        }
    }

    /**
     * Sanitize player name to prevent command injection
     */
    private String sanitizePlayerName(String playerName) {
        if (playerName == null || playerName.trim().isEmpty()) {
            return UNKNOWN_PLAYER_NAME;
        }

        // Remove or escape dangerous characters that could be used for command
        // injection
        String sanitized = playerName.trim()
                .replaceAll("[;&|`$\\\\]", "") // Remove command separators and shell characters
                .replaceAll("[\"'`]", "") // Remove quotes that could break command syntax
                .replaceAll("\\s+", "_"); // Replace spaces with underscores

        // Ensure the name is not empty after sanitization
        if (sanitized.isEmpty()) {
            return UNKNOWN_PLAYER_NAME;
        }

        // Limit length to prevent extremely long names
        if (sanitized.length() > MAX_PLAYER_NAME_LENGTH) {
            sanitized = sanitized.substring(0, MAX_PLAYER_NAME_LENGTH);
        }

        // Log if sanitization changed the name
        if (!sanitized.equals(playerName)) {
            plugin.getLogger().warn("⚠️ Player name sanitized: '" + playerName + "' -> '" + sanitized + "'");
        }

        return sanitized;
    }

    /**
     * Shutdown the job manager
     */
    public void shutdown() {
        try {
            // Mark all pending offline jobs as failed
            for (OfflinePlayerJob job : offlinePlayerJobs.values()) {
                try {
                    apiClient.updateCommandStatus(job.getJob().getId(), "Failed", "Plugin shutting down");
                } catch (Exception e) {
                    plugin.getLogger().warn("⚠️ Failed to update job status during shutdown: " + e.getMessage());
                }
            }

            // Clear all maps
            lastProcessedJobs.clear();
            offlinePlayerJobs.clear();

            plugin.getLogger().info("🔄 Command job manager shutdown");
        } catch (Exception e) {
            plugin.getLogger().error("❌ Error during job manager shutdown: " + e.getMessage(), e);
        }
    }

    /**
     * Process announcement notification
     */
    private void processAnnouncementNotification(com.google.gson.JsonObject notification) {
        try {
            com.google.gson.JsonObject data = notification.has("data") ? notification.get("data").getAsJsonObject()
                    : notification;

            String title = data.has("title") ? data.get("title").getAsString() : "New Announcement";
            String message = data.has("message") ? data.get("message").getAsString() : "";
            String type = data.has("type") ? data.get("type").getAsString() : "info";
            String priority = data.has("priority") ? data.get("priority").getAsString() : "normal";
            String server = data.has("server") ? data.get("server").getAsString() : "all";
            String directLink = data.has("directLink") ? data.get("directLink").getAsString() : "";

            // Check if this announcement is for this server (Velocity shows all
            // announcements)
            // But we can still log which server it's targeted for
            String currentServer = plugin.getConfigManager().getServerName();
            if (!server.equals("all") && !server.equals(currentServer)) {
                plugin.getLogger().info("📢 Received announcement for different server: " + server + " (current: "
                        + currentServer + ") - showing anyway (Velocity behavior)");
            }

            // Create announcement notification messages
            java.util.List<String> messages = new java.util.ArrayList<>();

            // Add priority-based prefix
            String priorityPrefix = "";
            String priorityColor = "§7";
            switch (priority.toLowerCase()) {
                case "urgent":
                    priorityPrefix = "§c§l🚨 URGENT: ";
                    priorityColor = "§c";
                    break;
                case "high":
                    priorityPrefix = "§6§l⚠️ IMPORTANT: ";
                    priorityColor = "§6";
                    break;
                case "normal":
                    priorityPrefix = "§e§l📢 ";
                    priorityColor = "§e";
                    break;
                case "low":
                    priorityPrefix = "§a§lℹ️ ";
                    priorityColor = "§a";
                    break;
            }

            messages.add(priorityPrefix + title);
            if (!message.isEmpty()) {
                // Check if we should show full message or just preview
                if (plugin.getConfigManager().isShowFullMessage()) {
                    messages.add(priorityColor + message);
                } else {
                    // Show only preview
                    String displayMessage = message.length() > plugin.getConfigManager().getPreviewLength()
                            ? message.substring(0, plugin.getConfigManager().getPreviewLength()) + "..."
                            : message;
                    messages.add(priorityColor + displayMessage);
                }
            }
            if (!directLink.isEmpty()) {
                messages.add("§7Click here to read more: §b" + directLink);
            }
            messages.add("§7Use §e/bmc announcements §7to see all announcements");

            // Broadcast to all players
            plugin.getMessageSender().broadcastMessages(messages);
            plugin.getLogger().info("📢 Announcement notification sent: " + title);

        } catch (Exception e) {
            plugin.getLogger().error("❌ Error processing announcement notification: " + e.getMessage(), e);
        }
    }

    /**
     * Process changelog notification
     */
    private void processChangelogNotification(com.google.gson.JsonObject notification) {
        try {
            com.google.gson.JsonObject data = notification.has("data") ? notification.get("data").getAsJsonObject()
                    : notification;

            String version = data.has("version") ? data.get("version").getAsString() : "Unknown";
            String title = data.has("title") ? data.get("title").getAsString() : "New Update";
            String description = data.has("description") ? data.get("description").getAsString() : "";
            String type = data.has("type") ? data.get("type").getAsString() : "minor";
            String server = data.has("server") ? data.get("server").getAsString() : "all";
            String directLink = data.has("directLink") ? data.get("directLink").getAsString() : "";
            boolean isFeatured = data.has("isFeatured") ? data.get("isFeatured").getAsBoolean() : false;

            // Check if this changelog is for this server (Velocity shows all changelogs)
            String currentServer = plugin.getConfigManager().getServerName();
            if (!server.equals("all") && !server.equals(currentServer)) {
                plugin.getLogger().info("📢 Received changelog for different server: " + server + " (current: "
                        + currentServer + ") - showing anyway (Velocity behavior)");
            }

            // Create changelog notification messages
            java.util.List<String> messages = new java.util.ArrayList<>();

            // Add type-based prefix
            String typePrefix = "";
            String typeColor = "§7";
            switch (type.toLowerCase()) {
                case "major":
                    typePrefix = "§c§l🚀 MAJOR UPDATE: ";
                    typeColor = "§c";
                    break;
                case "minor":
                    typePrefix = "§a§l✨ UPDATE: ";
                    typeColor = "§a";
                    break;
                case "patch":
                    typePrefix = "§b§l🔧 PATCH: ";
                    typeColor = "§b";
                    break;
                case "hotfix":
                    typePrefix = "§e§l🔥 HOTFIX: ";
                    typeColor = "§e";
                    break;
            }

            if (isFeatured) {
                messages.add("§6§l⭐ FEATURED UPDATE!");
            }

            messages.add(typePrefix + title + " §7v" + version);
            if (!description.isEmpty()) {
                // Check if we should show full description or just preview
                if (plugin.getConfigManager().isShowFullMessage()) {
                    messages.add(typeColor + description);
                } else {
                    // Show only preview
                    String displayDescription = description.length() > plugin.getConfigManager().getPreviewLength()
                            ? description.substring(0, plugin.getConfigManager().getPreviewLength()) + "..."
                            : description;
                    messages.add(typeColor + displayDescription);
                }
            }
            if (!directLink.isEmpty()) {
                messages.add("§7Click here to see full changelog: §b" + directLink);
            }
            messages.add("§7Use §e/bmc changelogs §7to see all updates");

            // Broadcast to all players
            plugin.getMessageSender().broadcastMessages(messages);
            plugin.getLogger().info("📢 Changelog notification sent: " + title + " v" + version);

        } catch (Exception e) {
            plugin.getLogger().error("❌ Error processing changelog notification: " + e.getMessage(), e);
        }
    }

    /**
     * Handle donor announcement commands
     */
    private void handleDonorAnnouncementCommand(CommandJob job) {
        try {
            String metadata = job.getMetadata();
            if (metadata != null && !metadata.isEmpty()) {
                try {
                    com.google.gson.JsonObject metadataJson = com.google.gson.JsonParser.parseString(metadata)
                            .getAsJsonObject();

                    String playerName = metadataJson.has("playerName") ? metadataJson.get("playerName").getAsString()
                            : "Unknown Player";
                    String packageName = metadataJson.has("packageName") ? metadataJson.get("packageName").getAsString()
                            : "an item";
                    String amount = metadataJson.has("amount") ? metadataJson.get("amount").getAsString() : "0";
                    String currency = metadataJson.has("currency") ? metadataJson.get("currency").getAsString() : "USD";
                    String orderId = metadataJson.has("orderId") ? metadataJson.get("orderId").getAsString()
                            : "Unknown";

                    plugin.getLogger().info("🎉 Processing donor announcement for " + playerName + " - " + packageName);

                    // Console logging for purchase
                    plugin.getLogger().info("🛒 PURCHASE DETECTED: " + playerName + " bought " + packageName + " for "
                            + amount + " " + currency);
                    plugin.getLogger().info("📦 Order ID: " + orderId + " | Server: " + job.getServer());

                    // Console logging before broadcast
                    plugin.getLogger().info(
                            "📢 SENDING GLOBAL ANNOUNCEMENT: Broadcasting donor announcement to all players via Velocity proxy");

                    // Create placeholders for the message using actual donor data
                    java.util.Map<String, String> placeholders = new java.util.HashMap<>();
                    placeholders.put("donor_latest_name", playerName);
                    placeholders.put("donor_latest_package", packageName);
                    placeholders.put("donor_latest_amount", amount);
                    placeholders.put("donor_latest_currency", currency);

                    // Broadcast donor announcement using message system with actual data
                    plugin.getMessageSender().broadcastMessage("broadcast.donor_announcement", placeholders);

                    // Mark as completed
                    apiClient.updateCommandStatus(job.getId(), "Completed", null);

                    plugin.getLogger().info("🎉 Donor announcement sent: " + playerName + " purchased " + packageName);

                } catch (Exception e) {
                    plugin.getLogger().error("❌ Error parsing donor announcement metadata: " + e.getMessage());
                    apiClient.updateCommandStatus(job.getId(), "Failed", "Error parsing metadata: " + e.getMessage());
                }
            } else {
                plugin.getLogger().warn("⚠️ Donor announcement command has no metadata");
                apiClient.updateCommandStatus(job.getId(), "Failed", "No metadata provided");
            }
        } catch (Exception e) {
            plugin.getLogger().error("❌ Error processing donor announcement command: " + e.getMessage(), e);
            apiClient.updateCommandStatus(job.getId(), "Failed", e.getMessage());
        }
    }

    /**
     * Handle broadcast commands
     */
    private void handleBroadcastCommand(CommandJob job, String command) {
        try {
            String[] parts = command.split(" ", 2);
            if (parts.length < 2) {
                plugin.getLogger().warn("⚠️ Invalid broadcast command format: " + command);
                apiClient.updateCommandStatus(job.getId(), "Failed", "Invalid broadcast command format");
                return;
            }

            String broadcastContent = parts[1];

            // Check if it's a special broadcast type (donor_announcement) or a direct
            // message
            if ("donor_announcement".equals(broadcastContent)) {
                // Handle donor announcement via metadata if available
                if (job.getMetadata() != null && !job.getMetadata().isEmpty()) {
                    handleDonorAnnouncementCommand(job);
                } else {
                    plugin.getLogger().warn("⚠️ Donor announcement command has no metadata");
                    apiClient.updateCommandStatus(job.getId(), "Failed", "No metadata provided");
                }
                return;
            } else {
                // Direct broadcast message - send to all online players
                plugin.getLogger().info("📢 Broadcasting message to all players: " + broadcastContent);

                // Broadcast message to all online players across all servers
                plugin.getMessageSender().broadcastMessage(broadcastContent);

                // Mark as completed
                apiClient.updateCommandStatus(job.getId(), "Completed", null);

                plugin.getLogger().info("✅ Broadcast message sent successfully");
            }

        } catch (Exception e) {
            plugin.getLogger().error("❌ Error handling broadcast command: " + e.getMessage(), e);
            apiClient.updateCommandStatus(job.getId(), "Failed", "Error handling broadcast: " + e.getMessage());
        }
    }

    // processRealTimeCommand removed in favor of fetchAndProcessJobs via Redis trigger

    /**
     * Extract a value from JSON metadata string
     * 
     * @param metadata JSON string containing metadata
     * @param key      Key to extract
     * @return Value as string or null if not found
     */
    private String extractMetadataValue(String metadata, String key) {
        if (metadata == null || metadata.isEmpty() || key == null || key.isEmpty()) {
            return null;
        }

        try {
            // Use non-deprecated static method instead of constructor
            com.google.gson.JsonObject json = com.google.gson.JsonParser.parseString(metadata).getAsJsonObject();

            if (json.has(key) && !json.get(key).isJsonNull()) {
                return json.get(key).getAsString();
            }
        } catch (Exception e) {
            plugin.getLogger().debug("Error extracting metadata value: " + e.getMessage());
        }

        return null;
    }

    /**
     * Inner class for offline player jobs
     */
    private static class OfflinePlayerJob {
        private final CommandJob job;
        private final long queuedTime;

        public OfflinePlayerJob(CommandJob job, long queuedTime) {
            this.job = job;
            this.queuedTime = queuedTime;
        }

        public CommandJob getJob() {
            return job;
        }

        public long getQueuedTime() {
            return queuedTime;
        }
    }
}
