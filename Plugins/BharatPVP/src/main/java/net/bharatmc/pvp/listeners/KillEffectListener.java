package net.bharatmc.pvp.listeners;

import net.bharatmc.pvp.BharatPVP;
import net.bharatmc.pvp.ranking.PlayerProfile;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;

public class KillEffectListener implements Listener {

    private final BharatPVP plugin;

    public KillEffectListener(BharatPVP plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onDeath(PlayerDeathEvent e) {
        Player victim = e.getEntity();
        Player killer = victim.getKiller();

        if (killer == null) return;

        PlayerProfile killerProfile = plugin.getRankingManager().getProfile(killer.getUniqueId());
        if (killerProfile == null) return;

        String killMessage = killerProfile.getCosmetic("KILL_MESSAGE");
        if (!"NONE".equalsIgnoreCase(killMessage)) {
            String msg = "§8[§c!§8] §6" + killer.getName() + " §e" + getKillMessage(killMessage) + " §c" + victim.getName() + "§e!";
            e.deathMessage(net.kyori.adventure.text.minimessage.MiniMessage.miniMessage().deserialize(msg));
        }

        String killEffect = killerProfile.getCosmetic("KILL_EFFECT");
        if (!"NONE".equalsIgnoreCase(killEffect)) {
            applyKillEffect(killer, victim, killEffect);
        }
    }

    private String getKillMessage(String key) {
        return switch (key.toUpperCase()) {
            case "SLAPPED" -> "slapped";
            case "DESTROYED" -> "obliterated";
            case "REKT" -> "absolutely rekt";
            case "GGWP" -> "sent a polite GG to";
            default -> "killed";
        };
    }

    private void applyKillEffect(Player killer, Player victim, String effect) {
        switch (effect.toUpperCase()) {
            case "LIGHTNING" -> victim.getWorld().strikeLightningEffect(victim.getLocation());
            case "EXPLOSION" -> victim.getWorld().spawnParticle(org.bukkit.Particle.EXPLOSION, victim.getLocation(), 1);
            case "BLOOD" -> victim.getWorld().spawnParticle(org.bukkit.Particle.BLOCK, victim.getLocation(), 50, 0.2, 0.2, 0.2, org.bukkit.Material.REDSTONE_BLOCK.createBlockData());
            case "FIREWORK" -> {
                org.bukkit.entity.Firework fw = victim.getWorld().spawn(victim.getLocation(), org.bukkit.entity.Firework.class);
                org.bukkit.inventory.meta.FireworkMeta fwm = fw.getFireworkMeta();
                fwm.addEffect(org.bukkit.FireworkEffect.builder().withColor(org.bukkit.Color.RED).withFade(org.bukkit.Color.ORANGE).with(org.bukkit.FireworkEffect.Type.BALL_LARGE).build());
                fw.setFireworkMeta(fwm);
                fw.detonate();
            }
        }
    }
}
