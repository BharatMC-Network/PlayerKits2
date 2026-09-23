package com.bharatmc.login.limbo;

import com.bharatmc.login.BharatLogin;
import com.velocitypowered.api.proxy.Player;
import com.velocitypowered.api.proxy.server.RegisteredServer;
import com.velocitypowered.api.scheduler.ScheduledTask;
import lombok.Getter;
import net.kyori.adventure.bossbar.BossBar;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

import com.velocitypowered.api.plugin.PluginContainer;
import net.elytrium.limboapi.api.Limbo;
import net.elytrium.limboapi.api.LimboFactory;
import net.elytrium.limboapi.api.chunk.Dimension;

/**
 * Manages the authentication limbo state for unverified players using LimboAPI.
 */
public class LimboHandler {

  private final BharatLogin plugin;
  private LimboFactory factory;
  private Limbo virtualServer;

  /**
   * Wrapper for LimboPlayer to allow storage in ConcurrentHashMap where null values are prohibited.
   */
  public static class LimboSessionEntry {
    private volatile net.elytrium.limboapi.api.player.LimboPlayer playerInstance;

    public LimboSessionEntry(net.elytrium.limboapi.api.player.LimboPlayer playerInstance) {
      this.playerInstance = playerInstance;
    }

    public net.elytrium.limboapi.api.player.LimboPlayer getPlayerInstance() {
      return playerInstance;
    }

    public void setPlayerInstance(net.elytrium.limboapi.api.player.LimboPlayer playerInstance) {
      this.playerInstance = playerInstance;
    }
  }

  /** UUID → LimboSessionEntry (presence = player is in limbo, playerInstance may be null prior to physical spawn) */
  private final Map<UUID, LimboSessionEntry> activeSessions = new java.util.concurrent.ConcurrentHashMap<>();
  private final Map<UUID, BossBar> activeBossBars = new java.util.concurrent.ConcurrentHashMap<>();
  private final Map<UUID, ScheduledTask> activeTimers = new java.util.concurrent.ConcurrentHashMap<>();
  private final Map<UUID, ScheduledTask> activeKeepaliveTasks = new java.util.concurrent.ConcurrentHashMap<>();
  private final Map<String, Player> playersByName = new java.util.concurrent.ConcurrentHashMap<>();
  private final java.util.Set<UUID> waitingPlayers = java.util.concurrent.ConcurrentHashMap.newKeySet();
  private final Map<UUID, ScheduledTask> waitingTasks = new java.util.concurrent.ConcurrentHashMap<>();

  // Sliding window tracker for limbo drop-offs
  private final java.util.concurrent.ConcurrentLinkedQueue<Long> limboDropOffTimestamps = new java.util.concurrent.ConcurrentLinkedQueue<>();

  // Global per-server ping cooldown map to prevent DDoSing offline backend servers across all waiting players
  private final Map<String, Long> lastServerPingAttempt = new java.util.concurrent.ConcurrentHashMap<>();

  private static final int TIMEOUT_SECONDS = 120;

  public Optional<Player> getPlayer(String name) {
    return Optional.ofNullable(playersByName.get(name.toLowerCase(java.util.Locale.ROOT)));
  }

  private static java.lang.reflect.Method sendKeepAliveMethod = null;
  private static boolean keepAliveReflectionFailed = false;

  public Limbo getVirtualServer() {
    return virtualServer;
  }

  public int getLimboPlayerCount() {
    return activeSessions.size();
  }

  public LimboHandler(BharatLogin plugin) {
    this.plugin = plugin;

    Optional<PluginContainer> limboApiPlugin = plugin.getServer().getPluginManager().getPlugin("limboapi");
    if (limboApiPlugin.isPresent()) {
      try {
        this.factory = (LimboFactory) limboApiPlugin.get().getInstance().get();
        this.virtualServer = factory.createLimbo(
            factory.createVirtualWorld(Dimension.OVERWORLD, 0, 0, 0, 0f, 0f))
            .setShouldRejoin(true)
            .setShouldRespawn(true);
        plugin.getLogger().info("BharatMC-Login: Successfully initialized LimboAPI for auth (rejoin & respawn enabled).");
      } catch (Exception e) {
        plugin.getLogger().error("BharatMC-Login: Failed to initialize LimboAPI", e);
      }
    } else {
      plugin.getLogger().warn("BharatMC-Login: LimboAPI is not installed! Auth limbo will be disabled.");
    }
  }


