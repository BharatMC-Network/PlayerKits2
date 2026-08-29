package net.bharatmc.pvp.redis;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import io.lettuce.core.RedisClient;
import io.lettuce.core.RedisURI;
import io.lettuce.core.pubsub.StatefulRedisPubSubConnection;
import io.lettuce.core.pubsub.RedisPubSubAdapter;
import org.bukkit.entity.Player;
import net.bharatmc.pvp.BharatPVP;
import java.util.UUID;

public class RedisManager {

    private final BharatPVP plugin;
    private io.lettuce.core.RedisClient redisClient;
    public io.lettuce.core.pubsub.StatefulRedisPubSubConnection<String, String> pubSubConnection;
    private io.lettuce.core.api.StatefulRedisConnection<String, String> syncConnection;
    private final com.google.gson.Gson gson;
    
    // Channels
    public static final String CH_MATCHMAKING = "bharatpvp:matchmaking";
    public static final String CH_ARENA_STATUS = "bharatpvp:arena_status";
    public static final String CH_GLOBAL_ALERTS = "bharatpvp:global_alerts";
    public static final String CH_PROFILE_SYNC = "bharatpvp:profile_sync";
    public static final String CH_DUEL_REQUEST = "pvp:duel_requests";
    private static final String REGISTRY_KEY = "cluster:nodes";

    private static final String SYNC_CHANNEL = "cluster:sync";

    public RedisManager(BharatPVP plugin) {
        this.plugin = plugin;
        this.gson = new Gson();
    }

    public io.lettuce.core.pubsub.StatefulRedisPubSubConnection<String, String> getPubSubConnection() {
        return pubSubConnection;
    }

    public io.lettuce.core.api.StatefulRedisConnection<String, String> syncConnection() {
        return syncConnection;
    }

    public void connect() {
        int attempts = 0;
        while (attempts < 5) {
            try {
                String redisHost = plugin.getConfig().getString("redis.host", "localhost");
                int redisPort = plugin.getConfig().getInt("redis.port", 6379);
                String redisPassword = plugin.getConfig().getString("redis.password", "");

                RedisURI uri = RedisURI.builder().withHost(redisHost).withPort(redisPort).build();
                if (!redisPassword.isEmpty()) uri.setPassword(redisPassword.toCharArray());

                this.redisClient = RedisClient.create(uri);
                
                // Configure Client Options for resilience
                this.redisClient.setOptions(io.lettuce.core.ClientOptions.builder()
                        .autoReconnect(true)
                        .disconnectedBehavior(io.lettuce.core.ClientOptions.DisconnectedBehavior.REJECT_COMMANDS)
                        .build());

                this.pubSubConnection = redisClient.connectPubSub();
                this.syncConnection = redisClient.connect();
                
                this.pubSubConnection.addListener(new RedisMessageListener());
                this.pubSubConnection.async().subscribe(CH_MATCHMAKING, CH_ARENA_STATUS, CH_GLOBAL_ALERTS, SYNC_CHANNEL, "bharatpvp:meta_sync", CH_PROFILE_SYNC, "bharatmc:login:events");
                
                announcePresence();
                startHeartbeat();

                plugin.getLogger().info("Successfully connected to Redis & Registered Server [" + plugin.getServerId() + "]");
                return;
            } catch (Exception e) {
                attempts++;
                plugin.getLogger().warning("Redis connection attempt " + attempts + " failed: " + e.getMessage());
                try { Thread.sleep(2000); } catch (InterruptedException ignored) {}
            }
        }
        plugin.getLogger().severe("FATAL: Could not connect to Redis after 5 attempts!");
    }


