package net.bharatmc.pvp.matchmaking;

import java.util.UUID;

public class QueuedPlayer {

    private final UUID uuid;
    private final String mode;
    private final boolean ranked;
    private final int startingElo;
    private final int tier;
    private final long queuedAtMillis;
    private int eloTolerance;

    public QueuedPlayer(UUID uuid, String mode, boolean ranked, int startingElo, int tier) {
        this(uuid, mode, ranked, startingElo, tier, System.currentTimeMillis());
    }

    /** Used when deserializing from Redis with a stored joinTime. */
    public QueuedPlayer(UUID uuid, String mode, boolean ranked, int startingElo, int tier, long joinTimeMillis) {
        this.uuid = uuid;
        this.mode = mode;
        this.ranked = ranked;
        this.startingElo = startingElo;
        this.tier = tier;
        this.queuedAtMillis = joinTimeMillis;
        this.eloTolerance = 25;
    }

    public UUID getUuid() { return uuid; }
    public String getMode() { return mode; }
    public boolean isRanked() { return ranked; }
    public int getStartingElo() { return startingElo; }
    public int getTier() { return tier; }

    public int getEloTolerance() { return eloTolerance; }
    public void incrementTolerance(int amount) { this.eloTolerance += amount; }

    /** @return How long the player has been waiting in queue (in seconds). */
    public long getSecondsInQueue() {
        return (System.currentTimeMillis() - queuedAtMillis) / 1000L;
    }
}