  public void shutdown() {
    for (ScheduledTask task : activeKeepaliveTasks.values()) {
      if (task != null) {
        try { task.cancel(); } catch (Exception ignored) {}
      }
    }
    activeKeepaliveTasks.clear();

    for (ScheduledTask task : activeTimers.values()) {
      if (task != null) {
        try { task.cancel(); } catch (Exception ignored) {}
      }
    }
    activeTimers.clear();

    for (ScheduledTask task : waitingTasks.values()) {
      if (task != null) {
        try { task.cancel(); } catch (Exception ignored) {}
      }
    }
    waitingTasks.clear();

    for (Map.Entry<UUID, BossBar> entry : activeBossBars.entrySet()) {
      plugin.getServer().getPlayer(entry.getKey()).ifPresent(p -> {
        try { p.hideBossBar(entry.getValue()); } catch (Exception ignored) {}
      });
    }
    activeBossBars.clear();
    activeSessions.clear();
    playersByName.clear();
    waitingPlayers.clear();
  }

  public void registerCommands(Object[] commandMetas, Object commandHandler) {
    if (virtualServer == null || commandMetas == null || commandHandler == null)
      return;
    com.velocitypowered.api.command.Command command = (com.velocitypowered.api.command.Command) commandHandler;
    for (Object metaObj : commandMetas) {
      if (metaObj instanceof com.velocitypowered.api.command.CommandMeta meta) {
        virtualServer.registerCommand(meta, command);
      }
    }
  }

  public void capture(Player player) {
    capture(player, false);
  }

