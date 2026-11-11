package com.sryel.bharatcore.bounty.service;

import com.sryel.bharatcore.bounty.BmcBountyPlugin;
import com.sryel.bharatcore.bounty.config.ConfigManager;
import com.sryel.bharatcore.bounty.config.Settings;
import com.sryel.bharatcore.bounty.database.DatabaseManager;
import com.sryel.bharatcore.bounty.model.Bounty;
import com.sryel.bharatcore.bounty.model.ClaimRecord;
import com.sryel.bharatcore.bounty.model.Contract;
import com.sryel.bharatcore.bounty.model.DailyMission;
import com.sryel.bharatcore.bounty.model.HunterStats;
import com.sryel.bharatcore.bounty.util.Scheduler;
import com.sryel.bharatcore.bounty.util.Text;
import com.sryel.bharatcore.manager.EconomyManager;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

import java.sql.SQLException;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;

public class BountyService {
    private final BmcBountyPlugin plugin;
    private final DatabaseManager database;
    private final EconomyManager economy;
    private final ConfigManager config;
    private final Set<UUID> claimLocks = ConcurrentHashMap.newKeySet();
    private final Set<UUID> selfBounties = ConcurrentHashMap.newKeySet();
    private Object selfBountyTaskObj = null;

    public BountyService(BmcBountyPlugin plugin, DatabaseManager database, EconomyManager economy, ConfigManager config) {
        this.plugin = plugin;
        this.database = database;
        this.economy = economy;
        this.config = config;
    }

    public void startSelfBountyTask() {
        stopSelfBountyTask();
        if (!config.settings().selfBountyEnabled() || !config.settings().selfBountyBroadcastCoords()) {
            return;
        }
        long interval = config.settings().selfBountyBroadcastIntervalTicks();
        selfBountyTaskObj = Scheduler.runTaskTimer(plugin, this::broadcastSelfBountyCoords, interval, interval);
    }

    public void stopSelfBountyTask() {
        if (selfBountyTaskObj != null) {
            Scheduler.cancelTask(selfBountyTaskObj);
            selfBountyTaskObj = null;
        }
    }

    public boolean isSelfBountied(UUID playerId) {
        return selfBounties.contains(playerId);
    }

    public void markSelfBountied(UUID playerId) {
        selfBounties.add(playerId);
    }

    public void unmarkSelfBountied(UUID playerId) {
        selfBounties.remove(playerId);
    }

    private void broadcastSelfBountyCoords() {
        if (selfBounties.isEmpty()) return;
        for (UUID uuid : selfBounties) {
            Player player = Bukkit.getPlayer(uuid);
            if (player == null || !player.isOnline()) continue;

            bounty(uuid).thenAccept(optional -> {
                if (optional.isEmpty()) {
                    selfBounties.remove(uuid);
                    return;
                }
                Bounty b = optional.get();
                Scheduler.runTaskForEntity(plugin, player, () -> {
                    if (!player.isOnline()) return;
                    org.bukkit.Location loc = player.getLocation();
                    String msg = config.message("self-bounty-coords-broadcast", Map.of(
                            "%player%", player.getName(),
                            "%amount%", economy.format(b.getAmount()),
                            "%world%", loc.getWorld() != null ? loc.getWorld().getName() : "world",
                            "%x%", String.valueOf(loc.getBlockX()),
                            "%y%", String.valueOf(loc.getBlockY()),
                            "%z%", String.valueOf(loc.getBlockZ())
                    ));
                    Bukkit.broadcastMessage(msg);

                    String soundName = config.settings().selfBountyBroadcastSound();
                    try {
                        Sound sound = Sound.valueOf(soundName.toUpperCase(Locale.ROOT));
                        for (Player online : Bukkit.getOnlinePlayers()) {
                            online.playSound(online.getLocation(), sound, 0.6f, 1.0f);
                        }
                    } catch (Exception ignored) {}
                });
            });
        }
    }

    public boolean acquireClaimLock(UUID targetId) {
        return claimLocks.add(targetId);
    }

