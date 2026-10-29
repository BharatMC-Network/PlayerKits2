package com.sryel.bharatcore.bounty.model;

import java.time.LocalDate;
import java.util.UUID;

public class DailyMission {
    private final UUID playerId;
    private final LocalDate day;
    private int progress;
    private boolean claimed;

    public DailyMission(UUID playerId, LocalDate day, int progress, boolean claimed) {
        this.playerId = playerId;
        this.day = day;
        this.progress = progress;
        this.claimed = claimed;
    }

    public UUID getPlayerId() {
        return playerId;
    }

    public LocalDate getDay() {
        return day;
    }

    public int getProgress() {
        return progress;
    }

    public void setProgress(int progress) {
        this.progress = progress;
    }

    public boolean isClaimed() {
        return claimed;
    }

    public void setClaimed(boolean claimed) {
        this.claimed = claimed;
    }
}
