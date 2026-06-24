package net.bharatmc.pvp.commands;

import net.bharatmc.pvp.BharatPVP;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import revxrsal.commands.annotation.Command;
import revxrsal.commands.annotation.Description;
import revxrsal.commands.annotation.Named;
import revxrsal.commands.annotation.Subcommand;
import revxrsal.commands.bukkit.annotation.CommandPermission;

@Command("lobbyitem")
@CommandPermission("bharatpvp.admin")
public class LobbyItemCommand {

    private final BharatPVP plugin;

    public LobbyItemCommand(BharatPVP plugin) {
        this.plugin = plugin;
    }

    @Subcommand("set")
    @Description("Set a lobby hotbar item")
    public void setItem(Player player, @Named("slot") int slot, @revxrsal.commands.annotation.Suggest("materials") @Named("material") String materialName, @Named("name") String name, @Named("lore") String lore) {

        Material mat = Material.matchMaterial(materialName.toUpperCase());
        if (mat == null) {
            player.sendMessage("§cInvalid material!");
            return;
        }

        com.google.gson.JsonObject json = new com.google.gson.JsonObject();
        json.addProperty("material", mat.name());
        json.addProperty("name", name);
        json.addProperty("lore", lore);

        plugin.getServer().getAsyncScheduler().runNow(plugin, task -> {
            try (java.sql.Connection conn = plugin.getDatabaseManager().getConnection();
                 java.sql.PreparedStatement ps = conn.prepareStatement("INSERT INTO lobby_items (slot, data) VALUES (?, ?) ON CONFLICT (slot) DO UPDATE SET data = EXCLUDED.data")) {
                ps.setInt(1, slot);
                ps.setString(2, json.toString());
                ps.executeUpdate();
                
                player.sendMessage("§a[Lobby] Item set in slot " + slot + "!");
                
                // Trigger reload on all servers
                com.google.gson.JsonObject sync = new com.google.gson.JsonObject();
                sync.addProperty("type", "location_sync"); // Using location_sync to trigger loadGlobalLocations
                plugin.getRedisManager().publish("bharatpvp:meta_sync", sync);
                
            } catch (java.sql.SQLException e) { e.printStackTrace(); }
        });
    }

    @Subcommand("clear")
    public void clear(Player player) {
        plugin.getServer().getAsyncScheduler().runNow(plugin, task -> {
            try (java.sql.Connection conn = plugin.getDatabaseManager().getConnection();
                 java.sql.PreparedStatement ps = conn.prepareStatement("DELETE FROM lobby_items")) {
                ps.executeUpdate();
                player.sendMessage("§c[Lobby] All dynamic items cleared.");
            } catch (java.sql.SQLException e) { e.printStackTrace(); }
        });
    }
}
