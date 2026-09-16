package com.sryel.bharatcore.manager;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import org.bukkit.entity.Player;
import org.bukkit.permissions.PermissionAttachmentInfo;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Manages per-player cooldowns for perk commands.
 *
 * <p>Cooldown durations are defined dynamically via permission nodes in LuckPerms
 * (or any permissions plugin) using the format:
 * <pre>bharatcore.perks.&lt;perkName&gt;.&lt;seconds&gt;</pre>
 *
 * <p>Examples:
 * <ul>
 *   <li>{@code bharatcore.perks.heal.60}  → 60-second cooldown on /heal</li>
 *   <li>{@code bharatcore.perks.feed.30}  → 30-second cooldown on /feed</li>
 *   <li>{@code bharatcore.perks.repair.120} → 2-minute cooldown on /repair</li>
 * </ul>
 *
 * <p>If a player has multiple cooldown nodes for the same perk (e.g. from multiple groups),
 * the <strong>lowest (most permissive)</strong> cooldown wins.
 *
 * <p>If no cooldown node is found, the perk executes with no cooldown.
 * Bypass permission: {@code bharatcore.perks.cooldown.bypass}
 */
public class PerkCooldownManager {

    private static final String BYPASS_PERMISSION = "bharatcore.perks.cooldown.bypass";
    private static final String PERK_PERM_PREFIX  = "bharatcore.perks.";

    /** UUID → (perkName → last-use timestamp in milliseconds) */
    private final Map<UUID, Map<String, Long>> cooldownMap = new ConcurrentHashMap<>();

    private final BharatCore plugin;

    public PerkCooldownManager(BharatCore plugin) {
        this.plugin = plugin;
    }

    /**
     * Resolves the cooldown (in seconds) this player has for the given perk by scanning
     * their effective permissions for a node matching {@code bharatcore.perks.<perk>.<seconds>}.
     *
     * @param player   the player to check
     * @param perkName the perk identifier (e.g. "heal", "feed", "repair")
     * @return cooldown in seconds, or 0 if no cooldown node is found
     */
    public int getCooldownSeconds(Player player, String perkName) {
        int lowest = Integer.MAX_VALUE;
        String prefix = PERK_PERM_PREFIX + perkName + ".";

        for (PermissionAttachmentInfo pai : player.getEffectivePermissions()) {
            if (!pai.getValue()) continue; // Skip negated permissions
            String perm = pai.getPermission();
            if (!perm.startsWith(prefix)) continue;

            String suffix = perm.substring(prefix.length());
            try {
                int secs = Integer.parseInt(suffix);
                if (secs >= 0 && secs < lowest) {
                    lowest = secs;
                }
            } catch (NumberFormatException ignored) {
                // Node like bharatcore.perks.heal.others — not a cooldown node, skip
            }
        }

        if (lowest == Integer.MAX_VALUE) {
            // Apply default hardcoded cooldowns if needed
            if (perkName.equalsIgnoreCase("skull")) {
                return 1800; // 30 minutes default cooldown for /skull to prevent abuse
            }
            return 0;
        }
        return lowest;
    }

    /**
     * Checks whether the player is still on cooldown for a perk.
     * If they are, sends them an informative message and returns {@code true}.
     * If not, records the current timestamp and returns {@code false}.
     *
     * @param player   the executing player
     * @param perkName the perk identifier (must match the permission suffix, e.g. "heal")
     * @return {@code true} if the player is on cooldown and the command should be blocked,
     *         {@code false} if the command can proceed
     */
    public boolean isOnCooldown(Player player, String perkName) {
        // Bypass permission — admins/staff skip cooldowns entirely
        if (player.hasPermission(BYPASS_PERMISSION)) return false;

        int cooldownSecs = getCooldownSeconds(player, perkName);
        if (cooldownSecs <= 0) return false; // No cooldown configured

        long now = System.currentTimeMillis();
        Map<String, Long> playerCooldowns = cooldownMap.computeIfAbsent(player.getUniqueId(), k -> new HashMap<>());

        Long lastUsed = playerCooldowns.get(perkName);
        if (lastUsed != null) {
            long elapsedMs  = now - lastUsed;
            long cooldownMs = (long) cooldownSecs * 1000L;
            if (elapsedMs < cooldownMs) {
                long remainingSecs = (long) Math.ceil((cooldownMs - elapsedMs) / 1000.0);
                CC.send(player, "<error>You must wait <white>" + formatTime(remainingSecs) + " <error>before using <white>/" + perkName + " <error>again.");
                return true;
            }
        }

        // Not on cooldown — stamp this usage
        playerCooldowns.put(perkName, now);
        return false;
    }

    /**
     * Forcefully resets a specific perk cooldown for a player (e.g. admin reset).
     */
    public void resetCooldown(Player player, String perkName) {
        Map<String, Long> playerCooldowns = cooldownMap.get(player.getUniqueId());
        if (playerCooldowns != null) {
            playerCooldowns.remove(perkName);
        }
    }

    /**
     * Clears all perk cooldowns for a player — called on disconnect to free memory.
     */
    public void clearPlayer(UUID uuid) {
        cooldownMap.remove(uuid);
    }

    /** Returns a human-readable time string, e.g. "1m 30s" or "45s". */
    private String formatTime(long totalSeconds) {
        if (totalSeconds <= 0) return "0s";
        long minutes = totalSeconds / 60;
        long seconds = totalSeconds % 60;
        if (minutes > 0 && seconds > 0) return minutes + "m " + seconds + "s";
        if (minutes > 0) return minutes + "m";
        return seconds + "s";
    }
}
