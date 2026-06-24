package com.sryel.bharatcore.bounty.placeholder;

import com.sryel.bharatcore.bounty.BmcBountyPlugin;
import com.sryel.bharatcore.bounty.model.Bounty;
import com.sryel.bharatcore.bounty.model.HunterStats;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class BountyExpansion extends PlaceholderExpansion {
    private final BmcBountyPlugin plugin;
    private final ConcurrentMap<UUID, HunterStats> statsCache = new ConcurrentHashMap<>();
    private final ConcurrentMap<UUID, Optional<Bounty>> bountyCache = new ConcurrentHashMap<>();
    private final ConcurrentMap<UUID, Integer> rankCache = new ConcurrentHashMap<>();

    public BountyExpansion(BmcBountyPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public @NotNull String getIdentifier() {
        return "bmcbounty";
    }

    @Override
    public @NotNull String getAuthor() {
        return "BMC";
    }

    @Override
    public @NotNull String getVersion() {
        return plugin.getDescription().getVersion();
    }

    @Override
    public boolean persist() {
        return true;
    }

    @Override
    public String onPlaceholderRequest(Player player, @NotNull String params) {
        if (player == null) {
            return "";
        }
        statsCache.computeIfAbsent(player.getUniqueId(), id -> {
            plugin.bountyService().stats(player).thenAccept(stats -> statsCache.put(id, stats));
            return new HunterStats(id, player.getName());
        });
        bountyCache.computeIfAbsent(player.getUniqueId(), id -> {
            plugin.bountyService().bounty(id).thenAccept(bounty -> bountyCache.put(id, bounty));
            return Optional.empty();
        });
        HunterStats stats = statsCache.get(player.getUniqueId());
        Optional<Bounty> bounty = bountyCache.getOrDefault(player.getUniqueId(), Optional.empty());
        return switch (params.toLowerCase()) {
            case "kills" -> String.valueOf(stats.getKills());
            case "streak" -> String.valueOf(stats.getStreak());
            case "money" -> String.valueOf(Math.round(stats.getEarned()));
            case "target" -> targetName(player);
            case "rank" -> rank(player);
            case "bounty" -> bounty.map(value -> String.valueOf(Math.round(value.getAmount()))).orElse("0");
            default -> "";
        };
    }

    private String rank(Player player) {
        plugin.bountyService().topHunters("earned", 500).thenAccept(top -> {
            List<UUID> ranked = top.stream()
                    .sorted(Comparator.comparingDouble(HunterStats::getEarned).reversed())
                    .map(HunterStats::getPlayerId)
                    .toList();
            int index = ranked.indexOf(player.getUniqueId());
            rankCache.put(player.getUniqueId(), index < 0 ? 0 : index + 1);
        });
        return String.valueOf(rankCache.getOrDefault(player.getUniqueId(), 0));
    }

    private String targetName(Player player) {
        UUID targetId = plugin.trackingService().target(player);
        Player target = targetId == null ? null : plugin.getServer().getPlayer(targetId);
        return target == null ? "" : target.getName();
    }
}
