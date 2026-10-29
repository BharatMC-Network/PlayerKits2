package com.bharatmc.login.embedded;

import com.bharatmc.login.BharatLogin;
import com.bharatmc.login.BharatLogin.ConnectionContext;
import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.api.proxy.server.RegisteredServer;
import com.velocitypowered.api.scheduler.ScheduledTask;
import io.netty.buffer.ByteBuf;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/**
 * Coordinates between the high-level BharatLogin business state and the low-level in-process
 * Netty EmbeddedAuthSession.
 *
 * Threading model:
 * - Netty callbacks invoke attachSession / detachSession / onPlayReady on Netty event-loop threads.
 * - Coordinator delegates state queries and transitions to BharatLogin and ProxyServer schedulers.
 * - Database and Redis operations must NEVER run directly on Netty event-loop threads.
 */
public class EmbeddedAuthCoordinator {
    private static final Logger LOGGER = LoggerFactory.getLogger(EmbeddedAuthCoordinator.class);

    private final BharatLogin plugin;
    private final EmbeddedAuthServer server;

    public enum PlayerLifecycleState {
        AUTHENTICATING,
        WAITING,
        CONNECTING,
        RELEASED,
        DISCONNECTED
    }

    /**
     * Authoritative per-player lifecycle state machine.
     */
    private final Map<UUID, java.util.concurrent.atomic.AtomicReference<PlayerLifecycleState>> playerStates = new ConcurrentHashMap<>();

    private final Map<UUID, EmbeddedAuthSession> sessionsByUuid = new ConcurrentHashMap<>();
    private final Set<UUID> waitingPlayers = ConcurrentHashMap.newKeySet();
    private final Map<UUID, ScheduledTask> waitingTasks = new ConcurrentHashMap<>();
    private final Map<UUID, ScheduledTask> authTimeoutTasks = new ConcurrentHashMap<>();
    private final Set<UUID> pendingRedirects = ConcurrentHashMap.newKeySet();
    private final Map<UUID, AtomicInteger> waitingAttempts = new ConcurrentHashMap<>();
    private final Map<UUID, Long> sessionGenerations = new ConcurrentHashMap<>();

    public EmbeddedAuthCoordinator(BharatLogin plugin, EmbeddedAuthServer server) {
        this.plugin = plugin;
        this.server = server;
    }

    public BharatLogin getPlugin() {
        return plugin;
    }

    public EmbeddedAuthServer getServer() {
        return server;
    }

    // ─────────────────────────────────────────────────────────────────────────────
    // A & B: Session & Player Association
    // ─────────────────────────────────────────────────────────────────────────────

    /**
     * Attaches an active EmbeddedAuthSession once Velocity forwarding has completed.
     * Handles session replacement if a stale session existed for the same UUID.
     *
     * @param session the incoming Netty session
     */
    public void attachSession(EmbeddedAuthSession session) {
        if (session == null || session.getUuid() == null) {
            return;
        }

        UUID uuid = session.getUuid();
        playerStates.put(uuid, new AtomicReference<>(PlayerLifecycleState.AUTHENTICATING));
        waitingAttempts.remove(uuid);

        ConnectionContext ctx = plugin.getConnectionContext(uuid);
        long gen = (ctx != null) ? ctx.generation() : System.currentTimeMillis();
        sessionGenerations.put(uuid, gen);

        EmbeddedAuthSession oldSession = sessionsByUuid.put(uuid, session);
        if (oldSession != null && oldSession != session) {
            LOGGER.info("[EmbeddedAuthCoordinator] Stale embedded session replaced for UUID {}", uuid);
            try {
                if (oldSession.getChannel().isActive()) {
                    oldSession.getChannel().close();
                }
            } catch (Exception ignored) {}
        }

        LOGGER.debug("[EmbeddedAuthCoordinator] Attached embedded session for {} ({}) gen={}", session.getUsername(), uuid, gen);
    }

