package net.bharatmc.pvp.ffa;

import net.bharatmc.pvp.BharatPVP;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Bounty System: when a player's FFA killstreak exceeds a threshold,
 * a server-wide bounty is placed on them. Killing them pays out a reward.
 */
public class BountyManager {

    private static final int BOUNTY_THRESHOLD = 10; // killstreak required to get a bounty
    private static final int BASE_BOUNTY_COINS = 50; // base reward coins
    private static final int COINS_PER_KILL = 5;     // bonus per extra kill above threshold

    private final BharatPVP plugin;
    // target UUID → bounty metadata
    private final Map<UUID, BountyEntry> activeBounties = new ConcurrentHashMap<>();

    public BountyManager(BharatPVP plugin) {
        this.plugin = plugin;
    }

    /** Called by FFAManager.incrementStreak when a streak milestone is hit. */
    public void checkAndPlaceBounty(Player target, int streak) {
        if (streak < BOUNTY_THRESHOLD) return;
        if (activeBounties.containsKey(target.getUniqueId())) {
            // Refresh reward as streak grows
            activeBounties.get(target.getUniqueId()).reward = calcReward(streak);
            return;
        }

        int reward = calcReward(streak);
        activeBounties.put(target.getUniqueId(), new BountyEntry(target.getUniqueId(), target.getName(), reward));

        // Server-wide announcement
        Component msg = Component.text("☠ BOUNTY ", NamedTextColor.DARK_RED, TextDecoration.BOLD)
                .append(Component.text("Kill ", NamedTextColor.RED))
                .append(Component.text(target.getName(), NamedTextColor.GOLD, TextDecoration.BOLD))
                .append(Component.text(" (" + streak + " killstreak) for ", NamedTextColor.RED))
                .append(Component.text(reward + " coins!", NamedTextColor.YELLOW, TextDecoration.BOLD));

        Bukkit.broadcast(msg);

        // Mark with glowing effect so they're visible
        plugin.getServer().getRegionScheduler().run(plugin, target.getLocation(), t -> {
            target.setGlowing(true);
        });
    }

    /** Called when the bounty target is killed. */
    public void processBountyKill(Player killer, Player victim) {
        BountyEntry bounty = activeBounties.remove(victim.getUniqueId());
        if (bounty == null) return;

        // Remove glow
        plugin.getServer().getRegionScheduler().run(plugin, victim.getLocation(), t ->
            victim.setGlowing(false)
        );

        // Award coins to killer
        plugin.getDatabaseManager().addCoins(killer.getUniqueId(), bounty.reward);

        Component announcement = Component.text("☠ BOUNTY CLAIMED! ", NamedTextColor.GOLD, TextDecoration.BOLD)
                .append(Component.text(killer.getName(), NamedTextColor.AQUA, TextDecoration.BOLD))
                .append(Component.text(" eliminated ", NamedTextColor.GRAY))
                .append(Component.text(victim.getName(), NamedTextColor.RED))
                .append(Component.text(" and claimed ", NamedTextColor.GRAY))
                .append(Component.text(bounty.reward + " coins!", NamedTextColor.YELLOW, TextDecoration.BOLD));

        Bukkit.broadcast(announcement);
        killer.sendMessage(Component.text("§a+§e" + bounty.reward + " §acoins from bounty added to your balance!"));
    }

    /** Called when a bounty target dies to lava/fall/etc (not player kill — bounty resets). */
    public void clearBounty(Player target) {
        BountyEntry b = activeBounties.remove(target.getUniqueId());
        if (b == null) return;
        plugin.getServer().getRegionScheduler().run(plugin, target.getLocation(), t ->
            target.setGlowing(false)
        );
        Bukkit.broadcast(Component.text("☠ ", NamedTextColor.DARK_RED)
                .append(Component.text(target.getName(), NamedTextColor.RED))
                .append(Component.text("'s bounty expired (non-combat death).", NamedTextColor.GRAY)));
    }

    public boolean hasBounty(UUID uuid) {
        return activeBounties.containsKey(uuid);
    }

    public BountyEntry getBounty(UUID uuid) {
        return activeBounties.get(uuid);
    }

    public Map<UUID, BountyEntry> getActiveBounties() {
        return activeBounties;
    }

    private int calcReward(int streak) {
        return BASE_BOUNTY_COINS + (streak - BOUNTY_THRESHOLD) * COINS_PER_KILL;
    }

    public static class BountyEntry {
        public final UUID targetId;
        public final String targetName;
        public int reward;

        public BountyEntry(UUID targetId, String targetName, int reward) {
            this.targetId = targetId;
            this.targetName = targetName;
            this.reward = reward;
        }
    }
}