  public void capture(Player player, boolean isWaiting) {
    if (virtualServer == null || player == null)
      return;

    // Bedrock players should NEVER be captured into Auth Limbo!
    if (!isWaiting && com.bharatmc.login.util.AuthUtils.isBedrockPlayer(plugin.getServer(), player)) {
      plugin.getLogger().info("Bedrock player {} bypassed Limbo capture.", player.getUsername());
      return;
    }

    boolean waiting = isWaiting;
    // Safety: If player has an active session or is online mode, never put them into Auth mode
    if (!waiting && plugin.getRedisManager() != null) {
      String currentIp = player.getRemoteAddress() != null && player.getRemoteAddress().getAddress() != null ?
          player.getRemoteAddress().getAddress().getHostAddress() : null;
      if (player.isOnlineMode() || plugin.getRedisManager().validateSession(player.getUsername(), player.getUniqueId(), currentIp)) {
        waiting = true;
      }
    }
    final boolean waitingMode = waiting;

    if (activeSessions.containsKey(player.getUniqueId())) {
      if (waitingMode && !isWaiting(player.getUniqueId())) {
        transitionToWaiting(player);
      }
      return;
    }

    plugin.debug("[LimboFlow] Capturing {} into Limbo (isWaiting={})", player.getUsername(), waitingMode);

    // Clean client state before transition into virtual world to prevent 1.21.x decoder desync
    try {
      player.clearTitle();
      player.sendActionBar(net.kyori.adventure.text.Component.empty());
      player.clearPlayerListHeaderAndFooter();
      cleanupBossBar(player);
    } catch (Exception ignored) {}

    // Add a placeholder immediately so isInLimbo() returns true for
    // KickedFromServerEvent
    // in case the backend server instantly kicks the player (e.g. for outdated
    // client)
    activeSessions.put(player.getUniqueId(), new LimboSessionEntry(null));


    virtualServer.spawnPlayer(player, new net.elytrium.limboapi.api.LimboSessionHandler() {
      private net.elytrium.limboapi.api.player.LimboPlayer playerInstance;

      @Override
      public void onSpawn(Limbo limbo, net.elytrium.limboapi.api.player.LimboPlayer limboPlayer) {
        plugin.debug("[LimboFlow] Player {} physically spawned in Limbo (isWaiting={})", player.getUsername(), waitingMode);
        // If the key is missing, it means release() was already called via
        // DisconnectEvent
        LimboSessionEntry entry = activeSessions.get(player.getUniqueId());
        if (entry == null || !player.isActive()) {
          limboPlayer.disconnect();
          return;
        }
        this.playerInstance = limboPlayer;
        entry.setPlayerInstance(limboPlayer);
        playersByName.put(player.getUsername().toLowerCase(java.util.Locale.ROOT), player);
        limboPlayer.disableFalling(); // Stop player from falling

        // Cache keepalive method
        if (sendKeepAliveMethod == null && !keepAliveReflectionFailed) {
            try {
                sendKeepAliveMethod = player.getClass().getMethod("sendKeepAlive");
            } catch (Exception e) {
                keepAliveReflectionFailed = true;
            }
        }

        // Proactive keepalive: send a keepalive to the client every 15 seconds while
        // the player is in Limbo. LimboAPI handles its own keepalives internally, but
        // we also fire one from the Velocity side to ensure the Velocity read-timeout
        // (which monitors the client→proxy channel) never fires during auth.
        ScheduledTask keepaliveTask = plugin.getServer().getScheduler()
            .buildTask(plugin, () -> {
              if (!player.isActive() || !activeSessions.containsKey(player.getUniqueId())) return;
              if (sendKeepAliveMethod != null) {
                  try {
                      sendKeepAliveMethod.invoke(player);
                  } catch (Exception ignored) {
                      // If the API call fails or method doesn't exist, LimboAPI keepalives suffice.
                  }
              }
            })
            .repeat(15, TimeUnit.SECONDS)
            .schedule();
        activeKeepaliveTasks.put(player.getUniqueId(), keepaliveTask);

        if (waitingMode) {
          startWaitingLoop(player);
        } else {
          com.bharatmc.login.util.CancellableTask.runAsync(plugin, player.getUniqueId(), () -> {
            if (!player.isActive())
              return;
            boolean registered = plugin.getDatabaseManager().isRegistered(player.getUsername());
            boolean has2fa = plugin.getDatabaseManager().has2FA(player.getUsername());
            if (!registered && plugin.getRedisManager() != null) {
              plugin.getRedisManager().execute(cmd -> cmd.hincrby("analytics:auth_funnel", "limbo_entries", 1));
            }
            if (player.isActive()) {
              showAuthUI(player, registered, has2fa);
            }
          });
        }
      }

      @Override
      public void onMove(double posX, double posY, double posZ) {
        if (this.playerInstance != null) {
          // Cancel movement by teleporting them back to 0,0,0 while keeping their
          // rotation
        }
      }

      @Override
      public void onMove(double posX, double posY, double posZ, float yaw, float pitch) {
        if (this.playerInstance != null) {
          // Teleport back to 0, 0, 0 but keep their yaw and pitch so their camera isn't
          // locked!
          this.playerInstance.teleport(0, 0, 0, yaw, pitch);
        }
      }

      @Override
      public void onDisconnect() {
        boolean wasWaiting = waitingPlayers.contains(player.getUniqueId());
        cleanup(player);
        activeSessions.remove(player.getUniqueId());

        if (wasWaiting) {
            recordLimboDropOff();
        }
      }

      @Override
      public void onChat(String chat) {
        if (chat.startsWith("/")) {
          String raw = chat.substring(1).trim();
          String firstWord = raw.split("\\s+")[0].toLowerCase();
          boolean isAllowedInLimbo = firstWord.equals("login") || firstWord.equals("l")
                        || firstWord.equals("register") || firstWord.equals("reg")
                        || firstWord.equals("recovery")
                        || firstWord.equals("glist") || firstWord.equals("alist") || firstWord.equals("findlist");
          if (isAllowedInLimbo) {
            plugin.getServer().getCommandManager().executeAsync(player, raw);
          } else {
            player.sendMessage(com.bharatmc.login.util.AuthUtils.color(
                "<gradient:#FF416C:#FF4B2B>✕ SYSTEM</gradient> <dark_gray>»</dark_gray> <gray>You must authenticate first. Use <gradient:#00C9FF:#92FE9D>/login</gradient> or <gradient:#00C9FF:#92FE9D>/register</gradient>.</gray>"));
          }
        } else {
          // Execute chat in Velocity
          if (waitingPlayers.contains(player.getUniqueId())) {
            player.sendMessage(
                com.bharatmc.login.util.AuthUtils.color("<gradient:#00C9FF:#92FE9D>✦ BHARAT</gradient> <dark_gray>»</dark_gray> <gray>Connecting you to an available lobby, please wait...</gray>"));
          } else {
            player.sendMessage(
                com.bharatmc.login.util.AuthUtils.color("<gradient:#FF416C:#FF4B2B>✕ SYSTEM</gradient> <dark_gray>»</dark_gray> <gray>You cannot chat in Limbo. Use <gradient:#00C9FF:#92FE9D>/login</gradient> or <gradient:#00C9FF:#92FE9D>/register</gradient>.</gray>"));
          }
        }
      }
    });
  }

