package com.sryel.bharatcore.manager;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.bukkit.Location;
import com.sryel.bharatcore.model.Team;

class TeamSnapshot {
    final UUID leader;
    final String name, description, world, teamColor;
    final double x, y, z, balance;
    final boolean open, friendlyFire;
    final int kills, deaths, level, extraSlots, extraAllies, extraWarps, extraHomes;
    final long kickTimestamp;
    final String ecData;
    
    final Map<UUID, com.sryel.bharatcore.model.TeamRole> roles;
    final Map<UUID, Long> memberJoinDates;
    final Map<UUID, Team.MemberStats> memberStats;
    final List<String> logs;
    final Map<String, Location> warps;
    final Map<String, Location> homes;

    TeamSnapshot(Team team) {
        this.leader = team.getLeader();
        this.name = team.getName();
        this.description = team.getDescription();
        org.bukkit.Location home = team.getWarp("home");
        if (home != null) {
            this.world = home.getWorld().getName();
            this.x = home.getX();
            this.y = home.getY();
            this.z = home.getZ();
        } else {
            this.world = null; this.x = 0; this.y = 0; this.z = 0;
        }
        this.open = team.isOpen();
        this.friendlyFire = team.isFriendlyFire();
        this.kills = team.getKills();
        this.deaths = team.getDeaths();
        this.level = team.getLevel();
        this.balance = team.getBalance();
        this.extraSlots = team.getExtraSlots();
        this.extraAllies = team.getExtraAllies();
        this.extraWarps = team.getExtraWarps();
        this.extraHomes = team.getExtraHomes();
        this.kickTimestamp = team.getPendingKickTimestamp();
        this.teamColor = team.getTeamColor();
        this.ecData = com.sryel.bharatcore.utils.ItemSerializer.inventoryToBase64(team.getEnderchest());
        
        // Deep copy collections to prevent CME during async saves
        this.roles = new java.util.HashMap<>(team.getRoles());
        this.memberJoinDates = new java.util.HashMap<>(team.getMemberJoinDates());
        this.memberStats = new java.util.HashMap<>();
        for (UUID uuid : this.roles.keySet()) {
            Team.MemberStats ms = team.getMemberStats(uuid);
            if (ms != null) this.memberStats.put(uuid, new Team.MemberStats(ms.mobsKilled, ms.blocksPlaced, ms.blocksBroken, ms.playtimeSeconds));
        }
        // logs is an ArrayList, catch potential CME or copy via synchronized if needed, but safe enough here
        synchronized(team.getLogs()) {
            this.logs = new java.util.ArrayList<>(team.getLogs());
        }
        this.warps = new java.util.HashMap<>(team.getWarps());
        this.homes = new java.util.HashMap<>(team.getHomes());
    }
}
