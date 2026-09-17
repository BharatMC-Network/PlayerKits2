package net.bharatmc.sync.jobs;

import net.bharatmc.sync.BharatSync;
import net.bharatmc.sync.http.ApiClient;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.logging.Logger;

/**
 * Command Job Manager
 * Handles fetching, validating, and executing command jobs
 */
public class CommandJobManager {

    private final BharatSync plugin;
    private ApiClient apiClient; // Non-final to allow updates on reload
    private final Logger logger;
    private final ConcurrentMap<String, Long> lastProcessedJobs;
    // Track order/vote keys that we've already sent success messages for (value = timestamp)
    private final ConcurrentMap<String, Long> sentSuccessMessageKeys;

    // Enhanced offline player handling (event-driven, no timers)
    private final ConcurrentMap<String, OfflinePlayerJob> offlinePlayerJobs;
    private final ConcurrentMap<String, Long> recentReminders;

    // Prevent overlapping polls (thread explosion protection)
    private final AtomicBoolean pollInProgress = new AtomicBoolean(false);
    private volatile long nextPollAllowedAtMs = 0L;

    // Cleanup configuration
    private static final long JOB_CLEANUP_INTERVAL = 300000; // 5 minutes
    private static final long MAX_JOB_AGE = 3600000; // 1 hour
    private static final long MAX_OFFLINE_JOB_AGE = 24 * 60 * 60 * 1000L; // 24 hours
    private static final long SUCCESS_KEY_TTL = 24 * 60 * 60 * 1000L; // 24 hours
    private long lastCleanup = System.currentTimeMillis();

    // Security: Command Blacklist
    private static final java.util.Set<String> COMMAND_BLACKLIST = java.util.Set.of(
            "op", "deop", "stop", "reload", "rl", "restart", "pardon", "ban-ip", "save-all", "debug"
    );

    public CommandJobManager(BharatSync plugin, ApiClient apiClient) {
        this.plugin = plugin;
        this.apiClient = apiClient;
        this.logger = plugin.getLogger();
        this.lastProcessedJobs = new ConcurrentHashMap<>();
        this.sentSuccessMessageKeys = new ConcurrentHashMap<>(); // value = insert timestamp

    // Initialize enhanced offline handling (event-driven)
    this.offlinePlayerJobs = new ConcurrentHashMap<>();
    this.recentReminders = new ConcurrentHashMap<>();
}

    /**
     * Update API client (used during config reload)
     */
    public void updateApiClient(ApiClient newClient) {
        this.apiClient = newClient;
    }

    /**
     * Fetch and process command jobs
     */
    public void fetchAndProcessJobs() {
        // Check if command execution is enabled
        if (!plugin.getConfigManager().isEnableCommandExecution()) {
            return;
        }

        long now = System.currentTimeMillis();
        if (now < nextPollAllowedAtMs) {
            return;
        }

        // Prevent overlapping polls
        if (!pollInProgress.compareAndSet(false, true)) {
            return;
        }

        // Perform cleanup if needed
        performCleanupIfNeeded();

        // Optimize: Execute directly on the current async thread instead of scheduling
        // a new task
        // FIX #14: Snapshot online players HERE (on the calling thread, which is async-safe
        // because CommandJobManager's task runs via runTaskTimerAsynchronously) — but 
        // getOnlinePlayers() CAN be safely called from async IF the CraftServer impl is 
        // backed by a thread-safe collection. To be absolutely safe, schedule a quick main-
        // thread snapshot and proceed asynchronously right after.
        // We capture the snapshot as immutable lists before the HTTP call.
        final java.util.List<String> playerNames = new java.util.ArrayList<>();
        final java.util.List<String> playerUuids = new java.util.ArrayList<>();
        
        try {
            java.util.concurrent.Future<Void> future = plugin.getServer().getScheduler().callSyncMethod(plugin, () -> {
                for (org.bukkit.entity.Player p : org.bukkit.Bukkit.getOnlinePlayers()) {
                    playerNames.add(p.getName());
                    playerUuids.add(p.getUniqueId().toString());
                }
                return null;
            });
            future.get(5, java.util.concurrent.TimeUnit.SECONDS);
        } catch (Exception e) {
            logger.warning("⚠️ Failed to snapshot online players safely: " + e.getMessage());
            pollInProgress.set(false);
            return;
        }

        try {
            List<CommandJob> jobs = apiClient
                    .fetchPendingCommandsSync(plugin.getConfigManager().getServerName(),
                            playerNames, playerUuids);


            // Limit jobs per poll cycle
            int maxJobs = plugin.getConfigManager().getMaxCommandsPerPoll();
            if (jobs.size() > maxJobs) {
                jobs = jobs.subList(0, maxJobs);
                logger.info("📊 Limited to " + maxJobs + " commands per poll cycle");
            }

            if (jobs.isEmpty()) {
                if (plugin.getConfigManager().isDebugMode()) {
                    logger.info("📋 No pending command jobs found");
                }
                return;
            }

            logger.info("📋 Processing " + jobs.size() + " command jobs");

            // FIX #16: Gate per-job detail logging behind debug mode
            if (plugin.getConfigManager().isDebugMode()) {
                for (CommandJob job : jobs) {
                    logger.info("  - Job ID: " + job.getId() + " | Player: " + job.getPlayer() + " | Command: " + job.getCommand());
                }
            }

            for (CommandJob job : jobs) {
                processCommandJob(job);
            }

        } catch (Exception e) {
            logger.severe("❌ Error processing command jobs: " + e.getMessage());
            if (plugin.getConfigManager().isDebugMode()) {
                e.printStackTrace();
            }

            // Backoff 10s after failure to avoid tight failure loops
            nextPollAllowedAtMs = System.currentTimeMillis() + 10_000L;
        } finally {
            pollInProgress.set(false);
        }
    }

    /**
     * Process a single command job
     */
    public boolean processCommandJob(CommandJob job) {
        return processCommandJob(job, false);
    }

