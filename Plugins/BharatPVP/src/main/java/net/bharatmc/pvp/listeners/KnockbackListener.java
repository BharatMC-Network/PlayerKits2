package net.bharatmc.pvp.listeners;

import net.bharatmc.pvp.BharatPVP;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class KnockbackListener implements Listener {

    private final BharatPVP plugin;

    public KnockbackListener(BharatPVP plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onCombat(EntityDamageByEntityEvent e) {
        if (!(e.getDamager() instanceof Player attacker) || !(e.getEntity() instanceof Player victim)) return;

        // Apply Custom KB
        plugin.getKnockbackManager().applyKnockback(victim, attacker);
    }
}
