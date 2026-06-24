package net.bharatmc.pvp.arena;

import com.google.gson.JsonObject;
import net.bharatmc.pvp.BharatPVP;
import net.bharatmc.pvp.redis.RedisManager;
import net.bharatmc.pvp.redis.packets.ArenaConfirmationPacket;
import org.bukkit.Location;
import org.bukkit.World;

import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class ArenaManager {

    private final BharatPVP plugin;
    // Map of specific Match UUID -> ActiveMatch details
    private final ConcurrentHashMap<String, ActiveMatch> activeMatches;

    // Track how many maps this server node is currently hosting
    private int runningInstances = 0;

    public ArenaManager(BharatPVP plugin) {
        this.plugin = plugin;
        this.activeMatches = new ConcurrentHashMap<>();
    }

    /**
     * Fired by the RedisListener when a "MATCH_REQUEST" packet arrives.
     */
    public void handleIncomingRedisMatch(JsonObject packet) {
        // If this specific arena is full (e.g., handling 100 duels already), ignore it!
        if (runningInstances >= 100) return;

        String requester = packet.get("requester").getAsString();
        String p1 = packet.get("player1").getAsString();
        String p2 = packet.get("player2").getAsString();
        String mode = packet.get("mode").getAsString();

        // 1. We accept the match! Generate a unique Match ID
        String matchId = "match-" + UUID.randomUUID().toString().substring(0, 8);
        runningInstances++;

        // 2. We prepare the isolated Map (Using Async logic to avoid freezing currently fighting players)
        prepareSlimeWorldAsync(matchId, mode, (world) -> {
            
            // Log the match internally
            ActiveMatch match = new ActiveMatch(matchId, p1, p2, world);
            activeMatches.put(matchId, match);

            // 3. Fire the Confirmation Packet so the Proxy/Lobby teleport the players here.
            ArenaConfirmationPacket confirmPacket = new ArenaConfirmationPacket(
                    plugin.getServerId(), 
                    matchId, 
                    p1, 
                    p2
            );
            plugin.getRedisManager().publish(RedisManager.CH_ARENA_STATUS, confirmPacket.toJson());
            
            plugin.getLogger().info("Prepared Arena [" + matchId + "] for players! Waiting for incoming Bungee connections.");
        });
    }

    /**
     * Simulates the async map instance cloning.
     * In production, this hooks into the SlimeWorldManager API to load the byte-array into memory instantly.
     */
    private void prepareSlimeWorldAsync(String internalName, String modeTemplate, WorldCallback callback) {
        // We now pipe this through the official MapManager hook which does the real SlimeWorld extraction!
        plugin.getMapManager().generateArena(internalName, modeTemplate, callback);
    }

    public interface WorldCallback {
        void onWorldReady(World world);
    }
    
    // Quick internal wrapper for the match logic
    protected class ActiveMatch {
        private final String matchId;
        private final String player1Uuid;
        private final String player2Uuid;
        private final World activeWorld;
        
        // Cages locations
        private Location p1Spawn;
        private Location p2Spawn;

        public ActiveMatch(String matchId, String p1, String p2, World world) {
            this.matchId = matchId;
            this.player1Uuid = p1;
            this.player2Uuid = p2;
            this.activeWorld = world;
            
            // Generate spawn points for cages based on the loaded world template
            // this.p1Spawn = new Location(world, 10, 100, 0);
            // this.p2Spawn = new Location(world, -10, 100, 0);
        }
    }
}
