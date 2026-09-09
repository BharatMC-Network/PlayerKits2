package com.bharatmc.login.sync;

import com.bharatmc.login.BharatLogin;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.velocitypowered.api.proxy.server.RegisteredServer;
import com.velocitypowered.api.proxy.server.ServerPing;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.CompletableFuture;

public class ServerAnalyticsTask {

    private final BharatLogin plugin;

    public ServerAnalyticsTask(BharatLogin plugin) {
        this.plugin = plugin;
    }

    public void start() {
        plugin.getServer().getScheduler()
            .buildTask(plugin, this::pushAnalytics)
            .repeat(30, TimeUnit.SECONDS)
            .schedule();
    }

    public void shutdown() {
        if (plugin.getRedisManager() == null || plugin.getRedisManager().getRedisClient() == null) return;
        try {
            JsonObject payload = new JsonObject();
            JsonObject proxyObj = new JsonObject();
            proxyObj.addProperty("isOnline", false);
            proxyObj.addProperty("playerCount", 0);
            payload.add("proxy", proxyObj);
            payload.add("servers", new JsonArray());
            payload.addProperty("timestamp", System.currentTimeMillis());

            plugin.getRedisManager().execute(cmd -> {
                cmd.publish("bharatsync:server_analytics", payload.toString());
            });
        } catch (Exception ignored) {}
    }

    private void pushAnalytics() {
        if (plugin.getRedisManager() == null || plugin.getRedisManager().getRedisClient() == null) return;

        JsonArray serversArray = new JsonArray();

        for (RegisteredServer server : plugin.getServer().getAllServers()) {
            JsonObject serverObj = new JsonObject();
            serverObj.addProperty("name", server.getServerInfo().getName());
            serverObj.addProperty("playerCount", server.getPlayersConnected().size());
            
            try {
                // Perform a ping to check if it's truly online and get max players
                ServerPing ping = server.ping().get(2, TimeUnit.SECONDS);
                serverObj.addProperty("isOnline", true);
                serverObj.addProperty("maxPlayers", ping.getPlayers().map(ServerPing.Players::getMax).orElse(100));
            } catch (Exception e) {
                // If ping fails or times out, it's offline
                serverObj.addProperty("isOnline", false);
                serverObj.addProperty("maxPlayers", 100);
            }

            serversArray.add(serverObj);
        }

        JsonObject payload = new JsonObject();
        JsonObject proxyObj = new JsonObject();
        proxyObj.addProperty("isOnline", true);
        proxyObj.addProperty("playerCount", plugin.getServer().getPlayerCount());
        
        JsonArray onlinePlayers = new JsonArray();
        for (com.velocitypowered.api.proxy.Player p : plugin.getServer().getAllPlayers()) {
            onlinePlayers.add(p.getUsername());
        }
        proxyObj.add("onlinePlayers", onlinePlayers);
        
        payload.add("proxy", proxyObj);
        payload.add("servers", serversArray);
        payload.addProperty("timestamp", System.currentTimeMillis());

        plugin.getRedisManager().execute(cmd -> {
            cmd.publish("bharatsync:server_analytics", payload.toString());
        });
    }
}
