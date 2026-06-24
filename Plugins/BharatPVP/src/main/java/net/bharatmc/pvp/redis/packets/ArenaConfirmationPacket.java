package net.bharatmc.pvp.redis.packets;

import com.google.gson.JsonObject;

public class ArenaConfirmationPacket {

    private final String arenaServerId;
    private final String matchId;       // Typically a generated UUID for the match instance
    private final String targetPlayer1; // UUID String
    private final String targetPlayer2; // UUID String

    public ArenaConfirmationPacket(String arenaServerId, String matchId, String targetPlayer1, String targetPlayer2) {
        this.arenaServerId = arenaServerId;
        this.matchId = matchId;
        this.targetPlayer1 = targetPlayer1;
        this.targetPlayer2 = targetPlayer2;
    }

    public JsonObject toJson() {
        JsonObject json = new JsonObject();
        json.addProperty("packet_id", "ARENA_CONFIRMATION");
        json.addProperty("arena_server", arenaServerId);
        json.addProperty("match_id", matchId);
        json.addProperty("player1", targetPlayer1);
        json.addProperty("player2", targetPlayer2);
        return json;
    }
}
