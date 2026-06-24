package net.bharatmc.pvp.utils;

import net.bharatmc.pvp.BharatPVP;
import net.bharatmc.pvp.ranking.PlayerProfile;
import org.bukkit.Location;
import org.bukkit.Particle;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

/**
 * Utility class for handling premium visual and sound animations.
 */
public class AnimationUtils {

    /**
     * Plays a "Crystal Pop" animation for a player.
     * This creates a high-quality burst of particles and layered sounds
     * that mimic the shattering of an end crystal or glass prism.
     *
     * @param player The player to play the animation for.
     */
    public static void playCrystalPop(Player player) {
        if (player == null || !player.isOnline()) return;

        Location loc = player.getEyeLocation().add(player.getLocation().getDirection().multiply(1.5));
        
        // --- Particle Burst ---
        // Core explosion
        player.spawnParticle(Particle.EXPLOSION, loc, 3, 0.2, 0.2, 0.2, 0.02);
        
        // Crystal shards (End Rods)
        player.spawnParticle(Particle.END_ROD, loc, 35, 0.4, 0.4, 0.4, 0.12);
        
        // Sparkling highlights
        player.spawnParticle(Particle.FIREWORK, loc, 20, 0.3, 0.3, 0.3, 0.08);
        
        // Magic residue
        player.spawnParticle(Particle.INSTANT_EFFECT, loc, 25, 0.5, 0.5, 0.5, 0.1);
        
        // Sharp impact particles
        player.spawnParticle(Particle.CRIT, loc, 15, 0.3, 0.3, 0.3, 0.2);

        // --- Layered Sound Design ---
        PlayerProfile profile = BharatPVP.getInstance().getRankingManager().getProfile(player.getUniqueId());
        if (profile == null || profile.getSetting("SOUNDS")) {
            // High-pitched shattering core
            player.playSound(loc, Sound.BLOCK_GLASS_BREAK, 1.2f, 1.9f);
            
            // Magical ender-shatter
            player.playSound(loc, Sound.ENTITY_ENDER_EYE_DEATH, 0.8f, 1.3f);
            
            // Powerful resonance
            player.playSound(loc, Sound.ENTITY_FIREWORK_ROCKET_BLAST, 1.0f, 1.6f);
            
            // Subtle "pop" impact
            player.playSound(loc, Sound.ENTITY_ITEM_BREAK, 0.7f, 0.6f);
            
            // High chime for "Found!" feeling
            player.playSound(loc, Sound.BLOCK_NOTE_BLOCK_CHIME, 1.0f, 1.5f);
        }
    }

    /**
     * Plays a grand Victory animation for a player.
     */
    public static void playVictoryAnimation(Player player) {
        if (player == null || !player.isOnline()) return;
        Location loc = player.getLocation();

        // Firework burst
        org.bukkit.entity.Firework fw = player.getWorld().spawn(loc.add(0, 1, 0), org.bukkit.entity.Firework.class);
        org.bukkit.inventory.meta.FireworkMeta fwm = fw.getFireworkMeta();
        fwm.addEffect(org.bukkit.FireworkEffect.builder()
                .withColor(org.bukkit.Color.ORANGE, org.bukkit.Color.YELLOW)
                .withFade(org.bukkit.Color.WHITE)
                .with(org.bukkit.FireworkEffect.Type.BALL_LARGE)
                .trail(true)
                .flicker(true)
                .build());
        fw.setFireworkMeta(fwm);
        fw.detonate();

        // Golden Particle Spiral
        for (int i = 0; i < 360; i += 10) {
            double angle = Math.toRadians(i);
            double x = Math.cos(angle);
            double z = Math.sin(angle);
            player.getWorld().spawnParticle(Particle.TOTEM_OF_UNDYING, loc.clone().add(x, 1, z), 2, 0.1, 0.1, 0.1, 0.05);
        }

        player.playSound(loc, Sound.UI_TOAST_CHALLENGE_COMPLETE, 1.0f, 1.0f);
        player.playSound(loc, Sound.ENTITY_PLAYER_LEVELUP, 1.0f, 0.8f);
    }

    /**
     * Plays a somber Defeat animation for a player.
     */
    public static void playDefeatAnimation(Player player) {
        if (player == null || !player.isOnline()) return;
        Location loc = player.getLocation();

        // Dark Ash/Smoke burst
        player.getWorld().spawnParticle(Particle.LARGE_SMOKE, loc.add(0, 1, 0), 30, 0.5, 0.5, 0.5, 0.05);
        player.getWorld().spawnParticle(Particle.SQUID_INK, loc, 20, 0.4, 0.4, 0.4, 0.02);

        player.playSound(loc, Sound.BLOCK_NOTE_BLOCK_BASS, 1.0f, 0.5f);
        player.playSound(loc, Sound.ENTITY_WITHER_SKELETON_DEATH, 0.8f, 0.6f);
    }

    /**
     * Plays a countdown tick animation.
     */
    public static void playCountdownTick(Player player, int second) {
        if (player == null || !player.isOnline()) return;
        
        float pitch = 0.5f + (second * 0.2f); // Pitch increases as we get closer
        player.playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_HAT, 1.0f, Math.min(2.0f, pitch));
        
        // Small puff around feet
        player.spawnParticle(Particle.CLOUD, player.getLocation(), 5, 0.3, 0.1, 0.3, 0.01);
    }

    /**
     * Plays a combat tag animation (e.g. when getting hit).
     */
    public static void playCombatTag(Player player) {
        if (player == null || !player.isOnline()) return;
        
        // Red dust/blood visuals
        player.spawnParticle(Particle.BLOCK, player.getEyeLocation(), 10, 0.2, 0.2, 0.2, 
            org.bukkit.Material.REDSTONE_BLOCK.createBlockData());
            
        player.playSound(player.getLocation(), Sound.BLOCK_NOTE_BLOCK_BIT, 0.8f, 1.2f);
    }

    /**
     * Shows a red screen tint (WorldBorder effect) for a player.
     * 
     * @param player The player to show the tint to.
     * @param active Whether the tint should be active.
     */
    public static void showLowHealthTint(Player player, boolean active) {
        if (player == null || !player.isOnline()) return;
        
        if (active) {
            org.bukkit.WorldBorder wb = org.bukkit.Bukkit.createWorldBorder();
            wb.setCenter(player.getLocation());
            wb.setSize(1);
            wb.setWarningDistance(10); // Trigger red tint
            player.setWorldBorder(wb);
        } else {
            player.setWorldBorder(null);
        }
    }
}
