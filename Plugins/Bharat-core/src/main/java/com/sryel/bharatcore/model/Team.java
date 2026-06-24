package com.sryel.bharatcore.model;

import org.bukkit.Location;
import org.bukkit.inventory.Inventory;
import org.bukkit.Bukkit;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

public class Team {
    private UUID leader;
    private String name;
    private final Map<UUID, TeamRole> roles;
    private final Map<UUID, Long> memberJoinDates;
    private final Map<UUID, MemberStats> memberStats;
    private String description;
    private final Map<String, Location> warps;
    private final Map<String, Location> homes;
    private boolean open;
    private boolean friendlyFire;
    private volatile boolean dirty;
    private final Inventory enderchest;
    private int kills;
    private int deaths;

    private int level;
    private double experience;
    private double balance;
    private int extraSlots;
    private int extraAllies;
    private int extraWarps;
    private int extraHomes;
    private long pendingKickTimestamp;
    private String teamColor;
    private final List<String> logs;
    // Ally system: stores leader UUIDs of allied teams
    private final Set<UUID> allies;

    public Team(UUID leader, String name) {
        this.leader = leader;
        this.name = name;
        this.roles = new ConcurrentHashMap<>();
        this.memberJoinDates = new ConcurrentHashMap<>();
        this.memberStats = new ConcurrentHashMap<>();
        this.roles.put(leader, TeamRole.LEADER);
        this.memberJoinDates.put(leader, System.currentTimeMillis());
        this.memberStats.put(leader, new MemberStats());
        this.description = "No description set.";
        this.warps = new ConcurrentHashMap<>();
        this.homes = new ConcurrentHashMap<>();
        this.open = false;
        this.friendlyFire = false;
        this.dirty = false;
        this.enderchest = Bukkit.createInventory(null, 27, "Team Enderchest");
        this.kills = 0;
        this.deaths = 0;
        this.level = 1;
        this.experience = 0.0;
        this.balance = 0.0;
        this.extraSlots = 0;
        this.extraAllies = 0;
        this.extraWarps = 0;
        this.extraHomes = 0;
        this.pendingKickTimestamp = 0;
        this.teamColor = "<gray>";
        this.logs = new ArrayList<>();
        this.allies = new CopyOnWriteArraySet<>();
    }

    public UUID getLeader() { return leader; }
    public void setLeader(UUID leader) {
        this.leader = leader;
        this.dirty = true;
    }

    public String getName() { return name; }
    public void setName(String name) {
        this.name = name;
        this.dirty = true;
    }

    public String getDescription() { return description; }
    public void setDescription(String description) {
        this.description = description;
        this.dirty = true;
    }

    public Map<UUID, TeamRole> getRoles() { return roles; }
    public Map<UUID, Long> getMemberJoinDates() { return memberJoinDates; }
    
    public void addMember(UUID uuid, TeamRole role) {
        addMember(uuid, role, System.currentTimeMillis());
    }

    public void addMember(UUID uuid, TeamRole role, long joinedAt) {
        roles.put(uuid, role);
        memberJoinDates.put(uuid, joinedAt);
        memberStats.putIfAbsent(uuid, new MemberStats());
        this.dirty = true;
    }

    public void removeMember(UUID uuid) {
        if (!uuid.equals(leader)) {
            roles.remove(uuid);
            memberJoinDates.remove(uuid);
            memberStats.remove(uuid);
            this.dirty = true;
        }
    }

    public MemberStats getMemberStats(UUID uuid) {
        return memberStats.get(uuid);
    }

    public TeamRole getRole(UUID uuid) {
        if (uuid.equals(leader)) return TeamRole.LEADER;
        return roles.getOrDefault(uuid, null);
    }

    public Map<String, Location> getWarps() { return warps; }
    public Location getWarp(String name) { return warps.get(name.toLowerCase()); }
    public void setWarp(String name, Location loc) {
        this.warps.put(name.toLowerCase(), loc);
        this.dirty = true;
    }
    public void removeWarp(String name) {
        if (this.warps.remove(name.toLowerCase()) != null) {
            this.dirty = true;
        }
    }

    public Map<String, Location> getHomes() { return homes; }
    public Location getHome(String name) { return homes.get(name.toLowerCase()); }
    public void setHome(String name, Location loc) {
        this.homes.put(name.toLowerCase(), loc);
        this.dirty = true;
    }
    public void removeHome(String name) {
        if (this.homes.remove(name.toLowerCase()) != null) {
            this.dirty = true;
        }
    }

    public boolean isOpen() { return open; }
    public void setOpen(boolean open) {
        this.open = open;
        this.dirty = true;
    }

    public boolean isFriendlyFire() { return friendlyFire; }
    public void setFriendlyFire(boolean friendlyFire) {
        this.friendlyFire = friendlyFire;
        this.dirty = true;
    }

    public boolean isDirty() { return dirty; }
    public void setDirty(boolean dirty) { this.dirty = dirty; }

    public Inventory getEnderchest() { return enderchest; }

    public int getKills() { return kills; }
    public void setKills(int kills) { this.kills = kills; }
    public void addKill() { this.kills++; this.dirty = true; }

    public int getDeaths() { return deaths; }
    public void setDeaths(int deaths) { this.deaths = deaths; }
    public void addDeath() { this.deaths++; this.dirty = true; }

    public int getLevel() { return level; }
    public void setLevel(int level) { this.level = level; this.dirty = true; }

