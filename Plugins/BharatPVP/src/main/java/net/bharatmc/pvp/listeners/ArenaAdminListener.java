package net.bharatmc.pvp.listeners;

import net.bharatmc.pvp.ui.ArenaAdminGui;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;

public class ArenaAdminListener implements Listener {

    @EventHandler
    public void onClick(InventoryClickEvent event) {
        String title = event.getView().getTitle();
        if (!title.equals("§8Arena Management Suite") && !title.startsWith("§8Editing: §0")) return;
        event.setCancelled(true);

        if (!(event.getWhoClicked() instanceof Player player)) return;
        if (event.getCurrentItem() == null) return;

        if (title.equals("§8Arena Management Suite")) {
            String displayName = event.getCurrentItem().getItemMeta().getDisplayName();
            String arenaName = org.bukkit.ChatColor.stripColor(displayName);
            ArenaAdminGui.openArenaEditor(player, arenaName);
            return;
        }

        // Sub-Editor Logic
        String arenaName = title.replace("§8Editing: §0", "");
        int slot = event.getRawSlot();
        
        net.bharatmc.pvp.BharatPVP plugin = net.bharatmc.pvp.BharatPVP.getInstance();
        net.bharatmc.pvp.database.ArenaMeta meta = plugin.getDatabaseManager().loadArena(arenaName);
        if (meta == null) return;

        boolean changed = false;
        org.bukkit.Location loc = player.getLocation();

        switch (slot) {
            case 11 -> { // Corner 1
                plugin.getMapManager().saveCorner(arenaName, 1, loc);
                player.sendMessage("§aCorner 1 set to your location!");
                player.playSound(player.getLocation(), org.bukkit.Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1.0f, 1.2f);
            }
            case 13 -> { // Corner 2
                plugin.getMapManager().saveCorner(arenaName, 2, loc);
                player.sendMessage("§aCorner 2 set to your location!");
                player.playSound(player.getLocation(), org.bukkit.Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1.0f, 1.2f);
            }
            case 20 -> { // Spawn 1
                plugin.getMapManager().saveSpawn(arenaName, 1, loc);
                player.sendMessage("§aSpawn 1 set to your location!");
                player.playSound(player.getLocation(), org.bukkit.Sound.ENTITY_ARROW_HIT_PLAYER, 1.0f, 1.0f);
            }
            case 22 -> { // Spawn 2
                plugin.getMapManager().saveSpawn(arenaName, 2, loc);
                player.sendMessage("§aSpawn 2 set to your location!");
                player.playSound(player.getLocation(), org.bukkit.Sound.ENTITY_ARROW_HIT_PLAYER, 1.0f, 1.0f);
            }
            case 31 -> { // Cycle Type
                String current = meta.getArenaType();
                String next = switch (current) {
                    case "NORMAL" -> "SUMO";
                    case "SUMO" -> "BOX";
                    case "BOX" -> "FFA";
                    default -> "NORMAL";
                };
                plugin.getDatabaseManager().updateArenaType(arenaName, next);
                player.sendMessage("§eArena type changed to §6" + next);
                player.playSound(player.getLocation(), org.bukkit.Sound.BLOCK_ANVIL_USE, 1.0f, 1.5f);
                ArenaAdminGui.openArenaEditor(player, arenaName); // Refresh
            }
            case 49 -> { // Save & Close
                player.closeInventory();
                player.sendMessage("§aArena settings finalized.");
            }
        }
    }
}
