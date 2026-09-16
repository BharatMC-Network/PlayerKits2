package com.sryel.bharatcore.manager;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.model.PlayerProfile;
import com.sryel.bharatcore.utils.CC;
import com.sryel.bharatcore.utils.SchedulerUtil;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

public class NightVisionManager {
    private final BharatCore plugin;

    public NightVisionManager(BharatCore plugin) {
        this.plugin = plugin;
        startAntiFlickerTask();
    }

    private void startAntiFlickerTask() {
        // Runs every 2 seconds (40 ticks) - optimized anti-flicker
        SchedulerUtil.runGlobalTimer(() -> {
            if (!plugin.isModuleEnabled("nightvision")) return;
            
            for (Player player : Bukkit.getOnlinePlayers()) {
                PlayerProfile profile = plugin.getProfileManager().getProfile(player.getUniqueId());
                if (profile != null && profile.isNightVisionEnabled()) {
                    PotionEffect effect = player.getPotionEffect(PotionEffectType.NIGHT_VISION);
                    // If effect is missing or less than 15s (300 ticks) remaining, refresh it
                    // This prevents the flickering that starts at 10s.
                    if (effect == null || effect.getDuration() < 300) {
                        player.addPotionEffect(new PotionEffect(PotionEffectType.NIGHT_VISION, 1200, 0, false, false, false));
                    }
                }
            }
        }, 40L, 40L);
    }

    public void toggleNightVision(Player player) {
        PlayerProfile profile = plugin.getProfileManager().getProfile(player.getUniqueId());
        if (profile == null) return;

        boolean enabled = !profile.isNightVisionEnabled();
        profile.setNightVisionEnabled(enabled);

        if (enabled) {
            player.addPotionEffect(new PotionEffect(PotionEffectType.NIGHT_VISION, 1200, 0, false, false, false));
            CC.send(player, "<success>Night vision has been enabled.");
            player.playSound(player.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1f, 1f);
        } else {
            player.removePotionEffect(PotionEffectType.NIGHT_VISION);
            CC.send(player, "<error>Night vision has been disabled.");
            player.playSound(player.getLocation(), Sound.UI_BUTTON_CLICK, 1f, 1f);
        }
    }
}