    /**
     * Detaches an EmbeddedAuthSession when its Netty channel closes.
     * Idempotent: only removes if the passed session is the current active session.
     *
     * @param session the disconnecting session
     */
    public void detachSession(EmbeddedAuthSession session) {
        if (session == null || session.getUuid() == null) {
            return;
        }

        UUID uuid = session.getUuid();
        boolean removed = sessionsByUuid.remove(uuid, session);
        if (removed) {
            LOGGER.debug("[EmbeddedAuthCoordinator] Detached session for {} ({})", session.getUsername(), uuid);
            cleanupWaiting(uuid);
        }
    }

    /**
     * Resolves the embedded session for a given UUID.
     */
    public Optional<EmbeddedAuthSession> getSession(UUID uuid) {
        return Optional.ofNullable(uuid != null ? sessionsByUuid.get(uuid) : null);
    }

    /**
     * Resolves the corresponding active Velocity Player for an embedded session.
     * Uses ONLY the public Velocity API without reflection.
     */
    public Optional<Player> resolvePlayer(EmbeddedAuthSession session) {
        if (session == null || plugin.getServer() == null) {
            return Optional.empty();
        }
        if (session.getUuid() != null) {
            Optional<Player> byUuid = plugin.getServer().getPlayer(session.getUuid()).map(p -> (Player) p);
            if (byUuid.isPresent()) {
                return byUuid;
            }
        }
        if (session.getUsername() != null && !session.getUsername().isEmpty()) {
            return plugin.getServer().getPlayer(session.getUsername()).map(p -> (Player) p);
        }
        return Optional.empty();
    }

    /**
     * Checks if a player currently has an active session on the embedded limbo server.
     */
    public boolean isInLimbo(UUID uuid) {
        return uuid != null && sessionsByUuid.containsKey(uuid);
    }

    /**
     * Checks if a player is in the authenticated waiting loop.
     */
    public boolean isWaiting(UUID uuid) {
        return uuid != null && waitingPlayers.contains(uuid);
    }

    // ─────────────────────────────────────────────────────────────────────────────
    // C & D: Authentication State & Messaging Bridge
    // ─────────────────────────────────────────────────────────────────────────────

