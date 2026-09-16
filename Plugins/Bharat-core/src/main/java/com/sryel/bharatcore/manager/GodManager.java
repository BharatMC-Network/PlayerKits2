package com.sryel.bharatcore.manager;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.model.PlayerProfile;
import com.sryel.bharatcore.utils.CC;
import com.sryel.bharatcore.utils.SchedulerUtil;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class GodManager {

    private final BharatCore plugin;
    private final Set<UUID> activeGods = ConcurrentHashMap.newKeySet();
    private final java.util.Map<UUID, Long> firstHitTimes = new ConcurrentHashMap<>();
    private com.sryel.bharatcore.utils.BCTask timerTask;

    public GodManager(BharatCore plugin) {
        this.plugin = plugin;
        startTimer();
    }

    public void shutdown() {
        if (timerTask != null) {
            timerTask.cancel();
        }
        activeGods.clear();
        firstHitTimes.clear();
    }

    private void startTimer() {
        timerTask = SchedulerUtil.runGlobalTimer(() -> {
            for (UUID uuid : activeGods) {
                Player p = Bukkit.getPlayer(uuid);
                if (p == null || !p.isOnline()) {
                    activeGods.remove(uuid);
                    continue;
                }

                PlayerProfile profile = plugin.getProfileManager().getProfile(uuid);
                if (profile == null) continue;

                long remaining = profile.getGodTimeSeconds();
                if (remaining == -1) {
                    // Unlimited god mode
                } else if (remaining <= 0) {
                    disableGodMode(p);
                    CC.send(p, "<error>Your God Mode has expired!");
                    p.playSound(p.getLocation(), Sound.ENTITY_VILLAGER_NO, 1.0f, 1.0f);
                    continue;
                } else {
                    profile.setGodTimeSeconds(remaining - 1);
                }
                
                // TempFly will override this Actionbar if they are actively flying, which is intended.
                boolean sendActionbarHere = true;
                
                if (plugin.getCombatManager() != null && plugin.getCombatManager().isInCombat(uuid)) {
                    // Do not send actionbar if they are in combat, combat manager takes priority
                    sendActionbarHere = false;
                }
                
                if (sendActionbarHere) {
                    String formatted = formatTime(profile.getGodTimeSeconds());
                    CC.sendActionBar(p, "<warning>Godmode: <white>" + formatted);
                }
            }
        }, 20L, 20L); // 1 second (20 ticks)
    }

    public boolean isGod(UUID uuid) {
        return activeGods.contains(uuid);
    }

    public void enableGodMode(Player p) {
        PlayerProfile profile = plugin.getProfileManager().getProfile(p.getUniqueId());
        if (profile == null) return;
        
        if (profile.getGodTimeSeconds() <= 0) {
            CC.send(p, "<error>You do not have any God time remaining! Purchase it from the /coinshop.");
            return;
        }
        
        activeGods.add(p.getUniqueId());
        
        // Fully heal and extinguish the player
        p.setHealth(p.getMaxHealth());
        p.setFoodLevel(20);
        p.setFireTicks(0);
        p.getActivePotionEffects().forEach(effect -> p.removePotionEffect(effect.getType()));
        
        CC.send(p, "<success>God Mode <warning>enabled<success>! Timer started.");
    }

    public void disableGodMode(Player p) {
        activeGods.remove(p.getUniqueId());
        CC.send(p, "<error>God Mode disabled. Timer paused.");
    }
    
    public void toggleGodMode(Player p) {
        if (isGod(p.getUniqueId())) {
            disableGodMode(p);
        } else {
            enableGodMode(p);
        }
    }

    public void addTime(UUID uuid, long seconds) {
        PlayerProfile profile = plugin.getProfileManager().getProfile(uuid);
        if (profile != null) {
            profile.setGodTimeSeconds(profile.getGodTimeSeconds() + seconds);
        }
    }

    public String formatTime(long totalSeconds) {
        if (totalSeconds == -1) return "Unlimited";
        
        long h = totalSeconds / 3600;
        long m = (totalSeconds % 3600) / 60;
        long s = totalSeconds % 60;
        
        if (h > 0) return h + "h " + m + "m " + s + "s";
        if (m > 0) return m + "m " + s + "s";
        return s + "s";
    }

    public long getLastHitTime(UUID uuid) {
        return firstHitTimes.getOrDefault(uuid, 0L);
    }

    public void recordHitTime(UUID uuid) {
        firstHitTimes.put(uuid, System.currentTimeMillis());
    }

    public void clearHitTime(UUID uuid) {
        firstHitTimes.remove(uuid);
    }

    public void handleQuit(UUID uuid) {
        activeGods.remove(uuid);
        firstHitTimes.remove(uuid);
    }
}
