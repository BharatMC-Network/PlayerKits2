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
        CC.send(sender, "  <primary><bold>BharatCore</bold> <gray>Admin Commands");
        CC.send(sender, "");
        CC.send(sender, "  <warning>/bc reload <dark_gray>- <gray>Reload all configs");
        CC.send(sender, "  <warning>/bc version <dark_gray>- <gray>Plugin version & module status");
        CC.send(sender, "  <warning>/bc filter add <word> <dark_gray>- <gray>Add a blocked word");
        CC.send(sender, "  <warning>/bc filter remove <word> <dark_gray>- <gray>Remove a blocked word");
        CC.send(sender, "  <warning>/bc filter list <dark_gray>- <gray>List all blocked words");
        CC.send(sender, "<dark_gray>━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
    }

    @Command({"bharatcore reload", "bc reload", "bcore reload"})
    @CommandPermission("bharatcore.admin")
    public void reload(CommandSender sender) {
        String error = plugin.getConfigManager().reload();
        if (error != null) {
            CC.send(sender, "<dark_gray>[<error>BharatCore<dark_gray>] <error>Failed to reload config.yml due to a syntax error:");
            CC.send(sender, "<error>" + error);
        } else {
            plugin.registerDynamicPermissions();
            CC.send(sender, "<dark_gray>[<primary>BharatCore<dark_gray>] <success>All configs reloaded successfully.");
        }
    }

    @Command({"bharatcore version", "bc version", "bc ver"})
    @CommandPermission("bharatcore.admin")
    public void version(CommandSender sender) {
        var cfg = plugin.getConfig();
        CC.send(sender, "<dark_gray>━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        CC.send(sender, "  <primary><bold>BharatCore</bold> <gray>v" + plugin.getPluginMeta().getVersion());
        CC.send(sender, "  <gray>Author: <white>" + String.join(", ", plugin.getPluginMeta().getAuthors()));
        CC.send(sender, "");
        CC.send(sender, "  <warning>Modules:");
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
            CC.send(sender, "<warning>'" + lowerWord + "' is already in the filter list.");
            return;
        }
        plugin.getConfigManager().blockedWords.add(lowerWord);
        saveBlockedWords();
        CC.send(sender, "<dark_gray>[<error>Filter<dark_gray>] <success>Added '<white>" + lowerWord + "<success>' to the blocked words list.");
    }

    @Command({"bharatcore filter remove", "bc f remove"})
    @CommandPermission("bharatcore.admin.filter")
    public void filterRemove(CommandSender sender, @Suggest("blockedWords") String word) {
        String lowerWord = word.toLowerCase();
        if (!plugin.getConfigManager().blockedWords.remove(lowerWord)) {
            CC.send(sender, "<warning>'" + lowerWord + "' was not found in the filter list.");
            return;
        }
        saveBlockedWords();
        CC.send(sender, "<dark_gray>[<error>Filter<dark_gray>] <success>Removed '<white>" + lowerWord + "<success>' from the blocked words list.");
    }

    @Command({"bharatcore filter list", "bc f list"})
    @CommandPermission("bharatcore.admin.filter")
    public void filterList(CommandSender sender) {
        var words = plugin.getConfigManager().blockedWords;
        if (words.isEmpty()) {
            CC.send(sender, "<dark_gray>[<error>Filter<dark_gray>] <gray>No blocked words configured.");
            return;
        }
        CC.send(sender, "<dark_gray>[<error>Filter<dark_gray>] <warning>Blocked words <gray>(" + words.size() + "):");
        CC.send(sender, "<gray>" + String.join("<dark_gray>, <gray>", words));
    }

    private void saveBlockedWords() {
        plugin.getConfig().set("chat-settings.anti-swear.blocked-words",
                new ArrayList<>(plugin.getConfigManager().blockedWords));
        plugin.saveConfig();
    }

    private void sendModuleStatus(CommandSender sender, String name, boolean enabled) {
        String status = enabled ? "<success>\u2714 enabled" : "<error>\u2718 disabled";
        CC.send(sender, "  <dark_gray>\u25b8 <gray>" + name + " <dark_gray>\u2014 " + status);
    }
}