    /**
     * Invoked when an EmbeddedAuthSession completes configuration and physically enters PLAY state.
     * Dispatches auth prompts or initiates waiting loop according to the existing ConnectionContext.
     */
    public void onPlayReady(EmbeddedAuthSession session) {
        if (session == null || session.getUuid() == null) {
            return;
        }

        UUID uuid = session.getUuid();
        Optional<Player> optPlayer = resolvePlayer(session);
        if (optPlayer.isEmpty()) {
            LOGGER.debug("[EmbeddedAuthCoordinator] onPlayReady: Player {} not yet resolved in Velocity", uuid);
            return;
        }

        Player player = optPlayer.get();
        boolean authenticated = player.isOnlineMode() || isAuthenticated(player);

        if (authenticated) {
            RegisteredServer initialServer = plugin.findInitialServer();
            if (initialServer != null) {
                releaseAndRedirect(player, initialServer);
            } else {
                // If lobby servers are temporarily starting up / busy, enter the waiting queue instead of kicking immediately
                LOGGER.info("[EmbeddedAuthCoordinator] Authenticated player {} joined while lobbies are unavailable. Entering waiting loop.", player.getUsername());
                transitionToWaiting(player);
            }
        } else {
            // Schedule auth timeout countdown & kick task according to config
            int authTimeoutSeconds = 60;
            try {
                java.util.Map<String, Object> sec = plugin.getMap(plugin.getConfig(), "security");
                if (sec != null && sec.containsKey("auth-timeout")) {
                    authTimeoutSeconds = ((Number) sec.get("auth-timeout")).intValue();
                }
            } catch (Exception ignored) {}

            final int finalTimeout = Math.max(authTimeoutSeconds, 10);

            // Schedule per-second auth countdown with on-screen actionbar timer
            java.util.concurrent.atomic.AtomicInteger remainingSeconds = new java.util.concurrent.atomic.AtomicInteger(finalTimeout);
            ScheduledTask timeoutTask = plugin.getServer().getScheduler().buildTask(plugin, () -> {
                if (!player.isActive() || !isInLimbo(uuid)) {
                    cancelAuthTimeout(uuid);
                    return;
                }
                if (isAuthenticated(player)) {
                    cancelAuthTimeout(uuid);
                    sendActionBar(player, "<gradient:#00C9FF:#92FE9D>✔ Authenticated! Connecting...</gradient>");
                    return;
                }
                int left = remainingSeconds.getAndDecrement();
                if (left <= 0) {
                    LOGGER.info("[EmbeddedAuthCoordinator] Player {} timed out waiting to authenticate ({}s). Disconnecting.", player.getUsername(), finalTimeout);
                    cancelAuthTimeout(uuid);
                    player.disconnect(com.bharatmc.login.util.AuthUtils.color(
                            "<gradient:#FF416C:#FF4B2B>✕ AUTHENTICATION TIMED OUT</gradient>\n\n"
                                    + "<gray>You failed to log in or register within " + finalTimeout + " seconds.</gray>\n"
                                    + "<dark_gray>Please reconnect and try again.</dark_gray>"));
                    return;
                }

                // Send live on-screen actionbar timer
                String timerColor = left <= 10 ? "#FF4B2B" : (left <= 25 ? "#FFAA00" : "#00E5FF");
                sendActionBar(player, "<dark_gray>⌛</dark_gray> <gray>Time Remaining:</gray> <" + timerColor + "><bold>" + left + "s</bold></" + timerColor + "> <dark_gray>•</dark_gray> <gray>Please authenticate</gray>");
            }).repeat(1, TimeUnit.SECONDS).schedule();

            ScheduledTask oldTimeout = authTimeoutTasks.put(uuid, timeoutTask);
            if (oldTimeout != null) {
                oldTimeout.cancel();
            }

            // Unauthenticated: prompt for /login or /register asynchronously
            plugin.getServer().getScheduler().buildTask(plugin, () -> {
                if (!player.isActive() || !isInLimbo(uuid)) return;
                try {
                    boolean registered = plugin.getDatabaseManager().isRegistered(player.getUsername());
                    boolean has2fa = plugin.getDatabaseManager().has2FA(player.getUsername());

                    session.setCachedAuthDetails(registered, has2fa);

                    if (registered) {
                        if (has2fa) {
                            session.updatePresentation(com.bharatmc.login.embedded.presentation.AuthPresentationManager.AuthState.TWO_FACTOR);
                            sendMessage(player, "<gradient:#00C9FF:#92FE9D>✦ BHARAT</gradient> <dark_gray>»</dark_gray> <gray>2FA is enabled. Type</gray> <gradient:#00C9FF:#92FE9D>/login <password> <2fa-code></gradient> <gray>to continue (" + finalTimeout + "s remaining).</gray>");
                        } else {
                            session.updatePresentation(com.bharatmc.login.embedded.presentation.AuthPresentationManager.AuthState.LOGIN);
                            sendMessage(player, "<gradient:#00C9FF:#92FE9D>✦ BHARAT</gradient> <dark_gray>»</dark_gray> <gray>Welcome back! Type</gray> <gradient:#00C9FF:#92FE9D>/login <password></gradient> <gray>to continue (" + finalTimeout + "s remaining).</gray>");
                        }
                    } else {
                        session.updatePresentation(com.bharatmc.login.embedded.presentation.AuthPresentationManager.AuthState.REGISTER);
                        sendMessage(player, "<gradient:#00C9FF:#92FE9D>✦ BHARAT</gradient> <dark_gray>»</dark_gray> <gray>First time here! Type</gray> <gradient:#00C9FF:#92FE9D>/register <password> <password></gradient> <gray>to create an account (" + finalTimeout + "s remaining).</gray>");
                    }
                    sendMessage(player, "<dark_gray>⚡</dark_gray> <gray>Shortcuts:</gray> <yellow><bold>[Q]</bold> Website</yellow> <dark_gray>•</dark_gray> <blue><bold>[F]</bold> Discord</blue> <dark_gray>•</dark_gray> <aqua><bold>[Shift]</bold> Help Book</aqua>");
                } catch (Exception e) {
                    LOGGER.warn("[EmbeddedAuthCoordinator] Error displaying auth prompt: {}", e.getMessage());
                }
            }).schedule();
        }
    }

