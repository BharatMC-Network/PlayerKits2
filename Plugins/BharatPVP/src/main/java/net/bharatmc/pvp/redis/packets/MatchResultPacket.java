package net.bharatmc.pvp.redis.packets;

import com.google.gson.JsonObject;
import java.util.UUID;

public class MatchResultPacket {

    private final UUID winner;
    private final UUID loser;
    private final String mode;
    private final boolean ranked;
    private final int winnerNewElo;
    private final int loserNewElo;

    public MatchResultPacket(UUID winner, UUID loser, String mode, boolean ranked, int winnerNewElo, int loserNewElo) {
        this.winner = winner;
        this.loser = loser;
        this.mode = mode;
        this.ranked = ranked;
        this.winnerNewElo = winnerNewElo;
        this.loserNewElo = loserNewElo;
    }

    public JsonObject toJson() {
        JsonObject json = new JsonObject();
        json.addProperty("packet_id", "MATCH_RESULT");
        json.addProperty("winner", winner.toString());
        json.addProperty("loser", loser.toString());
        json.addProperty("mode", mode);
        json.addProperty("ranked", ranked);
        json.addProperty("winner_new_elo", winnerNewElo);
        json.addProperty("loser_new_elo", loserNewElo);
        return json;
    }
}
