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

  /** UUID → Marker object (presence = player is in limbo) */
  private final Map<UUID, Object> activeSessions = new HashMap<>();
  private final Map<UUID, BossBar> activeBossBars = new HashMap<>();
  private final Map<UUID, ScheduledTask> activeTimers = new HashMap<>();

  private static final int TIMEOUT_SECONDS = 120;

  public LimboHandler(BharatLogin plugin) {
    this.plugin = plugin;
    
    Optional<PluginContainer> limboApiPlugin = plugin.getServer().getPluginManager().getPlugin("limboapi");
    if (limboApiPlugin.isPresent()) {
      try {
        this.factory = (LimboFactory) limboApiPlugin.get().getInstance().get();
        this.virtualServer = factory.createLimbo(
            factory.createVirtualWorld(Dimension.OVERWORLD, 0, 0, 0, 0f, 0f)
        );
        plugin.getLogger().info("BharatMC-Login: Successfully initialized LimboAPI for auth.");
        plugin.getServer().getEventManager().register(plugin, com.velocitypowered.api.event.player.FallbackPlayerEvent.class, event -> {
            if (virtualServer != null) {
                virtualServer.spawnPlayer(event.getPlayer(), new net.elytrium.limboapi.api.LimboSessionHandler() {
                    private BossBar fallbackBar;

                    @Override
                    public void onSpawn(Limbo limbo, net.elytrium.limboapi.api.player.LimboPlayer limboPlayer) {
                        limboPlayer.disableFalling();
                        limboPlayer.getProxyPlayer().sendMessage(net.kyori.adventure.text.Component.text("All backend servers are down. You have been placed in the fallback limbo.", net.kyori.adventure.text.format.NamedTextColor.RED));
                        
                        fallbackBar = BossBar.bossBar(
                            net.kyori.adventure.text.Component.text("You are in the Fallback Server. Please wait for a lobby to come online.", net.kyori.adventure.text.format.NamedTextColor.YELLOW), 
                            1.0f, BossBar.Color.RED, BossBar.Overlay.PROGRESS
                        );
                        limboPlayer.getProxyPlayer().showBossBar(fallbackBar);
                        limboPlayer.getProxyPlayer().sendActionBar(net.kyori.adventure.text.Component.text("Waiting for servers to come online...", net.kyori.adventure.text.format.NamedTextColor.GOLD));
                    }

                    @Override
                    public void onDisconnect() {
                        if (fallbackBar != null) {
                            event.getPlayer().hideBossBar(fallbackBar);
                        }
                    }
                });
                event.setResult(com.velocitypowered.api.event.ResultedEvent.GenericResult.allowed());
            } else {
                event.setResult(com.velocitypowered.api.event.ResultedEvent.GenericResult.denied());
            }
        });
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
    if (virtualServer == null || commandMetas == null || commandHandler == null) return;
    com.velocitypowered.api.command.Command command = (com.velocitypowered.api.command.Command) commandHandler;
    for (Object metaObj : commandMetas) {
      if (metaObj instanceof com.velocitypowered.api.command.CommandMeta meta) {
        virtualServer.registerCommand(meta, command);
      }
    }
  }

  public void capture(Player player) {
    if (virtualServer == null) return;

    activeSessions.put(player.getUniqueId(), new Object());
    
    virtualServer.spawnPlayer(player, new net.elytrium.limboapi.api.LimboSessionHandler() {
        private net.elytrium.limboapi.api.player.LimboPlayer playerInstance;

        @Override
        public void onSpawn(Limbo limbo, net.elytrium.limboapi.api.player.LimboPlayer limboPlayer) {
            this.playerInstance = limboPlayer;
            limboPlayer.disableFalling(); // Stop player from falling
            com.bharatmc.login.util.CancellableTask.runAsync(plugin, player.getUniqueId(), () -> {
              if (!player.isActive()) return;
              boolean registered = plugin.getDatabaseManager().isRegistered(player.getUsername());
              boolean has2fa = plugin.getDatabaseManager().has2FA(player.getUsername());
              if (player.isActive()) {
                  showAuthUI(player, registered, has2fa);
              }
            });
        }

        @Override
        public void onMove(double posX, double posY, double posZ) {
            if (this.playerInstance != null) {
                // Cancel movement by teleporting them back to 0,0,0 while keeping their rotation
                // Note: We don't have their current yaw/pitch here easily without tracking it,
                // but we can just use 0,0 for now or ignore horizontal teleport since disableFalling() handles most of it.
                // Actually, if we just cancel their Y change they won't fall.
            }
        }
        
        @Override
        public void onMove(double posX, double posY, double posZ, float yaw, float pitch) {
            if (this.playerInstance != null) {
                // Teleport back to 0, 0, 0 but keep their yaw and pitch so their camera isn't locked!
                this.playerInstance.teleport(0, 0, 0, yaw, pitch);
            }
        }

        @Override
        public void onDisconnect() {
        }
        @Override
        public void onChat(String chat) {
            if (chat.startsWith("/")) {
                // Execute the command in Velocity asynchronously
                plugin.getServer().getCommandManager().executeAsync(player, chat.substring(1));
            } else {
                // Execute chat in Velocity
                // Chat requires PlayerChatEvent, but in Limbo we shouldn't allow normal chat
                player.sendMessage(net.kyori.adventure.text.Component.text("§cYou cannot chat while in limbo. Use /login or /register."));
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
        BossBar.Overlay.PROGRESS
    );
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

          if (left % 30 == 0) {
            String sub = registered
                ? (has2fa ? "§fType §a/login <password> <2fa-code>" : "§fType §a/login <password>")
                : "§fType §a/register <pass> <pass>";
            sendTitle(player, "§e§lBharatMC", sub, 35_000);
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
            + "§r §8— §f" + command + " §7[§6<<§7]"
    );
  }

  private void sendTitle(Player player, String title, String subtitle, long stayMs) {
    player.showTitle(net.kyori.adventure.title.Title.title(
        LegacyComponentSerializer.legacySection().deserialize(title),
        LegacyComponentSerializer.legacySection().deserialize(subtitle),
        net.kyori.adventure.title.Title.Times.times(
            Duration.ZERO,
            Duration.ofMillis(stayMs),
            Duration.ZERO)
    ));
  }

  public void releaseAndRedirect(Player player, RegisteredServer targetServer) {
    cleanupTimer(player);
    cleanupBossBar(player);
    
    player.clearTitle();
    sendTitle(player, "§a§lWelcome!", "§e" + player.getUsername() + ", redirecting you...", 5000);

    activeSessions.remove(player.getUniqueId());
    if (targetServer != null) {
      targetServer.ping().whenComplete((ping, ex) -> {
        player.createConnectionRequest(targetServer).fireAndForget();
      });
    }
  }

  public void release(Player player) {
    activeSessions.remove(player.getUniqueId());
    cleanup(player);
  }

  private void cleanup(Player player) {
    cleanupTimer(player);
    cleanupBossBar(player);
  }

  private void cleanupTimer(Player player) {
    ScheduledTask task = activeTimers.remove(player.getUniqueId());
    if (task != null) task.cancel();
  }

  private void cleanupBossBar(Player player) {
    BossBar bar = activeBossBars.remove(player.getUniqueId());
    if (bar != null) {
      try { player.hideBossBar(bar); } catch (Exception ignored) { }
    }
  }

  public boolean isInLimbo(UUID uuid) {
    return activeSessions.containsKey(uuid);
  }
}
