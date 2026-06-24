package com.sryel.bharatcore.utils;

import com.sryel.bharatcore.BharatCore;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

/**
 * Utility for safely dispatching commands with integrated auditing.
 */
public class CommandUtil {

    /**
     * Executes a command as the console and logs it to the audit system.
     * @param reason The reason/origin of this command (e.g. "Shard Shop Purchase")
     * @param command The command string to execute.
     */
    public static void dispatchConsole(String reason, String command) {
        if (command == null || command.isEmpty()) return;
        
        // Log to audit system
        BharatCore.getInstance().getAuditManager().log("CONSOLE_CMD", "[" + reason + "] /" + command);
        
        // Execute
        com.sryel.bharatcore.utils.SchedulerUtil.runGlobalTask(() -> {
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), command);
        });
    }

    /**
     * Executes a command as a player and logs it.
     */
    public static void dispatchPlayer(Player player, String reason, String command) {
        if (command == null || command.isEmpty()) return;

        // Log to audit system
        BharatCore.getInstance().getAuditManager().log(player, "PLAYER_CMD", "[" + reason + "] /" + command);

        // Execute
        com.sryel.bharatcore.utils.SchedulerUtil.runEntityTask(player, () -> {
            Bukkit.dispatchCommand(player, command);
        });
    }
}
