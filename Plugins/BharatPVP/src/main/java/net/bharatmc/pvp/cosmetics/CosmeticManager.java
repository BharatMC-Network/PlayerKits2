package net.bharatmc.pvp.cosmetics;

import net.bharatmc.pvp.BharatPVP;
import org.bukkit.*;
import org.bukkit.entity.Player;
import org.bukkit.metadata.FixedMetadataValue;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 * Manages premium kill effects and cosmestics for BharatPVP.
 */
public class CosmeticManager {

    private final BharatPVP plugin;
    private final Map<UUID, String> selectedEffects = new HashMap<>();
    private final Map<UUID, String> selectedMessages = new HashMap<>();

    public CosmeticManager(BharatPVP plugin) {
        this.plugin = plugin;
    }

    public void setEffect(Player player, String effectName) {
        selectedEffects.put(player.getUniqueId(), effectName);
        player.setMetadata("kill_effect", new FixedMetadataValue(plugin, effectName));
    }

    public String getEffect(Player player) {
        return selectedEffects.getOrDefault(player.getUniqueId(), "NONE");
    }

    public void playKillEffect(Player winner, Location deathLocation) {
        String effect = getEffect(winner);
        
        switch (effect.toUpperCase()) {
            case "LIGHTNING" -> playLightning(deathLocation);
            case "EXPLOSION" -> playExplosion(deathLocation);
            case "BLOOD" -> playBlood(deathLocation);
            case "HEARTS" -> playHearts(deathLocation);
            case "FROST" -> playFrost(deathLocation);
            case "FIREWORK" -> playFirework(deathLocation);
            case "CLOUD" -> playCloud(deathLocation);
            case "BUBBLES" -> playBubbles(deathLocation);
            case "VOID" -> playVoid(deathLocation);
            case "FLAME" -> playFlame(deathLocation);
            default -> {} // No effect
        }
    }

    private void playLightning(Location loc) {
        loc.getWorld().strikeLightningEffect(loc);
        loc.getWorld().playSound(loc, Sound.ENTITY_LIGHTNING_BOLT_THUNDER, 1.0f, 1.0f);
    }

    private void playExplosion(Location loc) {
        loc.getWorld().spawnParticle(Particle.EXPLOSION, loc.clone().add(0, 1, 0), 10, 0.5, 0.5, 0.5, 0.1);
        loc.getWorld().playSound(loc, Sound.ENTITY_GENERIC_EXPLODE, 1.0f, 1.0f);
    }

    private void playBlood(Location loc) {
        loc.getWorld().spawnParticle(Particle.BLOCK, loc.clone().add(0, 1, 0), 50, 0.3, 0.5, 0.3, 0.1, Material.REDSTONE_BLOCK.createBlockData());
        loc.getWorld().playSound(loc, Sound.ENTITY_PLAYER_HURT, 1.0f, 0.5f);
    }

    private void playHearts(Location loc) {
        loc.getWorld().spawnParticle(Particle.HEART, loc.clone().add(0, 2, 0), 10, 0.5, 1.0, 0.5, 0.1);
        loc.getWorld().playSound(loc, Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1.0f, 1.0f);
    }

    private void playFrost(Location loc) {
        loc.getWorld().spawnParticle(Particle.SNOWFLAKE, loc.clone().add(0, 1, 0), 30, 0.5, 1.0, 0.5, 0.05);
        loc.getWorld().playSound(loc, Sound.BLOCK_GLASS_BREAK, 1.0f, 1.2f);
    }

    private void playFirework(Location loc) {
        org.bukkit.entity.Firework fw = loc.getWorld().spawn(loc.clone().add(0, 1, 0), org.bukkit.entity.Firework.class);
        org.bukkit.inventory.meta.FireworkMeta fm = fw.getFireworkMeta();
        fm.addEffect(FireworkEffect.builder().withColor(Color.RED, Color.ORANGE).withFade(Color.YELLOW).with(FireworkEffect.Type.BALL_LARGE).build());
        fm.setPower(0);
        fw.setFireworkMeta(fm);
        fw.detonate();
    }

    private void playCloud(Location loc) {
        loc.getWorld().spawnParticle(Particle.CLOUD, loc.clone().add(0, 1, 0), 40, 0.5, 0.5, 0.5, 0.1);
        loc.getWorld().playSound(loc, Sound.ENTITY_GHAST_SHOOT, 0.5f, 0.5f);
    }

    private void playBubbles(Location loc) {
        loc.getWorld().spawnParticle(Particle.BUBBLE, loc.clone().add(0, 1, 0), 50, 0.4, 0.8, 0.4, 0.1);
        loc.getWorld().playSound(loc, Sound.BLOCK_BUBBLE_COLUMN_BUBBLE_POP, 1.0f, 1.0f);
    }

    private void playVoid(Location loc) {
        loc.getWorld().spawnParticle(Particle.PORTAL, loc.clone().add(0, 1, 0), 60, 0.5, 1.0, 0.5, 0.05);
        loc.getWorld().playSound(loc, Sound.BLOCK_PORTAL_TRAVEL, 0.5f, 1.5f);
    }

    private void playFlame(Location loc) {
        loc.getWorld().spawnParticle(Particle.FLAME, loc.clone().add(0, 1, 0), 50, 0.5, 0.5, 0.5, 0.05);
        loc.getWorld().playSound(loc, Sound.ENTITY_BLAZE_SHOOT, 1.0f, 1.0f);
    }
    
    public void setMessage(Player player, String messageId) {
        selectedMessages.put(player.getUniqueId(), messageId);
        player.setMetadata("kill_message", new FixedMetadataValue(plugin, messageId));
    }

    public String getMessage(Player player) {
        return selectedMessages.getOrDefault(player.getUniqueId(), "DEFAULT");
    }

    public void announceKill(Player winner, Player loser) {
        String messageType = getMessage(winner);
        String msg = switch (messageType.toUpperCase()) {
            case "GRUMPY" -> "§c" + loser.getName() + " §7found out §6" + winner.getName() + " §7is just better.";
            case "TOXIC" -> "§6" + winner.getName() + " §7sent §c" + loser.getName() + " §7to the shadow realm. L.";
            case "WESTERN" -> "§c" + loser.getName() + " §7was outdrawn by §6" + winner.getName() + "§7.";
            case "MEME" -> "§c" + loser.getName() + " §7tried to be him, but §6" + winner.getName() + " §7IS him.";
            case "MAGIC" -> "§6" + winner.getName() + " §7vanished §c" + loser.getName() + " §7into thin air.";
            default -> "§6" + winner.getName() + " §7slaughtered §c" + loser.getName() + "§7.";
        };

        winner.sendMessage(msg);
        loser.sendMessage(msg);
    }
}
