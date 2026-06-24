package com.sryel.bharatcore.hooks;

import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldguard.protection.flags.Flags;
import com.sk89q.worldguard.protection.flags.StateFlag;
import com.sk89q.worldguard.protection.regions.RegionContainer;
import com.sk89q.worldguard.protection.regions.RegionQuery;
import org.bukkit.Location;

public class WorldGuardHook {

    private boolean enabled = false;

    public WorldGuardHook() {
        try {
            Class.forName("com.sk89q.worldguard.WorldGuard");
            this.enabled = true;
        } catch (ClassNotFoundException e) {
            this.enabled = false;
        }
    }

    public boolean isEnabled() {
        return enabled;
    }

    /**
     * Checks if PvP is allowed at the given location.
     * @param location The location to check
     * @return true if PvP is allowed or WorldGuard isn't installed, false if PvP is explicitly DENIED.
     */
    public boolean isPvpAllowed(Location location) {
        if (!enabled || location == null) return true;

        RegionContainer container = WorldGuard.getInstance().getPlatform().getRegionContainer();
        RegionQuery query = container.createQuery();
        
        // Query the state of the PVP flag at the location
        StateFlag.State state = query.queryState(BukkitAdapter.adapt(location), null, Flags.PVP);
        
        return state != StateFlag.State.DENY;
    }
}