    public boolean processCommandJob(CommandJob job, boolean bypassCooldown) {
        try {
            String jobKey = job.getId();

            // Fix: Check if job is already queued for offline player
            if (offlinePlayerJobs.containsKey(jobKey)) {
                // If player is still offline, silently skip (join listener will handle it)
                if (net.bharatmc.sync.util.PlayerUtil.getPlayerWithVariations(job.getPlayer()) == null) {
                    if (plugin.getConfigManager().isDebugMode()) {
                        logger.info("💤 Skipping job " + jobKey + " (already queued for offline player "
                                + job.getPlayer() + ")");
                    }
                    return false;
                } else {
                    // Player is now online! Remove from queue and process
                    offlinePlayerJobs.remove(jobKey);
                    boolean isVote = isVoteCommand(job);
                    String typePrefix = isVote ? "§b[Vote Command]§r " : "§6[Store Command]§r ";
                    logger.info(typePrefix + "👤 Player " + job.getPlayer() + " is now online, processing queued job " + jobKey);
                }
            }

            // Note: we do NOT dedupe execution based on success messages.
            // An order/vote can have multiple jobs; only the player-facing success message
            // is deduped.

            // CRITICAL CHECK #2: Atomic Cooldown check - prevent rapid/concurrent re-execution
            long now = System.currentTimeMillis();
            Long previous = lastProcessedJobs.putIfAbsent(jobKey, now);

            if (previous != null) {
                long elapsed = now - previous;
                long threshold = bypassCooldown ? 5000L : 60000L;
                if (elapsed < threshold) {
                    if (plugin.getConfigManager().isDebugMode()) {
                        logger.info("🛡️ Job " + jobKey + " is already being processed (" + (elapsed / 1000)
                                + "s ago) - blocking duplicate execution");
                    }
                    return false;
                }
                lastProcessedJobs.put(jobKey, now);
            }

            // SECURITY CHECK: Command Blacklist
            String cmdToExecute = job.getExecuteCommand();
            if (cmdToExecute != null) {
                String baseCmd = cmdToExecute.trim().split("\\s+")[0].toLowerCase();
                if (COMMAND_BLACKLIST.contains(baseCmd)) {
                    logger.severe("🛡️ SECURITY ALERT: Blocked blacklisted command '" + baseCmd + "' from Job " + jobKey);
                    apiClient.updateCommandStatus(job.getId(), "Failed", "Security: Command blacklisted");
                    return false;
                }
            }

            // Validate player with Bedrock name variations (dot prefix, case insensitive)
            Player player = net.bharatmc.sync.util.PlayerUtil.getPlayerWithVariations(job.getPlayer());
            if (player == null && !job.isForceExecute()) {
                // Free up lock so player join can execute immediately when they connect
                lastProcessedJobs.remove(jobKey);
                // Enhanced offline player handling
                handleOfflinePlayer(job);
                return false;
            } else if (player == null && job.isForceExecute()) {
                logger.info("⚡ Force execute: Bypassing offline player check for " + job.getPlayer());
            }

            // Validate server - handle global/all/lobby as universal servers
            String currentServer = plugin.getConfigManager().getServerName();
            String jobServer = job.getServer();

            if (jobServer == null || jobServer.trim().isEmpty()) {
                jobServer = currentServer;
            }

            if (currentServer == null || currentServer.trim().isEmpty()) {
                currentServer = "";
            }

            // Check if this is a global/universal server value
            boolean isGlobalServer = jobServer != null && (jobServer.equalsIgnoreCase("global") ||
                    jobServer.equalsIgnoreCase("all") ||
                    jobServer.equalsIgnoreCase("lobby") ||
                    jobServer.equalsIgnoreCase("universal") ||
                    jobServer.equalsIgnoreCase("*") ||
                    jobServer.equalsIgnoreCase("any"));

            // Execute if server matches OR if it's a global server (execute on any server
            // where player is online) OR if force execute is enabled
            if (!isGlobalServer && !jobServer.equalsIgnoreCase(currentServer)) {
                if (job.isForceExecute()) {
                    logger.info("⚡ Force execute: Bypassing server check for " + job.getPlayer() + " (Job Server: " + jobServer + ", Current: " + currentServer + ")");
                } else {
                    lastProcessedJobs.remove(jobKey);
                    logger.info("🔄 Player " + job.getPlayer() + " is on wrong server (" + currentServer
                            + "), queuing for correct server (" + jobServer + ")");

                    // Store job for when player switches to correct server
                    offlinePlayerJobs.put(job.getId(), new OfflinePlayerJob(job, System.currentTimeMillis()));
                    apiClient.updateCommandStatus(job.getId(), "Pending",
                                "Player on wrong server - waiting for server switch");

                    // Send helpful message to player using new message system
                    if (player != null) {
                        plugin.getMessageSender().sendMessage(player.getName(), "command.wrong_server");
                    }
                    return false;
                }
            }

            if (isGlobalServer) {
                logger.info("🌍 Global command detected for " + job.getPlayer() + " - executing on current server: "
                        + currentServer);
            }

            // ATOMIC BACKEND LOCK: Immediately update backend status to PROCESSING
            // This prevents duplicate execution from concurrent polling cycles or other sub-servers before Bukkit.dispatchCommand completes
            if (job.getId() != null && !job.getId().startsWith("local_")) {
                apiClient.updateCommandStatus(job.getId(), "Processing", null);
            }

            // Execute command
            executeCommand(job);

        } catch (Exception e) {
            String errorMsg = e.getMessage() != null ? e.getMessage() : "Unknown execution error";
            logger.severe("❌ Error processing command job " + job.getId() + ": " + errorMsg);
            
            // Asynchronous status update for failure
            if (job.getId() != null && !job.getId().startsWith("local_")) {
                apiClient.updateCommandStatus(job.getId(), "Failed", errorMsg)
                    .thenAccept(succeeded -> {
                        if (!succeeded) {
                            logger.warning("⚠️ Failed to mark job " + job.getId() + " as Failed in backend.");
                        }
                    });
            }
            return false;
        }
        return true;
    }

    private boolean isVoteCommand(CommandJob job) {
        if (job.getSource() != null && job.getSource().equalsIgnoreCase("vote")) {
            return true;
        }
        String metadata = job.getMetadata();
        if (metadata != null && !metadata.isEmpty()) {
            return metadata.contains("vote_id") ||
                   metadata.contains("is_vote_command") ||
                   metadata.contains("vote_reward") ||
                   metadata.contains("\"type\":\"vote_reward");
        }
        return false;
    }

