package com.sryel.bharatcore.commands;

import com.sryel.bharatcore.BharatCore;
import com.sryel.bharatcore.utils.CC;
import org.bukkit.command.CommandSender;
import revxrsal.commands.annotation.Command;
import revxrsal.commands.annotation.Description;
import revxrsal.commands.annotation.Subcommand;
import revxrsal.commands.bukkit.annotation.CommandPermission;

import java.util.Set;
import java.util.stream.Collectors;

@Command("filter")
@CommandPermission("bharatcore.admin.filter")
@Description("Manage the chat swear filter")
public class FilterCommand {

    private final BharatCore plugin;

    public FilterCommand(BharatCore plugin) {
        this.plugin = plugin;
    }

    @Subcommand("add")
    @Description("Add a word to the chat filter")
    public void addWord(CommandSender sender, String word) {
        if (!sender.hasPermission("bharatcore.admin.filter")) {
            CC.send(sender, "<error>No permission.");
            return;
        }
        
        plugin.getConfigManager().addBlockedWord(word);
        CC.send(sender, "<success>Successfully added '<white>" + word + "<success>' to the blocked words list.");
    }

    @Subcommand("remove")
    @Description("Remove a word from the chat filter")
    public void removeWord(CommandSender sender, @revxrsal.commands.annotation.Suggest("@blocked_words") String word) {
        if (!sender.hasPermission("bharatcore.admin.filter")) {
            CC.send(sender, "<error>No permission.");
            return;
        }
        
        plugin.getConfigManager().removeBlockedWord(word);
        CC.send(sender, "<success>Successfully removed '<white>" + word + "<success>' from the blocked words list.");
    }

    @Subcommand("list")
    @Description("List all blocked words")
    public void listWords(CommandSender sender) {
        if (!sender.hasPermission("bharatcore.admin.filter")) {
            CC.send(sender, "<error>No permission.");
            return;
        }

        Set<String> words = plugin.getConfigManager().blockedWords;
        if (words.isEmpty()) {
            CC.send(sender, "<warning>The blocked words list is currently empty.");
            return;
        }

        CC.send(sender, "<dark_gray>━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        CC.send(sender, "  <#7AFB00><bold>Blocked Words Filter </bold><gray>(" + words.size() + ")");
        CC.send(sender, "");
        CC.send(sender, "  <gray>" + words.stream().sorted().collect(Collectors.joining(", ")));
        CC.send(sender, "<dark_gray>━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
    }

    @Subcommand("whitelist add")
    @Description("Add a word to the filter whitelist")
    public void addWhitelist(CommandSender sender, String word) {
        if (!sender.hasPermission("bharatcore.admin.filter")) {
            CC.send(sender, "<error>No permission.");
            return;
        }
        
        plugin.getConfigManager().addWhitelistedWord(word);
        CC.send(sender, "<success>Successfully whitelisted '<white>" + word + "<success>'. It will no longer be flagged.");
    }

    @Subcommand("whitelist remove")
    @Description("Remove a word from the filter whitelist")
    public void removeWhitelist(CommandSender sender, @revxrsal.commands.annotation.Suggest("@whitelisted_words") String word) {
        if (!sender.hasPermission("bharatcore.admin.filter")) {
            CC.send(sender, "<error>No permission.");
            return;
        }
        
        plugin.getConfigManager().removeWhitelistedWord(word);
        CC.send(sender, "<success>Successfully removed '<white>" + word + "<success>' from the whitelist.");
    }

    @Subcommand("whitelist list")
    @Description("List all whitelisted words")
    public void listWhitelist(CommandSender sender) {
        if (!sender.hasPermission("bharatcore.admin.filter")) {
            CC.send(sender, "<error>No permission.");
            return;
        }

        Set<String> words = plugin.getConfigManager().whitelistedWords;
        if (words.isEmpty()) {
            CC.send(sender, "<warning>The whitelist is currently empty.");
            return;
        }

        CC.send(sender, "<dark_gray>━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
        CC.send(sender, "  <#7AFB00><bold>Filter Whitelist </bold><gray>(" + words.size() + ")");
        CC.send(sender, "");
        CC.send(sender, "  <gray>" + words.stream().sorted().collect(Collectors.joining(", ")));
        CC.send(sender, "<dark_gray>━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━");
    }
}
