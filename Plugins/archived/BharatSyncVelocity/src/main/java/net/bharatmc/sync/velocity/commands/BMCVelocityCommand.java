package net.bharatmc.sync.velocity.commands;

import net.bharatmc.sync.velocity.BharatSyncVelocity;
import com.velocitypowered.api.command.BrigadierCommand;

/**
 * BMC Command Handler for Velocity Plugin
 * DEPRECATED: All BMC commands moved to Backend plugin
 * 
 * BMC commands are now handled by the Backend plugin on game servers.
 * Velocity plugin only handles proxy-specific functionality like:
 * - Cross-server announcements
 * - Plugin message forwarding
 * - Server communication
 */
@Deprecated
public class BMCVelocityCommand {
    
    private final BharatSyncVelocity plugin;
    
    public BMCVelocityCommand(BharatSyncVelocity plugin) {
        this.plugin = plugin;
    }
    
    /**
     * DEPRECATED: BMC commands moved to Backend plugin
     * This method now returns null to prevent command registration
     */
    @Deprecated
    public BrigadierCommand createCommand() {
        // BMC commands are now handled by the Backend plugin on game servers
        // Velocity plugin only handles proxy-specific functionality
        plugin.getLogger().info("BMC commands are now handled by the Backend plugin on game servers");
        return null;
    }
}