    /**
     * Checks if a player is authenticated using the authoritative BharatLogin state.
     */
    public boolean isAuthenticated(Player player) {
        if (player == null || plugin == null) return false;
        try {
            return plugin.isAuthenticated(player);
        } catch (Throwable t) {
            return false;
        }
    }

    /**
     * Marks a player as authenticated.
     */
    public void markAuthenticated(Player player) {
        // BharatLogin authoritative session state is tracked via plugin.isAuthenticated(player)
    }

    /**
     * Sends a system chat packet to the player via the embedded Netty channel.
     *
     * @param player the target player
     * @param miniMessageText formatted text (rendered via AuthUtils)
     */
    public void sendMessage(Player player, String miniMessageText) {
        if (player == null) return;
        EmbeddedAuthSession session = sessionsByUuid.get(player.getUniqueId());
        net.kyori.adventure.text.Component component = com.bharatmc.login.util.AuthUtils.color(miniMessageText);
        if (session != null && session.getChannel().isActive() && session.getState() == EmbeddedAuthSession.State.PLAY) {
            com.velocitypowered.proxy.protocol.MinecraftPacket packet =
                    EmbeddedAuthPacketCodec.createSystemChatPacket(session.getProtocolVersion(), component);
            session.getChannel().writeAndFlush(packet);
        } else {
            player.sendMessage(component);
        }
    }

    /**
     * Sends an action bar packet to the player via the embedded Netty channel.
     *
     * @param player the target player
     * @param miniMessageText formatted text (rendered via AuthUtils)
     */
    public void sendActionBar(Player player, String miniMessageText) {
        if (player == null) return;
        EmbeddedAuthSession session = sessionsByUuid.get(player.getUniqueId());
        net.kyori.adventure.text.Component component = com.bharatmc.login.util.AuthUtils.color(miniMessageText);
        if (session != null && session.getChannel().isActive() && session.getState() == EmbeddedAuthSession.State.PLAY) {
            com.velocitypowered.proxy.protocol.MinecraftPacket packet =
                    EmbeddedAuthPacketCodec.createActionBarPacket(session.getProtocolVersion(), component);
            session.getChannel().writeAndFlush(packet);
        } else {
            player.sendActionBar(component);
        }
    }

    // ─────────────────────────────────────────────────────────────────────────────
    // E: Backend Transfer & Waiting Loop
    // ─────────────────────────────────────────────────────────────────────────────

    public PlayerLifecycleState getLifecycleState(UUID uuid) {
        if (uuid == null) return PlayerLifecycleState.DISCONNECTED;
        AtomicReference<PlayerLifecycleState> ref = playerStates.get(uuid);
        return ref != null ? ref.get() : PlayerLifecycleState.AUTHENTICATING;
    }

