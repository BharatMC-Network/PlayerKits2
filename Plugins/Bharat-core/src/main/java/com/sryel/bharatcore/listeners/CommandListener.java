package com.sryel.bharatcore.listeners;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import org.bukkit.event.player.PlayerCommandSendEvent;

import java.util.Collection;

public class CommandListener implements Listener {

    private final BharatCore plugin;

    public CommandListener(BharatCore plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onCommand(PlayerCommandPreprocessEvent event) {
        Player player = event.getPlayer();
        String message = event.getMessage(); // Starts with /

        if (plugin.isModuleEnabled("command-guard")) {
            if (plugin.getCommandGuardManager().isBlocked(player, message)) {
                event.setCancelled(true);
                String commandUsed = message.split(" ")[0].replace("/", "");
                CC.send(player, plugin.getCommandGuardManager().getBlockedMessage(commandUsed));
                return;
            }
        }

        if (plugin.isModuleEnabled("combat") && plugin.getCombatManager() != null) {
            if (plugin.getCombatManager().isInCombat(player.getUniqueId())) {
                String cmd = message.split(" ")[0].toLowerCase();
                java.util.List<String> whitelist = plugin.getConfig().getStringList("combat.whitelisted-commands");
                if (whitelist.isEmpty()) {
                    whitelist = java.util.Arrays.asList("/msg", "/r", "/reply", "/m", "/w", "/tell");
                }
                
                if (!whitelist.contains(cmd)) {
                    event.setCancelled(true);
                    CC.send(player, "<red>You cannot use this command while in combat!");
                    return;
                }
            }
        }

        // --- Audit Log for OPs ---
        if (player.isOp()) {
            plugin.getAuditManager().log(player, "OP_CMD", message);
        }
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onTabComplete(PlayerCommandSendEvent event) {
        Player player = event.getPlayer();
        if (!plugin.isModuleEnabled("command-guard") || player.isOp() || player.hasPermission("bharatcore.admin")) return;

        Collection<String> commands = event.getCommands();
        boolean blockColon = plugin.getCommandGuardManager().isBlockColon();

        commands.removeIf(cmd -> {
            if (blockColon && cmd.contains(":")) return true;
            return plugin.getCommandGuardManager().getBlockedCommands().contains(cmd.toLowerCase());
        });
    }
}
