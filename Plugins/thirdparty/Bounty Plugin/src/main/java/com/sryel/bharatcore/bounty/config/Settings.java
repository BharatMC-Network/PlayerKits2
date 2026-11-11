package com.sryel.bharatcore.bounty.config;

import org.bukkit.configuration.file.FileConfiguration;

public class Settings {
    private final FileConfiguration config;

    public Settings(FileConfiguration config) {
        this.config = config;
    }

    public double minBounty() { return config.getDouble("economy.min-bounty", 1000.0); }
    public double maxBounty() { return config.getDouble("economy.max-bounty", 10_000_000.0); }
    public double taxPercent() { return Math.max(0.0, config.getDouble("economy.tax-percent", 5.0)); }
    public long commandCooldownMillis() { return config.getLong("security.command-cooldown-seconds", 3L) * 1000L; }
    public long claimCooldownMillis() { return config.getLong("security.claim-cooldown-minutes", 30L) * 60_000L; }
    public long sameVictimWindowMillis() { return config.getLong("security.same-victim-window-minutes", 60L) * 60_000L; }
    public long minimumCombatMillis() { return config.getLong("security.minimum-combat-seconds", 5L) * 1000L; }
    public boolean preventSameIpClaims() { return config.getBoolean("security.prevent-same-ip-claims", true); }
    public boolean preventSelfClaims() { return config.getBoolean("security.prevent-self-claims", true); }
    public int maxClaimsPerTargetPerDay() { return config.getInt("security.max-claims-per-target-per-day", 3); }
    public boolean wantedGlow() { return config.getBoolean("wanted.glowing", true); }
    public boolean trackingEnabled() { return config.getBoolean("tracking.enabled", true); }
    public int trackingTaskTicks() { return Math.max(20, config.getInt("tracking.update-ticks", 40)); }
    public double trackingMaxDistance() { return config.getDouble("tracking.max-distance", 500.0); }
    public int compassUnlockWantedLevel() { return config.getInt("tracking.compass-unlock-wanted-level", 3); }
    public double dailyReward() { return config.getDouble("contracts.daily-reward", 50000.0); }
    public int dailyRequiredKills() { return config.getInt("contracts.daily-required-kills", 3); }

    // Self Bounty Settings
    public boolean selfBountyEnabled() { return config.getBoolean("self-bounty.enabled", true); }
    public double selfBountyMin() { return config.getDouble("self-bounty.min-amount", minBounty()); }
    public double selfBountyMax() { return config.getDouble("self-bounty.max-amount", maxBounty()); }
    public double selfBountyTaxPercent() { return config.getDouble("self-bounty.tax-percent", taxPercent()); }
    public boolean selfBountyGlowing() { return config.getBoolean("self-bounty.glowing", true); }
    public boolean selfBountyBroadcastCoords() { return config.getBoolean("self-bounty.coordinate-broadcast.enabled", true); }
    public long selfBountyBroadcastIntervalTicks() { return Math.max(200L, config.getLong("self-bounty.coordinate-broadcast.interval-seconds", 60L) * 20L); }
    public String selfBountyBroadcastSound() { return config.getString("self-bounty.coordinate-broadcast.sound", "ENTITY_ENDER_DRAGON_GROWL"); }
}