    public void addLevel() { this.level++; this.dirty = true; }

    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; this.dirty = true; }
    public void deposit(double amount) { this.balance += amount; this.dirty = true; }
    public boolean withdraw(double amount) {
        if (this.balance >= amount) {
            this.balance -= amount;
            this.dirty = true;
            return true;
        }
        return false;
    }



    public boolean isMember(UUID uuid) {
        return roles.containsKey(uuid);
    }

    public boolean isModerator(UUID uuid) {
        TeamRole role = getRole(uuid);
        return role != null && role.isAtLeast(TeamRole.MODERATOR);
    }

    public boolean isAdmin(UUID uuid) {
        TeamRole role = getRole(uuid);
        return role != null && role.isAtLeast(TeamRole.ADMIN);
    }

    public Set<UUID> getAllMembers() {
        return roles.keySet();
    }

    public void broadcast(String message) {
        for (UUID uuid : roles.keySet()) {
            org.bukkit.entity.Player p = Bukkit.getPlayer(uuid);
            if (p != null) p.sendMessage(com.sryel.bharatcore.utils.CC.parseMixed(message));
        }
    }

    public static class MemberStats {
        public int mobsKilled = 0;
        public long blocksPlaced = 0;
        public long blocksBroken = 0;
        public long playtimeSeconds = 0;

        public MemberStats() {}

        public MemberStats(int mobsKilled, long blocksPlaced, long blocksBroken, long playtimeSeconds) {
            this.mobsKilled = mobsKilled;
            this.blocksPlaced = blocksPlaced;
            this.blocksBroken = blocksBroken;
            this.playtimeSeconds = playtimeSeconds;
        }
    }

    public int getTotalMobsKilled() {
        return memberStats.values().stream().mapToInt(stats -> stats.mobsKilled).sum();
    }

    public long getTotalBlocksBroken() {
        return memberStats.values().stream().mapToLong(stats -> stats.blocksBroken).sum();
    }

    public int getExtraSlots() { return extraSlots; }
    public void setExtraSlots(int extraSlots) { this.extraSlots = extraSlots; this.dirty = true; }
    public void addExtraSlots(int amount) { this.extraSlots += amount; this.dirty = true; }

    public int getExtraAllies() { return extraAllies; }
    public void setExtraAllies(int extraAllies) { this.extraAllies = extraAllies; this.dirty = true; }
    public void addExtraAllies(int amount) { this.extraAllies += amount; this.dirty = true; }

    public int getExtraWarps() { return extraWarps; }
    public void setExtraWarps(int extraWarps) { this.extraWarps = extraWarps; this.dirty = true; }
    public void addExtraWarps(int amount) { this.extraWarps += amount; this.dirty = true; }

    public int getExtraHomes() { return extraHomes; }
    public void setExtraHomes(int extraHomes) { this.extraHomes = extraHomes; this.dirty = true; }
    public void addExtraHomes(int amount) { this.extraHomes += amount; this.dirty = true; }

    public int getMaxAllies() {
        int baseLimit = com.sryel.bharatcore.BharatCore.getInstance().getConfig().getInt("team-settings.default-max-allies", 1);
        int limit = baseLimit + extraAllies;
        com.sryel.bharatcore.model.TeamLevel tl = com.sryel.bharatcore.BharatCore.getInstance().getConfigManager().teamLevels.get(level);
        if (tl != null) limit += tl.getMaxAlliesBonus();
        return limit;
    }

    public int getMaxMembers() {
        int baseLimit = com.sryel.bharatcore.BharatCore.getInstance().getConfig().getInt("team-settings.default-max-members", 10);
        int limit = baseLimit + extraSlots;
        com.sryel.bharatcore.model.TeamLevel tl = com.sryel.bharatcore.BharatCore.getInstance().getConfigManager().teamLevels.get(level);
        if (tl != null) limit += tl.getMaxMembersBonus();
        return limit;
    }

    public int getMaxWarps() {
        int limit = com.sryel.bharatcore.BharatCore.getInstance().getConfig().getInt("team-settings.default-max-warps", 1) + extraWarps;
        com.sryel.bharatcore.model.TeamLevel tl = com.sryel.bharatcore.BharatCore.getInstance().getConfigManager().teamLevels.get(level);
        if (tl != null) limit += tl.getMaxWarpsBonus();
        return limit;
    }

    public int getMaxHomes() {
        int limit = com.sryel.bharatcore.BharatCore.getInstance().getConfig().getInt("team-settings.default-max-homes", 1) + extraHomes;
        com.sryel.bharatcore.model.TeamLevel tl = com.sryel.bharatcore.BharatCore.getInstance().getConfigManager().teamLevels.get(level);
        if (tl != null) limit += tl.getMaxHomesBonus();
        return limit;
    }

    public long getPendingKickTimestamp() { return pendingKickTimestamp; }
    public void setPendingKickTimestamp(long pendingKickTimestamp) { this.pendingKickTimestamp = pendingKickTimestamp; this.dirty = true; }

    public String getTeamColor() { return teamColor; }
    public void setTeamColor(String teamColor) { this.teamColor = teamColor; this.dirty = true; }

    public List<String> getLogs() { return logs; }
    public void addLog(String action) {
        String logEntry = "[" + new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date()) + "] " + action;
        logs.add(0, logEntry);
        if (logs.size() > 50) logs.remove(logs.size() - 1);
        this.dirty = true;
    }

    // ── Ally System ──────────────────────────────────────────────────────────────
    public Set<UUID> getAllies() { return allies; }

    public boolean isAlly(UUID otherLeaderUuid) {
        return allies.contains(otherLeaderUuid);
    }

    public void addAlly(UUID otherLeaderUuid) {
        allies.add(otherLeaderUuid);
        this.dirty = true;
    }

    public void removeAlly(UUID otherLeaderUuid) {
        allies.remove(otherLeaderUuid);
        this.dirty = true;
    }
}