    /**
     * Enhanced offline player handling (event-driven, no timers)
     */
    private void handleOfflinePlayer(CommandJob job) {
        String playerName = job.getPlayer();
        String jobId = job.getId();
        boolean isVote = isVoteCommand(job);
        String typePrefix = isVote ? "§b[Vote Command]§r " : "§6[Store Command]§r ";
        if (jobId != null && jobId.startsWith("local_")) {
            typePrefix = "§d[Instant Reward]§r ";
        }

        // Check if this is a new offline job
        if (!offlinePlayerJobs.containsKey(jobId)) {
            logger.info(typePrefix + "👤 Player " + playerName + " is offline, queuing for when they join");

            // Store offline job - will be processed when player joins
            offlinePlayerJobs.put(jobId, new OfflinePlayerJob(job, System.currentTimeMillis()));

            // Mark as "Pending" in backend (not Failed)
            apiClient.updateCommandStatus(jobId, "Pending", "Player offline - waiting for join");

            // Send cross-server reminder (throttled to once every 5 minutes per player)
            String serverName = plugin.getConfigManager().getServerName();
            long now = System.currentTimeMillis();
            Long lastReminder = recentReminders.get(playerName);
            if (lastReminder == null || now - lastReminder > 300_000) {
                recentReminders.put(playerName, now);
                String prefix = isVote ? "&8[&bVote&8]" : "&8[&6Store&8]";
                String reminderMsg = prefix + " &aYour " + (isVote ? "vote reward has" : "store purchase has") + " been queued on &e" + serverName + "&a! Please join there to claim it.";
                plugin.getRedisSyncManager().sendPersonalMessageAcrossNetwork(playerName, reminderMsg);
            }

            // Log for admin visibility
            logger.info(typePrefix + "📋 Queued command for offline player: " + playerName + " (Job ID: " + jobId + ")");
        } else {
            // Job already queued, just log
            logger.info(typePrefix + "👤 Player " + playerName + " still offline, job remains queued");
        }
    }

