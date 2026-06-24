package net.bharatmc.pvp.commands;

import net.bharatmc.pvp.BharatPVP;
import org.bukkit.entity.Player;
import revxrsal.commands.annotation.Command;
import revxrsal.commands.annotation.Subcommand;
import revxrsal.commands.annotation.Named;
import revxrsal.commands.bukkit.annotation.CommandPermission;


@Command("bharatpvp")
@CommandPermission("bharatpvp.admin")
public class AdminCommand {


    private final BharatPVP plugin;

    public AdminCommand(BharatPVP plugin) {
        this.plugin = plugin;
    }

    @Subcommand({"help", "?"})
    public void help(Player player) {

        player.sendMessage(" §8§l» §4§lBharatPVP Core Admin");
        player.sendMessage(" §e/bharatpvp setlobby §7- Set global hub spawn");
        player.sendMessage(" §e/bharatpvp setkiteditor §7- Set editor spawn");
        player.sendMessage(" §e/bharatpvp setleaderboard §7- Set top elo hologram");
        player.sendMessage(" §e/bharatpvp opencosmetics §7- Open cosmetic menu");
        player.sendMessage(" §e/bharatpvp build §7- Toggle world protection");
        player.sendMessage(" §7Try §f/battlekit §7for live kit management.");
    }

    @Subcommand("setlobby")
    @CommandPermission("bharatpvp.admin")
    public void setLobby(Player player) {
        plugin.getDatabaseManager().saveGlobalLocation("lobby", player.getLocation());
        player.sendMessage("§a[Cloud] Global lobby spawn set at your location!");
        
        // Sync to all servers
        com.google.gson.JsonObject json = new com.google.gson.JsonObject();
        json.addProperty("type", "location_sync");
        json.addProperty("name", "lobby");
        plugin.getRedisManager().publish("bharatpvp:meta_sync", json);
    }




    @Subcommand("setkiteditor")
    @CommandPermission("bharatpvp.admin")
    public void setKitEditor(Player player) {
        plugin.getDatabaseManager().saveGlobalLocation("kiteditor", player.getLocation());
        plugin.getKitEditorManager().setEditorLocation(player.getLocation());
        player.sendMessage("§a[Cloud] Global Kit Editor room set at your location!");
    }

    @Command("openunranked")
    public void openUnranked(Player player) {
        player.performCommand("queue");
    }

    @Command("openranked")
    public void openRanked(Player player) {
        player.performCommand("queue ranked");
    }

    @Subcommand("opencosmetics")
    public void openCosmetics(Player player) {
        net.bharatmc.pvp.ui.CosmeticsGui.openMain(player);
    }

    @Subcommand("build")
    @CommandPermission("bharatpvp.admin")
    public void toggleBuild(Player player) {
        if (player.hasMetadata("build_mode")) {
            player.removeMetadata("build_mode", plugin);
            player.sendMessage("§cBuild Mode: DISABLED (Lobby Protection ON)");
            plugin.getLobbyHotbarManager().refreshHotbar(player);
        } else {
            player.setMetadata("build_mode", new org.bukkit.metadata.FixedMetadataValue(plugin, true));
            player.sendMessage("§aBuild Mode: ENABLED (Lobby Protection OFF)");
            player.getInventory().clear();
        }
    }

    @Subcommand("setleaderboard")
    @CommandPermission("bharatpvp.admin")
    public void setLeaderboard(Player player) {
        if (plugin.getLeaderboardManager() == null) {
            player.sendMessage("§cLeaderboard is only available in Lobby servers!");
            return;
        }
        plugin.getLeaderboardManager().setLocation(player.getLocation());
        player.sendMessage("§a[Cloud] Global Leaderboard location set!");
    }
}
