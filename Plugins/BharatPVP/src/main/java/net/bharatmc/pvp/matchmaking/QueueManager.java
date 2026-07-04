package net.bharatmc.pvp.matchmaking;

import net.bharatmc.pvp.BharatPVP;
import net.bharatmc.pvp.redis.RedisManager;
import net.bharatmc.pvp.redis.packets.MatchRequestPacket;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Sound;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

public class QueueManager {
    
    private final BharatPVP plugin;
    // Map of Mode -> List of players searching
    private final ConcurrentHashMap<String, List<QueuedPlayer>> queues;
    private final java.util.Set<UUID> localQueuedPlayers = ConcurrentHashMap.newKeySet();
    private final ConcurrentHashMap<UUID, QueueEntry> localQueueEntries = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<UUID, String> rawJsonCache = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<UUID, QueuedPlayer> playerCache = new ConcurrentHashMap<>();
    private volatile int globalQueueCount = 0;





    public QueueManager(BharatPVP plugin) {
        this.plugin = plugin;
        this.queues = new ConcurrentHashMap<>();
        
        // Start the master match-checking heartbeat (Runs async!)
        startQueueTickHeartbeat();
        // Start the UI timer task (Runs async!)
        startQueueTimerTask();
    }

    public void addPlayerToQueue(Player player, String mode, boolean ranked, int elo, int tier) {
        com.google.gson.JsonObject json = new com.google.gson.JsonObject();
        json.addProperty("uuid", player.getUniqueId().toString());
        json.addProperty("mode", mode);
        json.addProperty("ranked", ranked);
        json.addProperty("elo", elo);
        json.addProperty("tier", tier);
        json.addProperty("serverId", plugin.getServerId());
        
        long joinTime = System.currentTimeMillis();
        if (player.hasPermission("bharatpvp.queue.priority")) {
            joinTime -= 60000; // Artificially boost queue wait time by 60s
        }
        json.addProperty("joinTime", joinTime); // for expanding tolerance

        plugin.getRedisManager().syncConnection().async().hset("pvp:global_queue", player.getUniqueId().toString(), json.toString());

        localQueuedPlayers.add(player.getUniqueId());

        // Give Leave Queue Item
        player.getInventory().clear();
        org.bukkit.inventory.ItemStack leaveItem = new org.bukkit.inventory.ItemStack(org.bukkit.Material.RED_DYE);
        org.bukkit.inventory.meta.ItemMeta meta = leaveItem.getItemMeta();
        if (meta != null) {
            meta.displayName(net.kyori.adventure.text.Component.text("§c§lLeave Queue §7(Right-Click)", net.kyori.adventure.text.format.NamedTextColor.RED));
            leaveItem.setItemMeta(meta);
        }
        player.getInventory().setItem(8, leaveItem);

        plugin.getRankingManager().playSound(player, org.bukkit.Sound.UI_BUTTON_CLICK, 0.8f);
        player.sendActionBar(Component.text("You joined the queue for " + mode + " [" + (ranked ? "Ranked" : "Unranked") + "]", NamedTextColor.GREEN));
    }

    public void removePlayerFromQueue(Player player) {
        if (!localQueuedPlayers.contains(player.getUniqueId())) return;
        
        plugin.getRedisManager().syncConnection().async().hdel("pvp:global_queue", player.getUniqueId().toString());

        localQueuedPlayers.remove(player.getUniqueId());
        localQueueEntries.remove(player.getUniqueId());

        if (player.isOnline()) {
            player.getScheduler().run(plugin, t -> {
                plugin.getLobbyHotbarManager().refreshHotbar(player);
            }, null);
            plugin.getRankingManager().playSound(player, org.bukkit.Sound.BLOCK_NOTE_BLOCK_BASS, 0.5f);
        }
    }

    /** Alias for PlayerConnectionListener compatibility */
    public void remove(Player player) { removePlayerFromQueue(player); }

    public int getQueueCount() {
        return globalQueueCount;
    }


    public boolean isQueuing(Player player) {
        return localQueuedPlayers.contains(player.getUniqueId());
    }


    public QueueEntry getEntry(Player player) {
        return localQueueEntries.get(player.getUniqueId());
    }


    public static record QueueEntry(String mode, long startTime, int maxEloDiff) {}