    /**
     * Execute command job
     */
    private void executeCommand(CommandJob job) {
        // FIX #15: Use lambda instead of anonymous BukkitRunnable to reduce GC allocation pressure
        Bukkit.getScheduler().runTask(plugin, () -> {
            // SAFETY: dispatchCommand must only run on the main server thread.
            if (!Bukkit.isPrimaryThread()) {
                logger.severe("❌ THREADING VIOLATION: executeCommand() is running off the main thread for job " + job.getId() + ". Aborting.");
                return;
            }
            try {
                    String command = job.getExecuteCommand();
                    // FIX #5/13: Sanitize FIRST, then use sanitized name for ALL lookups
                    String sanitizedPlayerName = sanitizePlayerName(job.getPlayer());

                    // --- DEEP INTEGRATION START ---
                    // FIX #5: Use sanitized name for player lookup, not raw job.getPlayer()
                    Player player = net.bharatmc.sync.util.PlayerUtil.getPlayerWithVariations(sanitizedPlayerName);
                    if (player == null) player = net.bharatmc.sync.util.PlayerUtil.getPlayerWithVariations(sanitizedPlayerName);

                    // Use actual player name if online (important for Bedrock players with prefixes)
                    String finalPlayerName = (player != null) ? player.getName() : sanitizedPlayerName;

                    // Replace placeholders in command with the exact player name
                    String playerUuid = (player != null) ? player.getUniqueId().toString() : "";
                    command = command.replace("{ign}", finalPlayerName);
                    command = command.replace("{player}", finalPlayerName);
                    command = command.replace("%player%", finalPlayerName);
                    command = command.replace("{username}", finalPlayerName);
                    command = command.replace("{uuid}", playerUuid);

                    // Final sanitization of the entire command after all placeholder replacements
                    command = sanitizeCommand(command);
                    String lowerCommand = command.toLowerCase();
                    
                    // 1. Kit Integration
                    if (player != null && (lowerCommand.startsWith("kit give ") || lowerCommand.startsWith("playerkits give ") || lowerCommand.startsWith("playerkits2 give "))) {
                        // Extract kit name robustly
                        String trimmedCommand = command.trim();
                        String[] parts = trimmedCommand.split("\\s+");
                        if (parts.length >= 3) {
                            String kitName = parts[parts.length - 1]; // Assume kit name is the last part
                            if (kitName.equalsIgnoreCase(player.getName()) && parts.length >= 4) {
                                // If the last part is the player name (e.g. playerkits give <kit> <player>), the kit is the second-to-last
                                kitName = parts[parts.length - 2];
                            }
                            net.bharatmc.sync.integrations.KitIntegrationManager.KitResult kitResult = 
                                plugin.getKitIntegrationManager().giveKit(player, kitName);
                            
                            if (!kitResult.shouldFallback()) {
                                if (kitResult.isSuccess()) {
                                    logger.info("✅ DEEP INTEGRATION: " + kitResult.getMessage() + " | Job: " + job.getId());
                                    handleExecutionSuccess(job, command);
                                    return;
                                } else {
                                    // Handle Inventory Full case specially
                                    if (net.bharatmc.sync.integrations.KitIntegrationManager.INVENTORY_FULL_MSG.equals(kitResult.getMessage())) {
                                        logger.warning("⚠️ INVENTORY FULL: Player " + player.getName() + " cannot receive kit " + kitName + ". Caching locally.");
                                        
                                        // 1. Mark as Pending on backend (safety backup)
                                        if (job.getId() != null && !job.getId().startsWith("local_")) {
                                            apiClient.updateCommandStatus(job.getId(), "Pending", "Inventory full - waiting for space");
                                        }
                                        
                                        // 2. Cache locally so we don't need to poll the server for this specific job
                                        offlinePlayerJobs.put(job.getId(), new OfflinePlayerJob(job, System.currentTimeMillis()));
                                        
                                        // 3. Alert the player
                                        plugin.getMessageSender().sendMessage(player.getName(), "purchase.inventory_full");
                                        plugin.getMessageSender().sendTitle(player.getName(), 
                                            "<red><bold>INVENTORY FULL", 
                                            "<yellow>Clear space to receive your " + kitName + " kit!", 
                                            10, 60, 10);
                                        return;
                                    }

                                    logger.warning("❌ DEEP INTEGRATION FAILED: " + kitResult.getMessage() + " | Job: " + job.getId());
                                    handleExecutionFailure(job, command, kitResult.getMessage());
                                    return;
                                }
                            }
                        }
                    }

                    // 2. ExcellentCrates Integration
                    if (plugin.getExcellentCratesHook().isEnabled()) {
                        // Handle: crate give <player> <crate> [amount]
                        // Handle: excellentcrates give <player> <crate> [amount]
                        if (lowerCommand.startsWith("crate give ") || lowerCommand.startsWith("excellentcrates give ")) {
                            String[] parts = command.split("\\s+");
                            if (parts.length >= 4) {
                                String targetPlayer = parts[2];
                                String crateId = parts[3];
                                int amount = parts.length > 4 ? safeParseInt(parts[4], 1) : 1;

                                if (player != null && player.getName().equalsIgnoreCase(targetPlayer)) {
                                    int result = plugin.getExcellentCratesHook().giveCrate(player, crateId, amount);
                                    if (result == net.bharatmc.sync.hooks.ExcellentCratesHook.SUCCESS) {
                                        logger.info("✅ DEEP INTEGRATION (Crate): Delivered " + amount + "x " + crateId + " to " + targetPlayer);
                                        handleExecutionSuccess(job, command);
                                        return;
                                    } else if (result == net.bharatmc.sync.hooks.ExcellentCratesHook.INVENTORY_FULL) {
                                        logger.warning("⚠️ INVENTORY FULL: Player " + targetPlayer + " cannot receive crate " + crateId + ". Caching locally.");
                                        if (job.getId() != null && !job.getId().startsWith("local_")) {
                                            apiClient.updateCommandStatus(job.getId(), "Pending", "Inventory full - waiting for space");
                                        }
                                        offlinePlayerJobs.put(job.getId(), new OfflinePlayerJob(job, System.currentTimeMillis()));
                                        plugin.getMessageSender().sendMessage(targetPlayer, "purchase.inventory_full");
                                        plugin.getMessageSender().sendTitle(targetPlayer,
                                            "<red><bold>INVENTORY FULL",
                                            "<yellow>Clear space to receive your " + crateId + " crate!",
                                            10, 60, 10);
                                        return;
                                    }
                                    // FIX #6: If crate API returned FAIL for other reasons, fall through to dispatchCommand
                                } else {
                                    // FIX #6: Player offline - queue instead of falling through to dispatchCommand
                                    if (job.isForceExecute()) {
                                        logger.info("⚡ Force execute: Bypassing crate offline queue for " + targetPlayer);
                                    } else {
                                        logger.info("👤 Player " + targetPlayer + " offline for crate give - queuing locally");
                                        offlinePlayerJobs.put(job.getId(), new OfflinePlayerJob(job, System.currentTimeMillis()));
                                        if (job.getId() != null && !job.getId().startsWith("local_")) {
                                            apiClient.updateCommandStatus(job.getId(), "Pending", "Player offline - waiting for join");
                                        }
                                        return;
                                    }
                                }
                            }
                        }
                        
                        // Handle: crate key give <player> <key> [amount]
                        // Handle: excellentcrates key give <player> <key> [amount]
                        if (lowerCommand.startsWith("crate key give ") || lowerCommand.startsWith("excellentcrates key give ")) {
                            String[] parts = command.split("\\s+");
                            int playerIdx = 3;
                            // FIX #12: Proper bounds check before accessing array indices
                            if (parts.length >= playerIdx + 2) {
                                String targetPlayer = parts[playerIdx];
                                String keyId = parts[playerIdx + 1];
                                int amount = parts.length > playerIdx + 2 ? safeParseInt(parts[playerIdx + 2], 1) : 1;

                                // This method supports offline players via CrateUser balance!
                                int result = plugin.getExcellentCratesHook().giveKeyOffline(targetPlayer, keyId, amount);
                                if (result == net.bharatmc.sync.hooks.ExcellentCratesHook.SUCCESS) {
                                    logger.info("✅ DEEP INTEGRATION (Key): Delivered " + amount + "x " + keyId + " to " + targetPlayer);
                                    handleExecutionSuccess(job, command);
                                    return;
                                }
                            } else {
                                logger.warning("⚠️ Malformed crate key give command (not enough args): " + command);
                            }
                        }
                    }
                    // --- DEEP INTEGRATION END ---

                    // 3. BharatCore Native Item Delivery Integration
                    if (plugin.getBharatCoreHook().isEnabled()) {
                        // Intercept generic give commands (e.g., give {player} diamond_sword 1)
                        if (lowerCommand.startsWith("give ") || lowerCommand.startsWith("minecraft:give ") || lowerCommand.startsWith("bcgive ") || lowerCommand.startsWith("essentials:give ")) {
                            String[] parts = command.split("\\s+");
                            // format: give <player> <item> [amount]
                            if (parts.length >= 3) {
                                String targetPlayer = parts[1];
                                String material = parts[2];
                                int amount = parts.length > 3 ? safeParseInt(parts[3], 1) : 1;

                                if (player != null && player.getName().equalsIgnoreCase(targetPlayer)) {
                                    boolean success = plugin.getBharatCoreHook().giveItem(player, material, amount);
                                    if (success) {
                                        logger.info("✅ DEEP INTEGRATION (Item): Delivered " + amount + "x " + material + " to " + targetPlayer + " natively via BharatCore");
                                        handleExecutionSuccess(job, command);
                                        return;
                                    } else {
                                        logger.warning("⚠️ DEEP INTEGRATION FAILED (Item): Failed to give " + material + " to " + targetPlayer + " via BharatCore, falling back to command.");
                                    }
                                }
                            }
                        }
                    }

                    if (plugin.getConfigManager().isDebugMode()) {
                        logger.info("⚡ Executing command: " + command);
                    }

                    // Execute command with Console Output Interceptor
                    java.util.List<String> capturedMessages = new java.util.ArrayList<>();
                    org.bukkit.command.CommandSender realConsole = Bukkit.getConsoleSender();
                    
                    java.util.Set<Class<?>> interfaceSet = new java.util.HashSet<>();
                    Class<?> currentClass = realConsole.getClass();
                    while (currentClass != null) {
                        for (Class<?> iface : currentClass.getInterfaces()) {
                            interfaceSet.add(iface);
                            java.util.Queue<Class<?>> queue = new java.util.LinkedList<>();
                            queue.add(iface);
                            while (!queue.isEmpty()) {
                                Class<?> currentIface = queue.poll();
                                interfaceSet.add(currentIface);
                                queue.addAll(java.util.Arrays.asList(currentIface.getInterfaces()));
                            }
                        }
                        currentClass = currentClass.getSuperclass();
                    }
                    if (interfaceSet.isEmpty()) {
                        interfaceSet.add(org.bukkit.command.ConsoleCommandSender.class);
                    }
                    
                    org.bukkit.command.CommandSender interceptedConsole = (org.bukkit.command.CommandSender) java.lang.reflect.Proxy.newProxyInstance(
                        realConsole.getClass().getClassLoader(),
                        interfaceSet.toArray(new Class<?>[0]),
                        (proxy, method, args) -> {
                            if (method.getName().equals("sendMessage") && args != null && args.length > 0) {
                                Object messageArg = args[0];
                                String messageStr = messageArg != null ? messageArg.toString() : "";
                                String cleanMsg = org.bukkit.ChatColor.stripColor(messageStr);
                                if (cleanMsg != null && !cleanMsg.isEmpty()) {
                                    capturedMessages.add(cleanMsg);
                                }
                            }
                            return method.invoke(realConsole, args);
                        }
                    );

                    boolean success = Bukkit.dispatchCommand(interceptedConsole, command);

                    boolean hasPlayerError = false;
                    boolean hasHardError = false;
                    String capturedErrorMsg = "";

                    for (String msg : capturedMessages) {
                        if (msg == null) continue;
                        String lower = msg.toLowerCase();
                        
                        // Player-side errors (Inventory full, etc.)
                        if (lower.contains("inventory full") || lower.contains("no space") || lower.contains("inventory is full") || lower.contains("inventory out of space")) {
                            hasPlayerError = true;
                            capturedErrorMsg = msg;
                            break;
                        }
                        
                        // Hard errors
                        if (lower.contains("error") || lower.contains("fail") || lower.contains("not found") || 
                            lower.contains("invalid") || lower.contains("usage") || lower.contains("denied") || 
                            lower.contains("does not exist") || lower.contains("not online") ||
                            lower.contains("must be a player") || lower.contains("player only") ||
                            lower.contains("only players can") || lower.contains("console cannot") ||
                            lower.contains("requires.player") || lower.contains("player.not_found") ||
                            lower.contains("no entities") || lower.contains("no entity")) {
                            
                            // False positive protection
                            if (!lower.contains("successfully") && !lower.contains("given")) {
                                hasHardError = true;
                                capturedErrorMsg = msg;
                                break;
                            }
                        }
                    }

                    if (hasPlayerError) {
                        logger.warning("⚠️ PLAYER ERROR (Intercepted): " + capturedErrorMsg + " | Job: " + job.getId());
                        if (job.getId() != null && !job.getId().startsWith("local_")) {
                            apiClient.updateCommandStatus(job.getId(), "Pending", "Player side error: " + capturedErrorMsg);
                        }
                        offlinePlayerJobs.put(job.getId(), new OfflinePlayerJob(job, System.currentTimeMillis()));
                        if (player != null) {
                            plugin.getMessageSender().sendMessage(player.getName(), "purchase.inventory_full");
                            plugin.getMessageSender().sendTitle(player.getName(), 
                                "<red><bold>DELIVERY DELAYED", 
                                "<yellow>" + capturedErrorMsg, 
                                10, 60, 10);
                        }
                    } else if (hasHardError || !success) {
                        String finalError = hasHardError ? capturedErrorMsg : "Command returned false (internal plugin failure)";
                        logger.warning("❌ HARD ERROR (Intercepted): " + finalError + " | Job: " + job.getId());
                        handleExecutionFailure(job, command, finalError);
                    } else {
                        handleExecutionSuccess(job, command);
                    }

                } catch (Exception e) {
                    String errorMsg = e.getMessage() != null ? e.getMessage() : "Exception during async execution";
                    logger.severe("❌ Error executing command " + job.getId() + ": " + errorMsg);
                    apiClient.updateCommandStatus(job.getId(), "Failed", errorMsg);
                }
        }); // FIX #15: Lambda replaces anonymous BukkitRunnable
    }

