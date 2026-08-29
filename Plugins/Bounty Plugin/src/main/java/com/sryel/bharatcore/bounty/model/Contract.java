package com.sryel.bharatcore.bounty.model;

import java.util.UUID;

public class Contract {
    private final long id;
    private final UUID hunterId;
    private final UUID targetId;
    private final String targetName;
    private final double bonus;
    private final long expiresAt;
    private boolean completed;

    public Contract(long id, UUID hunterId, UUID targetId, String targetName, double bonus, long expiresAt, boolean completed) {
        this.id = id;
        this.hunterId = hunterId;
        this.targetId = targetId;
        this.targetName = targetName;
        this.bonus = bonus;
        this.expiresAt = expiresAt;
        this.completed = completed;
    }

    public long getId() { return id; }
    public UUID getHunterId() { return hunterId; }
    public UUID getTargetId() { return targetId; }
    public String getTargetName() { return targetName; }
    public double getBonus() { return bonus; }
    public long getExpiresAt() { return expiresAt; }
    public boolean isCompleted() { return completed; }
    public void setCompleted(boolean completed) { this.completed = completed; }
}
