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

  /** UUID → LimboPlayer object (presence = player is in limbo) */
  private final Map<UUID, net.elytrium.limboapi.api.player.LimboPlayer> activeSessions = new HashMap<>();
  private final Map<UUID, BossBar> activeBossBars = new HashMap<>();
  private final Map<UUID, ScheduledTask> activeTimers = new HashMap<>();
  private final Map<UUID, ScheduledTask> activeKeepaliveTasks = new java.util.concurrent.ConcurrentHashMap<>();
  private final Map<String, Player> playersByName = new java.util.concurrent.ConcurrentHashMap<>();
  private final java.util.Set<UUID> waitingPlayers = java.util.concurrent.ConcurrentHashMap.newKeySet();
  private final Map<UUID, ScheduledTask> waitingTasks = new java.util.concurrent.ConcurrentHashMap<>();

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
            factory.createVirtualWorld(Dimension.OVERWORLD, 0, 0, 0, 0f, 0f));
        plugin.getLogger().info("BharatMC-Login: Successfully initialized LimboAPI for auth.");
      } catch (Exception e) {
        plugin.getLogger().error("BharatMC-Login: Failed to initialize LimboAPI", e);
      }
    } else {
      plugin.getLogger().warn("BharatMC-Login: LimboAPI is not installed! Auth limbo will be disabled.");
    }
  }

  public void shutdown() {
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

    plugin.debug("[LimboFlow] Capturing {} into Limbo (isWaiting={})", player.getUsername(), isWaiting);

    // Add a placeholder immediately so isInLimbo() returns true for
    // KickedFromServerEvent
    // in case the backend server instantly kicks the player (e.g. for outdated
    // client)
    activeSessions.put(player.getUniqueId(), null);

    virtualServer.spawnPlayer(player, new net.elytrium.limboapi.api.LimboSessionHandler() {
      private net.elytrium.limboapi.api.player.LimboPlayer playerInstance;

      @Override
      public void onSpawn(Limbo limbo, net.elytrium.limboapi.api.player.LimboPlayer limboPlayer) {
        plugin.debug("[LimboFlow] Player {} physically spawned in Limbo (isWaiting={})", player.getUsername(), isWaiting);
        // If the key is missing, it means release() was already called via
        // DisconnectEvent
        if (!activeSessions.containsKey(player.getUniqueId()) || !player.isActive()) {
          limboPlayer.disconnect();
          return;
        }
        this.playerInstance = limboPlayer;
        activeSessions.put(player.getUniqueId(), limboPlayer);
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

        if (isWaiting) {
          startWaitingLoop(player);
        } else {
          com.bharatmc.login.util.CancellableTask.runAsync(plugin, player.getUniqueId(), () -> {
            if (!player.isActive())
              return;
            boolean registered = plugin.getDatabaseManager().isRegistered(player.getUsername());
            boolean has2fa = plugin.getDatabaseManager().has2FA(player.getUsername());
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
        cleanup(player);
        activeSessions.remove(player.getUniqueId());
      }

      @Override
      public void onChat(String chat) {
        if (chat.startsWith("/")) {
          // Execute the command in Velocity asynchronously
          plugin.getServer().getCommandManager().executeAsync(player, chat.substring(1));
        } else {
          // Execute chat in Velocity
          if (waitingPlayers.contains(player.getUniqueId())) {
            player.sendMessage(
                net.kyori.adventure.text.Component.text("§e[BharatMC] Connecting you to an available lobby, please wait..."));
          } else {
            player.sendMessage(
                net.kyori.adventure.text.Component.text("§cYou cannot chat while in limbo. Use /login or /register."));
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
        player.sendMessage(Component.text(
            "§6[BharatMC] §e2FA is enabled! §fType §a/login <password> <2fa-code> §fto continue."));
      } else {
        player.sendMessage(Component.text(
            "§6[BharatMC] §eWelcome back! §fType §a/login <password> §fto continue."));
      }
    } else {
      player.sendMessage(Component.text(
          "§6[BharatMC] §eFirst time here! §fType §a/register <password> <password> §fto create an account."));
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
            player.disconnect(Component.text(
                "§c§lAUTHENTICATION TIMEOUT\n§7You took too long to log in. Please reconnect."));
            return;
          }

          float progress = (float) left / TIMEOUT_SECONDS;
          BossBar.Color color = left > 30 ? BossBar.Color.YELLOW : BossBar.Color.RED;
          bar.name(buildBarText(command, left));
          bar.progress(Math.max(0.0f, Math.min(1.0f, progress)));
          bar.color(color);

          String sub = registered
              ? (has2fa ? "§fType §a/login <password> <2fa-code>" : "§fType §a/login <password>")
              : "§fType §a/register <pass> <pass>";
              
          player.sendActionBar(Component.text("§c§l" + left + "s §7| " + sub));

          if (left % 10 == 0) {
            sendTitle(player, "§c§lPlease Authenticate", sub, 2000);
          } else if (left % 5 == 0) {
            sendTitle(player, "§e§lBharatMC", sub, 2000);
          }
        })
        .repeat(1, TimeUnit.SECONDS)
        .schedule();

    activeTimers.put(player.getUniqueId(), task);
  }

  private Component buildBarText(String command, int seconds) {
    String timeColor = seconds > 30 ? "§e" : "§c";
    return LegacyComponentSerializer.legacySection().deserialize(
        "§7[§6>>§7] " + timeColor + "Authenticate in §l" + seconds + "s"
            + "§r §8— §f" + command + " §7[§6<<§7]");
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
    plugin.debug("[LimboFlow] Releasing {} from Limbo and redirecting to {}", player.getUsername(), targetServer != null ? targetServer.getServerInfo().getName() : "null");
    cleanupTimer(player);
    cleanupBossBar(player);

    player.clearTitle();

    sendTitle(player, "§a§lWelcome!", "§e" + player.getUsername() + ", redirecting you...", 5000);

    net.elytrium.limboapi.api.player.LimboPlayer limboPlayer = activeSessions.remove(player.getUniqueId());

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
          targetServer.ping().whenComplete((ping, ex) -> {
            limboPlayer.disconnect(targetServer);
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
          targetServer.ping().whenComplete((ping, ex) -> {
            player.createConnectionRequest(targetServer).fireAndForget();
          });
        }
      }
    }
  }

  public void release(Player player) {
    net.elytrium.limboapi.api.player.LimboPlayer limboPlayer = activeSessions.remove(player.getUniqueId());
    if (limboPlayer != null) {
      limboPlayer.disconnect();
    }
    cleanup(player);
  }

  public void releaseWithoutDisconnect(Player player) {
    activeSessions.remove(player.getUniqueId());
    cleanup(player);
  }

  public void transitionToWaiting(Player player) {
    if (!player.isActive() || !activeSessions.containsKey(player.getUniqueId())) return;
    cleanupTimer(player);
    cleanupBossBar(player);
    player.clearTitle();
    startWaitingLoop(player);
  }

  public boolean isWaiting(UUID uuid) {
    return waitingPlayers.contains(uuid);
  }

  private void startWaitingLoop(Player player) {
    UUID uuid = player.getUniqueId();
    waitingPlayers.add(uuid);

    sendTitle(player, "§e§lBharatMC", "§7Connecting to network...", 60_000);
    player.sendMessage(Component.text("§6[BharatMC] §eLobbies are currently starting up... Please hold on!"));

    // Periodic task: ping / find lobby every 2 seconds
    ScheduledTask task = plugin.getServer().getScheduler()
        .buildTask(plugin, () -> {
          if (!player.isActive() || !activeSessions.containsKey(uuid) || !waitingPlayers.contains(uuid)) {
            cleanupWaiting(player);
            return;
          }

          player.sendActionBar(Component.text("§6§lConnecting to network... §7(Searching for lobby)"));

          RegisteredServer target = plugin.findInitialServer();
          if (target != null) {
            cleanupWaiting(player);
            releaseAndRedirect(player, target);
          }
        })
        .repeat(2, TimeUnit.SECONDS)
        .schedule();

    waitingTasks.put(uuid, task);
  }

  private void cleanupWaiting(Player player) {
    waitingPlayers.remove(player.getUniqueId());
    ScheduledTask task = waitingTasks.remove(player.getUniqueId());
    if (task != null) {
      task.cancel();
    }
  }

  private void cleanup(Player player) {
    playersByName.remove(player.getUsername().toLowerCase(java.util.Locale.ROOT));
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
}
