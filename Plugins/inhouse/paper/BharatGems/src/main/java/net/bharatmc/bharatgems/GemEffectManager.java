package net.bharatmc.bharatgems;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.scheduler.BukkitTask;

import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Manages off-hand-only potion effects via a single centralized scheduler.
 * Tracks effect ownership per-player so unrelated vanilla or plugin effects
 * are never removed.
 */
public class GemEffectManager {

    private final BharatGems plugin;
    private final Map<UUID, ActiveGemState> activeEffects = new ConcurrentHashMap<>();
    private BukkitTask centralizedTask;

    public GemEffectManager(BharatGems plugin) {
        this.plugin = plugin;
    }

    /**
     * Starts the single centralized scheduler. Safely cancels any existing task to prevent duplicates.
     */
    public synchronized void startScheduler() {
        stopScheduler();
        int intervalTicks = plugin.getGemManager().getRefreshIntervalTicks();
        centralizedTask = Bukkit.getScheduler().runTaskTimer(plugin, this::tick, 1L, intervalTicks);
    }

    /**
     * Safely stops the centralized scheduler.
     */
    public synchronized void stopScheduler() {
        if (centralizedTask != null) {
            centralizedTask.cancel();
            centralizedTask = null;
        }
    }

    /**
     * Periodic tick executed by the centralized scheduler across all online players.
     */
    public void tick() {
        for (Player player : Bukkit.getOnlinePlayers()) {
            if (player.isValid()) {
                updatePlayer(player);
            }
        }
    }

    /**
     * Evaluates a player's off-hand slot and applies, refreshes, or removes managed gem effects.
     *
     * @param player Player to inspect
     */
    public void updatePlayer(Player player) {
        if (player == null || !player.isOnline()) {
            return;
        }

        if (player.isDead()) {
            removeTrackedPlayer(player);
            return;
        }

        ItemStack offHand = player.getInventory().getItemInOffHand();
        GemType gemType = plugin.getGemItemFactory().getGemType(offHand);

        if (gemType != null) {
            GemManager.GemConfig config = plugin.getGemManager().getGemConfig(gemType);
            if (config != null && config.isEnabled()) {
                applyOrRefreshEffect(player, gemType, config);
                return;
            }
        }

        // Off-hand does not contain an active gem; remove managed effect if previously applied by BharatGems
        removeManagedEffect(player);
    }

    private void applyOrRefreshEffect(Player player, GemType gemType, GemManager.GemConfig config) {
        PotionEffectType effectType = config.getPotionEffectType();
        int amplifier = config.getAmplifier();
        int durationTicks = config.getDurationTicks();
        boolean particles = config.isParticles();
        boolean icon = config.isIcon();

        UUID uuid = player.getUniqueId();
        ActiveGemState currentState = activeEffects.get(uuid);

        // If the player switched to a different gem or different effect type, remove the old managed effect first
        if (currentState != null && (!currentState.getGemType().equals(gemType) || !currentState.getEffectType().equals(effectType))) {
            player.removePotionEffect(currentState.getEffectType());
        }

        // Check current potion effect on player to avoid unnecessary re-applications
        PotionEffect currentEffect = player.getPotionEffect(effectType);
        boolean needsRefresh = (currentEffect == null)
                || (currentEffect.getAmplifier() != amplifier)
                || (currentEffect.getDuration() <= 25);

        if (needsRefresh) {
            // Apply effect with ambient=false, particles and icon according to configuration
            player.addPotionEffect(new PotionEffect(
                    effectType,
                    durationTicks,
                    amplifier,
                    false,
                    particles,
                    icon
            ));
        }

        // Record ownership of this managed effect
        activeEffects.put(uuid, new ActiveGemState(gemType, effectType, amplifier));
    }

    /**
     * Removes the managed effect from the player if and only if BharatGems applied it.
     * Preserves unrelated potion effects (e.g. from potions, beacons, or other plugins).
     */
    public void removeManagedEffect(Player player) {
        if (player == null) {
            return;
        }
        ActiveGemState state = activeEffects.remove(player.getUniqueId());
        if (state == null) {
            return;
        }

        PotionEffect active = player.getPotionEffect(state.getEffectType());
        // Verify that the effect on the player matches our amplifier before removing
        if (active != null && active.getAmplifier() == state.getAmplifier()) {
            player.removePotionEffect(state.getEffectType());
        }
    }

    /**
     * Cleans up tracked state when a player quits, dies, or disconnects.
     */
    public void removeTrackedPlayer(Player player) {
        if (player != null) {
            removeManagedEffect(player);
        }
    }

    /**
     * Clears all managed effects from all online players and stops the centralized scheduler.
     * Used on plugin reload or shutdown.
     */
    public void clearAllEffects() {
        stopScheduler();
        for (Map.Entry<UUID, ActiveGemState> entry : activeEffects.entrySet()) {
            Player player = Bukkit.getPlayer(entry.getKey());
            if (player != null && player.isOnline()) {
                PotionEffect active = player.getPotionEffect(entry.getValue().getEffectType());
                if (active != null && active.getAmplifier() == entry.getValue().getAmplifier()) {
                    player.removePotionEffect(entry.getValue().getEffectType());
                }
            }
        }
        activeEffects.clear();
    }

    /**
     * Reloads the effect manager, refreshing the scheduler and updating all online players.
     */
    public void reload() {
        startScheduler();
        for (Player player : Bukkit.getOnlinePlayers()) {
            updatePlayer(player);
        }
    }

    /**
     * Represents the tracked active gem effect state for an online player.
     */
    public static class ActiveGemState {
        private final GemType gemType;
        private final PotionEffectType effectType;
        private final int amplifier;

        public ActiveGemState(GemType gemType, PotionEffectType effectType, int amplifier) {
            this.gemType = gemType;
            this.effectType = effectType;
            this.amplifier = amplifier;
        }

        public GemType getGemType() {
            return gemType;
        }

        public PotionEffectType getEffectType() {
            return effectType;
        }

        public int getAmplifier() {
            return amplifier;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            ActiveGemState that = (ActiveGemState) o;
            return amplifier == that.amplifier && gemType == that.gemType && Objects.equals(effectType, that.effectType);
        }

        @Override
        public int hashCode() {
            return Objects.hash(gemType, effectType, amplifier);
        }
    }
}