    /**
     * Transitions an authenticated player into the waiting loop while candidate backend servers are offline.
     * Strictly idempotent: if the player is already WAITING, no duplicate task is scheduled.
     */
    public void transitionToWaiting(Player player) {
        if (player == null || !player.isActive()) return;
        UUID uuid = player.getUniqueId();
        cancelAuthTimeout(uuid);

        AtomicReference<PlayerLifecycleState> stateRef = playerStates.computeIfAbsent(
                uuid, k -> new AtomicReference<>(PlayerLifecycleState.AUTHENTICATING));

        // Atomic transition check: allow entering WAITING from AUTHENTICATING or CONNECTING (on connection failure)
        boolean stateChanged = false;
        while (true) {
            PlayerLifecycleState current = stateRef.get();
            if (current == PlayerLifecycleState.WAITING) {
                LOGGER.debug("[EmbeddedAuthCoordinator] Player {} is already in WAITING state. Thread={}",
                        player.getUsername(), Thread.currentThread().getName());
                break;
            }
            if (current == PlayerLifecycleState.RELEASED || current == PlayerLifecycleState.DISCONNECTED) {
                LOGGER.debug("[EmbeddedAuthCoordinator] Player {} in terminal state {}. Ignoring transitionToWaiting.",
                        player.getUsername(), current);
                return;
            }
            if (stateRef.compareAndSet(current, PlayerLifecycleState.WAITING)) {
                LOGGER.info("[EmbeddedAuthCoordinator] [StateTransition] uuid={} username={} from={} to=WAITING thread={} time={}",
                        uuid, player.getUsername(), current, Thread.currentThread().getName(), System.currentTimeMillis());
                stateChanged = true;
                break;
            }
        }

        if (!isAuthenticated(player)) {
            LOGGER.warn("[EmbeddedAuthCoordinator] Blocked unauthenticated transitionToWaiting for {}", player.getUsername());
            stateRef.set(PlayerLifecycleState.AUTHENTICATING);
            return;
        }

        waitingPlayers.add(uuid);

        if (waitingTasks.containsKey(uuid)) {
            LOGGER.debug("[EmbeddedAuthCoordinator] Waiting task already running for {}. Skipping rescheduling.", player.getUsername());
            return;
        }

        sendMessage(player, "<gradient:#00C9FF:#92FE9D>✦ BHARAT</gradient> <dark_gray>»</dark_gray> <gray>Lobbies are currently starting up... Please hold on!</gray>");

        // Bounded waiting loop: persistent attempt counter across connection failures
        AtomicInteger attempts = waitingAttempts.computeIfAbsent(uuid, k -> new AtomicInteger(0));
        final int maxAttempts = 18;

        ScheduledTask task = plugin.getServer().getScheduler().buildTask(plugin, () -> {
            PlayerLifecycleState st = stateRef.get();
            if (!player.isActive() || (st != PlayerLifecycleState.WAITING && st != PlayerLifecycleState.CONNECTING) || !waitingPlayers.contains(uuid)) {
                cleanupWaiting(uuid);
                return;
            }

            if (st == PlayerLifecycleState.CONNECTING || pendingRedirects.contains(uuid)) {
                return;
            }

            int count = attempts.incrementAndGet();
            LOGGER.debug("[EmbeddedAuthCoordinator] [RetryTick] uuid={} username={} attempt={}/{} thread={}",
                    uuid, player.getUsername(), count, maxAttempts, Thread.currentThread().getName());

            if (count > maxAttempts) {
                cleanupWaiting(uuid);
                stateRef.set(PlayerLifecycleState.DISCONNECTED);
                player.disconnect(com.bharatmc.login.util.AuthUtils.color(
                        "<gradient:#FF416C:#FF4B2B>✕ BACKEND UNAVAILABLE</gradient>\n\n"
                                + "<gray>No lobby or game server became available after waiting.</gray>\n"
                                + "<dark_gray>Please try reconnecting later.</dark_gray>"));
                return;
            }

            sendMessage(player, "<gradient:#00C9FF:#92FE9D>✦ BHARAT</gradient> <dark_gray>»</dark_gray> <gray>Waiting for network sync... (" + count + "/" + maxAttempts + ")</gray>");

            RegisteredServer target = plugin.findInitialServer();
            if (target != null && plugin.isServerOnline(target)) {
                releaseAndRedirect(player, target);
            }
        }).delay(5, TimeUnit.SECONDS).repeat(10, TimeUnit.SECONDS).schedule();

        ScheduledTask oldTask = waitingTasks.put(uuid, task);
        if (oldTask != null && oldTask != task) {
            oldTask.cancel();
        }
    }

