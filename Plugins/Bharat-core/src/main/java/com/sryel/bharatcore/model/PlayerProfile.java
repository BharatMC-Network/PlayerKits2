package com.sryel.bharatcore.model;

import java.util.UUID;
import java.util.List;

/**
 * A threat-safe data class for player statistics.
 */
public class PlayerProfile {
    private final UUID uuid;
    private String name;
    private int kills;
    private int deaths;
    private int spearKills; 
    private long playtimeSeconds;
    private boolean mentionsEnabled;
    private boolean tpaEnabled;
    private boolean publicChatVisible;
    private boolean dmsEnabled;
    private boolean deathMessagesEnabled;
    private boolean paymentsEnabled; // New field
    private boolean nightVisionEnabled; // New field
    private boolean socialSpyEnabled; // New field
    private boolean autoVanishEnabled = true; // Staff preference
    private String glowColor; // Persistent glow
    private String equippedTag; // Persistent tag
    private String equippedNameColor; // Persistent name color
    private String equippedChatColor; // Persistent chat color
    private String lastClaimedDate; // Daily reward streak tracker
    private final java.util.List<String> unlockedChatColors = new java.util.concurrent.CopyOnWriteArrayList<>();
    private final java.util.List<Integer> claimedPlaytimeLevels = new java.util.concurrent.CopyOnWriteArrayList<>();
    private long godTimeSeconds; // Temp-God
    private long flyTimeBank;    // Purchased/admin-granted seconds (persistent, never resets)
    private long flyTimeElapsed; // Seconds flown today (resets at 4am IST daily)
    private boolean teamChatEnabled; // New field (In-memory toggle)
    private double balance;
    private double shards;
    private boolean isNicked;
    private String inventoryData;
    private String enderchestData;
    private final java.util.Map<String, String> metadata = new java.util.concurrent.ConcurrentHashMap<>();
    private String webRole; // Sync from website
    private boolean dirty;
    private boolean failedLoad = false;
    private int jailCount;
    private long lastJailedAt;

    public PlayerProfile(UUID uuid, String name, int kills, int deaths, int spearKills, long playtimeSeconds, boolean mentionsEnabled, boolean tpaEnabled, boolean publicChatVisible, boolean dmsEnabled, boolean deathMessagesEnabled, boolean paymentsEnabled, boolean night_vision_enabled, boolean social_spy_enabled, String glow_color, String equipped_tag, String equipped_name_color, String equipped_chat_color, String last_claimed_date, List<String> unlocked_chat_colors, List<Integer> claimed_playtime_levels, double balance, double shards, String web_role, long god_time_seconds, long fly_time_bank, long fly_time_elapsed, int jailCount, long lastJailedAt) {
        this.uuid = uuid;
        this.name = name;
        this.kills = kills;
        this.deaths = deaths;
        this.spearKills = spearKills;
        this.playtimeSeconds = playtimeSeconds;
        this.mentionsEnabled = mentionsEnabled;
        this.tpaEnabled = tpaEnabled;
        this.publicChatVisible = publicChatVisible;
        this.dmsEnabled = dmsEnabled;
        this.deathMessagesEnabled = deathMessagesEnabled;
        this.paymentsEnabled = paymentsEnabled;
        this.nightVisionEnabled = night_vision_enabled;
        this.socialSpyEnabled = social_spy_enabled;
        this.glowColor = glow_color;
        this.equippedTag = equipped_tag;
        this.equippedNameColor = equipped_name_color;
        this.equippedChatColor = equipped_chat_color;
        this.lastClaimedDate = last_claimed_date;
        if (unlocked_chat_colors != null) this.unlockedChatColors.addAll(unlocked_chat_colors);
        if (claimed_playtime_levels != null) this.claimedPlaytimeLevels.addAll(claimed_playtime_levels);
        this.balance = balance;
        this.shards = shards;
        this.webRole = web_role != null ? web_role : "user";
        this.godTimeSeconds = god_time_seconds;
        this.flyTimeBank = fly_time_bank;
        this.flyTimeElapsed = fly_time_elapsed;
        this.jailCount = jailCount;
        this.lastJailedAt = lastJailedAt;
        this.isNicked = false;
        this.inventoryData = "";
        this.enderchestData = "";
        this.dirty = false;
    }

    public UUID getUuid() { return uuid; }
    public String getName() { return name; }

    public int getJailCount() { return jailCount; }
    public synchronized void setJailCount(int jailCount) { this.jailCount = jailCount; }
    public long getLastJailedAt() { return lastJailedAt; }
    public synchronized void setLastJailedAt(long lastJailedAt) { this.lastJailedAt = lastJailedAt; }
    
