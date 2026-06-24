package net.bharatmc.pvp.redis.packets;

import com.google.gson.JsonObject;
import java.util.UUID;

public class MatchRequestPacket {

    private final String requestingLobbyId;
    private final String matchId;
    private final UUID player1;
    private final UUID player2;
    private final String mode;
    private final boolean ranked;
    private final int averageElo;
    private final int rounds;

    public MatchRequestPacket(String requestingLobbyId, String matchId, UUID player1, UUID player2, String mode, boolean ranked, int averageElo, int rounds) {
        this.requestingLobbyId = requestingLobbyId;
        this.matchId = matchId;
        this.player1 = player1;
        this.player2 = player2;
        this.mode = mode;
        this.ranked = ranked;
        this.averageElo = averageElo;
        this.rounds = rounds;
    }

    public JsonObject toJson() {
        JsonObject json = new JsonObject();
        json.addProperty("packet_id", "MATCH_REQUEST");
        json.addProperty("requester", requestingLobbyId);
        json.addProperty("match_id", matchId);
        json.addProperty("player1", player1.toString());
        json.addProperty("player2", player2.toString());
        json.addProperty("mode", mode);
        json.addProperty("ranked", ranked);
        json.addProperty("average_elo", averageElo);
        json.addProperty("rounds", rounds);
        return json;
    }
}
