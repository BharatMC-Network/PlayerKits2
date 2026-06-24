package net.bharatmc.pvp.lobby;

import net.bharatmc.pvp.BharatPVP;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.FoodLevelChangeEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class LobbyListener implements Listener {

    private final BharatPVP plugin;

    public LobbyListener(BharatPVP plugin) {
        this.plugin = plugin;
    }

    private boolean isLobby() {
        return "LOBBY".equalsIgnoreCase(plugin.getServerType());
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        if (!isLobby()) return;
        
        Player player = event.getPlayer();
        
        // Send to global spawn
        org.bukkit.Location spawn = plugin.getDatabaseManager().loadGlobalLocation("lobby");
        if (spawn != null) player.teleport(spawn);
    }

    private ItemStack createItem(Material mat, String name) {
        ItemStack item = new ItemStack(mat);
        ItemMeta meta = item.getItemMeta();
        meta.setDisplayName(name);
        item.setItemMeta(meta);
        return item;
    }

    @EventHandler
    public void onInteract(PlayerInteractEvent event) {
        // Handled by LobbyHotbarManager
    }

    // --- Lobby Protections ---
    @EventHandler
    public void onDamage(EntityDamageEvent event) {
        if (isLobby()) event.setCancelled(true);
    }

    @EventHandler
    public void onHunger(FoodLevelChangeEvent event) {
        if (isLobby()) event.setCancelled(false); // Keep full
        event.setFoodLevel(20);
    }

    @EventHandler
    public void onBreak(BlockBreakEvent event) {
        if (isLobby() && !event.getPlayer().hasMetadata("build_mode")) event.setCancelled(true);
    }

    @EventHandler
    public void onPlace(BlockPlaceEvent event) {
        if (isLobby() && !event.getPlayer().hasMetadata("build_mode")) event.setCancelled(true);
    }
}