    public void releaseClaimLock(UUID targetId) {
        claimLocks.remove(targetId);
    }

    public CompletableFuture<Boolean> addBounty(Player placer, OfflinePlayer target, double amount) {
        Settings settings = config.settings();
        if (settings.preventSelfClaims() && target.getUniqueId().equals(placer.getUniqueId())) {
            placer.sendMessage(config.message("self-bounty"));
            return CompletableFuture.completedFuture(false);
        }
        if (amount < settings.minBounty()) {
            placer.sendMessage(config.message("amount-too-low", Map.of("%min%", economy.format(settings.minBounty()))));
            return CompletableFuture.completedFuture(false);
        }
        if (amount > settings.maxBounty()) {
            placer.sendMessage(config.message("amount-too-high", Map.of("%max%", economy.format(settings.maxBounty()))));
            return CompletableFuture.completedFuture(false);
        }
        double tax = amount * (settings.taxPercent() / 100.0);
        double totalCost = amount + tax;
        if (!economy.has(placer.getUniqueId(), totalCost)) {
            placer.sendMessage(config.message("not-enough-money", Map.of("%amount%", economy.format(totalCost))));
            return CompletableFuture.completedFuture(false);
        }
        // Withdraw synchronously (EconomyManager handles in-memory update)
        economy.withdraw(placer.getUniqueId(), totalCost, "BOUNTY_PLACE", null);

        return CompletableFuture.supplyAsync(() -> {
            try {
                Optional<Bounty> existing = database.findBounty(target.getUniqueId());
                Bounty bounty = existing.orElse(new Bounty(target.getUniqueId(), safeName(target), 0.0, System.currentTimeMillis()));
                bounty.setTargetName(safeName(target));
                bounty.setAmount(bounty.getAmount() + amount);
                bounty.setUpdatedAt(System.currentTimeMillis());
                database.saveBounty(bounty);
                database.addContribution(target.getUniqueId(), safeName(target), placer.getUniqueId(), placer.getName(), amount);
                Scheduler.runTask(plugin, () -> broadcastAdded(placer, target, amount, bounty.getAmount()));
                return true;
            } catch (SQLException exception) {
                plugin.getLogger().log(Level.SEVERE, "Could not add bounty", exception);
                // Refund on failure
                economy.deposit(placer.getUniqueId(), totalCost, "BOUNTY_PLACE_REFUND", null);
                return false;
            }
        }, plugin.databaseExecutor());
    }

