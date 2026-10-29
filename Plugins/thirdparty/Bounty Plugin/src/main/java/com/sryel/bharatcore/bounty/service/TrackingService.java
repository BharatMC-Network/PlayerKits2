package com.sryel.bharatcore.bounty.service;

import com.sryel.bharatcore.bounty.BmcBountyPlugin;
import com.sryel.bharatcore.bounty.util.Scheduler;
import com.sryel.bharatcore.bounty.util.Text;
import net.md_5.bungee.api.ChatMessageType;
import net.md_5.bungee.api.chat.TextComponent;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.boss.BarColor;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BossBar;
import org.bukkit.entity.Player;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class TrackingService {
    private final BmcBountyPlugin plugin;
    private final Map<UUID, UUID> trackedTargets = new ConcurrentHashMap<>();
    private final Map<UUID, BossBar> bossBars = new ConcurrentHashMap<>();
    private Object taskObj = null;

    public TrackingService(BmcBountyPlugin plugin) {
        this.plugin = plugin;
    }

    public void start() {
        stop();
        taskObj = Scheduler.runTaskTimer(plugin, this::tick, 40L, plugin.configs().settings().trackingTaskTicks());
    }

    public void stop() {
        if (taskObj != null) {
            Scheduler.cancelTask(taskObj);
            taskObj = null;
        }
        bossBars.values().forEach(BossBar::removeAll);
        bossBars.clear();
        trackedTargets.clear();
    }

    public void track(Player hunter, UUID targetId) {
        trackedTargets.put(hunter.getUniqueId(), targetId);
    }

    public UUID target(Player hunter) {
        return trackedTargets.get(hunter.getUniqueId());
    }

    private void tick() {
        for (Player hunter : Bukkit.getOnlinePlayers()) {
            // Executing player updates on their respective region threads on Folia
            Scheduler.runTaskForEntity(plugin, hunter, () -> {
                UUID targetId = trackedTargets.get(hunter.getUniqueId());
                if (targetId == null) {
                    removeBar(hunter);
                    return;
                }
                Player target = Bukkit.getPlayer(targetId);
                if (target == null || !target.isOnline() || target.getWorld() != hunter.getWorld()) {
                    hunter.spigot().sendMessage(ChatMessageType.ACTION_BAR, TextComponent.fromLegacyText(Text.color("&cTarget unavailable")));
                    removeBar(hunter);
                    return;
                }
                Location from = hunter.getLocation();
                Location to = target.getLocation();
                double distance = from.distance(to);
                if (distance > plugin.configs().settings().trackingMaxDistance()) {
                    hunter.spigot().sendMessage(ChatMessageType.ACTION_BAR, TextComponent.fromLegacyText(Text.color("&7Target is out of range")));
                    return;
                }
                hunter.setCompassTarget(to);
                hunter.spigot().sendMessage(ChatMessageType.ACTION_BAR, TextComponent.fromLegacyText(Text.color("&6Target nearby: &e" + Math.round(distance) + "m")));
                BossBar bar = bossBars.computeIfAbsent(hunter.getUniqueId(), id -> Bukkit.createBossBar(Text.color("&6BOUNTY TARGET ACTIVE"), BarColor.RED, BarStyle.SEGMENTED_10));
                if (!bar.getPlayers().contains(hunter)) {
                    bar.addPlayer(hunter);
                }
                bar.setProgress(Math.max(0.05, Math.min(1.0, 1.0 - (distance / plugin.configs().settings().trackingMaxDistance()))));
            });
        }
    }

    private void removeBar(Player hunter) {
        BossBar bar = bossBars.remove(hunter.getUniqueId());
        if (bar != null) {
            bar.removeAll();
        }
    }
}