    private void startQueueTickHeartbeat() {
        if (!"LOBBY".equalsIgnoreCase(plugin.getServerType())) return;

        plugin.getServer().getAsyncScheduler().runAtFixedRate(plugin, task -> {
            String serverId = plugin.getServerId();
            String lockKey = "bharatpvp:matchmaking_lock";
            
            try {
                if (plugin.getRedisManager().syncConnection() == null || !plugin.getRedisManager().syncConnection().isOpen()) return;
                
                var sync = plugin.getRedisManager().syncConnection().sync();
                var async = plugin.getRedisManager().syncConnection().async();

                
                // 1. Fetch the global queue first so ALL lobbies sync their UI!
                java.util.Map<String, String> rawQueue = sync.hgetall("pvp:global_queue");
                
                // Sync local cache for scoreboard
                localQueuedPlayers.removeIf(uuid -> !rawQueue.containsKey(uuid.toString()));
                localQueueEntries.keySet().removeIf(uuid -> !rawQueue.containsKey(uuid.toString()));
                rawJsonCache.keySet().removeIf(uuid -> !rawQueue.containsKey(uuid.toString()));
                playerCache.keySet().removeIf(uuid -> !rawQueue.containsKey(uuid.toString()));
                
                com.google.gson.Gson gson = new com.google.gson.Gson();
                
                for (java.util.Map.Entry<String, String> entry : rawQueue.entrySet()) {
                    try {
                        UUID uuid = UUID.fromString(entry.getKey());
                        localQueuedPlayers.add(uuid);
                        
                        String jsonString = entry.getValue();
                        
                        // Only parse if it's new or changed
                        if (!rawJsonCache.containsKey(uuid) || !rawJsonCache.get(uuid).equals(jsonString)) {
                            rawJsonCache.put(uuid, jsonString);
                            com.google.gson.JsonObject json = gson.fromJson(jsonString, com.google.gson.JsonObject.class);
                            
                            localQueueEntries.put(uuid, new QueueEntry(
                                    json.get("mode").getAsString(),
                                    json.has("joinTime") ? json.get("joinTime").getAsLong() : System.currentTimeMillis(),
                                    100
                            ));
                            
                            QueuedPlayer qp = new QueuedPlayer(
                                uuid,
                                json.get("mode").getAsString(),
                                json.get("ranked").getAsBoolean(),
                                json.get("elo").getAsInt(),
                                json.get("tier").getAsInt(),
                                json.has("joinTime") ? json.get("joinTime").getAsLong() : System.currentTimeMillis()
                            );
                            playerCache.put(uuid, qp);
                        }
                    } catch (Exception ignored) {}
                }
                globalQueueCount = rawQueue.size();

                if (rawQueue.isEmpty()) return;

                // Group by mode
                java.util.Map<String, java.util.List<QueuedPlayer>> globalQueues = new java.util.HashMap<>();
                for (QueuedPlayer qp : playerCache.values()) {
                    globalQueues.computeIfAbsent(qp.getMode(), k -> new java.util.ArrayList<>()).add(qp);
                }

                // 3. Matchmaking Logic (Cross-Server)
                // Only the Master node handles actual pairing!
                String lockSet = sync.set(lockKey, serverId, io.lettuce.core.SetArgs.Builder.nx().ex(5));
                if (lockSet == null) {
                    String currentOwner = sync.get(lockKey);
                    if (!serverId.equals(currentOwner)) return;
                    async.expire(lockKey, 5);
                }

                for (String mode : globalQueues.keySet()) {
                    java.util.List<QueuedPlayer> queued = globalQueues.get(mode);
                    if (queued.size() < 2) continue;
                    
                    // O(N log N) Sorting by Elo
                    queued.sort(java.util.Comparator.comparingInt(QueuedPlayer::getStartingElo));

                    for (int i = 0; i < queued.size() - 1; i++) {
                        QueuedPlayer p1 = queued.get(i);
                        long waitSecs1 = p1.getSecondsInQueue();
                        int tolerance1 = p1.isRanked()
                                ? (int) Math.min(500, 100 + (waitSecs1 / 30) * 100)
                                : Integer.MAX_VALUE;

                        // Check the next few players in the sorted list (Sliding window of 5 to account for tolerance overlap)
                        for (int j = i + 1; j < Math.min(i + 6, queued.size()); j++) {
                            QueuedPlayer p2 = queued.get(j);
                            long waitSecs2 = p2.getSecondsInQueue();
                            int tolerance2 = p2.isRanked()
                                    ? (int) Math.min(500, 100 + (waitSecs2 / 30) * 100)
                                    : Integer.MAX_VALUE;
                                    
                            int minTolerance = Math.min(tolerance1, tolerance2);
                            
                            if (Math.abs(p1.getStartingElo() - p2.getStartingElo()) <= minTolerance) {
                                createMatch(p1, p2, mode, p1.isRanked(), 1); 
                                
                                // Atomically remove from global queue
                                async.hdel("pvp:global_queue", p1.getUuid().toString(), p2.getUuid().toString());
                                
                                queued.remove(j); 
                                queued.remove(i);
                                i--; 
                                break;
                            }
                        }
                    }
                }
            } catch (Exception e) {
                plugin.getLogger().warning("Matchmaking tick failed: " + e.getMessage());
            }
        }, 1, 3, TimeUnit.SECONDS);

    }

