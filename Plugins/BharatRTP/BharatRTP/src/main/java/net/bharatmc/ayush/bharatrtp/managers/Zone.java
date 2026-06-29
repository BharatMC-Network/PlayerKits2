package net.bharatmc.ayush.bharatrtp.managers;

import org.bukkit.Location;
import java.util.List;
import java.util.Set;

public class Zone {
    private final String id;
    private final String worldName;
    private final String targetWorld;
    private final int minX, maxX, minZ, maxZ;
    private final int minRadius, maxRadius, centerX, centerZ;
    private final int dropRadius;
    private final int queueTime;
    private final Set<String> dangerousBlocks;
    private final Set<String> avoidBiomes;
    private final List<String> blacklistAreas;
    private final Set<String> triggerBlocks;
    private boolean rtpEnabled;
    private boolean queueEnabled;
    
    private Location hologramLocation;

    public Zone(String id, String worldName, String targetWorld, int minX, int maxX, int minZ, int maxZ, int minRadius, int maxRadius, int centerX, int centerZ, int queueTime, Set<String> dangerousBlocks, Set<String> avoidBiomes, List<String> blacklistAreas, Set<String> triggerBlocks, boolean rtpEnabled, boolean queueEnabled) {
        this.id = id;
        this.worldName = worldName;
        this.targetWorld = targetWorld;
        this.minX = minX;
        this.maxX = maxX;
        this.minZ = minZ;
        this.maxZ = maxZ;
        this.minRadius = minRadius;
        this.maxRadius = maxRadius;
        this.centerX = centerX;
        this.centerZ = centerZ;
        this.dropRadius = 5000;
        this.queueTime = queueTime;
        this.dangerousBlocks = dangerousBlocks;
        this.avoidBiomes = avoidBiomes;
        this.blacklistAreas = blacklistAreas;
        this.triggerBlocks = triggerBlocks;
        this.rtpEnabled = rtpEnabled;
        this.queueEnabled = queueEnabled;
    }

    public String id() { return id; }
    public String worldName() { return worldName; }
    public String targetWorld() { return targetWorld; }
    public int minX() { return minX; }
    public int maxX() { return maxX; }
    public int minZ() { return minZ; }
    public int maxZ() { return maxZ; }
    public int minRadius() { return minRadius; }
    public int maxRadius() { return maxRadius; }
    public int centerX() { return centerX; }
    public int centerZ() { return centerZ; }
    public int dropRadius() { return dropRadius; }
    public int queueTime() { return queueTime; }
    public Set<String> triggerBlocks() { return triggerBlocks; }
    public boolean rtpEnabled() { return rtpEnabled; }
    public void setRtpEnabled(boolean rtpEnabled) { this.rtpEnabled = rtpEnabled; }
    public boolean queueEnabled() { return queueEnabled; }
    public void setQueueEnabled(boolean queueEnabled) { this.queueEnabled = queueEnabled; }

    public boolean isDangerousBlock(String materialName) {
        return dangerousBlocks.contains(materialName);
    }
    
    public boolean isAvoidBiome(String biomeName) {
        return avoidBiomes != null && avoidBiomes.contains(biomeName);
    }

    public boolean isBlacklisted(int x, int z) {
        if (blacklistAreas == null) return false;
        for (String area : blacklistAreas) {
            String[] parts = area.split(":");
            if (parts.length == 4) {
                try {
                    int bMinX = Integer.parseInt(parts[0]);
                    int bMaxX = Integer.parseInt(parts[1]);
                    int bMinZ = Integer.parseInt(parts[2]);
                    int bMaxZ = Integer.parseInt(parts[3]);
                    if (x >= bMinX && x <= bMaxX && z >= bMinZ && z <= bMaxZ) {
                        return true;
                    }
                } catch (NumberFormatException ignored) {}
            }
        }
        return false;
    }
    
    public void setHologramLocation(Location location) {
        this.hologramLocation = location;
    }
    
    public Location getHologramLocation() {
        return this.hologramLocation;
    }
}
