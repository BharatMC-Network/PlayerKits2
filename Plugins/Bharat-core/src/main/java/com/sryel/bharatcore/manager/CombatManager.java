package com.sryel.bharatcore.manager;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.BCTask;
import com.sryel.bharatcore.utils.CC;
import com.sryel.bharatcore.utils.SchedulerUtil;
import org.bukkit.Bukkit;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class CombatManager {

    private final BharatCore plugin;
    // Map of Player -> (Map of Enemy -> ExpiryTime)
    private final Map<UUID, Map<UUID, Long>> activeFights = new ConcurrentHashMap<>();
    
    private final int combatDurationSeconds;
    private BCTask combatTask;

    public CombatManager(BharatCore plugin) {
        this.plugin = plugin;
        this.combatDurationSeconds = plugin.getConfig().getInt("combat.combat-duration", 15);
        startTask();
    }

    public void shutdown() {
        if (combatTask != null) {
            combatTask.cancel();
        }
        activeFights.clear();
    }

    private void startTask() {
        combatTask = SchedulerUtil.runGlobalTimer(() -> {
            long now = System.currentTimeMillis();
            
            Iterator<Map.Entry<UUID, Map<UUID, Long>>> it = activeFights.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<UUID, Map<UUID, Long>> entry = it.next();
                UUID uuid = entry.getKey();
                Map<UUID, Long> enemies = entry.getValue();
                
                // Remove expired enemies
                enemies.entrySet().removeIf(e -> now >= e.getValue());
                
                Player p = Bukkit.getPlayer(uuid);
                if (p != null && p.isOnline()) {
                    if (enemies.isEmpty()) {
                        it.remove();
                        CC.sendActionBar(p, "<green>✔ COMBAT ENDED");
                        p.playSound(p.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1.0f, 1.0f);
                    } else {
                        long maxLeft = 0;
                        for (long expiry : enemies.values()) {
                            long left = (expiry - now) / 1000L;
                            if (left > maxLeft) maxLeft = left;
                        }
                        CC.sendActionBar(p, "<gold>COMBAT: <white>" + maxLeft + "s");
                    }
                } else if (enemies.isEmpty()) {
                    it.remove();
                }
            }
        }, 20L, 20L); // Check every second
    }

    public void tag(Player attacker, Player victim) {
        long expiry = System.currentTimeMillis() + (combatDurationSeconds * 1000L);
        
        if (!attacker.hasPermission("bharatcore.combat.bypass")) {
            Map<UUID, Long> attackerEnemies = activeFights.computeIfAbsent(attacker.getUniqueId(), k -> new ConcurrentHashMap<>());
            if (attackerEnemies.isEmpty()) {
                attacker.playSound(attacker.getLocation(), Sound.ENTITY_IRON_GOLEM_HURT, 1.0f, 0.8f);
            }
            attackerEnemies.put(victim.getUniqueId(), expiry);
        }

        if (!victim.hasPermission("bharatcore.combat.bypass")) {
            Map<UUID, Long> victimEnemies = activeFights.computeIfAbsent(victim.getUniqueId(), k -> new ConcurrentHashMap<>());
            if (victimEnemies.isEmpty()) {
                victim.playSound(victim.getLocation(), Sound.ENTITY_IRON_GOLEM_HURT, 1.0f, 0.8f);
            }
            victimEnemies.put(attacker.getUniqueId(), expiry);
        }
    }

    // Call this only when forced to end all combat for this player (e.g. death or combat log)
    public void untagGlobally(Player player) {
        UUID dyingUuid = player.getUniqueId();
        
        // Remove the dying player completely
        activeFights.remove(dyingUuid);
        
        // For every other player, remove the dying player from their active fights
        Iterator<Map.Entry<UUID, Map<UUID, Long>>> it = activeFights.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<UUID, Map<UUID, Long>> entry = it.next();
            UUID otherUuid = entry.getKey();
            Map<UUID, Long> enemies = entry.getValue();
            
            if (enemies.remove(dyingUuid) != null) {
                // If this made their enemy list empty, they are now out of combat!
                if (enemies.isEmpty()) {
                    it.remove();
                    Player other = Bukkit.getPlayer(otherUuid);
                    if (other != null && other.isOnline()) {
                        CC.sendActionBar(other, "<green>✔ COMBAT ENDED");
                        other.playSound(other.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1.0f, 1.0f);
                    }
                }
            }
        }
    }

    public void untag(UUID uuid) {
        activeFights.remove(uuid);
    }

    public boolean isInCombat(UUID uuid) {
        Map<UUID, Long> enemies = activeFights.get(uuid);
        return enemies != null && !enemies.isEmpty();
    }

    public long getRemainingSeconds(UUID uuid) {
        Map<UUID, Long> enemies = activeFights.get(uuid);
        if (enemies == null || enemies.isEmpty()) return 0;
        
        long maxLeft = 0;
        long now = System.currentTimeMillis();
        for (long expiry : enemies.values()) {
            long left = (expiry - now) / 1000L;
            if (left > maxLeft) maxLeft = left;
        }
        return maxLeft;
    }
}