    private void startHeartbeat() {
        plugin.getServer().getAsyncScheduler().runAtFixedRate(plugin, task -> {
            try {
                if (syncConnection == null || !syncConnection.isOpen()) return;
                var conn = syncConnection.sync();

                String serverId = plugin.getServerId();
                String serverType = plugin.getServerType();
                int players = plugin.getServer().getOnlinePlayers().size();
                int fighting = plugin.getCombatManager().getActiveMatchCount();
                int queuing = (plugin.getQueueManager() != null) ? plugin.getQueueManager().getQueueCount() : 0;

                com.google.gson.JsonObject stats = new com.google.gson.JsonObject();
                stats.addProperty("id", serverId);
                stats.addProperty("type", serverType);
                stats.addProperty("ip", plugin.getResolvedIp());
                stats.addProperty("port", plugin.getServer().getPort());
                stats.addProperty("players", players);
                stats.addProperty("fighting", fighting);
                stats.addProperty("queuing", queuing);
                
                // Update player registry TTLs
                var asyncConn = syncConnection.async();
                for (org.bukkit.entity.Player p : plugin.getServer().getOnlinePlayers()) {
                    asyncConn.setex("pvp:player_alive:" + p.getName(), 15, "online");
                }

                // Add FFA Arena Populations
                com.google.gson.JsonObject ffaPops = new com.google.gson.JsonObject();
                if ("FFA".equalsIgnoreCase(serverType)) {
                    for (org.bukkit.World world : org.bukkit.Bukkit.getWorlds()) {
                        net.bharatmc.pvp.arena.MapManager.ArenaTemplate template = plugin.getMapManager().getTemplate(world.getName());
                        if (template != null && "FFA".equalsIgnoreCase(template.arenaType)) {
                            ffaPops.addProperty(world.getName(), world.getPlayers().size());
                        }
                    }
                }
                stats.add("ffa_populations", ffaPops);
                stats.addProperty("lastUpdate", System.currentTimeMillis());

                // Update global registry
                conn.hset(REGISTRY_KEY, serverId, stats.toString());
                
                // Set a key for this specific server with TTL for expiration detection
                conn.setex("pvp:server_alive:" + serverId, 10, "online");
            } catch (Exception e) {
                plugin.getLogger().warning("Heartbeat failed: " + e.getMessage());
            }
        }, 1, 5, java.util.concurrent.TimeUnit.SECONDS);

    }

    public void registerPlayer(org.bukkit.entity.Player player) {
        String uuid = player.getUniqueId().toString();
        String name = player.getName();
        String serverId = plugin.getServerId();
        
        syncConnection().async().hset("pvp:player_to_server", name, serverId);
        syncConnection().async().sadd("pvp:online_players", name);
        syncConnection().async().setex("pvp:player_alive:" + name, 15, "online");
    }

    public void unregisterPlayer(org.bukkit.entity.Player player) {
        String name = player.getName();
        syncConnection().async().hdel("pvp:player_to_server", name);
        syncConnection().async().srem("pvp:online_players", name);
        syncConnection().async().del("pvp:player_alive:" + name);
    }

    public String getPlayerServer(String name) {
        return syncConnection().sync().hget("pvp:player_to_server", name);
    }


    public java.util.List<String> getGlobalPlayerNames() {
        try {
            return new java.util.ArrayList<>(syncConnection().sync().smembers("pvp:online_players"));
        } catch (Exception e) {
            return java.util.Collections.emptyList();
        }
    }

    private void announcePresence() {
        plugin.getServer().getAsyncScheduler().runNow(plugin, task -> {
            try {
                String ip = plugin.getResolvedIp();
                com.google.gson.JsonObject stats = new com.google.gson.JsonObject();
                stats.addProperty("action", "REGISTER");
                stats.addProperty("id", plugin.getServerId());
                stats.addProperty("type", plugin.getServerType());
                stats.addProperty("ip", ip);
                stats.addProperty("port", plugin.getServer().getPort());
                
                pubSubConnection.async().publish(SYNC_CHANNEL, stats.toString());
            } catch (Exception e) {
                plugin.getLogger().warning("Failed to announce presence: " + e.getMessage());
            }
        });
    }


    public void publish(String channel, JsonObject payload) {
        if (pubSubConnection != null && pubSubConnection.isOpen()) {
            // Fully async publishing, zero main-thread blocking
            pubSubConnection.async().publish(channel, gson.toJson(payload));
        }
    }

    public void disconnect() {
        if (pubSubConnection != null) {
            pubSubConnection.close();
        }
        if (syncConnection != null) {
            syncConnection.close();
        }
        if (redisClient != null) {
            redisClient.shutdown();
        }
    }
    
    /**
     * Inner class to handle incoming Redis payloads.
     * Note: This fires on the Lettuce Netty threads, NOT the Minecraft main thread!
     */
    private class RedisMessageListener extends RedisPubSubAdapter<String, String> {
        @Override
        public void message(String channel, String message) {
            try {
                JsonObject json = gson.fromJson(message, JsonObject.class);
                
                // Route the payload based on the channel
                switch (channel) {
                    case CH_MATCHMAKING:
                        handleMatchmakingPayload(json);
                        break;
                    case CH_ARENA_STATUS:
                        handleArenaStatusPayload(json);
                        break;
                    case CH_GLOBAL_ALERTS:
                        handleGlobalAlertPayload(json);
                        break;
                    case CH_PROFILE_SYNC:
                        handleProfileSync(json);
                        break;
                    case CH_DUEL_REQUEST:
                        handleDuelRequest(json);
                        break;
                    case "bharatpvp:meta_sync":

                        handleMetaSync(json);
                        break;
                    case "cluster:sync":
                        if (json.has("packet_id")) {
                            if ("ARENA_CONFIRMATION".equals(json.get("packet_id").getAsString())) {
                                handleArenaConfirmationPayload(json);
                            }
                        }
                        break;
                    case "bharatmc:login:events":
                        handleLoginEvent(json);
                        break;
                }
            } catch (Exception e) {
                plugin.getLogger().warning("Failed to parse Redis Payload on channel: " + channel);
            }
        }
    }

