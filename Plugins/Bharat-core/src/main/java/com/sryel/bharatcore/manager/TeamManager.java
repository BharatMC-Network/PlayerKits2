package com.sryel.bharatcore.manager;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.model.Team;
import com.sryel.bharatcore.utils.SchedulerUtil;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;

import java.sql.*;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class TeamManager {

    private final BharatCore plugin;
    private final Map<UUID, Team> teams; // Leader UUID -> Team
    private final Map<UUID, UUID> playerToTeam; // Player UUID -> Leader UUID
    private final Map<UUID, Set<UUID>> pendingInvites; // Player UUID -> Set of Leader UUIDs
    private final Map<UUID, Long> joinCooldowns; // Player UUID -> Expiry Timestamp
    private final Map<UUID, Set<UUID>> pendingAllyRequests; // Leader UUID -> Set of requesting Leader UUIDs

    public TeamManager(BharatCore plugin) {
        this.plugin = plugin;
        this.teams = new ConcurrentHashMap<>();
        this.playerToTeam = new ConcurrentHashMap<>();
        this.pendingInvites = new ConcurrentHashMap<>();
        this.joinCooldowns = new ConcurrentHashMap<>();
        this.pendingAllyRequests = new ConcurrentHashMap<>();
        
        // Pre-load TeamSnapshot to prevent NoClassDefFoundError during onDisable if it hasn't been loaded yet
        try { Class.forName(TeamSnapshot.class.getName()); } catch (Exception ignored) {}
        
        loadAllTeams();
        loadAllAllies(); // Load ally relationships
        loadAllLogs(); // Optimized: Load all logs in one batch
        loadCooldowns(); // New: Load cooldowns from DB
        
        // Auto-save and background tasks — Folia-safe
        SchedulerUtil.runGlobalTimer(() -> {
            // saveAllTeams now handles its own async offloading safely
            saveAllTeams();
            SchedulerUtil.runAsync(() -> {
                saveCooldowns();
                cleanupCooldowns();
            });
            // Grace periods must stay sync or be carefully handled as they interact with Bukkit API
            SchedulerUtil.runSync(this::checkGracePeriods);
        }, 12000L, 12000L); // Every 10 mins
    }

    private void cleanupCooldowns() {
        long now = System.currentTimeMillis();
        joinCooldowns.entrySet().removeIf(entry -> entry.getValue() < now);
    }

    private void loadAllTeams() {
        try (Connection con = plugin.getDatabaseManager().getConnection()) {
            // Load Teams
            try (PreparedStatement ps = con.prepareStatement("SELECT * FROM bharat_teams")) {
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        UUID leader = UUID.fromString(rs.getString("leader_uuid"));
                        String name = rs.getString("name");
                        Team team = new Team(leader, name);
                        
                        String worldName = rs.getString("home_world");
                        if (worldName != null) {
                            World world = Bukkit.getWorld(worldName);
                            if (world != null) {
                                team.setWarp("home", new Location(world, rs.getDouble("home_x"), rs.getDouble("home_y"), rs.getDouble("home_z")));
                            }
                        }
                        
                        team.setOpen(rs.getBoolean("is_open"));
                        team.setFriendlyFire(rs.getBoolean("friendly_fire"));
                        team.setKills(rs.getInt("kills"));
                        team.setDeaths(rs.getInt("deaths"));
                        team.setLevel(rs.getInt("team_level"));
                        // Legacy experience field no longer loaded
                        team.setBalance(rs.getDouble("balance"));
                        
                        String ecData = rs.getString("ec_data");
                        if (ecData != null && !ecData.isEmpty()) {
                            com.sryel.bharatcore.utils.ItemSerializer.base64ToInventory(ecData, team.getEnderchest());
                        }
                        
                        team.setDescription(rs.getString("description"));
                        team.setExtraSlots(rs.getInt("extra_slots"));
                        team.setExtraAllies(rs.getInt("extra_allies"));
                        team.setExtraWarps(rs.getInt("extra_warps"));
                        team.setExtraHomes(rs.getInt("extra_homes"));
                        team.setPendingKickTimestamp(rs.getLong("kick_timestamp"));
                        team.setTeamColor(rs.getString("team_color"));
                        
                        teams.put(leader, team);
                        playerToTeam.put(leader, leader);
                    }
                }
            }
            
            // Load Members
            try (PreparedStatement ps = con.prepareStatement("SELECT * FROM bharat_team_members")) {
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        UUID leader = UUID.fromString(rs.getString("leader_uuid"));
                        UUID member = UUID.fromString(rs.getString("member_uuid"));
                        com.sryel.bharatcore.model.TeamRole role = com.sryel.bharatcore.model.TeamRole.fromString(rs.getString("role"));
                        
                        Team team = teams.get(leader);
                        if (team != null) {
                            long joinedAt = rs.getLong("joined_at");
                            if (joinedAt == 0) joinedAt = System.currentTimeMillis();
                            team.addMember(member, role, joinedAt);
                            playerToTeam.put(member, leader);

                            Team.MemberStats stats = team.getMemberStats(member);
                            if (stats != null) {
                                stats.mobsKilled = rs.getInt("mobs_killed");
                                stats.blocksPlaced = rs.getLong("blocks_placed");
                                stats.blocksBroken = rs.getLong("blocks_broken");
                                stats.playtimeSeconds = rs.getLong("playtime_seconds");
                            }
                        }
                    }
                }
            }
            
            // Load Warps
            try (PreparedStatement ps = con.prepareStatement("SELECT * FROM bharat_team_warps")) {
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        UUID leader = UUID.fromString(rs.getString("leader_uuid"));
                        Team team = teams.get(leader);
                        if (team != null) {
                            String name = rs.getString("name");
                            String worldName = rs.getString("world");
                            World world = Bukkit.getWorld(worldName);
                            if (world != null) {
                                Location loc = new Location(world, rs.getDouble("x"), rs.getDouble("y"), rs.getDouble("z"), rs.getFloat("yaw"), rs.getFloat("pitch"));
                                team.setWarp(name, loc);
                            }
                        }
                    }
                }
            }

            // Load Homes
            try (PreparedStatement ps = con.prepareStatement("SELECT * FROM bharat_team_homes")) {
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        UUID leader = UUID.fromString(rs.getString("leader_uuid"));
                        Team team = teams.get(leader);
                        if (team != null) {
                            String name = rs.getString("name");
                            String worldName = rs.getString("world");
                            World world = Bukkit.getWorld(worldName);
                            if (world != null) {
                                Location loc = new Location(world, rs.getDouble("x"), rs.getDouble("y"), rs.getDouble("z"), rs.getFloat("yaw"), rs.getFloat("pitch"));
                                team.setHome(name, loc);
                            }
                        }
                    }
                }
            }

            plugin.getLogger().info("Successfully loaded " + teams.size() + " teams from database.");
        } catch (SQLException e) {
            plugin.getLogger().severe("Failed to load teams: " + e.getMessage());
        }
    }

    public void saveAllTeams() {
        if (teams.isEmpty()) return;

        // Capture snapshots on the current thread (should be main thread for timer/disable)
        // If we are already async, we might need to sync back to main thread for inventory access
        if (!Bukkit.isPrimaryThread() && !BharatCore.isFolia()) {
            SchedulerUtil.runSync(this::saveAllTeams);
            return;
        }

        List<TeamSnapshot> snapshots = teams.values().stream()
                .filter(Team::isDirty)
                .map(team -> {
                    team.setDirty(false);
                    return new TeamSnapshot(team);
                })
                .toList();

        if (snapshots.isEmpty()) return;

        // Offload the heavy DB I/O to the dedicated executor
        java.util.concurrent.CompletableFuture.runAsync(() -> {
            snapshots.forEach(this::saveSnapshotSync);
        }, plugin.getDatabaseManager().getExecutor());
    }

    public void saveAllTeamsSync() {
        if (!Bukkit.isPrimaryThread() && !BharatCore.isFolia()) {
            plugin.getLogger().warning("saveAllTeamsSync called from async thread! This may cause issues.");
        }
        
        java.util.List<TeamSnapshot> snapshots = teams.values().stream()
            .filter(Team::isDirty)
            .map(team -> {
                team.setDirty(false);
                return new TeamSnapshot(team);
            })
            .collect(java.util.stream.Collectors.toList());

        if (snapshots.isEmpty()) return;

        try (Connection con = plugin.getDatabaseManager().getConnection()) {
            con.setAutoCommit(false);
            for (TeamSnapshot snapshot : snapshots) {
                saveSnapshotInternal(con, snapshot);
            }
            con.commit();
        } catch (SQLException e) {
            plugin.getLogger().severe("Failed to batch save teams: " + e.getMessage());
        }
    }

    private void saveSnapshotSync(TeamSnapshot snapshot) {
        try (Connection con = plugin.getDatabaseManager().getConnection()) {
            con.setAutoCommit(false);
            saveSnapshotInternal(con, snapshot);
            con.commit();
        } catch (SQLException e) {
            plugin.getLogger().severe("Failed to save team snapshot for " + snapshot.name + ": " + e.getMessage());
        }
    }

    private void saveSnapshotInternal(Connection con, TeamSnapshot snapshot) throws SQLException {
        String sql;
        String type = plugin.getConfig().getString("storage.type", "H2").toUpperCase();
        boolean isPostgres = type.equals("POSTGRES");
        if (isPostgres) {
            sql = "INSERT INTO bharat_teams (leader_uuid, name, home_world, home_x, home_y, home_z, is_open, friendly_fire, ec_data, kills, deaths, team_level, experience, balance, description, extra_slots, kick_timestamp, team_color, extra_allies, extra_warps, extra_homes) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?) " +
                  "ON CONFLICT(leader_uuid) DO UPDATE SET name = excluded.name, home_world = excluded.home_world, home_x = excluded.home_x, home_y = excluded.home_y, home_z = excluded.home_z, is_open = excluded.is_open, friendly_fire = excluded.friendly_fire, ec_data = excluded.ec_data, kills = excluded.kills, deaths = excluded.deaths, team_level = excluded.team_level, experience = excluded.experience, balance = excluded.balance, description = excluded.description, extra_slots = excluded.extra_slots, kick_timestamp = excluded.kick_timestamp, team_color = excluded.team_color, extra_allies = excluded.extra_allies, extra_warps = excluded.extra_warps, extra_homes = excluded.extra_homes";
        } else if (type.equals("MYSQL")) {
            sql = "INSERT INTO bharat_teams (leader_uuid, name, home_world, home_x, home_y, home_z, is_open, friendly_fire, ec_data, kills, deaths, team_level, experience, balance, description, extra_slots, kick_timestamp, team_color, extra_allies, extra_warps, extra_homes) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?) " +
                  "ON DUPLICATE KEY UPDATE name = VALUES(name), home_world = VALUES(home_world), home_x = VALUES(home_x), home_y = VALUES(home_y), home_z = VALUES(home_z), is_open = VALUES(is_open), friendly_fire = VALUES(friendly_fire), ec_data = VALUES(ec_data), kills = VALUES(kills), deaths = VALUES(deaths), team_level = VALUES(team_level), experience = VALUES(experience), balance = VALUES(balance), description = VALUES(description), extra_slots = VALUES(extra_slots), kick_timestamp = VALUES(kick_timestamp), team_color = VALUES(team_color), extra_allies = VALUES(extra_allies), extra_warps = VALUES(extra_warps), extra_homes = VALUES(extra_homes)";
        } else if (type.equals("SQLITE")) {
            sql = "REPLACE INTO bharat_teams (leader_uuid, name, home_world, home_x, home_y, home_z, is_open, friendly_fire, ec_data, kills, deaths, team_level, experience, balance, description, extra_slots, kick_timestamp, team_color, extra_allies, extra_warps, extra_homes) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        } else {
            sql = "MERGE INTO bharat_teams (leader_uuid, name, home_world, home_x, home_y, home_z, is_open, friendly_fire, ec_data, kills, deaths, team_level, experience, balance, description, extra_slots, kick_timestamp, team_color, extra_allies, extra_warps, extra_homes) KEY(leader_uuid) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        }

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, snapshot.leader.toString());
            ps.setString(2, snapshot.name);
            if (snapshot.world != null) {
                ps.setString(3, snapshot.world);
                ps.setDouble(4, snapshot.x);
                ps.setDouble(5, snapshot.y);
                ps.setDouble(6, snapshot.z);
            } else {
                ps.setNull(3, java.sql.Types.VARCHAR);
                ps.setNull(4, java.sql.Types.DOUBLE);
                ps.setNull(5, java.sql.Types.DOUBLE);
                ps.setNull(6, java.sql.Types.DOUBLE);
            }
            ps.setBoolean(7, snapshot.open);
            ps.setBoolean(8, snapshot.friendlyFire);
            ps.setString(9, snapshot.ecData);
            ps.setInt(10, snapshot.kills);
            ps.setInt(11, snapshot.deaths);
            ps.setInt(12, snapshot.level);
            ps.setDouble(13, 0.0); // experience column kept for legacy
            ps.setDouble(14, snapshot.balance);
            ps.setString(15, snapshot.description);
            ps.setInt(16, snapshot.extraSlots);
            ps.setLong(17, snapshot.kickTimestamp);
            ps.setString(18, snapshot.teamColor);
            ps.setInt(19, snapshot.extraAllies);
            ps.setInt(20, snapshot.extraWarps);
            ps.setInt(21, snapshot.extraHomes);
            ps.executeUpdate();
        }

        saveMembers(con, snapshot);
        saveLogs(con, snapshot);
        saveWarps(con, snapshot);
        saveHomes(con, snapshot);
    }

    public void saveTeam(Team team) {
        if (!Bukkit.isPrimaryThread() && !BharatCore.isFolia()) {
            SchedulerUtil.runSync(() -> saveTeam(team));
            return;
        }
        TeamSnapshot snapshot = new TeamSnapshot(team);
        team.setDirty(false);
        java.util.concurrent.CompletableFuture.runAsync(() -> {
            saveSnapshotSync(snapshot);
        }, plugin.getDatabaseManager().getExecutor());
    }

    public void saveTeamSync(Team team) {
        saveSnapshotSync(new TeamSnapshot(team));
    }

    private void saveMembers(Connection con, TeamSnapshot snapshot) throws SQLException {
        try (PreparedStatement ps = con.prepareStatement("DELETE FROM bharat_team_members WHERE leader_uuid = ?")) {
            ps.setString(1, snapshot.leader.toString());
            ps.executeUpdate();
        }
        try (PreparedStatement ps = con.prepareStatement("INSERT INTO bharat_team_members (leader_uuid, member_uuid, role, joined_at, mobs_killed, blocks_placed, blocks_broken, playtime_seconds) VALUES (?, ?, ?, ?, ?, ?, ?, ?)")) {
            for (Map.Entry<UUID, com.sryel.bharatcore.model.TeamRole> entry : snapshot.roles.entrySet()) {
                UUID memberId = entry.getKey();
                ps.setString(1, snapshot.leader.toString());
                ps.setString(2, memberId.toString());
                ps.setString(3, entry.getValue().name());
                ps.setLong(4, snapshot.memberJoinDates.getOrDefault(memberId, System.currentTimeMillis()));
                
                Team.MemberStats stats = snapshot.memberStats.get(memberId);
                if (stats != null) {
                    ps.setInt(5, stats.mobsKilled);
                    ps.setLong(6, stats.blocksPlaced);
                    ps.setLong(7, stats.blocksBroken);
                    ps.setLong(8, stats.playtimeSeconds);
                } else {
                    ps.setInt(5, 0); ps.setLong(6, 0); ps.setLong(7, 0); ps.setLong(8, 0);
                }
                ps.addBatch();
            }
            ps.executeBatch();
        }
    }

    private void saveLogs(Connection con, TeamSnapshot snapshot) throws SQLException {
        // We only save the last 20 logs to keep DB clean
        try (PreparedStatement ps = con.prepareStatement("DELETE FROM bharat_team_logs WHERE leader_uuid = ?")) {
            ps.setString(1, snapshot.leader.toString());
            ps.executeUpdate();
        }
        try (PreparedStatement ps = con.prepareStatement("INSERT INTO bharat_team_logs (leader_uuid, log_entry) VALUES (?, ?)")) {
            List<String> logs = snapshot.logs;
            int start = Math.max(0, logs.size() - 20);
            for (int i = start; i < logs.size(); i++) {
                ps.setString(1, snapshot.leader.toString());
                ps.setString(2, logs.get(i));
                ps.addBatch();
            }
            ps.executeBatch();
        }
    }

    private void saveWarps(Connection con, TeamSnapshot snapshot) throws SQLException {
        try (PreparedStatement ps = con.prepareStatement("DELETE FROM bharat_team_warps WHERE leader_uuid = ?")) {
            ps.setString(1, snapshot.leader.toString());
            ps.executeUpdate();
        }
        try (PreparedStatement ps = con.prepareStatement("INSERT INTO bharat_team_warps (leader_uuid, name, world, x, y, z, yaw, pitch) VALUES (?, ?, ?, ?, ?, ?, ?, ?)")) {
            for (Map.Entry<String, Location> entry : snapshot.warps.entrySet()) {
                Location loc = entry.getValue();
                if (loc.getWorld() == null) continue;
                ps.setString(1, snapshot.leader.toString());
                ps.setString(2, entry.getKey());
                ps.setString(3, loc.getWorld().getName());
                ps.setDouble(4, loc.getX());
                ps.setDouble(5, loc.getY());
                ps.setDouble(6, loc.getZ());
                ps.setFloat(7, loc.getYaw());
                ps.setFloat(8, loc.getPitch());
                ps.addBatch();
            }
            ps.executeBatch();
        }
    }
    private void saveHomes(Connection con, TeamSnapshot snapshot) throws SQLException {
        try (PreparedStatement ps = con.prepareStatement("DELETE FROM bharat_team_homes WHERE leader_uuid = ?")) {
            ps.setString(1, snapshot.leader.toString());
            ps.executeUpdate();
        }
        try (PreparedStatement ps = con.prepareStatement("INSERT INTO bharat_team_homes (leader_uuid, name, world, x, y, z, yaw, pitch) VALUES (?, ?, ?, ?, ?, ?, ?, ?)")) {
            for (Map.Entry<String, Location> entry : snapshot.homes.entrySet()) {
                Location loc = entry.getValue();
                if (loc.getWorld() == null) continue;
                ps.setString(1, snapshot.leader.toString());
                ps.setString(2, entry.getKey());
                ps.setString(3, loc.getWorld().getName());
                ps.setDouble(4, loc.getX());
                ps.setDouble(5, loc.getY());
                ps.setDouble(6, loc.getZ());
                ps.setFloat(7, loc.getYaw());
                ps.setFloat(8, loc.getPitch());
                ps.addBatch();
            }
            ps.executeBatch();
        }
    }


    public Team createTeam(UUID leader, String name) {
        if (playerToTeam.containsKey(leader)) return null; // Already in a team
        
        Team team = new Team(leader, name);
        team.setDirty(true);
        teams.put(leader, team);
        playerToTeam.put(leader, leader);
        saveAllTeams();
        return team;
    }

    public void disbandTeam(UUID leader) {
        Team team = teams.remove(leader);
        if (team == null) return;

        // Remove this team from all allied teams' in-memory sets
        for (UUID allyLeader : team.getAllies()) {
            Team allyTeam = teams.get(allyLeader);
            if (allyTeam != null) allyTeam.removeAlly(leader);
        }

        // Clean members
        for (UUID member : team.getRoles().keySet()) {
            playerToTeam.remove(member);
        }

        // Run asynchronously to prevent lag
        plugin.getDatabaseManager().getExecutor().execute(() -> {
            try (Connection con = plugin.getDatabaseManager().getConnection()) {
                try (PreparedStatement ps = con.prepareStatement("DELETE FROM bharat_teams WHERE leader_uuid = ?")) {
                    ps.setString(1, leader.toString());
                    ps.executeUpdate();
                }
                try (PreparedStatement ps = con.prepareStatement("DELETE FROM bharat_team_members WHERE leader_uuid = ?")) {
                    ps.setString(1, leader.toString());
                    ps.executeUpdate();
                }
                try (PreparedStatement ps = con.prepareStatement("DELETE FROM bharat_team_allies WHERE leader_a = ? OR leader_b = ?")) {
                    ps.setString(1, leader.toString());
                    ps.setString(2, leader.toString());
                    ps.executeUpdate();
                }
                try (PreparedStatement ps = con.prepareStatement("DELETE FROM bharat_team_warps WHERE leader_uuid = ?")) {
                    ps.setString(1, leader.toString());
                    ps.executeUpdate();
                }
            } catch (SQLException e) {
                plugin.getLogger().severe("Error deleting team: " + e.getMessage());
            }
        });
    }

    public void handleQuit(UUID uuid) {
        // Clear non-persistent data to save memory
        pendingInvites.remove(uuid);
        
        // Remove ally requests where quitting player is the target leader
        pendingAllyRequests.remove(uuid);
        
        // Remove ally requests where quitting player is the requesting leader
        pendingAllyRequests.values().forEach(reqs -> reqs.remove(uuid));
        pendingAllyRequests.entrySet().removeIf(entry -> entry.getValue().isEmpty());
        
        // We keep joinCooldowns for now as they are persistent in memory 
        // until they expire, but let's add a periodic cleanup in the constructor timer.
    }

    public Team getTeam(UUID player) {
        UUID leader = playerToTeam.get(player);
        return leader == null ? null : teams.get(leader);
    }

    public Team getTeamByLeader(UUID leader) {
        return teams.get(leader);
    }

    public Team getTeamByName(String name) {
        return teams.values().stream()
                .filter(t -> t.getName().equalsIgnoreCase(name))
                .findFirst().orElse(null);
    }

    public Map<UUID, Team> getTeams() {
        return teams;
    }

    public Collection<Team> getAllTeams() {
        return teams.values();
    }

    /**
     * Calculates a SeaTeams-style score for a team.
     * Score = (Kills * 2) - Deaths + (Level * 100)
     */
    public double calculateTeamScore(Team team) {
        return (team.getKills() * 2) - team.getDeaths() + (team.getLevel() * 100);
    }

    /**
     * Returns a sorted list of teams by score (Top-N Leaderboard).
     * This sorts dynamically but can be cached if performance becomes an issue.
     */
    public List<Team> getTopTeams() {
        List<Team> sorted = new ArrayList<>(teams.values());
        sorted.sort((t1, t2) -> Double.compare(calculateTeamScore(t2), calculateTeamScore(t1)));
        return sorted;
    }

    public void addMember(Team team, UUID player) {
        team.addMember(player, com.sryel.bharatcore.model.TeamRole.MEMBER);
        playerToTeam.put(player, team.getLeader());
        team.setDirty(true);
        
        plugin.getDatabaseManager().getExecutor().execute(() -> {
            try (Connection con = plugin.getDatabaseManager().getConnection()) {
                try (PreparedStatement ps = con.prepareStatement("INSERT INTO bharat_team_members (leader_uuid, member_uuid, role, joined_at) VALUES (?, ?, ?, ?)")) {
                    ps.setString(1, team.getLeader().toString());
                    ps.setString(2, player.toString());
                    ps.setString(3, com.sryel.bharatcore.model.TeamRole.MEMBER.name());
                    ps.setLong(4, System.currentTimeMillis());
                    ps.executeUpdate();
                }
            } catch (SQLException e) {
                plugin.getLogger().severe("Error adding member to DB: " + e.getMessage());
            }
        });
    }

    public void removeMember(Team team, UUID player) {
        team.removeMember(player);
        playerToTeam.remove(player);
        team.setDirty(true);
        
        plugin.getDatabaseManager().getExecutor().execute(() -> {
            try (Connection con = plugin.getDatabaseManager().getConnection()) {
                try (PreparedStatement ps = con.prepareStatement("DELETE FROM bharat_team_members WHERE leader_uuid = ? AND member_uuid = ?")) {
                    ps.setString(1, team.getLeader().toString());
                    ps.setString(2, player.toString());
                    ps.executeUpdate();
                }
            } catch (SQLException e) {
                plugin.getLogger().severe("Error removing member from DB: " + e.getMessage());
            }
        });
    }

    public void syncMemberRole(UUID leader, UUID player, com.sryel.bharatcore.model.TeamRole role) {
        plugin.getDatabaseManager().getExecutor().execute(() -> {
            try (Connection con = plugin.getDatabaseManager().getConnection()) {
                try (PreparedStatement ps = con.prepareStatement("UPDATE bharat_team_members SET role = ? WHERE leader_uuid = ? AND member_uuid = ?")) {
                    ps.setString(1, role.name());
                    ps.setString(2, leader.toString());
                    ps.setString(3, player.toString());
                    ps.executeUpdate();
                }
            } catch (SQLException e) {
                plugin.getLogger().severe("Error syncing member role to DB: " + e.getMessage());
            }
        });
    }

    // --- Invite Logic ---
    public void invitePlayer(UUID leader, UUID target) {
        pendingInvites.computeIfAbsent(target, k -> ConcurrentHashMap.newKeySet()).add(leader);
    }

    public boolean hasInvite(UUID player, UUID leader) {
        Set<UUID> invites = pendingInvites.get(player);
        return invites != null && invites.contains(leader);
    }

    public void clearInvite(UUID player, UUID leader) {
        Set<UUID> invites = pendingInvites.get(player);
        if (invites != null) {
            invites.remove(leader);
            if (invites.isEmpty()) pendingInvites.remove(player);
        }
    }
    
    public void clearAllInvites(UUID player) {
        pendingInvites.remove(player);
        pendingAllyRequests.remove(player); // Also clear ally requests just in case
    }
    
    public Set<UUID> getInvites(UUID player) {
        return pendingInvites.getOrDefault(player, Collections.emptySet());
    }

    // --- Ally Logic ---

    /** Send an ally request from one team leader to another. */
    public void requestAlly(UUID requestingLeader, UUID targetLeader) {
        pendingAllyRequests.computeIfAbsent(targetLeader, k -> ConcurrentHashMap.newKeySet()).add(requestingLeader);
    }

    public boolean hasAllyRequest(UUID targetLeader, UUID requestingLeader) {
        Set<UUID> reqs = pendingAllyRequests.get(targetLeader);
        return reqs != null && reqs.contains(requestingLeader);
    }

    public void clearAllyRequest(UUID targetLeader, UUID requestingLeader) {
        Set<UUID> reqs = pendingAllyRequests.get(targetLeader);
        if (reqs != null) {
            reqs.remove(requestingLeader);
            if (reqs.isEmpty()) pendingAllyRequests.remove(targetLeader);
        }
    }

    /** Accept an ally request — mutually adds each team as allies and persists. */
    public void acceptAlly(UUID acceptingLeader, UUID requestingLeader) {
        Team teamA = teams.get(acceptingLeader);
        Team teamB = teams.get(requestingLeader);
        if (teamA == null || teamB == null) return;

        teamB.addAlly(acceptingLeader);

        clearAllyRequest(acceptingLeader, requestingLeader);

        plugin.getDatabaseManager().getExecutor().execute(() -> saveAllyRelationship(acceptingLeader, requestingLeader));
    }

    /** Remove an ally relationship from both sides and DB. */
    public void removeAlly(UUID leaderA, UUID leaderB) {
        Team teamA = teams.get(leaderA);
        Team teamB = teams.get(leaderB);
        if (teamA != null) teamA.removeAlly(leaderB);
        if (teamB != null) teamB.removeAlly(leaderA);

        plugin.getDatabaseManager().getExecutor().execute(() -> deleteAllyRelationship(leaderA, leaderB));
    }

    /** Returns true if the two players' teams are mutually allied. */
    public boolean areAllied(UUID playerA, UUID playerB) {
        Team teamA = getTeam(playerA);
        Team teamB = getTeam(playerB);
        if (teamA == null || teamB == null) return false;
        if (teamA.getLeader().equals(teamB.getLeader())) return false; // same team, not ally
        return teamA.isAlly(teamB.getLeader()) && teamB.isAlly(teamA.getLeader());
    }

    private void saveAllyRelationship(UUID leaderA, UUID leaderB) {
        String sql;
        String type = plugin.getConfig().getString("storage.type", "H2").toUpperCase();
        if (type.equals("POSTGRES")) {
            sql = "INSERT INTO bharat_team_allies (leader_a, leader_b) VALUES (?, ?) ON CONFLICT DO NOTHING";
        } else if (type.equals("MYSQL")) {
            sql = "INSERT IGNORE INTO bharat_team_allies (leader_a, leader_b) VALUES (?, ?)";
        } else if (type.equals("SQLITE")) {
            sql = "REPLACE INTO bharat_team_allies (leader_a, leader_b) VALUES (?, ?)";
        } else {
            sql = "MERGE INTO bharat_team_allies (leader_a, leader_b) KEY(leader_a, leader_b) VALUES (?, ?)";
        }
        try (Connection con = plugin.getDatabaseManager().getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            // Store both directions
            ps.setString(1, leaderA.toString());
            ps.setString(2, leaderB.toString());
            ps.executeUpdate();
            ps.setString(1, leaderB.toString());
            ps.setString(2, leaderA.toString());
            ps.executeUpdate();
        } catch (SQLException e) {
            plugin.getLogger().severe("Error saving ally relationship: " + e.getMessage());
        }
    }

    private void deleteAllyRelationship(UUID leaderA, UUID leaderB) {
        try (Connection con = plugin.getDatabaseManager().getConnection();
             PreparedStatement ps = con.prepareStatement("DELETE FROM bharat_team_allies WHERE (leader_a = ? AND leader_b = ?) OR (leader_a = ? AND leader_b = ?)")) {
            ps.setString(1, leaderA.toString());
            ps.setString(2, leaderB.toString());
            ps.setString(3, leaderB.toString());
            ps.setString(4, leaderA.toString());
            ps.executeUpdate();
        } catch (SQLException e) {
            plugin.getLogger().severe("Error deleting ally relationship: " + e.getMessage());
        }
    }

    private void loadAllAllies() {
        try (Connection con = plugin.getDatabaseManager().getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT leader_a, leader_b FROM bharat_team_allies")) {
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    UUID leaderA = UUID.fromString(rs.getString("leader_a"));
                    UUID leaderB = UUID.fromString(rs.getString("leader_b"));
                    Team teamA = teams.get(leaderA);
                    if (teamA != null) teamA.getAllies().add(leaderB);
                }
            }
        } catch (SQLException e) {
            // Table might not exist yet — handled by DatabaseManager schema init
            plugin.getLogger().warning("Could not load team allies (table may not exist yet): " + e.getMessage());
        }
    }

    public void transferLeadership(Team team, UUID newLeader) {
        if (!team.isMember(newLeader)) return;

        UUID oldLeader = team.getLeader();
        team.setLeader(newLeader);
        
        // In new role system:
        team.addMember(oldLeader, com.sryel.bharatcore.model.TeamRole.ADMIN); // Keep old leader as Admin
        team.addMember(newLeader, com.sryel.bharatcore.model.TeamRole.LEADER);
        
        teams.remove(oldLeader);
        teams.put(newLeader, team);
        playerToTeam.put(newLeader, newLeader);
        playerToTeam.put(oldLeader, newLeader);

        // Update in-memory ally lists for all teams allied to this one
        for (UUID allyLeader : team.getAllies()) {
            Team allyTeam = teams.get(allyLeader);
            if (allyTeam != null) {
                allyTeam.removeAlly(oldLeader);
                allyTeam.addAlly(newLeader);
            }
        }

        // Move pending ally requests pointing to old leader to new leader
        Set<UUID> incomingReqs = pendingAllyRequests.remove(oldLeader);
        if (incomingReqs != null) {
            pendingAllyRequests.put(newLeader, incomingReqs);
        }

        team.setDirty(true);
        
        // Handle Grace Period if limit is exceeded
        int newLimit = getBaseLimit(newLeader) + team.getExtraSlots();
        if (team.getRoles().size() > newLimit) {
            long expireTime = System.currentTimeMillis() + (24 * 60 * 60 * 1000); // 24 Hours
            team.setPendingKickTimestamp(expireTime);
            team.addLog("[System] Ownership transferred to " + Bukkit.getOfflinePlayer(newLeader).getName() + ". 24h grace period started due to member limit.");
            team.broadcast("<error><bold>TEAM ALERT!</bold> The new owner's rank does not support your current member count. A 24h grace period has started.");
        } else {
            team.setPendingKickTimestamp(0);
            team.addLog("[System] Ownership transferred to " + Bukkit.getOfflinePlayer(newLeader).getName());
        }

        plugin.getDatabaseManager().getExecutor().execute(() -> {
            try (Connection con = plugin.getDatabaseManager().getConnection()) {
                con.setAutoCommit(false);
                
                // FIRST: Ensure the new leader has no lingering records as a leader (safety check)
                try (PreparedStatement ps = con.prepareStatement("DELETE FROM bharat_teams WHERE leader_uuid = ?")) {
                    ps.setString(1, newLeader.toString());
                    ps.executeUpdate();
                }

                // SECOND: Update the primary team record
                try (PreparedStatement ps = con.prepareStatement("UPDATE bharat_teams SET leader_uuid = ? WHERE leader_uuid = ?")) {
                    ps.setString(1, newLeader.toString());
                    ps.setString(2, oldLeader.toString());
                    ps.executeUpdate();
                }
                
                // THIRD: Update all member records to point to the new leader
                try (PreparedStatement ps = con.prepareStatement("UPDATE bharat_team_members SET leader_uuid = ? WHERE leader_uuid = ?")) {
                    ps.setString(1, newLeader.toString());
                    ps.setString(2, oldLeader.toString());
                    ps.executeUpdate();
                }

                // FOURTH: Update warps, homes, logs, and allies tables to prevent orphan data loss!
                try (PreparedStatement ps = con.prepareStatement("UPDATE bharat_team_warps SET leader_uuid = ? WHERE leader_uuid = ?")) {
                    ps.setString(1, newLeader.toString()); ps.setString(2, oldLeader.toString()); ps.executeUpdate();
                }
                try (PreparedStatement ps = con.prepareStatement("UPDATE bharat_team_homes SET leader_uuid = ? WHERE leader_uuid = ?")) {
                    ps.setString(1, newLeader.toString()); ps.setString(2, oldLeader.toString()); ps.executeUpdate();
                }
                try (PreparedStatement ps = con.prepareStatement("UPDATE bharat_team_logs SET leader_uuid = ? WHERE leader_uuid = ?")) {
                    ps.setString(1, newLeader.toString()); ps.setString(2, oldLeader.toString()); ps.executeUpdate();
                }
                try (PreparedStatement ps = con.prepareStatement("UPDATE bharat_team_allies SET leader_a = ? WHERE leader_a = ?")) {
                    ps.setString(1, newLeader.toString()); ps.setString(2, oldLeader.toString()); ps.executeUpdate();
                }
                try (PreparedStatement ps = con.prepareStatement("UPDATE bharat_team_allies SET leader_b = ? WHERE leader_b = ?")) {
                    ps.setString(1, newLeader.toString()); ps.setString(2, oldLeader.toString()); ps.executeUpdate();
                }

                con.commit();
            } catch (SQLException e) {
                plugin.getLogger().severe("Error transferring leadership: " + e.getMessage());
            }
            saveTeamSync(team);
        });
    }

    public int getBaseLimit(UUID uuid) {
        org.bukkit.OfflinePlayer op = Bukkit.getOfflinePlayer(uuid);
        int configDefault = plugin.getConfig().getInt("team-settings.default-max-members", 8);
        if (!op.isOnline()) return configDefault;
        org.bukkit.entity.Player p = op.getPlayer();
        if (p == null) return configDefault;

        if (p.isOp() || p.hasPermission("bharatcore.admin") || p.hasPermission("bharatcore.team.max.*")) return 100;

        int highest = 0;
        for (org.bukkit.permissions.PermissionAttachmentInfo permInfo : p.getEffectivePermissions()) {
            String perm = permInfo.getPermission().toLowerCase();
            if (perm.startsWith("bharatcore.team.max.")) {
                try {
                    int value = Integer.parseInt(perm.substring("bharatcore.team.max.".length()));
                    if (value > highest) highest = value;
                } catch (NumberFormatException ignored) {}
            }
        }

        return highest > 0 ? highest : configDefault;
    }

    public int getTotalLimit(Team team) {
        int limit = getBaseLimit(team.getLeader()) + team.getExtraSlots();
        com.sryel.bharatcore.model.TeamLevel tl = plugin.getConfigManager().teamLevels.get(team.getLevel());
        if (tl != null) limit += tl.getMaxMembersBonus();
        return limit;
    }

    public void addLog(Team team, String action) {
        team.addLog(action);
        plugin.getDatabaseManager().getExecutor().execute(() -> {
            try (Connection con = plugin.getDatabaseManager().getConnection()) {
                try (PreparedStatement ps = con.prepareStatement("INSERT INTO bharat_team_logs (leader_uuid, log_entry) VALUES (?, ?)")) {
                    ps.setString(1, team.getLeader().toString());
                    ps.setString(2, action);
                    ps.executeUpdate();
                }
            } catch (SQLException e) {
                plugin.getLogger().severe("Error saving team log: " + e.getMessage());
            }
        });
    }

    private void loadAllLogs() {
        try (Connection con = plugin.getDatabaseManager().getConnection()) {
            try (PreparedStatement ps = con.prepareStatement("SELECT * FROM bharat_team_logs ORDER BY created_at DESC")) {
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        UUID leader = UUID.fromString(rs.getString("leader_uuid"));
                        Team team = teams.get(leader);
                        if (team != null && team.getLogs().size() < 20) {
                            String entry = rs.getString("log_entry");
                            Timestamp ts = rs.getTimestamp("created_at");
                            String date = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm").format(ts);
                            team.getLogs().add("[" + date + "] " + entry);
                        }
                    }
                }
            }
        } catch (SQLException e) {
            plugin.getLogger().severe("Error loading all team logs: " + e.getMessage());
        }
    }

    private void loadCooldowns() {
        try (Connection con = plugin.getDatabaseManager().getConnection()) {
            try (PreparedStatement ps = con.prepareStatement("SELECT uuid, team_cooldown_expiry FROM bharat_stats WHERE team_cooldown_expiry > ?")) {
                ps.setLong(1, System.currentTimeMillis());
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        joinCooldowns.put(UUID.fromString(rs.getString("uuid")), rs.getLong("team_cooldown_expiry"));
                    }
                }
            }
        } catch (SQLException e) {
            plugin.getLogger().severe("Error loading team cooldowns: " + e.getMessage());
        }
    }

    private void saveCooldowns() {
        if (joinCooldowns.isEmpty()) return;
        plugin.getDatabaseManager().getExecutor().execute(() -> {
            try (Connection con = plugin.getDatabaseManager().getConnection()) {
                try (PreparedStatement ps = con.prepareStatement("UPDATE bharat_stats SET team_cooldown_expiry = ? WHERE uuid = ?")) {
                    for (Map.Entry<UUID, Long> entry : joinCooldowns.entrySet()) {
                        if (entry.getValue() < System.currentTimeMillis()) continue;
                        ps.setLong(1, entry.getValue());
                        ps.setString(2, entry.getKey().toString());
                        ps.addBatch();
                    }
                    ps.executeBatch();
                }
            } catch (SQLException e) {
                plugin.getLogger().severe("Error saving team cooldowns: " + e.getMessage());
            }
        });
    }

    private void checkGracePeriods() {
        long now = System.currentTimeMillis();
        for (Team team : teams.values()) {
            if (team.getPendingKickTimestamp() > 0 && now > team.getPendingKickTimestamp()) {
                // Time up! Auto-kick newest members based on join date
                int limit = getTotalLimit(team);
                if (team.getRoles().size() > limit) {
                    team.broadcast("<error><bold>GRACE PERIOD EXPIRED!</bold> Auto-kicking members to fit rank limit.");
                    
                    // Sort members by join date (newest first)
                    List<UUID> members = team.getMemberJoinDates().entrySet().stream()
                            .filter(entry -> !entry.getKey().equals(team.getLeader()))
                            .sorted((e1, e2) -> Long.compare(e2.getValue(), e1.getValue())) // Descending order (newest first)
                            .map(Map.Entry::getKey)
                            .collect(Collectors.toList());
                    
                    int toKick = team.getRoles().size() - limit;
                    for (int i = 0; i < toKick && !members.isEmpty(); i++) {
                        UUID kicked = members.remove(0);
                        removeMember(team, kicked);
                        team.addLog("[System] Auto-kicked " + Bukkit.getOfflinePlayer(kicked).getName() + " (Grace period expired - Newest member)");
                    }
                }
                team.setPendingKickTimestamp(0);
                team.setDirty(true);
            }
        }
    }

    public void saveCooldownsSync() {
        if (joinCooldowns.isEmpty()) return;
        try (Connection con = plugin.getDatabaseManager().getConnection()) {
            try (PreparedStatement ps = con.prepareStatement("UPDATE bharat_stats SET team_cooldown_expiry = ? WHERE uuid = ?")) {
                for (Map.Entry<UUID, Long> entry : joinCooldowns.entrySet()) {
                    if (entry.getValue() < System.currentTimeMillis()) continue;
                    ps.setLong(1, entry.getValue());
                    ps.setString(2, entry.getKey().toString());
                    ps.addBatch();
                }
                ps.executeBatch();
            }
        } catch (SQLException e) {
            plugin.getLogger().severe("Error saving team cooldowns sync: " + e.getMessage());
        }
    }

    public void setJoinCooldown(UUID uuid) {
        int hours = plugin.getConfig().getInt("team-settings.join-cooldown-hours", 12);
        joinCooldowns.put(uuid, System.currentTimeMillis() + (hours * 3600000L));
    }

    public long getJoinCooldown(UUID uuid) {
        long expiry = joinCooldowns.getOrDefault(uuid, 0L);
        if (System.currentTimeMillis() > expiry) {
            joinCooldowns.remove(uuid);
            return 0;
        }
        return expiry;
    }
    
    public static class MailboxItem {
        public final int id;
        public final org.bukkit.inventory.ItemStack item;
        public final String senderName;
        public final long sentAt;
        
        public MailboxItem(int id, org.bukkit.inventory.ItemStack item, String senderName, long sentAt) {
            this.id = id;
            this.item = item;
            this.senderName = senderName;
            this.sentAt = sentAt;
        }
    }

    public List<MailboxItem> getMailbox(Team team) {
        List<MailboxItem> mailbox = new ArrayList<>();
        try (Connection con = plugin.getDatabaseManager().getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM bharat_team_mailbox WHERE team_id = ? ORDER BY sent_at ASC LIMIT 54")) {
            ps.setString(1, team.getLeader().toString());
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    int id = rs.getInt("id");
                    String b64 = rs.getString("item_data");
                    String sender = rs.getString("sender_name");
                    long sentAt = rs.getTimestamp("sent_at").getTime();
                    org.bukkit.inventory.ItemStack item = com.sryel.bharatcore.utils.Base64Util.itemStackFromBase64(b64);
                    if (item != null) {
                        mailbox.add(new MailboxItem(id, item, sender, sentAt));
                    }
                }
            }
        } catch (SQLException | java.io.IOException e) {
            plugin.getLogger().severe("Failed to load mailbox for team " + team.getName() + ": " + e.getMessage());
        }
        return mailbox;
    }

    public void addMailboxItem(Team team, org.bukkit.inventory.ItemStack item, String senderName) {
        SchedulerUtil.runAsync(() -> {
            try {
                String b64 = com.sryel.bharatcore.utils.Base64Util.itemStackToBase64(item);
                try (Connection con = plugin.getDatabaseManager().getConnection();
                     PreparedStatement ps = con.prepareStatement("INSERT INTO bharat_team_mailbox (team_id, sender_name, item_data) VALUES (?, ?, ?)")) {
                    ps.setString(1, team.getLeader().toString());
                    ps.setString(2, senderName);
                    ps.setString(3, b64);
                    ps.executeUpdate();
                }
            } catch (SQLException | java.io.IOException e) {
                plugin.getLogger().severe("Failed to add mailbox item to team " + team.getName() + ": " + e.getMessage());
            }
        });
    }

    public void removeMailboxItem(int id) {
        SchedulerUtil.runAsync(() -> {
            try (Connection con = plugin.getDatabaseManager().getConnection();
                 PreparedStatement ps = con.prepareStatement("DELETE FROM bharat_team_mailbox WHERE id = ?")) {
                ps.setInt(1, id);
                ps.executeUpdate();
            } catch (SQLException e) {
                plugin.getLogger().severe("Failed to delete mailbox item " + id + ": " + e.getMessage());
            }
        });
    }

}

