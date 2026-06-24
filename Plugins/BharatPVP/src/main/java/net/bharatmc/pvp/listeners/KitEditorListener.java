package net.bharatmc.pvp.listeners;

import net.bharatmc.pvp.BharatPVP;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.metadata.MetadataValue;

public class KitEditorListener implements Listener {

    private final BharatPVP plugin;

    public KitEditorListener(BharatPVP plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onInteract(PlayerInteractEvent e) {
        Player player = e.getPlayer();
        if (!player.hasMetadata("EDITING_KIT")) return;

        ItemStack item = e.getItem();
        if (item != null && item.getType() == Material.LIME_CONCRETE && item.getItemMeta().getDisplayName().contains("SAVE")) {
            saveKit(player);
            e.setCancelled(true);
        }
    }

    private void saveKit(Player player) {
        String mode = "";
        for (MetadataValue val : player.getMetadata("EDITING_KIT")) {
            mode = val.asString();
        }

        if (mode.isEmpty()) return;

        // Remove the save block before serializing
        player.getInventory().remove(Material.LIME_CONCRETE);

        ItemStack[] contents = player.getInventory().getContents();
        String encoded = plugin.getKitManager().serializeItems(contents);

        plugin.getRankingManager().getProfile(player.getUniqueId()).saveCustomLayout(mode, encoded);
        plugin.getRankingManager().saveProfile(player.getUniqueId());

        player.removeMetadata("EDITING_KIT", plugin);
        player.sendMessage("§a§lCustom Layout Saved! §7This layout will now be applied in your " + mode + " matches.");
        
        // Return to lobby and cleanup state
        plugin.getKitEditorManager().leaveEditor(player);
    }
}