  private void showAuthUI(Player player, boolean registered, boolean has2fa) {
    String command;
    String subtitle;

    if (registered) {
      if (has2fa) {
        command = "/login <password> <2fa-code>";
        subtitle = "§fType §a/login <password> <2fa-code>";
      } else {
        command = "/login <password>";
        subtitle = "§fType §a/login <password>";
      }
    } else {
      command = "/register <pass> <pass>";
      subtitle = "§fType §a/register <pass> <pass>";
    }

    sendTitle(player, "§e§lBharatMC", subtitle, 60_000);

    if (registered) {
      if (has2fa) {
        player.sendMessage(com.bharatmc.login.util.AuthUtils.color(
            "<gradient:#00C9FF:#92FE9D>✦ BHARAT</gradient> <dark_gray>»</dark_gray> <gray>2FA is enabled. Type</gray> <gradient:#00C9FF:#92FE9D>/login <password> <2fa-code></gradient> <gray>to continue.</gray>"));
      } else {
        player.sendMessage(com.bharatmc.login.util.AuthUtils.color(
            "<gradient:#00C9FF:#92FE9D>✦ BHARAT</gradient> <dark_gray>»</dark_gray> <gray>Welcome back! Type</gray> <gradient:#00C9FF:#92FE9D>/login <password></gradient> <gray>to continue.</gray>"));
      }
    } else {
      player.sendMessage(com.bharatmc.login.util.AuthUtils.color(
          "<gradient:#00C9FF:#92FE9D>✦ BHARAT</gradient> <dark_gray>»</dark_gray> <gray>First time here! Type</gray> <gradient:#00C9FF:#92FE9D>/register <password> <password></gradient> <gray>to create an account.</gray>"));
    }

    startCountdown(player, registered, has2fa, command);
  }

  private void startCountdown(Player player, boolean registered, boolean has2fa, String command) {
    AtomicInteger remaining = new AtomicInteger(TIMEOUT_SECONDS);

    BossBar bar = BossBar.bossBar(
        buildBarText(command, TIMEOUT_SECONDS),
        1.0f,
        BossBar.Color.YELLOW,
        BossBar.Overlay.PROGRESS);
    player.showBossBar(bar);
    activeBossBars.put(player.getUniqueId(), bar);

    ScheduledTask task = plugin.getServer().getScheduler()
        .buildTask(plugin, () -> {
          if (!player.isActive() || !activeSessions.containsKey(player.getUniqueId())) {
            cleanupTimer(player);
            return;
          }

          int left = remaining.decrementAndGet();

          if (left <= 0) {
            cleanup(player);
            player.disconnect(com.bharatmc.login.util.AuthUtils.color(
                "<gradient:#FF416C:#FF4B2B>✕ LOGIN TIMEOUT</gradient>\n\n<gray>You were inactive for more than 2 minutes.</gray>\n<dark_gray>Please reconnect when you are ready to play!</dark_gray>"));
            return;
          }

          float progress = (float) left / TIMEOUT_SECONDS;
          BossBar.Color color = left > 30 ? BossBar.Color.YELLOW : BossBar.Color.RED;
          bar.name(buildBarText(command, left));
          bar.progress(Math.max(0.0f, Math.min(1.0f, progress)));
          bar.color(color);

          String sub = registered
              ? (has2fa ? "/login <password> <2fa-code>" : "/login <password>")
              : "/register <password> <password>";
              
          player.sendActionBar(com.bharatmc.login.util.AuthUtils.color(
              "<gradient:#FF416C:#FF4B2B><b>" + left + "s</b></gradient> <dark_gray>|</dark_gray> <gray>Type</gray> <gradient:#00C9FF:#92FE9D>" + sub + "</gradient>"));

          if (left % 10 == 0) {
            sendTitle(player, "§c§lPlease Authenticate", "§fType §a" + sub, 2000);
          } else if (left % 5 == 0) {
            sendTitle(player, "§e§lBharatMC", "§fType §a" + sub, 2000);
          }
        })
        .repeat(1, TimeUnit.SECONDS)
        .schedule();

    activeTimers.put(player.getUniqueId(), task);
  }