    public int getKills() { return kills; }
    public synchronized void addKill() { 
        this.kills++; 
        this.dirty = true; 
    }
    
    public int getDeaths() { return deaths; }
    public synchronized void addDeath() { 
        this.deaths++; 
        this.dirty = true; 
    }

    public int getSpearKills() { return spearKills; }
    public synchronized void addSpearKill() {
        this.spearKills++;
        this.dirty = true;
    }

    public long getPlaytimeSeconds() { return playtimeSeconds; }
    public synchronized void addPlaytime(long seconds) {
        this.playtimeSeconds += seconds;
        this.dirty = true;
    }

    public long getGodTimeSeconds() { return godTimeSeconds; }
    public synchronized void setGodTimeSeconds(long seconds) {
        this.godTimeSeconds = seconds;
        this.dirty = true;
    }

    // --- Fly Time Bank (purchased/admin-granted seconds, persistent) ---
    public long getFlyTimeBank() { return flyTimeBank; }
    public synchronized void setFlyTimeBank(long seconds) {
        this.flyTimeBank = Math.max(0, seconds);
        this.dirty = true;
    }
    public synchronized void addFlyTimeBank(long seconds) {
        this.flyTimeBank = Math.max(0, this.flyTimeBank + seconds);
        this.dirty = true;
    }
    /** @deprecated Use getFlyTimeBank() — kept only for ProfileManager migration read */
    @Deprecated
    public long getFlyTimeLimit() { return flyTimeBank; }
    /** @deprecated Use setFlyTimeBank() */
    @Deprecated
    public synchronized void setFlyTimeLimit(long seconds) { setFlyTimeBank(seconds); }
    /** @deprecated Use addFlyTimeBank() */
    @Deprecated
    public synchronized void addFlyTimeLimit(long seconds) { addFlyTimeBank(seconds); }

    // --- Fly Time Elapsed (daily counter — resets at 4am IST) ---
    public long getFlyTimeElapsed() { return flyTimeElapsed; }
    public synchronized void setFlyTimeElapsed(long seconds) {
        this.flyTimeElapsed = seconds;
        this.dirty = true;
    }
    public synchronized void addFlyTimeElapsed(long seconds) {
        this.flyTimeElapsed += seconds;
        this.dirty = true;
    }

    public boolean isMentionsEnabled() { return mentionsEnabled; }
    public synchronized void setMentionsEnabled(boolean enabled) {
        if (this.mentionsEnabled != enabled) {
            this.mentionsEnabled = enabled;
            this.dirty = true;
        }
    }

    public boolean isTpaEnabled() { return tpaEnabled; }
    public synchronized void setTpaEnabled(boolean enabled) {
        if (this.tpaEnabled != enabled) {
            this.tpaEnabled = enabled;
            this.dirty = true;
        }
    }

    public boolean isPublicChatVisible() { return publicChatVisible; }
    public synchronized void setPublicChatVisible(boolean visible) {
        if (this.publicChatVisible != visible) {
            this.publicChatVisible = visible;
            this.dirty = true;
        }
    }

    public boolean isDmsEnabled() { return dmsEnabled; }
    public synchronized void setDmsEnabled(boolean enabled) {
        if (this.dmsEnabled != enabled) {
            this.dmsEnabled = enabled;
            this.dirty = true;
        }
    }

    public boolean isDeathMessagesEnabled() { return deathMessagesEnabled; }
    public synchronized void setDeathMessagesEnabled(boolean enabled) {
        if (this.deathMessagesEnabled != enabled) {
            this.deathMessagesEnabled = enabled;
            this.dirty = true;
        }
    }

    public boolean isPaymentsEnabled() { return paymentsEnabled; }
    public synchronized void setPaymentsEnabled(boolean enabled) {
        if (this.paymentsEnabled != enabled) {
            this.paymentsEnabled = enabled;
            this.dirty = true;
        }
    }

    public boolean isNightVisionEnabled() { return nightVisionEnabled; }
    public synchronized void setNightVisionEnabled(boolean enabled) {
        if (this.nightVisionEnabled != enabled) {
            this.nightVisionEnabled = enabled;
            this.dirty = true;
        }
    }

    public boolean isSocialSpyEnabled() { return socialSpyEnabled; }
    public synchronized void setSocialSpyEnabled(boolean enabled) {
        if (this.socialSpyEnabled != enabled) {
            this.socialSpyEnabled = enabled;
            this.dirty = true;
        }
    }

