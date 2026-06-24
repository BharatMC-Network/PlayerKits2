package net.bharatmc.pvp.kits;

import net.bharatmc.pvp.BharatPVP;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class KitEditorManager {

    private final BharatPVP plugin;
    private final Set<UUID> editingPlayers = new HashSet<>();
    private Location editorLocation;

    public KitEditorManager(BharatPVP plugin) {
        this.plugin = plugin;
        this.editorLocation = plugin.getDatabaseManager().loadGlobalLocation("kiteditor");
    }

    public void enterEditor(Player player, String kitId) {
        if (editorLocation == null) {
            player.sendMessage("§cKit Editor location has not been set by an administrator!");
            return;
        }

        editingPlayers.add(player.getUniqueId());
        player.setMetadata("EDITING_KIT", new org.bukkit.metadata.FixedMetadataValue(plugin, kitId));
        player.teleport(editorLocation);
        player.getInventory().clear();
        
        // Give them the kit to arrange
        plugin.getKitManager().applyKit(player, kitId);
        
        // Give them the SAVE button in slot 8
        org.bukkit.inventory.ItemStack saveBtn = new org.bukkit.inventory.ItemStack(org.bukkit.Material.LIME_CONCRETE);
        org.bukkit.inventory.meta.ItemMeta meta = saveBtn.getItemMeta();
        meta.setDisplayName("§a§lSAVE ARRANGEMENT §7(Click)");
        saveBtn.setItemMeta(meta);
        player.getInventory().setItem(8, saveBtn);
        
        player.sendMessage("§aYou are now in the physical Kit Editor.");
        player.sendMessage("§7Arrange your items and click §e§lSAVE §7in the GUI when done!");
    }

    public void leaveEditor(Player player) {
        editingPlayers.remove(player.getUniqueId());
        player.getInventory().clear();
        
        // Teleport back to lobby
        player.teleport(player.getWorld().getSpawnLocation());
        player.sendMessage("§eExited the Kit Editor.");
    }

    public boolean isEditing(Player player) {
        return editingPlayers.contains(player.getUniqueId());
    }

    public void setEditorLocation(Location loc) {
        this.editorLocation = loc;
    }
}
