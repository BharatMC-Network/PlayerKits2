package com.sryel.bmccoinflip.model;

import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

public final class CoinFlip {
    private final UUID id;
    private final UUID creatorUuid;
    private final String creatorName;
    private final double amount;
    private final long createdAt;
    private UUID joinerUuid;
    private String joinerName;
    private CoinFlipStatus status;
    private final UUID targetUuid;

    // Pre-determined winner (set atomically at join time)
    private volatile UUID winnerUuid;
    // Ensures finish() can only execute once even if the timer fires twice
    private final AtomicBoolean finished = new AtomicBoolean(false);

    public CoinFlip(UUID id, UUID creatorUuid, String creatorName, double amount, long createdAt, CoinFlipStatus status, UUID targetUuid) {
        this.id = Objects.requireNonNull(id, "id");
        this.creatorUuid = Objects.requireNonNull(creatorUuid, "creatorUuid");
        this.creatorName = Objects.requireNonNull(creatorName, "creatorName");
        this.amount = amount;
        this.createdAt = createdAt;
        this.status = Objects.requireNonNull(status, "status");
        this.targetUuid = targetUuid;
    }

    public CoinFlip(UUID id, UUID creatorUuid, String creatorName, double amount, long createdAt, CoinFlipStatus status) {
        this(id, creatorUuid, creatorName, amount, createdAt, status, null);
    }

    public UUID getId() {
        return id;
    }

    public UUID getCreatorUuid() {
        return creatorUuid;
    }

    public String getCreatorName() {
        return creatorName;
    }

    public double getAmount() {
        return amount;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public UUID getJoinerUuid() {
        return joinerUuid;
    }

    public String getJoinerName() {
        return joinerName;
    }

    public CoinFlipStatus getStatus() {
        return status;
    }

    public UUID getTargetUuid() {
        return targetUuid;
    }

    public boolean isCreator(UUID uuid) {
        return creatorUuid.equals(uuid);
    }

    public void markRunning(UUID joinerUuid, String joinerName) {
        this.joinerUuid = Objects.requireNonNull(joinerUuid, "joinerUuid");
        this.joinerName = Objects.requireNonNull(joinerName, "joinerName");
        this.status = CoinFlipStatus.RUNNING;
    }

    /**
     * Atomically marks this CoinFlip as finished.
     * Returns true only the first time it is called; all subsequent calls return false.
     * Use this to guard finish() against double-execution.
     */
    public boolean markFinished() {
        return finished.compareAndSet(false, true);
    }

    /** Set the pre-determined winner (called once in reserveForJoin). */
    public void setWinnerUuid(UUID uuid) {
        this.winnerUuid = uuid;
    }

    /** Returns the pre-determined winner UUID. Non-null only after reserveForJoin. */
    public UUID getWinnerUuid() {
        return winnerUuid;
    }
}