    /**
     * Releases an authenticated player from the embedded limbo server and transfers them to a backend server.
     * Uses ONLY the public Velocity Player.createConnectionRequest(...) API without reflection.
     * Atomically transitions from WAITING -> CONNECTING -> RELEASED.
     */
    public void releaseAndRedirect(Player player, RegisteredServer targetServer) {
        if (player == null || !player.isActive()) {
            return;
        }

        UUID uuid = player.getUniqueId();
        AtomicReference<PlayerLifecycleState> stateRef = playerStates.computeIfAbsent(
                uuid, k -> new AtomicReference<>(PlayerLifecycleState.AUTHENTICATING));

        // Atomic CAS: Only one thread can transition from WAITING/AUTHENTICATING -> CONNECTING
        while (true) {
            PlayerLifecycleState current = stateRef.get();
            if (current == PlayerLifecycleState.CONNECTING) {
                LOGGER.debug("[EmbeddedAuthCoordinator] Player {} is already CONNECTING. Ignoring duplicate release request.", player.getUsername());
                return;
            }
            if (current == PlayerLifecycleState.RELEASED || current == PlayerLifecycleState.DISCONNECTED) {
                LOGGER.debug("[EmbeddedAuthCoordinator] Player {} is already in terminal state {}. Ignoring release.", player.getUsername(), current);
                return;
            }
            if (stateRef.compareAndSet(current, PlayerLifecycleState.CONNECTING)) {
                LOGGER.info("[EmbeddedAuthCoordinator] [StateTransition] uuid={} username={} from={} to=CONNECTING target='{}' thread={} time={}",
                        uuid, player.getUsername(), current, targetServer != null ? targetServer.getServerInfo().getName() : "null",
                        Thread.currentThread().getName(), System.currentTimeMillis());
                break;
            }
        }

        if (!isAuthenticated(player)) {
            LOGGER.warn("[EmbeddedAuthCoordinator] Blocked unauthenticated releaseAndRedirect for {}", player.getUsername());
            stateRef.set(PlayerLifecycleState.DISCONNECTED);
            pendingRedirects.remove(uuid);
            cleanup(player);
            player.disconnect(com.bharatmc.login.util.AuthUtils.color(
                    "<gradient:#FF416C:#FF4B2B>✕ AUTHENTICATION REQUIRED</gradient>\n\n<gray>You must authenticate before connecting to backend servers.</gray>"));
            return;
        }

        if (pendingRedirects.contains(uuid)) {
            return;
        }
        pendingRedirects.add(uuid);

        long capturedGen = sessionGenerations.getOrDefault(uuid, 0L);

        sendMessage(player, "<gradient:#00C9FF:#92FE9D>✦ BHARAT</gradient> <dark_gray>»</dark_gray> <gray>Connecting you to </gray><yellow>" + (targetServer != null ? targetServer.getServerInfo().getName() : "lobby") + "</yellow><gray>...</gray>");

        if (targetServer != null) {
            LOGGER.info("[EmbeddedAuthCoordinator] Initiating backend transfer for {} to '{}'", player.getUsername(), targetServer.getServerInfo().getName());
            player.createConnectionRequest(targetServer).connect().thenAccept(result -> {
                pendingRedirects.remove(uuid);

                // Reject stale async callbacks if player reconnected or session changed
                long currentGen = sessionGenerations.getOrDefault(uuid, 0L);
                if (capturedGen != currentGen) {
                    LOGGER.warn("[EmbeddedAuthCoordinator] Ignoring connection result for {} due to session generation mismatch (captured={}, current={})",
                            player.getUsername(), capturedGen, currentGen);
                    return;
                }

                if (result.isSuccessful()) {
                    boolean released = stateRef.compareAndSet(PlayerLifecycleState.CONNECTING, PlayerLifecycleState.RELEASED);
                    LOGGER.info("[EmbeddedAuthCoordinator] [StateTransition] uuid={} username={} to=RELEASED (casSuccess={}) transferred to '{}'",
                            uuid, player.getUsername(), released, targetServer.getServerInfo().getName());
                    cleanupWaiting(uuid);
                    waitingAttempts.remove(uuid);
                    // Embedded session channel will close naturally via Velocity backend switch
                } else {
                    LOGGER.warn("[EmbeddedAuthCoordinator] Failed to transfer {} to '{}': {}", player.getUsername(), targetServer.getServerInfo().getName(), result.getReasonComponent().orElse(null));
                    if (player.isActive()) {
                        cleanupWaiting(uuid);
                        stateRef.set(PlayerLifecycleState.DISCONNECTED);
                        player.disconnect(result.getReasonComponent().orElse(com.bharatmc.login.util.AuthUtils.color(
                                "<gradient:#FF416C:#FF4B2B>✕ CONNECTION FAILED</gradient>\n\n"
                                        + "<gray>Could not connect to target server: " + targetServer.getServerInfo().getName() + "</gray>\n"
                                        + "<dark_gray>Please try reconnecting.</dark_gray>")));
                    }
                }
            }).exceptionally(ex -> {
                pendingRedirects.remove(uuid);

                long currentGen = sessionGenerations.getOrDefault(uuid, 0L);
                if (capturedGen != currentGen) {
                    LOGGER.warn("[EmbeddedAuthCoordinator] Ignoring connection exception for {} due to generation mismatch", player.getUsername());
                    return null;
                }

                LOGGER.error("[EmbeddedAuthCoordinator] Exception transferring {} to '{}': {}", player.getUsername(), targetServer.getServerInfo().getName(), ex.getMessage());
                if (player.isActive()) {
                    cleanupWaiting(uuid);
                    stateRef.set(PlayerLifecycleState.DISCONNECTED);
                    player.disconnect(com.bharatmc.login.util.AuthUtils.color(
                            "<gradient:#FF416C:#FF4B2B>✕ CONNECTION FAILED</gradient>\n\n"
                                    + "<gray>Could not establish connection to target server.</gray>\n"
                                    + "<dark_gray>Please try reconnecting later.</dark_gray>"));
                }
                return null;
            });
        }
    }