    public boolean isAutoVanishEnabled() { return autoVanishEnabled; }
    public synchronized void setAutoVanishEnabled(boolean enabled) {
        if (this.autoVanishEnabled != enabled) {
            this.autoVanishEnabled = enabled;
            this.dirty = true;
        }
    }

    public String getGlowColor() { return glowColor; }
    public synchronized void setGlowColor(String color) {
        this.glowColor = color;
        this.dirty = true;
    }

    public String getEquippedTag() { return equippedTag; }
    public synchronized void setEquippedTag(String tag) {
        this.equippedTag = tag;
        this.dirty = true;
    }

    public String getEquippedNameColor() { return equippedNameColor; }
    public synchronized void setEquippedNameColor(String color) {
        this.equippedNameColor = color;
        this.dirty = true;
    }

    public String getEquippedChatColor() { return equippedChatColor; }
    public synchronized void setEquippedChatColor(String color) {
        this.equippedChatColor = color;
        this.dirty = true;
    }

    public java.util.List<String> getUnlockedChatColors() { return unlockedChatColors; }
    public void addUnlockedChatColor(String color) {
        if (!unlockedChatColors.contains(color)) {
            unlockedChatColors.add(color);
            this.dirty = true;
        }
    }

    public List<Integer> getClaimedPlaytimeLevels() {
        return claimedPlaytimeLevels;
    }

    public boolean hasClaimedPlaytimeLevel(int level) {
        return claimedPlaytimeLevels.contains(level);
    }

    public void addClaimedPlaytimeLevel(int level) {
        if (!claimedPlaytimeLevels.contains(level)) {
            claimedPlaytimeLevels.add(level);
            this.dirty = true;
        }
    }

    public String getLastClaimedDate() { return lastClaimedDate; }
    public synchronized void setLastClaimedDate(String date) {
        this.lastClaimedDate = date;
        this.dirty = true;
    }

    public boolean isTeamChatEnabled() { return teamChatEnabled; }
    public synchronized void setTeamChatEnabled(boolean enabled) {
        this.teamChatEnabled = enabled;
    }

    public double getBalance() { return balance; }
    
    public synchronized void setBalance(double balance) {
        this.balance = balance;
        this.dirty = true;
    }

    public synchronized void addBalance(double amount) {
        this.balance += amount;
        this.dirty = true;
    }

    public synchronized void withdrawBalance(double amount) {
        this.balance -= amount;
        this.dirty = true;
    }

    public synchronized boolean hasBalance(double amount) {
        return this.balance >= amount;
    }

    public double getShards() { return shards; }

    public synchronized void setShards(double shards) {
        this.shards = shards;
        this.dirty = true;
    }

    public synchronized void addShards(double amount) {
        this.shards += amount;
        this.dirty = true;
    }

    public synchronized boolean hasShards(double amount) {
        return this.shards >= amount;
    }

    public synchronized void withdrawShards(double amount) {
        this.shards -= amount;
        this.dirty = true;
    }

    public boolean isNickedManually() { return isNicked; }
    public synchronized void setNickedManually(boolean nicked) {
        this.isNicked = nicked;
        this.dirty = true;
    }

    public String getInventoryData() { return inventoryData; }
    public synchronized void setInventoryData(String data) {
        this.inventoryData = data;
        this.dirty = true;
    }

    public String getEnderchestData() { return enderchestData; }
    public synchronized void setEnderchestData(String data) {
        this.enderchestData = data;
        this.dirty = true;
    }

    public synchronized boolean isDirty() { return dirty; }
    public synchronized void setDirty(boolean dirty) { this.dirty = dirty; }

    public String getMetadata(String key) {
        return metadata.get(key);
    }

    public String getNickname() {
        return metadata.get("nickname");
    }

    public String getActiveTag() {
        return metadata.get("active_tag");
    }

    public synchronized void setMetadata(String key, String value) {
        if (value == null) {
            if (metadata.remove(key) != null) this.dirty = true;
        } else {
            String old = metadata.put(key, value);
            if (!value.equals(old)) this.dirty = true;
        }
    }

    public java.util.Map<String, String> getMetadataMap() {
        return metadata;
    }

    public String getWebRole() { return webRole; }
    public synchronized void setWebRole(String role) {
        this.webRole = role != null ? role : "user";
        this.dirty = true;
    }

    public boolean isFailedLoad() { return failedLoad; }
    public void setFailedLoad(boolean failedLoad) { this.failedLoad = failedLoad; }
}
