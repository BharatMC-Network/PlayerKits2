package net.bharatmc.pvp.listeners;

import net.bharatmc.pvp.BharatPVP;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class PearlCooldownListener implements Listener {

    private final BharatPVP plugin;
    private final Map<UUID, Long> cooldowns = new HashMap<>();
    private final long COOLDOWN_TIME = 1000; // 1 seconds

    public PearlCooldownListener(BharatPVP plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onPearlThrow(PlayerInteractEvent e) {
        if (e.getAction() != Action.RIGHT_CLICK_AIR && e.getAction() != Action.RIGHT_CLICK_BLOCK)
            return;
        if (e.getItem() == null || e.getItem().getType() != Material.ENDER_PEARL)
            return;

        Player player = e.getPlayer();
        if ("LOBBY".equalsIgnoreCase(plugin.getServerType()))
            return;

        long now = System.currentTimeMillis();
        if (cooldowns.containsKey(player.getUniqueId())) {
            long lastThrow = cooldowns.get(player.getUniqueId());
            if (now - lastThrow < COOLDOWN_TIME) {
                double remaining = (COOLDOWN_TIME - (now - lastThrow)) / 1000.0;
                player.sendMessage(Component.text("Ender Pearl is on cooldown for ", NamedTextColor.RED)
                        .append(Component.text(String.format("%.1fs", remaining), NamedTextColor.YELLOW)));
                e.setCancelled(true);
                player.updateInventory();
                return;
            }
        }

        cooldowns.put(player.getUniqueId(), now);

        // Start a task to display cooldown in action bar/item if needed
        // For now, simple console message or update item cooldown (1.13+)
        player.setCooldown(Material.ENDER_PEARL, (int) (COOLDOWN_TIME / 50));
    }

    @EventHandler
    public void onQuit(org.bukkit.event.player.PlayerQuitEvent e) {
        clearCooldown(e.getPlayer());
    }

    public void clearCooldown(Player player) {
        cooldowns.remove(player.getUniqueId());
    }
}