    private void handleLoginEvent(JsonObject json) {
        if (!json.has("action")) return;
        String action = json.get("action").getAsString();
        if ("auth_join".equals(action)) {
            UUID uuid = UUID.fromString(json.get("uuid").getAsString());
            plugin.getServer().getGlobalRegionScheduler().run(plugin, t -> {
                Player player = plugin.getServer().getPlayer(uuid);
                if (player != null && player.isOnline()) {
                    plugin.getServer().getPluginManager().callEvent(new net.bharatmc.pvp.events.PlayerAuthenticatedEvent(player));
                }
            });
        }
    }


    private void handleProfileSync(JsonObject json) {
        if (!json.has("uuid")) return;
        UUID uuid = UUID.fromString(json.get("uuid").getAsString());
        
        // Evict from local cache so it pulls fresh from DB on next access
        plugin.getRankingManager().evictProfile(uuid);
        plugin.getLogger().info("⟳ [Sync] Evicted profile cache for " + uuid + " (Remote Update)");
    }

    public void publishProfileSync(UUID uuid) {
        JsonObject json = new JsonObject();
        json.addProperty("uuid", uuid.toString());
        json.addProperty("origin_server", plugin.getServerId());
        
        syncConnection.async().publish(CH_PROFILE_SYNC, json.toString());
    }

    private void handleDuelRequest(JsonObject json) {
        if (!json.has("targetUuid")) return;
        UUID targetUuid = UUID.fromString(json.get("targetUuid").getAsString());
        
        org.bukkit.entity.Player target = org.bukkit.Bukkit.getPlayer(targetUuid);
        if (target != null) {
            // Player is on this server, pass to DuelRequestManager
            plugin.getDuelRequestManager().receiveRemoteRequest(json);
        }
    }

    private void handleMetaSync(JsonObject json) {

        String type = json.get("type").getAsString();
        String name = json.has("name") ? json.get("name").getAsString() : "unknown";

        plugin.getServer().getGlobalRegionScheduler().run(plugin, t -> {
            if ("kit_sync".equals(type)) {
                plugin.getKitManager().loadKits();
                plugin.getLogger().info("⟳ [Sync] Reloaded all kits due to update of: " + name);
            } else if ("arena_sync".equals(type)) {
                plugin.getMapManager().loadTemplatesFromDatabase();
                plugin.getLogger().info("⟳ [Sync] Reloaded all arena templates due to update of: " + name);
            } else if ("location_sync".equals(type)) {
                plugin.getDatabaseManager().loadGlobalLocations();
                plugin.getLogger().info("⟳ [Sync] Synchronized global locations (Spawn/Lobby/Editor)");
            }
        });
    }

    private void handleMatchmakingPayload(JsonObject json) {
        String serverType = plugin.getServerType();
        if (!serverType.equalsIgnoreCase("ARENA")) return;
        
        String matchId = json.get("match_id").getAsString();
        
        // 0. Try to claim this match ID so other arenas don't take it
        if (syncConnection == null || !syncConnection.isOpen()) return;
        
        String lockKey = "bharatpvp:match_claim:" + matchId;
        syncConnection.async().set(lockKey, plugin.getServerId(), io.lettuce.core.SetArgs.Builder.nx().ex(10))
            .thenAccept(claimed -> {
                if (claimed == null || !claimed.equalsIgnoreCase("OK")) return;

                UUID u1 = UUID.fromString(json.get("player1").getAsString());
                UUID u2 = UUID.fromString(json.get("player2").getAsString());
                String mode = json.get("mode").getAsString();
                boolean ranked = json.get("ranked").getAsBoolean();
                int rounds = json.get("rounds").getAsInt();

                // 1. Pick a random arena supporting this specific kit/mode
                String templateName = plugin.getMapManager().getRandomArena(mode);

                // 2. Clone world and start
                plugin.getServer().getGlobalRegionScheduler().run(plugin, t -> {
                    plugin.getMapManager().generateArena(matchId, templateName, world -> {
                        // 3. Send confirmation back to the Lobby
                        net.bharatmc.pvp.redis.packets.ArenaConfirmationPacket confirmation = new net.bharatmc.pvp.redis.packets.ArenaConfirmationPacket(
                                plugin.getServerId(), 
                                matchId, 
                                u1.toString(), 
                                u2.toString()
                        );
                        publish(SYNC_CHANNEL, confirmation.toJson());

                        // 4. CombatManager will wait for them
                        plugin.getCombatManager().prepareMatch(u1, u2, mode, matchId, templateName, ranked, rounds);
                    });
                });
            });
    }

