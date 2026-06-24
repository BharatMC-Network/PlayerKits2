package net.bharatmc.pvp.database;

import org.bukkit.Location;
import java.util.List;

public class ArenaMeta {
    private String name;
    private String displayName;
    private String author;
    private String iconMaterial;
    private String arenaType; // NORMAL, SUMO, BOXING, FFA
    private List<String> modes;
    private Location spawn1;
    private Location spawn2;
    private Location corner1;
    private Location corner2;
    private Location center;
    private double safezoneRadius;
    private double safezoneHeight;
    private double safezoneDepth;
    private String cinematicPaths;

    public ArenaMeta(String name) {
        this.name = name;
        this.displayName = name;
        this.author = "BharatMC Staff";
        this.iconMaterial = "GRASS_BLOCK";
        this.arenaType = "NORMAL";
        this.safezoneRadius = 0;
        this.safezoneHeight = 0;
        this.safezoneDepth = 0;
    }

    // Getters and Setters
    public String getName() { return name; }
    public String getDisplayName() { return displayName != null ? displayName : name; }
    public void setDisplayName(String displayName) { this.displayName = displayName; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public String getIconMaterial() { return iconMaterial; }
    public void setIconMaterial(String iconMaterial) { this.iconMaterial = iconMaterial; }
    public String getArenaType() { return arenaType; }
    public void setArenaType(String arenaType) { this.arenaType = arenaType; }
    public List<String> getModes() { return modes; }
    public void setModes(List<String> modes) { this.modes = modes; }
    public Location getSpawn1() { return spawn1; }
    public void setSpawn1(Location spawn1) { this.spawn1 = spawn1; }
    public Location getSpawn2() { return spawn2; }
    public void setSpawn2(Location spawn2) { this.spawn2 = spawn2; }
    public Location getCorner1() { return corner1; }
    public void setCorner1(Location corner1) { this.corner1 = corner1; }
    public Location getCorner2() { return corner2; }
    public void setCorner2(Location corner2) { this.corner2 = corner2; }
    public Location getCenter() { return center; }
    public void setCenter(Location center) { this.center = center; }

    public double getSafezoneRadius() { return safezoneRadius; }
    public void setSafezoneRadius(double safezoneRadius) { this.safezoneRadius = safezoneRadius; }
    public double getSafezoneHeight() { return safezoneHeight; }
    public void setSafezoneHeight(double safezoneHeight) { this.safezoneHeight = safezoneHeight; }
    public double getSafezoneDepth() { return safezoneDepth; }
    public void setSafezoneDepth(double safezoneDepth) { this.safezoneDepth = safezoneDepth; }

    public String getCinematicPaths() { return cinematicPaths; }
    public void setCinematicPaths(String cinematicPaths) { this.cinematicPaths = cinematicPaths; }
}