  private Component buildBarText(String command, int seconds) {
    String timeColor = seconds > 30 ? "<yellow>" : "<red>";
    return com.bharatmc.login.util.AuthUtils.color(
        "<dark_gray>[</dark_gray><gold>>></gold><dark_gray>]</dark_gray> " + timeColor + "Authenticate in <b>" + seconds + "s</b></color>"
            + " <dark_gray>—</dark_gray> <white>" + command + "</white> <dark_gray>[</dark_gray><gold><<</gold><dark_gray>]</dark_gray>");
  }

  private void sendTitle(Player player, String title, String subtitle, long stayMs) {
    player.showTitle(net.kyori.adventure.title.Title.title(
        LegacyComponentSerializer.legacySection().deserialize(title),
        LegacyComponentSerializer.legacySection().deserialize(subtitle),
        net.kyori.adventure.title.Title.Times.times(
            Duration.ZERO,
            Duration.ofMillis(stayMs),
            Duration.ZERO)));
  }

  public void releaseAndRedirect(Player player, RegisteredServer targetServer) {
    if (player == null || !player.isActive()) {
      return;
    }

    // SECURITY INVARIANT 1: Zero backend redirect without confirmed authentication!
    boolean _authResult = plugin.isAuthenticated(player);
    plugin.debug("[AuthDebug] releaseAndRedirect player={} inLimbo={} isAuthenticated={} target={}",
        player.getUsername(),
        isInLimbo(player.getUniqueId()),
        _authResult,
        targetServer != null ? targetServer.getServerInfo().getName() : "null");
    if (!_authResult) {
      plugin.getLogger().warn("[LimboSecurity] Blocked unauthorized releaseAndRedirect attempt for unauthenticated player {}", player.getUsername());
      pendingRedirects.remove(player.getUniqueId());
      cleanup(player);
      player.disconnect(com.bharatmc.login.util.AuthUtils.color(
          "<gradient:#FF416C:#FF4B2B>✕ AUTHENTICATION REQUIRED</gradient>\n\n<gray>You must authenticate before connecting to backend servers.</gray>"));
      return;
    }

    if (pendingRedirects.contains(player.getUniqueId())) {
      return;
    }
    pendingRedirects.add(player.getUniqueId());

    plugin.debug("[LimboFlow] Releasing {} from Limbo and redirecting to {}", player.getUsername(), targetServer != null ? targetServer.getServerInfo().getName() : "null");
    cleanupTimer(player);
    cleanupBossBar(player);

    player.clearTitle();

    sendTitle(player, "§a§lWelcome!", "§e" + player.getUsername() + ", redirecting you...", 5000);

    LimboSessionEntry entry = activeSessions.remove(player.getUniqueId());
    net.elytrium.limboapi.api.player.LimboPlayer limboPlayer = entry != null ? entry.getPlayerInstance() : null;

    if (limboPlayer != null) {
      if (targetServer != null) {
        if (plugin.getServer().isQueueEnabled()) {
          com.velocityctd.api.queue.Queue q = plugin.getServer().getQueueManager().getQueue(targetServer.getServerInfo().getName());
          if (q.getServerStatus() == com.velocityctd.api.queue.ServerStatus.ONLINE && q.size() == 0) {
            targetServer.ping().whenComplete((ping, ex) -> {
              limboPlayer.disconnect(targetServer);
            });
          } else {
            plugin.getServer().getQueueManager().queue(player, targetServer);
            boolean transferredToIntegration = false;
            try {
              Object queueManager = plugin.getServer().getQueueManager();
              boolean hasLimbo = (boolean) queueManager.getClass().getMethod("hasLimboIntegration").invoke(queueManager);
              if (hasLimbo) {
                Object integration = queueManager.getClass().getMethod("getLimboIntegration").invoke(queueManager);
                integration.getClass().getMethod("registerExternalSession", 
                    com.velocitypowered.api.proxy.Player.class, 
                    net.elytrium.limboapi.api.player.LimboPlayer.class)
                    .invoke(integration, player, limboPlayer);
                transferredToIntegration = true;
              }
            } catch (Exception e) {
              plugin.getLogger().warn("Failed to register LimboPlayer with QueueIntegration: " + e.getMessage());
            }
            
            if (!transferredToIntegration) {
              // We use the default hardcoded queue server name if present
              plugin.getServer().getServer("queue").ifPresentOrElse(qs -> {
                limboPlayer.disconnect(qs);
              }, () -> {
                limboPlayer.disconnect();
              });
            }
          }
        } else {
          String srvName = targetServer.getServerInfo().getName();
          long now = System.currentTimeMillis();
          Long lastPing = lastServerPingAttempt.get(srvName);
          if (lastPing != null && (now - lastPing) < 3500L) {
            // Ping cooldown active for this target server: retain in waiting room and retry after 3s
            plugin.debug("[LimboFlow] Ping cooldown active for {} (tested {}ms ago). Retaining {} in Limbo.",
                srvName, (now - lastPing), player.getUsername());
            activeSessions.put(player.getUniqueId(), entry);

            if (!waitingPlayers.contains(player.getUniqueId())) {
              startWaitingLoop(player);
            }
            plugin.getServer().getScheduler().buildTask(plugin, () -> {
              pendingRedirects.remove(player.getUniqueId());
              releaseAndRedirect(player, targetServer);
            }).delay(3, TimeUnit.SECONDS).schedule();
            return;
          }

          lastServerPingAttempt.put(srvName, now);
          targetServer.ping().whenComplete((ping, ex) -> {
            if (ex == null && ping != null) {
              limboPlayer.disconnect(targetServer);
            } else {
              plugin.getLogger().warn("[LimboFlow] Target server {} ping failed for {}. Retaining in Limbo waiting room.",
                  srvName, player.getUsername());
              pendingRedirects.remove(player.getUniqueId());
              activeSessions.put(player.getUniqueId(), entry);
              if (!waitingPlayers.contains(player.getUniqueId())) {
                plugin.getServer().getScheduler()
                    .buildTask(plugin, () -> startWaitingLoop(player))
                    .delay(3, TimeUnit.SECONDS)
                    .schedule();
              }
            }
          });
        }
      } else {
        limboPlayer.disconnect();
      }
    } else {
      if (targetServer != null) {
        if (plugin.getServer().isQueueEnabled()) {
          com.velocityctd.api.queue.Queue q = plugin.getServer().getQueueManager().getQueue(targetServer.getServerInfo().getName());
          if (q.getServerStatus() == com.velocityctd.api.queue.ServerStatus.ONLINE && q.size() == 0) {
            targetServer.ping().whenComplete((ping, ex) -> {
              player.createConnectionRequest(targetServer).fireAndForget();
            });
          } else {
            plugin.getServer().getQueueManager().queue(player, targetServer);
          }
        } else {
          String srvName = targetServer.getServerInfo().getName();
          long now = System.currentTimeMillis();
          Long lastPing = lastServerPingAttempt.get(srvName);
          if (lastPing != null && (now - lastPing) < 3500L) {
            plugin.debug("[LimboFlow] Ping cooldown active for {} (tested {}ms ago). Retaining {} in Limbo.",
                srvName, (now - lastPing), player.getUsername());
            if (!waitingPlayers.contains(player.getUniqueId())) {

              startWaitingLoop(player);
            }
            plugin.getServer().getScheduler().buildTask(plugin, () -> {
              pendingRedirects.remove(player.getUniqueId());
              releaseAndRedirect(player, targetServer);
            }).delay(3, TimeUnit.SECONDS).schedule();
            return;
          }

          lastServerPingAttempt.put(srvName, now);
          targetServer.ping().whenComplete((ping, ex) -> {
            if (ex == null && ping != null) {
              player.createConnectionRequest(targetServer).fireAndForget();
            } else {
              plugin.getLogger().warn("[LimboFlow] Target server {} ping failed for {}. Retaining in Limbo waiting room.",
                  srvName, player.getUsername());
              pendingRedirects.remove(player.getUniqueId());
              if (!waitingPlayers.contains(player.getUniqueId())) {
                plugin.getServer().getScheduler()
                    .buildTask(plugin, () -> startWaitingLoop(player))
                    .delay(3, TimeUnit.SECONDS)
                    .schedule();
              }
            }
          });
        }
      }
    }
  }