    /**
     * Handle successful command execution
     */
    private void handleExecutionSuccess(CommandJob job, String command) {
        String jobId = job.getId();
        boolean isVote = isVoteCommand(job);
        String typePrefix = isVote ? "§b[Vote Command]§r " : "§6[Store Command]§r ";
        logger.info(typePrefix + "✅ SUCCESS | Job: " + jobId + " | Player: " + job.getPlayer() + " | Command: " + command);

        // Evict player's placeholder cache immediately when their command job is successfully executed
        try {
            if (plugin.getComprehensivePlaceholderExpansion() != null) {
                plugin.getComprehensivePlaceholderExpansion().clearCacheForPlayer(job.getPlayer());
            }
        } catch (Exception e) {
            if (plugin.getConfigManager().isDebugMode()) {
                logger.warning("⚠️ Error evicting placeholder cache for player " + job.getPlayer() + ": " + e.getMessage());
            }
        }

        if (jobId != null && !jobId.startsWith("local_")) {
            // Robust Redis confirmation to bypass HTTP API blocks
            plugin.getRedisSyncManager().sendDeliveryConfirmation(jobId, job.getPlayer(), "SUCCESS");
            
            apiClient.updateCommandStatus(jobId, "Completed", null).thenAccept(successUpdate -> {
                if (!successUpdate) {
                    logger.severe("❌ CRITICAL: Failed to update command " + jobId + " status to Completed via HTTP! (Redis will handle it)");
                }
            });
        }

        // FIX #3: Send success message ONLY ONCE per order/vote, keyed by timestamp for TTL eviction
        String successKey = buildSuccessMessageKey(job);
        boolean alreadySent = sentSuccessMessageKeys.putIfAbsent(successKey, System.currentTimeMillis()) != null;
        if (!alreadySent) {
            Player player = net.bharatmc.sync.util.PlayerUtil.getPlayerWithVariations(job.getPlayer());
            if (player != null) {
                java.util.Map<String, String> placeholders = new java.util.HashMap<>();
                // Use online player's name for proper casing
                String playerName = player.getName();
                placeholders.put("player", playerName);

                String packageName = job.getPackageName();
                if (packageName == null || packageName.isEmpty() || packageName.equalsIgnoreCase("null") || packageName.equalsIgnoreCase("none")) {
                    if (job.getMetadata() != null && !job.getMetadata().trim().startsWith("{") && !job.getMetadata().startsWith("amount:")) {
                        packageName = job.getMetadata();
                    } else {
                        packageName = "an item";
                    }
                }
                placeholders.put("bmc_package", packageName);

                // Extract amount from metadata if stored
                String amount = "N/A";
                if (job.getMetadata() != null && job.getMetadata().startsWith("amount:")) {
                    amount = job.getMetadata().substring(7); // Remove "amount:" prefix
                }
                placeholders.put("bmc_amount", amount);
                placeholders.put("amount", amount);

                placeholders.put("server", job.getServer());
                placeholders.put("time",
                        new java.text.SimpleDateFormat("HH:mm:ss").format(new java.util.Date()));

                // Use different message based on command metadata
                String messageKey = "purchase.success";

                // Check if this is a vote reward command by looking at source field first
                String metadata = job.getMetadata();
                boolean isVoteReward = false;

                if (job.getSource() != null && job.getSource().equalsIgnoreCase("vote")) {
                    isVoteReward = true;
                }

                if (!isVoteReward && metadata != null && !metadata.isEmpty()) {
                    isVoteReward = metadata.contains("vote_id") ||
                            metadata.contains("is_vote_command") ||
                            metadata.contains("vote_reward") ||
                            metadata.contains("\"type\":\"vote_reward");
                }

                if (isVoteReward) {
                    // Extract site name from metadata or package name
                    String siteName = "";

                    // Extract global daily vote count (IST midnight reset) if present
                    String globalDailyVotesStr = "";
                    try {
                        if (metadata != null && !metadata.isEmpty()
                                && metadata.trim().startsWith("{")) {
                            com.google.gson.JsonElement root = new com.google.gson.JsonParser().parse(metadata);
                            if (root != null && root.isJsonObject()) {
                                com.google.gson.JsonObject obj = root.getAsJsonObject();
                                if (obj.has("global_daily_votes")
                                        && !obj.get("global_daily_votes").isJsonNull()) {
                                    com.google.gson.JsonElement v = obj.get("global_daily_votes");
                                    if (v.isJsonPrimitive()) {
                                        globalDailyVotesStr = v.getAsString();
                                    } else {
                                        globalDailyVotesStr = v.toString();
                                    }
                                }
                            }
                        }
                    } catch (Exception ignored) {
                    }
                    if (globalDailyVotesStr == null || globalDailyVotesStr.isEmpty()) {
                        globalDailyVotesStr = "0";
                    }
                    placeholders.put("daily_votes", globalDailyVotesStr);
                    placeholders.put("votes_today", globalDailyVotesStr);

                    // FIX #11: Use the already-parsed JsonObject for site_name, not fragile string walking
                    if (metadata != null && metadata.trim().startsWith("{")) {
                        try {
                            com.google.gson.JsonObject metaObj = new com.google.gson.JsonParser().parse(metadata).getAsJsonObject();
                            if (metaObj.has("site_name") && !metaObj.get("site_name").isJsonNull()) {
                                siteName = metaObj.get("site_name").getAsString();
                            }
                        } catch (Exception ignored) { /* fall through to legacy extraction */ }
                    }

                    if (siteName.isEmpty() && metadata != null && metadata.contains("site_name:")) {
                        siteName = metadata.substring(metadata.indexOf("site_name:") + 10);
                        if (siteName.contains(";")) {
                            siteName = siteName.substring(0, siteName.indexOf(";"));
                        }
                    }

                    if (siteName.isEmpty() && packageName != null && !packageName.equals("None")) {
                        siteName = packageName;
                    }

                    if (siteName.isEmpty()) {
                        siteName = "a voting site";
                    }

                    placeholders.put("site", siteName);
                    messageKey = "bmc.vote.rewards.success";

                    try {
                        String title = plugin.getMessageManager()
                                .getMessageNoPrefix("bmc.vote.rewards.title", player, placeholders);
                        String subtitle = plugin.getMessageManager()
                                .getMessageNoPrefix("bmc.vote.rewards.subtitle", player, placeholders);
                        plugin.getMessageSender().sendTitle(player.getName(), title, subtitle, 10, 40,
                                10);
                    } catch (Exception e) {
                        logger.warning("⚠️ Failed to send vote rewards title/subtitle: " + e.getMessage());
                    }

                    // Broadcast vote announcement
                    try {
                        String broadcastMsg = plugin.getMessageManager()
                                .getMessageNoPrefix("bmc.vote.rewards.broadcast", null, placeholders);
                        if (broadcastMsg != null && !broadcastMsg.isEmpty()) {
                            plugin.getServer().getScheduler().runTask(plugin, () -> {
                                plugin.getMessageSender().broadcastMessage(broadcastMsg);
                            });
                            logger.info("📢 Broadcasted vote announcement for " + playerName + " on " + siteName);
                        }
                    } catch (Exception e) {
                        logger.warning("⚠️ Failed to broadcast vote announcement: " + e.getMessage());
                    }
                } else if (job.getSource() != null && job.getSource().equalsIgnoreCase("store")) {
                    // Global Broadcast for Store Purchases
                    String storeBroadcast = "&8[&6Store&8] &e" + playerName + " &ajust purchased &b" + packageName + " &aon the store! &7(Thanks for supporting us!)";
                    plugin.getRedisSyncManager().sendGlobalBroadcast(storeBroadcast);
                }

                if (job.getSource() != null && (job.getSource().equalsIgnoreCase("store") || job.getSource().equalsIgnoreCase("vote"))) {
                    plugin.getMessageSender().sendMessage(player.getName(), messageKey, placeholders);
                }
            }
        } else {
            logger.info("ℹ️ Skipping duplicate success message for key " + successKey + " (already sent)");
        }
    }

