package com.sryel.bharatcore.bounty.model;

import java.util.UUID;

public class HunterStats {
    private final UUID playerId;
    private String playerName;
    private int kills;
    private int streak;
    private int bestStreak;
    private double earned;
    private double biggestClaim;
    private long updatedAt;

    public HunterStats(UUID playerId, String playerName) {
        this.playerId = playerId;
        this.playerName = playerName;
    }

    public UUID getPlayerId() {
        return playerId;
    }

    public String getPlayerName() {
        return playerName;
    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    public int getKills() {
        return kills;
    }

    public void setKills(int kills) {
        this.kills = kills;
    }

    public int getStreak() {
        return streak;
    }

    public void setStreak(int streak) {
        this.streak = streak;
    }

    public int getBestStreak() {
        return bestStreak;
    }

    public void setBestStreak(int bestStreak) {
        this.bestStreak = bestStreak;
    }

    public double getEarned() {
        return earned;
    }

    public void setEarned(double earned) {
        this.earned = earned;
    }

    public double getBiggestClaim() {
        return biggestClaim;
    }

    public void setBiggestClaim(double biggestClaim) {
        this.biggestClaim = biggestClaim;
    }

    public long getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(long updatedAt) {
        this.updatedAt = updatedAt;
    }
}