    // ─────────────────────────────────────────────────────────────────────────────
    // G: Cleanup & Teardown
    // ─────────────────────────────────────────────────────────────────────────────

    public void cancelAuthTimeout(UUID uuid) {
        if (uuid == null) return;
        ScheduledTask task = authTimeoutTasks.remove(uuid);
        if (task != null) {
            task.cancel();
        }
    }

    public void cleanup(Player player) {
        if (player == null) return;
        UUID uuid = player.getUniqueId();
        AtomicReference<PlayerLifecycleState> stateRef = playerStates.get(uuid);
        if (stateRef != null) {
            stateRef.set(PlayerLifecycleState.DISCONNECTED);
        }
        cancelAuthTimeout(uuid);
        cleanupWaiting(uuid);
        waitingAttempts.remove(uuid);
        sessionGenerations.remove(uuid);
        pendingRedirects.remove(uuid);
        EmbeddedAuthSession session = sessionsByUuid.remove(uuid);
        if (session != null) {
            try {
                if (session.getChannel().isActive()) {
                    session.getChannel().close();
                }
            } catch (Exception ignored) {}
        }
    }

    public void cleanupWaiting(UUID uuid) {
        if (uuid == null) return;
        cancelAuthTimeout(uuid);
        waitingPlayers.remove(uuid);
        ScheduledTask task = waitingTasks.remove(uuid);
        if (task != null) {
            task.cancel();
        }
    }

    public void shutdown() {
        for (ScheduledTask task : authTimeoutTasks.values()) {
            if (task != null) {
                try { task.cancel(); } catch (Exception ignored) {}
            }
        }
        authTimeoutTasks.clear();
        for (ScheduledTask task : waitingTasks.values()) {
            if (task != null) {
                try { task.cancel(); } catch (Exception ignored) {}
            }
        }
        waitingTasks.clear();
        waitingPlayers.clear();
        pendingRedirects.clear();

        for (EmbeddedAuthSession session : sessionsByUuid.values()) {
            try {
                if (session.getChannel().isActive()) {
                    session.getChannel().close();
                }
            } catch (Exception ignored) {}
        }
        sessionsByUuid.clear();
    }
}