  public void release(Player player) {
    LimboSessionEntry entry = activeSessions.remove(player.getUniqueId());
    if (entry != null && entry.getPlayerInstance() != null) {
      entry.getPlayerInstance().disconnect();
    }
    cleanup(player);
  }

  public void releaseWithoutDisconnect(Player player) {
    activeSessions.remove(player.getUniqueId());
    cleanup(player);
  }

  public void transitionToWaiting(Player player) {
    if (!player.isActive() || !activeSessions.containsKey(player.getUniqueId())) return;
    
    // SECURITY INVARIANT: Unauthenticated players must NOT be transitioned to waiting room
    // where periodic lobby ping loops redirect them to backend servers!
    boolean _authResult = plugin.isAuthenticated(player);
    plugin.debug("[AuthDebug] transitionToWaiting player={} inLimbo={} isAuthenticated={}",
        player.getUsername(),
        isInLimbo(player.getUniqueId()),
        _authResult);
    if (!_authResult) {
      plugin.getLogger().warn("[LimboSecurity] Prevented unauthenticated player {} from transitioning to Limbo waiting room.", player.getUsername());
      return;
    }

    cleanupTimer(player);
    cleanupBossBar(player);
    player.clearTitle();
    startWaitingLoop(player);
  }

  public boolean isWaiting(UUID uuid) {
    return waitingPlayers.contains(uuid);
  }

