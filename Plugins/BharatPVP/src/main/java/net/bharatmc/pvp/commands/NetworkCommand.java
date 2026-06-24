package net.bharatmc.pvp.commands;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import net.bharatmc.pvp.BharatPVP;
import org.bukkit.entity.Player;
import revxrsal.commands.annotation.Command;
import revxrsal.commands.annotation.Description;
import revxrsal.commands.bukkit.annotation.CommandPermission;

import java.util.Map;

public class NetworkCommand {

    private final BharatPVP plugin;
    private final Gson gson = new Gson();

    public NetworkCommand(BharatPVP plugin) {
        this.plugin = plugin;
    }

    @Command("network")
    @Description("View network-wide server status")
    @CommandPermission("bharatpvp.admin")
    public void network(Player player) {
        plugin.getServer().getAsyncScheduler().runNow(plugin, task -> {
            player.sendMessage("§8§m----------------------------------------");
            player.sendMessage("§b§lNetwork Status");
            player.sendMessage("");

            var redisManager = plugin.getRedisManager();
            if (redisManager == null || redisManager.pubSubConnection == null) {
                player.sendMessage("§cRedis connection not initialized.");
            } else {
                try {
                    var conn = redisManager.pubSubConnection.sync();
                    Map<String, String> servers = conn.hgetall("pvp:network:servers");

                    int lobbyCount = 0;
                    int arenaCount = 0;
                    int totalPlayers = 0;

                    for (String data : servers.values()) {
                        JsonObject json = gson.fromJson(data, JsonObject.class);
                        long lastUpdate = json.get("lastUpdate").getAsLong();

                        // Only show servers active in the last 15 seconds
                        if (System.currentTimeMillis() - lastUpdate > 15000) continue;

                        String id = json.get("id").getAsString();
                        String type = json.get("type").getAsString();
                        int pCount = json.get("players").getAsInt();

                        String color = type.equalsIgnoreCase("LOBBY") ? "§a" : "§d";
                        player.sendMessage(" §7- " + color + "§l" + id + " §8(§f" + pCount + " Players§8)");

                        if (type.equalsIgnoreCase("LOBBY")) lobbyCount++;
                        else arenaCount++;
                        totalPlayers += pCount;
                    }

                    player.sendMessage("");
                    player.sendMessage("§fTotal Servers: §b" + (lobbyCount + arenaCount) + " §8(§7" + lobbyCount + " Lobbies, " + arenaCount + " Arenas§8)");
                    player.sendMessage("§fTotal Players: §e" + totalPlayers);
                } catch (Exception e) {
                    player.sendMessage("§cFailed to retrieve network status from Redis.");
                }
                player.sendMessage("§8§m----------------------------------------");
            }
        });
    }
}
