package com.sryel.bharatcore.manager;

import com.sryel.bharatcore.BharatCore;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

import java.io.File;
import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class CommandGuardManager {

    private final BharatCore plugin;
    private File file;
    private FileConfiguration config;
    private final Set<String> blockedCommands = new HashSet<>();
    private final Set<String> whitelistedColonPrefixes = new HashSet<>();
    private boolean blockColon;
    private String bypassPerm;
    private String blockedMsg;

    public CommandGuardManager(BharatCore plugin) {
        this.plugin = plugin;
        reload();
    }

    public void reload() {
        if (file == null) {
            file = new File(plugin.getDataFolder(), "command-guard.yml");
        }
        plugin.getConfigManager().autoMerge("command-guard.yml", file);
        config = YamlConfiguration.loadConfiguration(file);

        blockedCommands.clear();
        List<String> commands = config.getStringList("blocked-commands");
        for (String cmd : commands) {
            blockedCommands.add(cmd.replace("/", "").toLowerCase());
        }

        whitelistedColonPrefixes.clear();
        List<String> prefixes = config.getStringList("settings.whitelisted-colon-prefixes");
        if (prefixes != null) {
            for (String prefix : prefixes) {
                whitelistedColonPrefixes.add(prefix.toLowerCase());
            }
        }

        blockColon = config.getBoolean("settings.block-colon-commands", true);
        bypassPerm = config.getString("settings.bypass-permission", "bharatcore.admin");
        blockedMsg = config.getString("settings.blocked-message", "<error>Unknown command.");
    }

    public boolean isBlocked(Player player, String commandLine) {
        // Respect OP level 0: Only bypass if they have the specific permission.
        // OPs at level 4 automatically have this permission, OPs at level 0 do not.
        if (player.hasPermission(bypassPerm)) return false;

        String[] parts = commandLine.split(" ");
        if (parts.length == 0) return false;

        String label = parts[0].replace("/", "").toLowerCase();
        String fullCmd = commandLine.toLowerCase();

        // 1. Check for colon
        if (blockColon && label.contains(":")) {
            String prefix = label.split(":")[0];
            if (!whitelistedColonPrefixes.contains(prefix)) {
                plugin.getLogger().info("[Guard] Blocked colon-command /" + label + " for " + player.getName());
                return true;
            }
        }

        // 2. Deep scan for sensitive keywords (Prevents /execute run op bypasses)
        if (fullCmd.contains(" op ") || fullCmd.endsWith(" op") || 
            fullCmd.contains(" deop ") || fullCmd.endsWith(" deop") ||
            fullCmd.contains(" luckperms ") || fullCmd.contains(" lp ")) {
            plugin.getLogger().warning("[Guard] Suspicious command blocked (Keyword Match): " + commandLine + " from " + player.getName());
            return true;
        }

        // 3. Check explicitly blocked labels
        boolean blocked = blockedCommands.contains(label);
        if (blocked) {
            plugin.getLogger().info("[Guard] Blocked /" + label + " for " + player.getName());
        }
        return blocked;
    }

    public String getBlockedMessage(String command) {
        return blockedMsg.replace("{command}", command).replace("%nl%", "\n");
    }

    public Set<String> getBlockedCommands() {
        return blockedCommands;
    }

    public boolean isBlockColon() {
        return blockColon;
    }
}
