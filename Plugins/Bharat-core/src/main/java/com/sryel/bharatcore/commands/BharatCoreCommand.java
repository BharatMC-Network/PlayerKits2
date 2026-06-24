package com.sryel.bharatcore.commands;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import org.bukkit.command.CommandSender;
import revxrsal.commands.annotation.*;
import revxrsal.commands.bukkit.annotation.CommandPermission;

import java.util.ArrayList;

public class BharatCoreCommand {

    private final BharatCore plugin;

    public BharatCoreCommand(BharatCore plugin) {
        this.plugin = plugin;
    }

    @Command({"bharatcore", "bc", "bcore"})
    @CommandPermission("bharatcore.admin")
    public void sendHelp(CommandSender sender) {
        CC.send(sender, "<dark_gray>━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        CC.send(sender, "  <gold><bold>BharatCore</bold> <gray>Admin Commands");
        CC.send(sender, "");
        CC.send(sender, "  <yellow>/bc reload <dark_gray>- <gray>Reload all configs");
        CC.send(sender, "  <yellow>/bc version <dark_gray>- <gray>Plugin version & module status");
        CC.send(sender, "  <yellow>/bc filter add <word> <dark_gray>- <gray>Add a blocked word");
        CC.send(sender, "  <yellow>/bc filter remove <word> <dark_gray>- <gray>Remove a blocked word");
        CC.send(sender, "  <yellow>/bc filter list <dark_gray>- <gray>List all blocked words");
        CC.send(sender, "<dark_gray>━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
    }

    @Command({"bharatcore reload", "bc reload", "bcore reload"})
    @CommandPermission("bharatcore.admin")
    public void reload(CommandSender sender) {
        String error = plugin.getConfigManager().reload();
        if (error != null) {
            CC.send(sender, "<dark_gray>[<red>BharatCore<dark_gray>] <red>Failed to reload config.yml due to a syntax error:");
            CC.send(sender, "<red>" + error);
        } else {
            plugin.registerDynamicPermissions();
            CC.send(sender, "<dark_gray>[<gold>BharatCore<dark_gray>] <green>All configs reloaded successfully.");
        }
    }

    @Command({"bharatcore version", "bc version", "bc ver"})
    @CommandPermission("bharatcore.admin")
    public void version(CommandSender sender) {
        var cfg = plugin.getConfig();
        CC.send(sender, "<dark_gray>━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        CC.send(sender, "  <gold><bold>BharatCore</bold> <gray>v" + plugin.getPluginMeta().getVersion());
        CC.send(sender, "  <gray>Author: <white>" + String.join(", ", plugin.getPluginMeta().getAuthors()));
        CC.send(sender, "");
        CC.send(sender, "  <yellow>Modules:");
        sendModuleStatus(sender, "Chat",          cfg.getBoolean("modules.chat", true));
        sendModuleStatus(sender, "Teleportation", cfg.getBoolean("modules.teleportation", true));
        sendModuleStatus(sender, "Homes",         cfg.getBoolean("modules.homes", true));
        sendModuleStatus(sender, "Announcements", cfg.getBoolean("modules.announcements", true));
        sendModuleStatus(sender, "Teams",         cfg.getBoolean("modules.teams", false));
        sendModuleStatus(sender, "Perks",         cfg.getBoolean("modules.perks", true));
        CC.send(sender, "");
        CC.send(sender, "  <gray>Server: <white>" + org.bukkit.Bukkit.getVersion());
        CC.send(sender, "  <gray>Folia: <white>" + BharatCore.isFolia());
        CC.send(sender, "<dark_gray>━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
    }

    @Command({"bharatcore filter add", "bc f add"})
    @CommandPermission("bharatcore.admin.filter")
    public void filterAdd(CommandSender sender, String word) {
        String lowerWord = word.toLowerCase();
        if (plugin.getConfigManager().blockedWords.contains(lowerWord)) {
            CC.send(sender, "<yellow>'" + lowerWord + "' is already in the filter list.");
            return;
        }
        plugin.getConfigManager().blockedWords.add(lowerWord);
        saveBlockedWords();
        CC.send(sender, "<dark_gray>[<red>Filter<dark_gray>] <green>Added '<white>" + lowerWord + "<green>' to the blocked words list.");
    }

    @Command({"bharatcore filter remove", "bc f remove"})
    @CommandPermission("bharatcore.admin.filter")
    public void filterRemove(CommandSender sender, @Suggest("blockedWords") String word) {
        String lowerWord = word.toLowerCase();
        if (!plugin.getConfigManager().blockedWords.remove(lowerWord)) {
            CC.send(sender, "<yellow>'" + lowerWord + "' was not found in the filter list.");
            return;
        }
        saveBlockedWords();
        CC.send(sender, "<dark_gray>[<red>Filter<dark_gray>] <green>Removed '<white>" + lowerWord + "<green>' from the blocked words list.");
    }

    @Command({"bharatcore filter list", "bc f list"})
    @CommandPermission("bharatcore.admin.filter")
    public void filterList(CommandSender sender) {
        var words = plugin.getConfigManager().blockedWords;
        if (words.isEmpty()) {
            CC.send(sender, "<dark_gray>[<red>Filter<dark_gray>] <gray>No blocked words configured.");
            return;
        }
        CC.send(sender, "<dark_gray>[<red>Filter<dark_gray>] <yellow>Blocked words <gray>(" + words.size() + "):");
        CC.send(sender, "<gray>" + String.join("<dark_gray>, <gray>", words));
    }

    private void saveBlockedWords() {
        plugin.getConfig().set("chat-settings.anti-swear.blocked-words",
                new ArrayList<>(plugin.getConfigManager().blockedWords));
        plugin.saveConfig();
    }

    private void sendModuleStatus(CommandSender sender, String name, boolean enabled) {
        String status = enabled ? "<green>\u2714 enabled" : "<red>\u2718 disabled";
        CC.send(sender, "  <dark_gray>\u25b8 <gray>" + name + " <dark_gray>\u2014 " + status);
    }
}