    /**
     * Handle failed command execution
     */
    private void handleExecutionFailure(CommandJob job, String command, String reason) {
        String jobId = job.getId();
        boolean isVote = isVoteCommand(job);
        String typePrefix = isVote ? "§b[Vote Command]§r " : "§6[Store Command]§r ";
        logger.warning(typePrefix + "❌ FAILED | Job: " + jobId + " | Player: " + job.getPlayer() + " | Reason: " + reason);
        logger.warning(typePrefix + "❌ Command was: " + command);

        if (jobId != null && !jobId.startsWith("local_")) {
            // Robust Redis confirmation to bypass HTTP API blocks
            plugin.getRedisSyncManager().sendDeliveryConfirmation(jobId, job.getPlayer(), "FAILED");
            
            apiClient.updateCommandStatus(jobId, "Failed", reason);
        }

        // Send error message to player
        Player player = net.bharatmc.sync.util.PlayerUtil.getPlayerWithVariations(job.getPlayer());
        if (player != null) {
            java.util.Map<String, String> placeholders = new java.util.HashMap<>();
            placeholders.put("player", job.getPlayer());
            placeholders.put("bmc_package", job.getPackageName() != null ? job.getPackageName() : "None");
            placeholders.put("bmc_reason", reason);

            plugin.getMessageSender().sendMessage(player.getName(), "purchase.failed", placeholders);
        }
    }