  private final java.util.Set<UUID> pendingRedirects = java.util.concurrent.ConcurrentHashMap.newKeySet();

  private void startWaitingLoop(Player player) {
    UUID uuid = player.getUniqueId();
    waitingPlayers.add(uuid);

    sendTitle(player, "§e§lBharatMC", "§7Connecting to network...", 60_000);
    player.sendMessage(com.bharatmc.login.util.AuthUtils.color("<gradient:#00C9FF:#92FE9D>✦ BHARAT</gradient> <dark_gray>»</dark_gray> <gray>Lobbies are currently starting up... Please hold on!</gray>"));

    cleanupBossBar(player);
    BossBar bar = BossBar.bossBar(
        com.bharatmc.login.util.AuthUtils.color("<gradient:#00C9FF:#92FE9D>✦ BHARAT</gradient> <dark_gray>—</dark_gray> <yellow>Waiting for network sync...</yellow>"),
        1.0f,
        BossBar.Color.YELLOW,
        BossBar.Overlay.PROGRESS);
    player.showBossBar(bar);
    activeBossBars.put(uuid, bar);

    // Periodic task: ping / find lobby every 4 seconds with backoff to prevent tight reconnect spam
    ScheduledTask task = plugin.getServer().getScheduler()
        .buildTask(plugin, () -> {
          if (!player.isActive() || !activeSessions.containsKey(uuid) || !waitingPlayers.contains(uuid)) {
            cleanupWaiting(player);
            return;
          }

          if (pendingRedirects.contains(uuid)) {
            return;
          }

          player.sendActionBar(com.bharatmc.login.util.AuthUtils.color(
              "<gradient:#00C9FF:#92FE9D>✦ BHARAT</gradient> <dark_gray>»</dark_gray> <gray>Waiting for network sync... please hold.</gray>"));

          RegisteredServer target = plugin.findInitialServer();
          if (target != null) {
            cleanupWaiting(player);
            releaseAndRedirect(player, target);
          }
        })
        .repeat(4, TimeUnit.SECONDS)
        .schedule();

    ScheduledTask oldTask = waitingTasks.put(uuid, task);
    if (oldTask != null) {
      oldTask.cancel();
    }
  }

