package com.sryel.bharatcore.bounty.model;

import java.util.UUID;

public class Bounty {
    private final UUID targetId;
    private String targetName;
    private double amount;
    private long updatedAt;
    private long createdAt;
    private String creatorName;
    private int targetKills;

    public Bounty(UUID targetId, String targetName, double amount, long updatedAt) {
        this.targetId = targetId;
        this.targetName = targetName;
        this.amount = amount;
        this.updatedAt = updatedAt;
    }

    public UUID getTargetId() {
        return targetId;
    }

    public String getTargetName() {
        return targetName;
    }

    public void setTargetName(String targetName) {
        this.targetName = targetName;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public long getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(long updatedAt) {
        this.updatedAt = updatedAt;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }

    public String getCreatorName() {
        return creatorName;
    }

    public void setCreatorName(String creatorName) {
        this.creatorName = creatorName;
    }

    public int getTargetKills() {
        return targetKills;
    }

    public void setTargetKills(int targetKills) {
        this.targetKills = targetKills;
    }
}