    public CompletableFuture<Boolean> addSelfBounty(Player player, double amount) {
        Settings settings = config.settings();
        if (!settings.selfBountyEnabled()) {
            player.sendMessage(config.message("self-bounty-disabled"));
            return CompletableFuture.completedFuture(false);
        }
        if (amount < settings.selfBountyMin()) {
            player.sendMessage(config.message("amount-too-low", Map.of("%min%", economy.format(settings.selfBountyMin()))));
            return CompletableFuture.completedFuture(false);
        }
        if (amount > settings.selfBountyMax()) {
            player.sendMessage(config.message("amount-too-high", Map.of("%max%", economy.format(settings.selfBountyMax()))));
            return CompletableFuture.completedFuture(false);
        }
        double tax = amount * (settings.selfBountyTaxPercent() / 100.0);
        double totalCost = amount + tax;
        if (!economy.has(player.getUniqueId(), totalCost)) {
            player.sendMessage(config.message("not-enough-money", Map.of("%amount%", economy.format(totalCost))));
            return CompletableFuture.completedFuture(false);
        }

        economy.withdraw(player.getUniqueId(), totalCost, "SELF_BOUNTY_PLACE", null);

        return CompletableFuture.supplyAsync(() -> {
            try {
                Optional<Bounty> existing = database.findBounty(player.getUniqueId());
                Bounty bounty = existing.orElse(new Bounty(player.getUniqueId(), player.getName(), 0.0, System.currentTimeMillis()));
                bounty.setTargetName(player.getName());
                bounty.setAmount(bounty.getAmount() + amount);
                bounty.setUpdatedAt(System.currentTimeMillis());
                database.saveBounty(bounty);
                database.addContribution(player.getUniqueId(), player.getName(), player.getUniqueId(), player.getName(), amount);

                markSelfBountied(player.getUniqueId());

                Scheduler.runTask(plugin, () -> {
                    if (settings.selfBountyGlowing()) {
                        player.setGlowing(true);
                    }
                    Bukkit.broadcastMessage(config.message("self-bounty-placed", Map.of(
                            "%player%", player.getName(),
                            "%amount%", economy.format(bounty.getAmount())
                    )));
                    player.playSound(player.getLocation(), Sound.ENTITY_ENDER_DRAGON_GROWL, 0.9f, 1.0f);

                    // Immediate coordinate broadcast
                    org.bukkit.Location loc = player.getLocation();
                    String coordsMsg = config.message("self-bounty-coords-broadcast", Map.of(
                            "%player%", player.getName(),
                            "%amount%", economy.format(bounty.getAmount()),
                            "%world%", loc.getWorld() != null ? loc.getWorld().getName() : "world",
                            "%x%", String.valueOf(loc.getBlockX()),
                            "%y%", String.valueOf(loc.getBlockY()),
                            "%z%", String.valueOf(loc.getBlockZ())
                    ));
                    Bukkit.broadcastMessage(coordsMsg);
                });
                return true;
            } catch (SQLException exception) {
                plugin.getLogger().log(Level.SEVERE, "Could not add self bounty", exception);
                economy.deposit(player.getUniqueId(), totalCost, "SELF_BOUNTY_REFUND", null);
                return false;
            }
        }, plugin.databaseExecutor());
    }