    /**
     * Executes a command string instantly for a specific player without tracking it via the backend database.
     * Useful for Vote Parties or in-game events that distribute rewards directly.
     * Caches the command locally if the player's inventory is full.
     */
    public void executeInstantCommandForPlayer(String commandTemplate, Player player, String source) {
        String jobId = "local_" + source + "_" + player.getName() + "_" + System.nanoTime();
        String filledCommand = commandTemplate.replace("{ign}", player.getName())
                                              .replace("{player}", player.getName())
                                              .replace("%player%", player.getName())
                                              .replace("{uuid}", player.getUniqueId().toString());
                                              
        CommandJob job = new CommandJob(
            jobId,
            player.getName(),
            plugin.getConfigManager().getServerName(),
            filledCommand,
            "Pending"
        );
        job.setSource(source);
        
        // Go straight to execution, bypassing regular queue processing
        executeCommand(job);
    }

    /**
     * Check pending commands for a specific player
     */
    // FIX #1: Use sync fetch (avoids blocking .get() on async thread pool)
    public void checkPendingCommandsForPlayer(String playerName) {
        plugin.getServer().getScheduler().runTaskAsynchronously(plugin, () -> {
            try {
                List<CommandJob> jobs = apiClient.fetchPendingCommandsSync(
                        plugin.getConfigManager().getServerName());

                for (CommandJob job : jobs) {
                    if (net.bharatmc.sync.util.PlayerUtil.isPlayerMatching(job.getPlayer(), playerName)) {
                        processCommandJob(job, true);
                    }
                }
            } catch (Exception e) {
                logger.severe("❌ Error checking pending commands for " + playerName + ": " + e.getMessage());
            }
        });
    }

