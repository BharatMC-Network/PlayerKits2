package com.sryel.bharatcore.model;

public class TeamLevel {
    private final int level;
    private final int reqPlayerKills;
    private final int reqMobsKilled;
    private final int reqBlocksBroken;
    private final int costShards;
    private final int costEco;
    
    private final int maxAlliesBonus;
    private final int maxMembersBonus;
    private final int maxWarpsBonus;
    private final int maxHomesBonus;
    private final boolean unlockColors;
    private final double ecoBoostMultiplier;

    public TeamLevel(int level, int reqPlayerKills, int reqMobsKilled, int reqBlocksBroken, int costShards, int costEco,
                     int maxAlliesBonus, int maxMembersBonus, int maxWarpsBonus, int maxHomesBonus, boolean unlockColors, double ecoBoostMultiplier) {
        this.level = level;
        this.reqPlayerKills = reqPlayerKills;
        this.reqMobsKilled = reqMobsKilled;
        this.reqBlocksBroken = reqBlocksBroken;
        this.costShards = costShards;
        this.costEco = costEco;
        this.maxAlliesBonus = maxAlliesBonus;
        this.maxMembersBonus = maxMembersBonus;
        this.maxWarpsBonus = maxWarpsBonus;
        this.maxHomesBonus = maxHomesBonus;
        this.unlockColors = unlockColors;
        this.ecoBoostMultiplier = ecoBoostMultiplier;
    }

    public int getLevel() { return level; }
    public int getReqPlayerKills() { return reqPlayerKills; }
    public int getReqMobsKilled() { return reqMobsKilled; }
    public int getReqBlocksBroken() { return reqBlocksBroken; }
    public int getCostShards() { return costShards; }
    public int getCostEco() { return costEco; }

    public int getMaxAlliesBonus() { return maxAlliesBonus; }
    public int getMaxMembersBonus() { return maxMembersBonus; }
    public int getMaxWarpsBonus() { return maxWarpsBonus; }
    public int getMaxHomesBonus() { return maxHomesBonus; }
    public boolean isUnlockColors() { return unlockColors; }
    public double getEcoBoostMultiplier() { return ecoBoostMultiplier; }
}
