package com.sryel.bharatcore.model;

import org.bukkit.Bukkit;
import org.bukkit.Location;

public class SavedLocation {
    
    private final Location location;
    private final long timestamp;
    private final String context;

    public SavedLocation(Location location, long timestamp, String context) {
        this.location = location;
        this.timestamp = timestamp;
        this.context = context;
    }

    public Location getLocation() {
        return location;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public String getContext() {
        return context;
    }

    public String serialize() {
        return location.getWorld().getName() + "," +
               location.getX() + "," +
               location.getY() + "," +
               location.getZ() + "," +
               location.getYaw() + "," +
               location.getPitch() + "," +
               timestamp + "," +
               context;
    }

    public static SavedLocation deserialize(String str) {
        String[] parts = str.split(",");
        if (parts.length >= 6) {
            org.bukkit.World world = Bukkit.getWorld(parts[0]);
            if (world == null) return null;
            
            double x = Double.parseDouble(parts[1]);
            double y = Double.parseDouble(parts[2]);
            double z = Double.parseDouble(parts[3]);
            float yaw = Float.parseFloat(parts[4]);
            float pitch = Float.parseFloat(parts[5]);
            
            Location loc = new Location(world, x, y, z, yaw, pitch);
            
            long timestamp = System.currentTimeMillis();
            String context = "Teleport";
            
            if (parts.length >= 8) {
                try {
                    timestamp = Long.parseLong(parts[6]);
                    context = parts[7];
                } catch (Exception ignored) {}
            }
            
            return new SavedLocation(loc, timestamp, context);
        }
        return null;
    }
}