    /**
     * Enhanced player join handling
     */
    public void onPlayerJoin(String playerName) {
        if (plugin.getConfigManager().isDebugMode()) {
            logger.info("👤 Player " + playerName + " joined, checking for queued jobs");
        }

        java.util.List<OfflinePlayerJob> jobsToExecute = new java.util.ArrayList<>();

        // Check for any queued jobs for this player (handling Bedrock dot variations seamlessly)
        java.util.Iterator<java.util.Map.Entry<String, OfflinePlayerJob>> iterator = offlinePlayerJobs.entrySet()
                .iterator();
        while (iterator.hasNext()) {
            java.util.Map.Entry<String, OfflinePlayerJob> entry = iterator.next();
            OfflinePlayerJob offlineJob = entry.getValue();
            if (offlineJob != null && net.bharatmc.sync.util.PlayerUtil.isPlayerMatching(offlineJob.getJob().getPlayer(), playerName)) {
                iterator.remove();
                jobsToExecute.add(offlineJob);
            }
        }

        if (!jobsToExecute.isEmpty()) {
            // Fast 2-second delay allows player chunks, inventory, and LuckPerms context to settle
            long delayTicks = 40L;
            
            logger.info("⏳ Found " + jobsToExecute.size() + " queued jobs for " + playerName + ". Delivering in " + (delayTicks/20) + " seconds...");
            
            // Delayed execution and message grouping
            plugin.getServer().getScheduler().runTaskLater(plugin, () -> {
                Player player = net.bharatmc.sync.util.PlayerUtil.getPlayerWithVariations(playerName);
                if (player != null && player.isOnline()) {
                    logger.info("✅ Executing " + jobsToExecute.size() + " queued jobs for " + playerName);
                    
                    int voteCount = 0;
                    int storeCount = 0;
                    
                    for (OfflinePlayerJob offlineJob : jobsToExecute) {
                        CommandJob job = offlineJob.getJob();
                        // Suppress individual success messages by pre-filling the TTL cache
                        String successKey = buildSuccessMessageKey(job);
                        sentSuccessMessageKeys.put(successKey, System.currentTimeMillis());
                        
                        processCommandJob(job, true);
                        
                        if (isVoteCommand(job)) {
                            voteCount++;
                        } else {
                            storeCount++;
                        }
                    }
                    
                    // Send group summary message
                    if (voteCount > 0) {
                        player.sendMessage(org.bukkit.ChatColor.translateAlternateColorCodes('&', 
                            "&8[&bVote&8] &aYou received &e" + voteCount + " &avote reward(s) while you were offline!"));
                    }
                    if (storeCount > 0) {
                        player.sendMessage(org.bukkit.ChatColor.translateAlternateColorCodes('&', 
                            "&8[&6Store&8] &aYou received &e" + storeCount + " &astore purchase(s) while you were offline!"));
                    }
                    
                } else {
                    // Player logged out before execution! Put them back in queue and increment retry count.
                    logger.info("💤 Player " + playerName + " logged out before delayed execution. Re-queuing " + jobsToExecute.size() + " jobs.");
                    for (OfflinePlayerJob offlineJob : jobsToExecute) {
                        offlineJob.incrementRetry();
                        offlinePlayerJobs.put(offlineJob.getJob().getId(), offlineJob);
                    }
                }
            }, delayTicks);
        }

        // Also check DB for any pending commands that arrived while offline (delayed by 2s)
        if (jobsToExecute.isEmpty()) {
            plugin.getServer().getScheduler().runTaskLaterAsynchronously(plugin, () ->
                checkPendingCommandsForPlayer(playerName), 40L);
        }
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
            if (net.bharatmc.sync.util.PlayerUtil.isPlayerMatching(job.getJob().getPlayer(), playerName)) {
                count++;
            }
        }
        return count;
    }

    /**
     * Inner class for offline player jobs
     */
    // FIX #17: Added retryCount so we can warn after multiple failures and expire gracefully
    private static class OfflinePlayerJob {
        private final CommandJob job;
        private final long queuedTime;
        private int retryCount = 0;

        public OfflinePlayerJob(CommandJob job, long queuedTime) {
            this.job = job;
            this.queuedTime = queuedTime;
        }

        public CommandJob getJob() { return job; }
        public long getQueuedTime() { return queuedTime; }
        public int getRetryCount() { return retryCount; }
        public void incrementRetry() { retryCount++; }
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
        int oldSize = lastProcessedJobs.size();

        // Remove old entries from lastProcessedJobs
        lastProcessedJobs.entrySet().removeIf(entry -> now - entry.getValue() > MAX_JOB_AGE);

        // FIX #3: TTL-based eviction for success keys — removes entries older than 24 hours
        // Prevents the full-clear replay bug where clearing the entire map re-enables duplicate messages
        long nowMs = now;
        sentSuccessMessageKeys.entrySet().removeIf(entry -> nowMs - entry.getValue() > SUCCESS_KEY_TTL);

        // FIX #18: Clear old offline reminders (5 mins TTL) to prevent permanent memory leaks
        recentReminders.entrySet().removeIf(entry -> nowMs - entry.getValue() > 300_000);

        int removedCount = oldSize - lastProcessedJobs.size();
        if (removedCount > 0) {
            logger.info("🧹 Cleaned up " + removedCount + " old processed jobs");
        }
    }

    /**
     * Clean up old offline player jobs
     */
    private void cleanupOldOfflineJobs() {
        long now = System.currentTimeMillis();

        // Remove old offline jobs - collect jobs to remove first to avoid modifying map
        // during iteration
        java.util.List<String> jobsToRemove = new java.util.ArrayList<>();
        for (java.util.Map.Entry<String, OfflinePlayerJob> entry : offlinePlayerJobs.entrySet()) {
            OfflinePlayerJob job = entry.getValue();
            if (job != null && (now - job.getQueuedTime() > MAX_OFFLINE_JOB_AGE)) {
                jobsToRemove.add(entry.getKey());
            }
        }

        // Remove jobs and mark as failed
        for (String jobId : jobsToRemove) {
            OfflinePlayerJob job = offlinePlayerJobs.remove(jobId);
            if (job != null) {
                    apiClient.updateCommandStatus(job.getJob().getId(), "Failed",
                            "Job expired - player offline too long");
            }
        }

        int removedCount = jobsToRemove.size();
        if (removedCount > 0) {
            logger.info("🧹 Cleaned up " + removedCount + " expired offline jobs");
        }
    }

    /**
     * Force cleanup of all maps
     */
    public void forceCleanup() {
        cleanupOldJobs();
        cleanupOldOfflineJobs();
        logger.info("🧹 Forced cleanup completed");
    }

    /**
     * Get memory usage statistics
     */
    public String getMemoryStats() {
        return String.format("Processed Jobs: %d, Offline Jobs: %d",
                lastProcessedJobs.size(), offlinePlayerJobs.size());
    }

    /**
     * Sanitize the final command to prevent command injection
     */
    private String sanitizeCommand(String command) {
        if (command == null || command.trim().isEmpty()) {
            return "";
        }

        // Remove any potential command injection attempts that may have been introduced
        // Remove newlines and carriage returns
        String sanitized = command.replaceAll("[\\r\\n]", "");

        // Remove multiple consecutive command separators (safety measure)
        sanitized = sanitized.replaceAll("[;&|]+", "");

        // Remove backticks (can be used for command substitution)
        sanitized = sanitized.replaceAll("`", "");

        // Limit command length to prevent extremely long commands
        if (sanitized.length() > 1000) {
            logger.warning("⚠️ Command truncated due to excessive length: " + sanitized.length() + " chars");
            sanitized = sanitized.substring(0, 1000);
        }

        return sanitized.trim();
    }

    /**
     * Sanitize player name to prevent command injection
     */
    private String sanitizePlayerName(String playerName) {
        if (playerName == null || playerName.trim().isEmpty()) {
            return "UnknownPlayer";
        }

        // Remove or escape dangerous characters that could be used for command
        // injection
        String sanitized = playerName.trim()
                .replaceAll("[;&|`$\\\\]", "") // Remove command separators and shell characters
                .replaceAll("[\"'`]", "") // Remove quotes that could break command syntax
                .replaceAll("\\s+", "_"); // Replace spaces with underscores

        // Ensure the name is not empty after sanitization
        if (sanitized.isEmpty()) {
            return "UnknownPlayer";
        }

        // Limit length to prevent extremely long names (allow up to 32 chars for Bedrock gamertags with dot prefix)
        int maxLength = sanitized.startsWith(".") ? 32 : 16;
        if (sanitized.length() > maxLength) {
            sanitized = sanitized.substring(0, maxLength);
        }

        // Log if sanitization changed the name
        if (!sanitized.equals(playerName)) {
            logger.warning("⚠️ Player name sanitized: '" + playerName + "' -> '" + sanitized + "'");
        }

        return sanitized;
    }

    /** FIX #12: Safe integer parsing — never throws on malformed input */
    private int safeParseInt(String value, int defaultValue) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            logger.warning("⚠️ Could not parse integer '" + value + "', using default " + defaultValue);
            return defaultValue;
        }
    }

    /**
     * Shutdown the job manager
     */
    public void shutdown() {
        // FIX #4: Mark as Pending on shutdown (not Failed!) so jobs are retried after restart
        for (OfflinePlayerJob job : offlinePlayerJobs.values()) {
            apiClient.updateCommandStatus(job.getJob().getId(), "Pending", "Plugin restarting - will retry");
        }

        lastProcessedJobs.clear();
        sentSuccessMessageKeys.clear();
        offlinePlayerJobs.clear();
        logger.info("🔄 Command job manager shutdown");
    }

    private String buildSuccessMessageKey(CommandJob job) {
        String rawPlayer = job.getPlayer();
        String player = rawPlayer != null ? net.bharatmc.sync.util.PlayerUtil.getBareName(rawPlayer).toLowerCase() : "";

        String orderId = job.getOrderId();
        if (orderId != null && !orderId.isEmpty()) {
            return "order:" + orderId + ":" + player;
        }

        String voteId = extractVoteId(job.getMetadata());
        if (voteId != null && !voteId.isEmpty()) {
            return "vote:" + voteId + ":" + player;
        }

        // Fallback: per job id
        return "job:" + job.getId() + ":" + player;
    }

    private String extractVoteId(String metadata) {
        if (metadata == null || metadata.isEmpty()) {
            return null;
        }

        // Common formats we may store:
        // - "vote_id:123"
        // - "...vote_id\":123..." (json-ish)
        int idx = metadata.indexOf("vote_id");
        if (idx < 0) {
            return null;
        }

        // Find the first digit after vote_id
        for (int i = idx; i < metadata.length(); i++) {
            char c = metadata.charAt(i);
            if (c >= '0' && c <= '9') {
                int j = i;
                while (j < metadata.length()) {
                    char cj = metadata.charAt(j);
                    if (cj < '0' || cj > '9') {
                        break;
                    }
                    j++;
                }
                return metadata.substring(i, j);
            }
        }

        return null;
    }
}
