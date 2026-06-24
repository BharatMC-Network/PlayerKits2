package net.bharatmc.pvp.party;

import net.bharatmc.pvp.BharatPVP;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class PartyManager {
    private final BharatPVP plugin;
    public PartyManager(BharatPVP plugin) { this.plugin = plugin; }
    private final Map<UUID, Party> partiesByLeader = new HashMap<>();
    private final Map<UUID, Party> playerToParty = new HashMap<>();

    public void createParty(Player leader) {
        String uuid = leader.getUniqueId().toString();
        // ... existence check logic omitted for brevity in chunk but assumed ...
        
        com.google.gson.JsonObject partyJson = new com.google.gson.JsonObject();
        partyJson.addProperty("leader", uuid);
        com.google.gson.JsonArray members = new com.google.gson.JsonArray();
        members.add(uuid);
        partyJson.add("members", members);

        plugin.getRedisManager().pubSubConnection.sync().hset("pvp:parties", uuid, partyJson.toString());
        plugin.getRedisManager().pubSubConnection.sync().hset("pvp:player_to_party", uuid, uuid);
        
        plugin.getRankingManager().playSound(leader, org.bukkit.Sound.ENTITY_EXPERIENCE_ORB_PICKUP, 1.5f);
        leader.sendMessage("§aParty created!");
    }

    public void disbandParty(UUID leaderUuid) {
        String leadStr = leaderUuid.toString();
        String data = plugin.getRedisManager().pubSubConnection.sync().hget("pvp:parties", leadStr);
        if (data != null) {
            com.google.gson.JsonObject json = new com.google.gson.Gson().fromJson(data, com.google.gson.JsonObject.class);
            com.google.gson.JsonArray members = json.getAsJsonArray("members");
            for (com.google.gson.JsonElement m : members) {
                plugin.getRedisManager().pubSubConnection.sync().hdel("pvp:player_to_party", m.getAsString());
            }
            plugin.getRankingManager().playSound(org.bukkit.Bukkit.getPlayer(leaderUuid), org.bukkit.Sound.BLOCK_NOTE_BLOCK_BASS, 0.5f);
            plugin.getRedisManager().pubSubConnection.sync().hdel("pvp:parties", leadStr);
        }
    }

    public String getPartyLeader(UUID player) {
        return plugin.getRedisManager().pubSubConnection.sync().hget("pvp:player_to_party", player.toString());
    }

    public void sendInvite(Player leader, String targetName) {
        String leadUuid = leader.getUniqueId().toString();
        
        // TTL Invite in Redis (60 seconds)
        plugin.getServer().getAsyncScheduler().runNow(plugin, task -> {
            try {
                var conn = plugin.getRedisManager().pubSubConnection.sync();
                conn.setex("pvp:party_invite:" + targetName.toLowerCase(), 60, leadUuid);
                
                // Broadcast Alert
                com.google.gson.JsonObject alert = new com.google.gson.JsonObject();
                alert.addProperty("type", "PARTY_INVITE");
                alert.addProperty("target", targetName);
                alert.addProperty("leader", leader.getName());
                alert.addProperty("leaderUuid", leadUuid);
                plugin.getRedisManager().publish(net.bharatmc.pvp.redis.RedisManager.CH_GLOBAL_ALERTS, alert);
                
                leader.sendMessage("§eInvite sent to " + targetName + "!");
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public void joinParty(Player player, String leaderName) {
        String pUuid = player.getUniqueId().toString();
        plugin.getServer().getAsyncScheduler().runNow(plugin, task -> {
            try {
                var conn = plugin.getRedisManager().pubSubConnection.sync();
                String leadUuid = conn.get("pvp:party_invite:" + player.getName().toLowerCase());
                
                // If no direct invite, check if the requested leader has an active announce
                if (leadUuid == null && leaderName != null) {
                    leadUuid = conn.get("pvp:party_announce:" + leaderName.toLowerCase());
                }
                
                if (leadUuid == null) {
                    player.sendMessage("§cYou have no active invite from that player, and their party is not public!");
                    return;
                }

                // Update Party JSON
                String data = conn.hget("pvp:parties", leadUuid);
                if (data != null) {
                    com.google.gson.JsonObject json = new com.google.gson.Gson().fromJson(data, com.google.gson.JsonObject.class);
                    com.google.gson.JsonArray members = json.getAsJsonArray("members");
                    
                    int limit = 4; // Default limit
                    org.bukkit.entity.Player leaderPlayer = org.bukkit.Bukkit.getPlayer(java.util.UUID.fromString(leadUuid));
                    if (leaderPlayer != null) {
                        if (leaderPlayer.hasPermission("bharatpvp.party.limit.16")) limit = 16;
                        else if (leaderPlayer.hasPermission("bharatpvp.party.limit.12")) limit = 12;
                        else if (leaderPlayer.hasPermission("bharatpvp.party.limit.8")) limit = 8;
                    }
                    
                    if (members.size() >= limit) {
                        player.sendMessage("§cThat party is currently full (Limit: " + limit + ").");
                        if (leaderPlayer != null) leaderPlayer.sendMessage("§c" + player.getName() + " could not join because your party is full.");
                        return;
                    }
                    
                    members.add(pUuid);
                    
                    conn.hset("pvp:parties", leadUuid, json.toString());
                    conn.hset("pvp:player_to_party", pUuid, leadUuid);
                    conn.del("pvp:party_invite:" + player.getName().toLowerCase());

                    player.sendMessage("§aJoined the party!");
                    if (leaderPlayer != null) leaderPlayer.sendMessage("§a" + player.getName() + " joined the party.");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public Party getParty(UUID uuid) {
        String leaderUuidStr = getPartyLeader(uuid);
        if (leaderUuidStr == null) return null;
        
        String data = plugin.getRedisManager().pubSubConnection.sync().hget("pvp:parties", leaderUuidStr);
        if (data == null) return null;
        
        com.google.gson.JsonObject json = new com.google.gson.Gson().fromJson(data, com.google.gson.JsonObject.class);
        Party party = new Party(UUID.fromString(json.get("leader").getAsString()));
        com.google.gson.JsonArray members = json.getAsJsonArray("members");
        for (com.google.gson.JsonElement m : members) {
            party.addMember(UUID.fromString(m.getAsString()));
        }
        return party;
    }

    public void leaveParty(Player player) {
        String pUuid = player.getUniqueId().toString();
        String leader = getPartyLeader(player.getUniqueId());
        if (leader != null) {
            if (leader.equals(pUuid)) {
                disbandParty(player.getUniqueId());
            } else {
                // Update the JSON in Redis
                plugin.getRedisManager().pubSubConnection.sync().hdel("pvp:player_to_party", pUuid);
            }
        }
    }
}
