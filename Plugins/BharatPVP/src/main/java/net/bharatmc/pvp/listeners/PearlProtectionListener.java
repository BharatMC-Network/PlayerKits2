package net.bharatmc.pvp.listeners;

import net.bharatmc.pvp.BharatPVP;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.inventory.ItemStack;

public class PearlProtectionListener implements Listener {

    private final BharatPVP plugin;

    public PearlProtectionListener(BharatPVP plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onPearl(PlayerTeleportEvent e) {
        if (e.getCause() != PlayerTeleportEvent.TeleportCause.ENDER_PEARL) return;
        if (e.getTo() == null) return;

        Player player = e.getPlayer();
        var block = e.getTo().getBlock();

        // Prevent phasing through solid blocks
        boolean blocked = block.getType().isSolid()
                || block.getRelative(0, 1, 0).getType().isSolid();

        if (blocked) {
            e.setCancelled(true);
            player.sendMessage("§cYour pearl landed inside solid blocks!");
            // BUG-13: refund the ender pearl — it was consumed but player went nowhere
            player.getInventory().addItem(new ItemStack(Material.ENDER_PEARL, 1));
        }
    }
}