    private void startQueueTimerTask() {
        plugin.getServer().getAsyncScheduler().runAtFixedRate(plugin, task -> {
            for (UUID uuid : localQueuedPlayers) {
                Player player = plugin.getServer().getPlayer(uuid);
                if (player == null || !player.isOnline()) continue;

                QueueEntry entry = localQueueEntries.get(uuid);
                if (entry == null) continue;

                long elapsedSeconds = (System.currentTimeMillis() - entry.startTime()) / 1000;
                String time = String.format("%02d:%02d", elapsedSeconds / 60, elapsedSeconds % 60);

                net.kyori.adventure.text.minimessage.MiniMessage mm = net.kyori.adventure.text.minimessage.MiniMessage.miniMessage();
                Component sub = mm.deserialize("<gray>Searching for Match: <green>" + time);

                // Show subtitle with smooth stay time to prevent flickering
                player.showTitle(net.kyori.adventure.title.Title.title(
                        Component.empty(), 
                        sub, 
                        net.kyori.adventure.title.Title.Times.times(
                                java.time.Duration.ZERO, 
                                java.time.Duration.ofMillis(1500), 
                                java.time.Duration.ZERO
                        )
                ));
            }
        }, 1, 1, TimeUnit.SECONDS);
    }

    private void createMatch(QueuedPlayer p1, QueuedPlayer p2, String mode, boolean ranked, int rounds) {
        int avgElo = (p1.getStartingElo() + p2.getStartingElo()) / 2;
        String matchId = "match-" + java.util.UUID.randomUUID().toString().substring(0, 8);
        
        MatchRequestPacket packet = new MatchRequestPacket(
                plugin.getServerId(), 
                matchId,
                p1.getUuid(), 
                p2.getUuid(), 
                mode, 
                ranked, 
                avgElo,
                rounds
        );

        // Tell Redis to broadcast this to all Arenas!
        plugin.getRedisManager().publish(RedisManager.CH_MATCHMAKING, packet.toJson());
        
        // Notify the players found a match
        notifyMatchFound(p1.getUuid(), p2.getUuid());
    }

    private void notifyMatchFound(UUID u1, UUID u2) {
        Player p1 = plugin.getServer().getPlayer(u1);
        Player p2 = plugin.getServer().getPlayer(u2);
        
        net.kyori.adventure.text.minimessage.MiniMessage mm = net.kyori.adventure.text.minimessage.MiniMessage.miniMessage();
        Component title = mm.deserialize("<gradient:#55FF55:#AAFFAA><bold>MATCH FOUND!");
        Component sub = mm.deserialize("<gray>Preparing your arena node...");
        
        net.kyori.adventure.title.Title fullTitle = net.kyori.adventure.title.Title.title(
                title, 
                sub, 
                net.kyori.adventure.title.Title.Times.times(
                        java.time.Duration.ofMillis(250), 
                        java.time.Duration.ofMillis(2000), 
                        java.time.Duration.ofMillis(500)
                )
        );

        if (p1 != null) {
            p1.showTitle(fullTitle);
            net.bharatmc.pvp.utils.AnimationUtils.playCrystalPop(p1);
        }
        if (p2 != null) {
            p2.showTitle(fullTitle);
            net.bharatmc.pvp.utils.AnimationUtils.playCrystalPop(p2);
        }
    }

    public void dispatchDirectMatch(Player p1, Player p2, String mode, boolean ranked, int rounds) {
        dispatchDirectMatch(p1.getUniqueId(), p2.getUniqueId(), mode, ranked, rounds);
    }

    public void dispatchDirectMatch(UUID u1, UUID u2, String mode, boolean ranked, int rounds) {
        // Remove from queue if they were in it
        plugin.getServer().getAsyncScheduler().runNow(plugin, task -> {
            var sync = plugin.getRedisManager().syncConnection().sync();
            sync.hdel("pvp:global_queue", u1.toString(), u2.toString());
        });

        String matchId = "duel-" + java.util.UUID.randomUUID().toString().substring(0, 8);
        MatchRequestPacket packet = new MatchRequestPacket(
                plugin.getServerId(),
                matchId,
                u1,
                u2,
                mode,
                ranked,
                0, // Avg Elo not crucial for direct duel
                rounds
        );

        plugin.getRedisManager().publish(RedisManager.CH_MATCHMAKING, packet.toJson());
        notifyMatchFound(u1, u2);
    }

}
