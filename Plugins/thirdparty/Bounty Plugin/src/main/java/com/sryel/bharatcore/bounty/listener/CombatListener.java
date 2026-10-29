package com.sryel.bharatcore.bounty.listener;

import com.sryel.bharatcore.bounty.BmcBountyPlugin;
import org.bukkit.Bukkit;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.PlayerDeathEvent;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class CombatListener implements Listener {
    private final BmcBountyPlugin plugin;
    private final Map<String, Long> combatStarted = new ConcurrentHashMap<>();

    public CombatListener(BmcBountyPlugin plugin) {
        this.plugin = plugin;
    }

    @EventHandler(ignoreCancelled = true)
    public void onDamage(EntityDamageByEntityEvent event) {
        Player victim = asPlayer(event.getEntity());
        Player attacker = asPlayer(event.getDamager());
        if (victim == null || attacker == null || victim.equals(attacker)) {
            return;
        }
        combatStarted.put(key(attacker.getUniqueId(), victim.getUniqueId()), System.currentTimeMillis());
    }

    @EventHandler
    public void onDeath(PlayerDeathEvent event) {
        Player target = event.getEntity();
        Player killer = target.getKiller();
        if (killer == null) {
            return;
        }
        if (killer.getUniqueId().equals(target.getUniqueId())) {
            return;
        }
        Long started = combatStarted.get(key(killer.getUniqueId(), target.getUniqueId()));
        long minimumCombat = plugin.configs().settings().minimumCombatMillis();
        if (minimumCombat > 0L && started != null && System.currentTimeMillis() - started < minimumCombat) {
            return;
        }

        // Synchronously acquire the lock on the thread. If already locked, ignore the event.
        if (!plugin.bountyService().acquireClaimLock(target.getUniqueId())) {
            return;
        }

        // Dispatch to the robust atomic claiming system
        plugin.bountyService().processBountyClaim(killer, target);
    }

    private Player asPlayer(Entity entity) {
        if (entity instanceof Player player) {
            return player;
        }
        return null;
    }

    private String key(UUID attacker, UUID victim) {
        return attacker + ":" + victim;
    }
}