  private void cleanupWaiting(Player player) {
    waitingPlayers.remove(player.getUniqueId());
    pendingRedirects.remove(player.getUniqueId());
    ScheduledTask task = waitingTasks.remove(player.getUniqueId());
    if (task != null) {
      task.cancel();
    }
  }

  private void cleanup(Player player) {
    playersByName.remove(player.getUsername().toLowerCase(java.util.Locale.ROOT));
    pendingRedirects.remove(player.getUniqueId());
    cleanupTimer(player);
    cleanupBossBar(player);
    cleanupKeepalive(player);
    cleanupWaiting(player);
  }

  private void cleanupTimer(Player player) {
    ScheduledTask task = activeTimers.remove(player.getUniqueId());
    if (task != null)
      task.cancel();
  }

  private void cleanupBossBar(Player player) {
    BossBar bar = activeBossBars.remove(player.getUniqueId());
    if (bar != null) {
      try {
        player.hideBossBar(bar);
      } catch (Exception ignored) {
      }
    }
  }

  private void cleanupKeepalive(Player player) {
    ScheduledTask task = activeKeepaliveTasks.remove(player.getUniqueId());
    if (task != null) task.cancel();
  }

  public boolean isInLimbo(UUID uuid) {
    return activeSessions.containsKey(uuid);
  }

  public java.util.List<Player> getLimboPlayers() {
    java.util.List<Player> list = new java.util.ArrayList<>();
    for (UUID uuid : activeSessions.keySet()) {
      plugin.getServer().getPlayer(uuid).ifPresent(list::add);
    }
    return list;
  }

  private void recordLimboDropOff() {
    long now = System.currentTimeMillis();
    limboDropOffTimestamps.add(now);

    int windowSeconds = 60;
    int threshold = 5;
    long cutoff = now - (windowSeconds * 1000L);

    // Evict old timestamps
    while (!limboDropOffTimestamps.isEmpty()) {
        Long first = limboDropOffTimestamps.peek();
        if (first != null && first < cutoff) {
            limboDropOffTimestamps.poll();
        } else {
            break;
        }
    }

    int currentCount = limboDropOffTimestamps.size();
    if (currentCount > threshold) {
        // Collect lobby statuses asynchronously using proxy scheduler
        plugin.getServer().getScheduler().buildTask(plugin, () -> {
            com.google.gson.JsonObject lobbyStatuses = new com.google.gson.JsonObject();
            for (String alias : new String[]{"hub", "lobby", "pvp-lobby", "queue"}) {
                plugin.getServer().getServer(alias).ifPresent(srv -> {
                    try {
                        com.velocitypowered.api.proxy.server.ServerPing ping = srv.ping().get(1500, TimeUnit.MILLISECONDS);
                        lobbyStatuses.addProperty(alias, ping.getDescriptionComponent() != null ? "Online" : "Responding");
                    } catch (Exception e) {
                        lobbyStatuses.addProperty(alias, "Offline / Unreachable (" + e.getClass().getSimpleName() + ")");
                    }
                });
            }

            if (plugin.getServerAnalyticsTask() != null) {
                com.google.gson.JsonObject details = new com.google.gson.JsonObject();
                details.addProperty("abandoned_sessions", currentCount);
                details.addProperty("window_seconds", windowSeconds);
                details.add("target_lobbies_status", lobbyStatuses);
                details.addProperty("implication", "Players disconnecting while in Limbo waiting room. Backend lobbies may be crashing or unreachable.");

                plugin.getServerAnalyticsTask().recordAlert("LIMBO_DROP_OFF", "WARNING", details);
            }
        }).schedule();
    }
  }
}