    private void handleArenaConfirmationPayload(JsonObject json) {
        if (!"LOBBY".equalsIgnoreCase(plugin.getServerType())) return;
        
        UUID u1 = UUID.fromString(json.get("player1").getAsString());
        UUID u2 = UUID.fromString(json.get("player2").getAsString());
        String arenaServer = json.get("arena_server").getAsString();

        plugin.getServer().getGlobalRegionScheduler().run(plugin, t -> {
            Player p1 = plugin.getServer().getPlayer(u1);
            Player p2 = plugin.getServer().getPlayer(u2);
            
            if (p1 != null) plugin.getProxyManager().sendToServer(p1, arenaServer);
            if (p2 != null) plugin.getProxyManager().sendToServer(p2, arenaServer);
        });
    }

    private void handleArenaStatusPayload(JsonObject json) {
        // Handle when arenas report they are open/closed
    }

    private void handleGlobalAlertPayload(JsonObject json) {
        if (!json.has("packet_id")) return;
        String packetId = json.get("packet_id").getAsString();
        
        plugin.getServer().getGlobalRegionScheduler().run(plugin, t -> {
            if ("TIER_UP".equals(packetId)) {
                String name = json.get("name").getAsString();
                int newTier = json.get("new_tier").getAsInt();
                
                String tierName = switch (newTier) {
                    case 1 -> "§b§lHT1";
                    case 2 -> "§e§lLT1";
                    case 3 -> "§bHT2";
                    case 4 -> "§eLT2";
                    case 5 -> "§3HT3";
                    case 6 -> "§6LT3";
                    case 7 -> "§3HT4";
                    case 8 -> "§6LT4";
                    case 9 -> "§9HT5";
                    case 10 -> "§cLT5";
                    default -> "§8UNRANKED";
                };
                
                net.kyori.adventure.text.Component msg = net.kyori.adventure.text.Component.text(
                    "\n§8[§b§l!§8] §e§lTIER UP! §f" + name + " §7has reached " + tierName + "§7!\n"
                );
                
                for (Player player : plugin.getServer().getOnlinePlayers()) {
                    player.sendMessage(msg);
                    plugin.getRankingManager().playSound(player, org.bukkit.Sound.ENTITY_PLAYER_LEVELUP, 0.5f);
                }
            }
        });
    }

    /**
     * Look up the best available FFA server for a specific arena.
     * Logic:
     * 1. Find all servers of type "FFA".
     * 2. If one has the arena already and is < 50 players, pick it.
     * 3. Else, pick the emptiest FFA server.
     */
    public String findBestFFAServer(String arenaName) {
        try {
            java.util.Map<String, String> allServers = syncConnection.sync().hgetall(REGISTRY_KEY);
            String bestServerId = null;
            int minTotalPlayers = Integer.MAX_VALUE;
            
            for (java.util.Map.Entry<String, String> entry : allServers.entrySet()) {
                JsonObject stats = gson.fromJson(entry.getValue(), JsonObject.class);
                if (!"FFA".equalsIgnoreCase(stats.get("type").getAsString())) continue;
                
                // Check for staleness (over 10s old)
                long lastUpdate = stats.get("lastUpdate").getAsLong();
                if (System.currentTimeMillis() - lastUpdate > 10000) continue;

                JsonObject pops = stats.getAsJsonObject("ffa_populations");
                int arenaCount = pops != null && pops.has(arenaName) ? pops.get(arenaName).getAsInt() : 0;
                int totalPlayers = stats.get("players").getAsInt();

                // If this server already has the arena and it's not "Heavy" (50+), it's the winner
                if (pops != null && pops.has(arenaName) && arenaCount < 50) {
                    return entry.getKey();
                }

                // Keep track of the emptiest server as a fallback
                if (totalPlayers < minTotalPlayers) {
                    minTotalPlayers = totalPlayers;
                    bestServerId = entry.getKey();
                }
            }
            return bestServerId;
        } catch (Exception e) {
            plugin.getLogger().warning("Failed to find best FFA server: " + e.getMessage());
            return null;
        }
    }

    public void cleanup() {
        try {
            String serverId = plugin.getServerId();
            JsonObject payload = new JsonObject();
            payload.addProperty("action", "UNREGISTER");
            payload.addProperty("id", serverId);
            
            syncConnection.sync().hdel(REGISTRY_KEY, serverId);
            syncConnection.sync().publish(SYNC_CHANNEL, gson.toJson(payload));
            
            if (redisClient != null) {
                try {
                    redisClient.shutdown();
                } catch (Throwable t) {
                    // Ignore ClassLoader cleanup issues
                }
            }
        } catch (Exception ignored) {}
    }
}
