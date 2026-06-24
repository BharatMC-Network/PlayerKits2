package net.bharatmc.pvp.listeners;

import net.bharatmc.pvp.BharatPVP;
import net.bharatmc.pvp.ranking.PlayerProfile;
import net.bharatmc.pvp.ui.SettingsGui;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;

public class SettingsListener implements Listener {

    @EventHandler
    public void onClick(InventoryClickEvent event) {
        if (!event.getView().getTitle().equals("§8Settings & Audio Control")) return;
        event.setCancelled(true);
        
        if (!(event.getWhoClicked() instanceof Player player)) return;
        int slot = event.getRawSlot();
        
        PlayerProfile profile = BharatPVP.getInstance().getRankingManager().getProfile(player.getUniqueId());
        if (profile == null) return;

        if (slot == 11) { // Sounds
            boolean current = profile.getSetting("SOUNDS");
            profile.setSetting("SOUNDS", !current);
            if (!current) { // If it was disabled and we just enabled it
                player.playSound(player.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1.0f, 1.0f);
            }
            SettingsGui.open(player);
        } else if (slot == 13) { // Scoreboard
            profile.setSetting("SCOREBOARD", !profile.getSetting("SCOREBOARD"));
            player.playSound(player.getLocation(), Sound.UI_BUTTON_CLICK, 1.0f, 1.2f);
            broadcastSync(player.getUniqueId());
            SettingsGui.open(player);
        } else if (slot == 15) { // Kill Messages
            if (player.hasPermission("bharatpvp.rank.mvp")) {
                boolean current = profile.getSetting("KILL_MESSAGES");
                profile.setSetting("KILL_MESSAGES", !current);
                player.playSound(player.getLocation(), Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1.0f, 1.2f);
                broadcastSync(player.getUniqueId());
                SettingsGui.open(player);
            } else {
                player.playSound(player.getLocation(), Sound.ENTITY_VILLAGER_NO, 1.0f, 1.0f);
                player.sendMessage("§cYou need §b§l[MVP] §crank or higher to disable kill messages!");
            }
        } else if (slot == 26) {
            player.closeInventory();
        }
    }

    private void broadcastSync(java.util.UUID uuid) {
        com.google.gson.JsonObject json = new com.google.gson.JsonObject();
        json.addProperty("type", "profile");
        json.addProperty("uuid", uuid.toString());
        BharatPVP.getInstance().getRedisManager().publish("bharatpvp:meta_sync", json);
    }
}
