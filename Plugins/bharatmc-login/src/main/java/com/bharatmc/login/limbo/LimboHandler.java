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
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Manages the authentication limbo state for unverified players.
 *
 * <p>Instead of spinning up a second embedded Netty server, this class reuses the
 * {@code fallback-limbo} server that Velocity-CTD's {@code FallbackLimboServer}
 * already starts and registers under the name {@code "fallback-limbo"}.
 *
 * <p>BharatMC-Login's own {@code InbuiltLimboServer} and its duplicate
 * {@code MinecraftLimboHandler}/{@code PacketWriter} are no longer used.
 */
public class LimboHandler {

  private final BharatLogin plugin;

  /** The proxy-managed limbo server registered as {@code "fallback-limbo"} by Velocity-CTD. */
  @Getter private RegisteredServer limboServer;

  /** UUID → Marker object (presence = player is in limbo) */
  private final Map<UUID, Object> activeSessions = new HashMap<>();
  /** UUID → active boss bar (hidden on release) */
  private final Map<UUID, BossBar> activeBossBars = new HashMap<>();
  /** UUID → countdown scheduler task (cancelled on release) */
  private final Map<UUID, ScheduledTask> activeTimers = new HashMap<>();

  /** Seconds before kicking an unauthenticated player */
  private static final int TIMEOUT_SECONDS = 120;

  public LimboHandler(BharatLogin plugin) {
    this.plugin = plugin;

    // Reuse Velocity-CTD's built-in FallbackLimboServer — already registered as "fallback-limbo"
    this.limboServer = plugin.getServer().getServer("fallback-limbo").orElse(null);

    if (this.limboServer != null) {
      plugin.getLogger().info(
          "BharatMC-Login: Using Velocity-CTD's built-in fallback-limbo at {}",
          this.limboServer.getServerInfo().getAddress());
    } else {
      plugin.getLogger().warn(
          "BharatMC-Login: 'fallback-limbo' server not found in proxy registry! "
              + "Make sure Velocity-CTD is up to date. Auth limbo will be disabled.");
    }
  }

  /**
   * No-op shutdown — the limbo server lifecycle is managed by Velocity-CTD, not by us.
   */
  public void shutdown() {
    // Nothing to shut down; Velocity-CTD handles FallbackLimboServer shutdown.
  }

  /**
   * No-op — Velocity's command manager already handles these commands at the proxy level.
   */
  public void registerCommands(Object[] commandMetas, Object commandHandler) {
    // Commands are registered with Velocity's command manager in BharatLogin; nothing extra needed.
  }

  public void capture(Player player) {
    if (limboServer == null) return;

    activeSessions.put(player.getUniqueId(), new Object());

    plugin.getServer().getScheduler().buildTask(plugin, () -> {
      boolean registered = plugin.getDatabaseManager().isRegistered(player.getUsername());
      boolean has2fa = plugin.getDatabaseManager().has2FA(player.getUsername());
      showAuthUI(player, registered, has2fa);
    }).schedule();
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
          if (!activeSessions.containsKey(player.getUniqueId())) {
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