    public CompletableFuture<Boolean> removeBounty(OfflinePlayer target) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                database.deleteBounty(target.getUniqueId());
                unmarkSelfBountied(target.getUniqueId());
                return true;
            } catch (SQLException exception) {
                plugin.getLogger().log(Level.SEVERE, "Could not remove bounty", exception);
                return false;
            }
        }, plugin.databaseExecutor());
    }

    public CompletableFuture<Optional<Bounty>> bounty(UUID targetId) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                return database.findBounty(targetId);
            } catch (SQLException exception) {
                plugin.getLogger().log(Level.SEVERE, "Could not load bounty", exception);
                return Optional.empty();
            }
        }, plugin.databaseExecutor());
    }

    public CompletableFuture<List<Bounty>> topBounties(int limit) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                return database.topBounties(limit);
            } catch (SQLException exception) {
                plugin.getLogger().log(Level.SEVERE, "Could not load top bounties", exception);
                return List.of();
            }
        }, plugin.databaseExecutor());
    }

    public CompletableFuture<List<Bounty>> newestBounties(int limit) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                return database.newestBounties(limit);
            } catch (SQLException exception) {
                plugin.getLogger().log(Level.SEVERE, "Could not load newest bounties", exception);
                return List.of();
            }
        }, plugin.databaseExecutor());
    }

    public CompletableFuture<List<HunterStats>> topHunters(String column, int limit) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                return database.topStats(column, limit);
            } catch (SQLException exception) {
                plugin.getLogger().log(Level.SEVERE, "Could not load top hunters", exception);
                return List.of();
            }
        }, plugin.databaseExecutor());
    }

    public CompletableFuture<HunterStats> stats(OfflinePlayer player) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                return database.findStats(player.getUniqueId(), safeName(player));
            } catch (SQLException exception) {
                plugin.getLogger().log(Level.SEVERE, "Could not load stats", exception);
                return new HunterStats(player.getUniqueId(), safeName(player));
            }
        }, plugin.databaseExecutor());
    }

    /**
     * Unified, atomic, and extremely robust bounty claim handler.
     * Deletes bounty BEFORE processing payout to eliminate race conditions.
     */
    public void processBountyClaim(Player killer, Player target) {
        UUID targetId = target.getUniqueId();
        UUID killerId = killer.getUniqueId();
        String targetName = target.getName();
        String killerName = killer.getName();

        CompletableFuture.runAsync(() -> {
            try {
                // 1. Confirm bounty exists in DB
                Optional<Bounty> optional = database.findBounty(targetId);
                if (optional.isEmpty()) {
                    releaseClaimLock(targetId);
                    return;
                }
                Bounty bounty = optional.get();

                // 2. Anti-abuse checks
                if (!checkClaimEligibility(killer, target)) {
                    releaseClaimLock(targetId);
                    return;
                }

                // 3. ATOMIC DELETION FIRST — prevents duplicate claims
                database.deleteBounty(targetId);
                unmarkSelfBountied(targetId);

                // 4. Exact bounty payout
                double payout = bounty.getAmount();

                // Complete any active contract (no bonus cash, strict policy)
                Optional<Contract> contract = database.activeContract(killerId, targetId);
                if (contract.isPresent()) {
                    database.completeContract(contract.get().getId());
                }

                plugin.getLogger().info("[Bounty Log] Target=" + targetName + " (" + targetId +
                        "), Killer=" + killerName + " (" + killerId + "), Payout=" + payout);

                // 5. Update killer statistics
                HunterStats stats = database.findStats(killerId, killerName);
                stats.setPlayerName(killerName);
                stats.setKills(stats.getKills() + 1);
                stats.setStreak(stats.getStreak() + 1);
                stats.setBestStreak(Math.max(stats.getBestStreak(), stats.getStreak()));
                stats.setEarned(stats.getEarned() + payout);
                stats.setBiggestClaim(Math.max(stats.getBiggestClaim(), payout));
                database.saveStats(stats);

                // 6. Reset victim's streak
                HunterStats victimStats = database.findStats(targetId, targetName);
                victimStats.setPlayerName(targetName);
                victimStats.setStreak(0);
                database.saveStats(victimStats);

                // 7. Record claim
                database.saveClaim(killerId, killerName, targetId, targetName, payout);

                // 8. Daily mission progress
                DailyMission mission = database.dailyMission(killerId);
                mission.setProgress(mission.getProgress() + 1);
                if (!mission.isClaimed() && mission.getProgress() >= config.settings().dailyRequiredKills()) {
                    mission.setClaimed(true);
                    double dailyReward = config.settings().dailyReward();
                    economy.deposit(killerId, dailyReward, "BOUNTY_DAILY_MISSION", null);
                    // Notify killer on main thread
                    Scheduler.runTaskForEntity(plugin, killer, () ->
                            killer.sendMessage(Text.color("&6&lDaily Mission Complete! &a+" + economy.format(dailyReward))));
                }
                database.saveDailyMission(mission);

                // 9. Payout on killer's region thread
                Scheduler.runTaskForEntity(plugin, killer, () -> finishClaim(killer, targetId, targetName, payout));

            } catch (Exception exception) {
                plugin.getLogger().log(Level.SEVERE, "Error during bounty claim for target " + targetName, exception);
                releaseClaimLock(targetId);
            }
        }, plugin.databaseExecutor());
    }

    /**
     * Checks anti-abuse eligibility for a bounty claim.
     */
    public boolean checkClaimEligibility(Player killer, Player target) {
        Settings settings = config.settings();
        if (settings.preventSelfClaims() && killer.getUniqueId().equals(target.getUniqueId())) {
            killer.sendMessage(config.message("self-bounty"));
            return false;
        }
        if (settings.preventSameIpClaims() && sameAddress(killer, target)) {
            killer.sendMessage(Text.color("&cAnti-Abuse: You cannot claim bounties on players with the same IP address."));
            return false;
        }
        try {
            long now = System.currentTimeMillis();

            int recent = database.countClaims(killer.getUniqueId(), target.getUniqueId(), now - settings.sameVictimWindowMillis());
            if (recent > 0) {
                killer.sendMessage(Text.color("&cAnti-Abuse: You must wait before claiming another bounty on this player."));
                return false;
            }

            int daily = database.countClaims(killer.getUniqueId(), target.getUniqueId(), now - 86_400_000L);
            if (daily >= settings.maxClaimsPerTargetPerDay()) {
                killer.sendMessage(Text.color("&cAnti-Abuse: Daily bounty claim limit on this player has been reached."));
                return false;
            }

            long claimCooldown = settings.claimCooldownMillis();
            if (claimCooldown > 0) {
                int recentClaims = database.countRecentKillerClaims(killer.getUniqueId(), now - claimCooldown);
                if (recentClaims > 0) {
                    killer.sendMessage(Text.color("&cAnti-Abuse: Claim cooldown is active. Wait before claiming another bounty."));
                    return false;
                }
            }
            return true;
        } catch (SQLException exception) {
            plugin.getLogger().log(Level.SEVERE, "Error during anti-abuse check for " + killer.getName(), exception);
            return false;
        }
    }

    public CompletableFuture<List<ClaimRecord>> recentClaims(int limit) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                return database.recentClaims(limit);
            } catch (SQLException exception) {
                plugin.getLogger().log(Level.SEVERE, "Could not load recent claims", exception);
                return List.of();
            }
        }, plugin.databaseExecutor());
    }

    public int wantedLevel(double amount) {
        Map<String, Object> section = plugin.getConfig().getConfigurationSection("wanted.thresholds") == null
                ? Map.of()
                : plugin.getConfig().getConfigurationSection("wanted.thresholds").getValues(false);
        return section.entrySet().stream()
                .filter(entry -> amount >= Double.parseDouble(String.valueOf(entry.getValue())))
                .map(entry -> Integer.parseInt(entry.getKey()))
                .max(Comparator.naturalOrder())
                .orElse(0);
    }

    private void finishClaim(Player killer, UUID targetId, String targetName, double payout) {
        try {
            // Deposit via BharatCore — auto-logged in bharat_economy_history as BOUNTY_CLAIM
            economy.deposit(killer.getUniqueId(), payout, "BOUNTY_CLAIM", null);

            killer.sendMessage(config.message("bounty-claimed-killer", Map.of(
                    "%killer%", killer.getName(),
                    "%target%", targetName,
                    "%amount%", economy.format(payout))));

            Bukkit.broadcastMessage(config.message("bounty-claimed", Map.of(
                    "%killer%", killer.getName(),
                    "%target%", targetName,
                    "%amount%", economy.format(payout))));

            killer.sendTitle(Text.color("&6&lBOUNTY CLAIMED"), Text.color("&a+" + economy.format(payout)), 10, 45, 15);

            killer.spigot().sendMessage(net.md_5.bungee.api.ChatMessageType.ACTION_BAR,
                    net.md_5.bungee.api.chat.TextComponent.fromLegacyText(Text.color(
                            "&aYou earned &6" + economy.format(payout) + " &afor eliminating &c" + targetName)));

            killer.playSound(killer.getLocation(), Sound.UI_TOAST_CHALLENGE_COMPLETE, 0.85f, 1.0f);
        } finally {
            releaseClaimLock(targetId);
        }
    }

    private void broadcastAdded(Player placer, OfflinePlayer target, double amount, double total) {
        Bukkit.broadcastMessage(config.message("bounty-added", Map.of(
                "%placer%", placer.getName(),
                "%target%", safeName(target),
                "%amount%", economy.format(amount),
                "%total%", economy.format(total))));
        placer.playSound(placer.getLocation(), Sound.BLOCK_NOTE_BLOCK_PLING, 0.8f, 1.4f);
    }

    private boolean sameAddress(Player first, Player second) {
        if (first.getAddress() == null || second.getAddress() == null) return false;
        return first.getAddress().getAddress().equals(second.getAddress().getAddress());
    }

    public static String safeName(OfflinePlayer player) {
        return player.getName() == null ? player.getUniqueId().toString().substring(0, 8) : player.getName();
    }
}
